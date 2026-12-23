package com.rwlauncher

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import android.util.Base64
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.security.KeyStore
import javax.crypto.Cipher
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.crypto.spec.GCMParameterSpec

/**
 * Ely.by launcher authentication. Passwords are sent only to Ely.by over HTTPS
 * and are never persisted. The returned access token is encrypted with Android
 * Keystore before it is saved locally.
 */
class ElyByAuth(private val activity: android.app.Activity) {
    data class Result(val playerName: String, val uuid: String)

    companion object {
        private const val PREFS = "rw_secure_accounts"
        private const val KEY_ALIAS = "rw_elyby_token_key"
        private const val TOKEN_KEY = "elyby_access_token"
        private const val PROFILE_NAME = "elyby_profile_name"
        private const val PROFILE_UUID = "elyby_profile_uuid"
    }

    fun signIn(username: String, password: String): Result {
        require(username.isNotBlank() && password.isNotBlank()) { "Enter your Ely.by username and password." }
        val clientToken = java.util.UUID.randomUUID().toString()
        val body = JSONObject().apply {
            put("username", username)
            put("password", password)
            put("clientToken", clientToken)
            put("requestUser", true)
        }
        val connection = (URL("https://authserver.ely.by/auth/authenticate").openConnection() as HttpURLConnection).apply {
            requestMethod = "POST"
            connectTimeout = 15000
            readTimeout = 15000
            doOutput = true
            setRequestProperty("Content-Type", "application/json; charset=utf-8")
            setRequestProperty("Accept", "application/json")
        }
        try {
            connection.outputStream.use { it.write(body.toString().toByteArray(Charsets.UTF_8)) }
            val status = connection.responseCode
            val stream = if (status in 200..299) connection.inputStream else connection.errorStream
            val response = stream.bufferedReader().use { it.readText() }
            val json = JSONObject(response)
            if (status !in 200..299) {
                throw IllegalStateException(json.optString("errorMessage", json.optString("error", "Ely.by sign-in failed (HTTP $status).")))
            }
            val token = json.optString("accessToken")
            val profile = json.optJSONObject("selectedProfile")
                ?: throw IllegalStateException("Ely.by did not return a selected Minecraft profile.")
            val name = profile.optString("name")
            val uuid = profile.optString("id")
            if (token.isBlank() || name.isBlank() || uuid.isBlank()) {
                throw IllegalStateException("Ely.by returned an incomplete account profile.")
            }
            saveToken(token)
            activity.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE).edit()
                .putString(PROFILE_NAME, name)
                .putString(PROFILE_UUID, uuid)
                .apply()
            return Result(name, uuid)
        } finally {
            connection.disconnect()
        }
    }

    fun signedInProfile(): Result? {
        val prefs = activity.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE)
        val name = prefs.getString(PROFILE_NAME, null) ?: return null
        val uuid = prefs.getString(PROFILE_UUID, null) ?: return null
        return if (loadToken().isNullOrBlank()) null else Result(name, uuid)
    }

    fun signOut() {
        activity.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE).edit()
            .remove(TOKEN_KEY).remove(PROFILE_NAME).remove(PROFILE_UUID).apply()
    }

    private fun saveToken(token: String) {
        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, getOrCreateKey())
        val encrypted = cipher.doFinal(token.toByteArray(Charsets.UTF_8))
        val packed = cipher.iv + encrypted
        activity.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE).edit()
            .putString(TOKEN_KEY, Base64.encodeToString(packed, Base64.NO_WRAP)).apply()
    }

    private fun loadToken(): String? {
        val packedString = activity.getSharedPreferences(PREFS, android.content.Context.MODE_PRIVATE)
            .getString(TOKEN_KEY, null) ?: return null
        return try {
            val packed = Base64.decode(packedString, Base64.NO_WRAP)
            val iv = packed.copyOfRange(0, 12)
            val encrypted = packed.copyOfRange(12, packed.size)
            val cipher = Cipher.getInstance("AES/GCM/NoPadding")
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateKey(), GCMParameterSpec(128, iv))
            String(cipher.doFinal(encrypted), Charsets.UTF_8)
        } catch (_: Exception) {
            null
        }
    }

    private fun getOrCreateKey(): SecretKey {
        val store = KeyStore.getInstance("AndroidKeyStore").apply { load(null) }
        (store.getKey(KEY_ALIAS, null) as? SecretKey)?.let { return it }
        val generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore")
        generator.init(
            KeyGenParameterSpec.Builder(KEY_ALIAS, KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .setRandomizedEncryptionRequired(true)
                .build()
        )
        return generator.generateKey()
    }
}
