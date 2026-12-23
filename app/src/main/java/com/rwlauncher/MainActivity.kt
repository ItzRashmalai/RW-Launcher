package com.rwlauncher

import android.app.Activity
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var channel: Spinner
    private lateinit var version: Spinner
    private lateinit var runtime: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(24))
            setBackgroundColor(0xFFF4F6FA.toInt())
        }
        val scroll = ScrollView(this).apply { addView(page) }

        val heading = TextView(this).apply {
            text = "RW Launcher"
            textSize = 30f
            setTypeface(null, Typeface.BOLD)
            setTextColor(0xFF17233C.toInt())
        }
        page.addView(heading)
        page.addView(label("Minecraft Java launcher for Android · ARM64"))

        page.addView(section("Release channel"))
        channel = spinner(listOf("Alpha", "Beta"))
        page.addView(channel)

        page.addView(section("Minecraft version"))
        version = spinner(listOf("Select a version", "Latest release", "Latest snapshot"))
        page.addView(version)

        page.addView(section("Java runtime"))
        runtime = spinner(listOf("Java 17", "Java 21", "Java 25"))
        page.addView(runtime)

        val play = Button(this).apply {
            text = "Play Minecraft"
            isEnabled = false
            contentDescription = "Play Minecraft is unavailable until the game runtime is integrated"
        }
        page.addView(play, matchWrap())

        status = label("Welcome! This is the first app build. Minecraft downloading, account sign-in, runtime setup and game launching are not connected yet.")
        status.textSize = 14f
        status.setPadding(0, dp(18), 0, dp(8))
        page.addView(status)

        val info = label("Device target: ARM64 (64-bit)\nBuild: GitHub Actions · Android APK")
        info.textSize = 13f
        page.addView(info)

        setContentView(scroll)
    }

    private fun spinner(items: List<String>): Spinner {
        return Spinner(this).also { view ->
            view.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, items)
            view.layoutParams = matchWrap()
        }
    }

    private fun section(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 17f
        setTypeface(null, Typeface.BOLD)
        setTextColor(0xFF263653.toInt())
        setPadding(0, dp(20), 0, dp(6))
    }

    private fun label(text: String): TextView = TextView(this).apply {
        this.text = text
        textSize = 15f
        setTextColor(0xFF526078.toInt())
        setPadding(0, dp(5), 0, dp(5))
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT,
        LinearLayout.LayoutParams.WRAP_CONTENT
    )

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}
