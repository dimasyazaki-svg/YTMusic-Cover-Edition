
package com.dimas.covermusic

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var isPlaying = false
    private lateinit var playButton: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(9, 11, 16)
        window.navigationBarColor = Color.rgb(9, 11, 16)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 24, 28, 24)
            setBackgroundColor(Color.rgb(9, 11, 16))
        }

        fun text(
            value: String,
            size: Float,
            color: Int,
            bold: Boolean = false
        ) = TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
            if (bold) setTypeface(null, Typeface.BOLD)
        }

        val muted = Color.rgb(160, 169, 184)
        val white = Color.WHITE

        root.addView(text("YT MUSIC COVER", 12f, muted, true))

        val spacer = { height: Int ->
            root.addView(
                android.view.View(this),
                LinearLayout.LayoutParams(1, height)
            )
        }

        spacer(28)

        val artwork = TextView(this).apply {
            text = "♪"
            textSize = 90f
            setTextColor(white)
            gravity = Gravity.CENTER
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(
                    Color.rgb(39, 63, 125),
                    Color.rgb(100, 48, 125)
                )
            ).apply {
                cornerRadius = 28f
            }
        }

        root.addView(
            artwork,
            LinearLayout.LayoutParams(230, 230)
        )

        spacer(24)

        root.addView(
            text("Now Playing", 23f, white, true)
        )

        spacer(8)

        root.addView(
            text("YouTube Music", 14f, muted)
        )

        spacer(24)

        root.addView(
            text("Your Music Title", 19f, white, true)
        )

        root.addView(
            text("Artist Name", 14f, muted)
        )

        spacer(30)

        val controls = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            orientation = LinearLayout.HORIZONTAL
        }

        fun control(value: String, size: Float): TextView {
            return text(value, size, white, true).apply {
                setPadding(12, 12, 12, 12)
            }
        }

        controls.addView(control("|◀", 25f))

        playButton = control("▶", 32f).apply {
            setPadding(22, 12, 22, 12)
            setOnClickListener {
                isPlaying = !isPlaying
                text = if (isPlaying) "Ⅱ" else "▶"
            }
        }

        controls.addView(playButton)
        controls.addView(control("▶|", 25f))

        root.addView(controls)

        spacer(24)

        root.addView(
            text("ONE UI MUSIC • COVER EDITION", 10f, muted)
        )

        setContentView(root)
    }
}
