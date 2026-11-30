package com.floatingai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(30, 50, 30, 30)
        layout.setBackgroundColor(Color.rgb(15, 17, 35))

        val title = TextView(this)
        title.text = "✦ FLOATING AI"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)

        val subtitle = TextView(this)
        subtitle.text = "Your Smart AI Assistant"
        subtitle.textSize = 16f
        subtitle.setTextColor(Color.LTGRAY)

        val activate = Button(this)
        activate.text = "AKTIFKAN FLOATING AI"

        activate.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                startService(
                    Intent(this, FloatingService::class.java)
                )
                Toast.makeText(
                    this,
                    "Floating AI berhasil diaktifkan!",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        val stop = Button(this)
        stop.text = "MATIKAN FLOATING AI"

        stop.setOnClickListener {
            stopService(
                Intent(this, FloatingService::class.java)
            )
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(activate)
        layout.addView(stop)

        setContentView(layout)
    }
}
