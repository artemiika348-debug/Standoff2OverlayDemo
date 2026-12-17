// Android / Kotlin / Android Studio / standalone Glass UI demo; no game process access.
package com.goirola.glass

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.SeekBar
import android.widget.Switch
import android.widget.TextView

class MainActivity : Activity() {
    private val bg = Color.rgb(9, 13, 24)
    private val cyan = Color.rgb(121, 228, 255)
    private val muted = Color.rgb(165, 181, 204)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg

        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(24), dp(20), dp(24))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(14, 25, 43), bg, Color.rgb(20, 18, 43)))
        }
        val scroll = ScrollView(this).apply { isFillViewport = true; addView(page) }

        page.addView(label("GOIROLA", 13, cyan, true))
        page.addView(label("Glass Control", 30, Color.WHITE, true).apply {
            setPadding(0, dp(4), 0, dp(2))
        })
        page.addView(label("STANDOFF 2  •  UI CONCEPT", 11, muted, true))

        val status = TextView(this).apply {
            text = "LOCAL INTERFACE PREVIEW  ·  GAME NOT CONNECTED"
            textSize = 10f
            setTextColor(cyan)
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = glass(18)
        }
        page.addView(status, params(top = 22, bottom = 16))

        val visualCard = card()
        visualCard.addView(label("VISUAL SETTINGS", 12, cyan, true))
        addToggle(visualCard, "ESP overlay", "Demo toggle only", false)
        addToggle(visualCard, "Player boxes", "Preview setting", true)
        addToggle(visualCard, "Skeleton lines", "Preview setting", false)
        addToggle(visualCard, "Distance labels", "Preview setting", true)
        page.addView(visualCard, params(bottom = 14))

        val aimCard = card()
        aimCard.addView(label("AIM SETTINGS", 12, cyan, true))
        addToggle(aimCard, "Aim module", "Interface toggle only", false)
        addSlider(aimCard, "FOV radius", 35, "°")
        addSlider(aimCard, "Smoothing", 55, "%")
        page.addView(aimCard, params(bottom = 14))

        val footer = TextView(this).apply {
            text = "Glass UI prototype • Controls change locally only. No injection, memory access, or gameplay automation."
            textSize = 11f
            setTextColor(muted)
            gravity = Gravity.CENTER
            setPadding(dp(12), dp(12), dp(12), dp(12))
        }
        page.addView(footer)
        setContentView(scroll)
    }

    private fun card() = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(dp(16), dp(16), dp(16), dp(12))
        background = glass(22)
    }

    private fun addToggle(parent: LinearLayout, title: String, subtitle: String, initial: Boolean) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(13), 0, dp(10))
        }
        val texts = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, -2, 1f)
        }
        texts.addView(label(title, 15, Color.WHITE, true))
        texts.addView(label(subtitle, 11, muted, false).apply { setPadding(0, dp(3), 0, 0) })
        val toggle = Switch(this).apply { isChecked = initial; text = "" }
        row.addView(texts)
        row.addView(toggle)
        parent.addView(row)
        val line = View(this).apply { setBackgroundColor(Color.argb(35, 210, 235, 255)) }
        parent.addView(line, LinearLayout.LayoutParams(-1, dp(1)))
    }

    private fun addSlider(parent: LinearLayout, title: String, initial: Int, suffix: String) {
        val wrap = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(12), 0, dp(8))
        }
        val line = LinearLayout(this).apply { gravity = Gravity.CENTER_VERTICAL }
        val name = label(title, 14, Color.WHITE, true)
        val value = label("$initial$suffix", 12, cyan, true).apply { gravity = Gravity.END }
        line.addView(name, LinearLayout.LayoutParams(0, -2, 1f))
        line.addView(value)
        val seek = SeekBar(this).apply {
            max = 100
            progress = initial
            progressTintList = android.content.res.ColorStateList.valueOf(cyan)
            thumbTintList = android.content.res.ColorStateList.valueOf(cyan)
        }
        seek.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(bar: SeekBar?, progress: Int, fromUser: Boolean) {
                value.text = "$progress$suffix"
            }
            override fun onStartTrackingTouch(bar: SeekBar?) {}
            override fun onStopTrackingTouch(bar: SeekBar?) {}
        })
        wrap.addView(line)
        wrap.addView(seek)
        parent.addView(wrap)
    }

    private fun label(text: String, size: Int, color: Int, bold: Boolean) = TextView(this).apply {
        this.text = text
        textSize = size.toFloat()
        setTextColor(color)
        if (bold) typeface = Typeface.create("sans-serif", Typeface.BOLD)
    }

    private fun glass(radius: Int) = GradientDrawable().apply {
        cornerRadius = dp(radius).toFloat()
        setColor(Color.argb(48, 190, 220, 255))
        setStroke(dp(1), Color.argb(75, 220, 240, 255))
    }

    private fun params(top: Int = 0, bottom: Int = 0) = LinearLayout.LayoutParams(-1, -2).apply {
        topMargin = dp(top)
        bottomMargin = dp(bottom)
    }

    private fun dp(value: Int) = (value * resources.displayMetrics.density).toInt()
}
