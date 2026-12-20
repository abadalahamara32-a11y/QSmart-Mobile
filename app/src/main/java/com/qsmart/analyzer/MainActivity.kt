package com.qsmart.analyzer

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val text = TextView(this)
        text.text = "QSmart Mobile\n\nإعداد مراقبة الشاشة"
        text.textSize = 22f
        text.gravity = Gravity.CENTER

        setContentView(text)
    }
}
