package com.qsmart.analyzer

import android.app.Activity
import android.content.Intent
import android.graphics.PixelFormat
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var status: TextView
    private lateinit var windowManager: WindowManager
    private var floatingButton: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "QSmart Mobile"
            textSize = 26f
            gravity = Gravity.CENTER
        }
        layout.addView(title)

        status = TextView(this).apply {
            textSize = 18f
            gravity = Gravity.CENTER
            setPadding(0, 30, 0, 30)
        }
        layout.addView(status)

        val permissionButton = Button(this).apply {
            text = "إعداد إذن النافذة العائمة"
            setOnClickListener {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        }
        layout.addView(permissionButton)

        val showButton = Button(this).apply {
            text = "إظهار النافذة التجريبية"
            setOnClickListener { showOverlay() }
        }
        layout.addView(showButton)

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

    private fun showOverlay() {
        if (!Settings.canDrawOverlays(this)) {
            Toast.makeText(this, "فعّل الإذن أولاً", Toast.LENGTH_SHORT).show()
            return
        }

        if (floatingButton != null) return

        val button = Button(this).apply {
            text = "QSmart — إغلاق"
            setOnClickListener { removeOverlay() }
        }

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 20
            y = 150
        }

        try {
            windowManager.addView(button, params)
            floatingButton = button
        } catch (e: Exception) {
            Toast.makeText(this, "تعذّر إظهار النافذة: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun removeOverlay() {
        floatingButton?.let { windowManager.removeView(it) }
        floatingButton = null
    }

    override fun onDestroy() {
        removeOverlay()
        super.onDestroy()
    }
}
