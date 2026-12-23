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

class MainActivity : Activity() {
    private lateinit var content: LinearLayout
    private lateinit var status: TextView
    private val navItems = listOf("Home", "Versions", "Accounts", "Downloads", "Mods", "Controls", "Settings", "Logs", "About")
    private val bg = 0xFF101820.toInt()
    private val panel = 0xFF1B2935.toInt()
    private val accent = 0xFF55C878.toInt()
    private val white = 0xFFF1F5F8.toInt()
    private val muted = 0xFFA9B8C5.toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildShell()
        showPage("Home")
    }

    private fun buildShell() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setBackgroundColor(bg)
        }
        val sidebar = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(18), dp(14), dp(14))
            setBackgroundColor(0xFF17232D.toInt())
        }
        val brand = TextView(this).apply {
            text = "RW\nLAUNCHER"
            textSize = 22f
            setTypeface(null, Typeface.BOLD)
            setTextColor(accent)
            gravity = Gravity.CENTER
            setPadding(0, dp(6), 0, dp(20))
        }
        sidebar.addView(brand, LinearLayout.LayoutParams(-1, dp(82)))
        navItems.forEach { item ->
            val button = Button(this).apply {
                text = item
                textSize = 13f
                isAllCaps = false
                setTextColor(white)
                setBackgroundTintList(android.content.res.ColorStateList.valueOf(panel))
                setOnClickListener { showPage(item) }
            }
            val lp = LinearLayout.LayoutParams(-1, dp(43))
            lp.bottomMargin = dp(6)
            sidebar.addView(button, lp)
        }
        val sideFooter = TextView(this).apply {
            text = "ARM64 • Android"
            textSize = 11f
            setTextColor(muted)
            gravity = Gravity.CENTER
        }
        sidebar.addView(sideFooter, LinearLayout.LayoutParams(-1, 0, 1f))
        root.addView(sidebar, LinearLayout.LayoutParams(dp(174), -1))

        val divider = View(this).apply { setBackgroundColor(0xFF30414E.toInt()) }
        root.addView(divider, LinearLayout.LayoutParams(dp(1), -1))

        val right = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(18), dp(22), dp(16))
        }
        val top = TextView(this).apply {
            text = "MINECRAFT JAVA EDITION"
            textSize = 11f
            setTypeface(null, Typeface.BOLD)
            setTextColor(accent)
            letterSpacing = 0.12f
        }
        right.addView(top)
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(10), 0, dp(10))
        }
        val scroll = ScrollView(this).apply { addView(content) }
        right.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        status = TextView(this).apply {
            textSize = 11f
            setTextColor(muted)
            setPadding(0, dp(8), 0, 0)
        }
        right.addView(status)
        root.addView(right, LinearLayout.LayoutParams(0, -1, 1f))
        setContentView(root)
    }

    private fun showPage(page: String) {
        content.removeAllViews()
        addTitle(page)
        when (page) {
            "Home" -> {
                addText("Your Minecraft, your way.", 17f, muted)
                addSection("RELEASE CHANNEL")
                addSpinner(listOf("Alpha", "Beta"))
                addSection("MINECRAFT VERSION")
                addSpinner(listOf("Select a version", "Latest release", "Latest snapshot"))
                addSection("JAVA RUNTIME")
                addSpinner(listOf("Java 17", "Java 21", "Java 25"))
                val play = Button(this).apply {
                    text = "PLAY MINECRAFT"
                    isAllCaps = false
                    isEnabled = false
                }
                content.addView(play, LinearLayout.LayoutParams(dp(230), dp(52)))
                addText("Play is disabled until the MojoLauncher game engine, account flow and runtime are integrated.", 13f, muted)
            }
            "Versions" -> {
                addText("Choose and manage Minecraft releases.", 15f, muted)
                addSpinner(listOf("Latest release", "Latest snapshot", "Alpha builds", "Beta builds"))
                addText("Version installation and per-version profiles will be connected to the launcher engine.", 14f, muted)
            }
            "Accounts" -> addText("Microsoft sign-in and account management will appear here when authentication is integrated.", 15f, muted)
            "Downloads" -> addText("Game files, libraries, Java runtimes and download progress will appear here.", 15f, muted)
            "Mods" -> addText("Manage Forge, Fabric, Quilt, OptiFine and mod files after game installation is connected.", 15f, muted)
            "Controls" -> addText("Configure touch controls, keyboard and mouse mappings, and on-screen button layouts.", 15f, muted)
            "Settings" -> {
                addText("Launcher preferences", 15f, muted)
                addSection("DISCORD RICH PRESENCE")
                addText("Show “Playing Minecraft through RW Launcher” while a game session is active. Integration pending.", 14f, muted)
                addSection("BUILD CHANNEL")
                addSpinner(listOf("Alpha", "Beta"))
            }
            "Logs" -> addText("Launcher and game logs will be shown here to help diagnose startup errors.", 15f, muted)
            "About" -> addText("RW Launcher\nLandscape Android launcher • ARM64 target\nBuilt with GitHub Actions. Based on the MojoLauncher integration plan; third-party license notices will be retained.", 15f, muted)
        }
        status.text = "RW Launcher • $page"
    }

    private fun addTitle(value: String) {
        val title = TextView(this).apply {
            text = value
            textSize = 28f
            setTypeface(null, Typeface.BOLD)
            setTextColor(white)
            setPadding(0, 0, 0, dp(8))
        }
        content.addView(title)
    }

    private fun addSection(value: String) {
        val view = TextView(this).apply {
            text = value
            textSize = 11f
            setTypeface(null, Typeface.BOLD)
            setTextColor(accent)
            setPadding(0, dp(18), 0, dp(6))
        }
        content.addView(view)
    }

    private fun addText(value: String, size: Float, color: Int) {
        val view = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            setPadding(0, dp(5), 0, dp(8))
        }
        content.addView(view)
    }

    private fun addSpinner(items: List<String>) {
        val spinner = Spinner(this)
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, items)
        content.addView(spinner, LinearLayout.LayoutParams(dp(280), dp(48)))
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}