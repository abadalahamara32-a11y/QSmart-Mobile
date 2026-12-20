package com.qsmart.analyzer

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(32, 32, 32, 32)

        val title = TextView(this)
        title.text = "QSmart Mobile"
        title.textSize = 26f
        title.gravity = Gravity.CENTER
        layout.addView(title)

        status = TextView(this)
        status.textSize = 18f
        status.gravity = Gravity.CENTER
        status.setPadding(0, 30, 0, 30)
        layout.addView(status)

        val button = Button(this)
        button.text = "إعداد إذن النافذة العائمة"
        button.setOnClickListener {
            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )
            startActivity(intent)
        }
        layout.addView(button)

        setContentView(layout)
    }

    override fun onResume() {
        super.onResume()
        status.text = if (Settings.canDrawOverlays(this)) {
            "إذن الظهور فوق التطبيقات: مفعّل"
        } else {
            "إذن الظهور فوق التطبيقات: غير مفعّل"
        }
    }
}
