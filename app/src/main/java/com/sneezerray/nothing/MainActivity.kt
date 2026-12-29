package com.sneezerray.nothing

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.TextView

class MainActivity : Activity() {
    private enum class State { READY, DOING_NOTHING, FAILED }

    private var state = State.READY
    private lateinit var root: FrameLayout
    private lateinit var message: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestWindowFeature(Window.FEATURE_NO_TITLE)
        window.setFlags(
            WindowManager.LayoutParams.FLAG_FULLSCREEN,
            WindowManager.LayoutParams.FLAG_FULLSCREEN
        )
        window.decorView.systemUiVisibility = (
            View.SYSTEM_UI_FLAG_FULLSCREEN
                or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                or View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                or View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
            )

        root = FrameLayout(this).apply {
            setBackgroundColor(Color.BLACK)
            isFocusableInTouchMode = true
        }
        message = TextView(this).apply {
            setTextColor(Color.WHITE)
            textSize = 20f
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }
        root.addView(
            message,
            FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT,
                FrameLayout.LayoutParams.MATCH_PARENT
            )
        )
        setContentView(root)
        render()

        root.setOnTouchListener { _, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                when (state) {
                    State.READY -> {
                        state = State.DOING_NOTHING
                        render()
                    }
                    State.DOING_NOTHING -> {
                        state = State.FAILED
                        render()
                    }
                    State.FAILED -> Unit
                }
            }
            true
        }
    }

    private fun render() {
        message.text = when (state) {
            State.READY -> "Press anywhere to start doing nothing"
            State.DOING_NOTHING -> ""
            State.FAILED -> "YOU FAILED"
        }
    }

    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        if (state == State.DOING_NOTHING) {
            state = State.FAILED
            render()
        } else if (state == State.READY) {
            super.onBackPressed()
        } else {
            super.onBackPressed()
        }
    }
}
