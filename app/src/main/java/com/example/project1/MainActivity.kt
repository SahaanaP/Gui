package com.example.project1

import android.graphics.Color
import android.os.Bundle
import android.util.TypedValue
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout

class MainActivity : AppCompatActivity() {
    private var ourFontSize = 5f
    private lateinit var textView: TextView
    private lateinit var btnIncrease: Button
    private lateinit var btnColor: Button
    private lateinit var btnBackground: Button

    private val textColors = listOf(
        Color.RED,
        Color.BLUE,
        Color.GREEN,
        Color.MAGENTA,
        Color.CYAN,
        Color.YELLOW,
        Color.BLACK
    )

    private val backgroundColors = listOf(
        Color.LTGRAY,
        Color.WHITE,
        Color.parseColor("#FFF0F8FF"), // AliceBlue
        Color.parseColor("#FFE6E6FA"), // Lavender
        Color.parseColor("#FFFFF0F5"),
        Color.parseColor("#FFFFF0F3"),
        Color.parseColor("#FFFFF0F9"),// LavenderBlush
    )

    private var textColorIndex = 0
    private var bgColorIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnIncrease = findViewById(R.id.btnIncrease)
        btnColor = findViewById(R.id.btnColor)
        btnBackground = findViewById(R.id.btnBackground)

        btnIncrease.setOnClickListener {
            ourFontSize += 4f
            textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, ourFontSize)
        }

        btnColor.setOnClickListener {
            textView.setTextColor(textColors[textColorIndex])
            textColorIndex = (textColorIndex + 1) % textColors.size
        }

        btnBackground.setOnClickListener {
            val layout = findViewById<ConstraintLayout>(R.id.main)
            layout.setBackgroundColor(backgroundColors[bgColorIndex])
            bgColorIndex = (bgColorIndex + 1) % backgroundColors.size
        }
    }
}