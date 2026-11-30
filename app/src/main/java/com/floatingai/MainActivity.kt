package com.floatingai

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.provider.Settings
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(35, 50, 35, 35)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "✨ FLOATING AI"
        title.textSize = 28f
        title.setTextColor(Color.BLUE)

        val subtitle = TextView(this)
        subtitle.text = "Asisten AI Pintar"
        subtitle.textSize = 16f

        val button = Button(this)
        button.text = "AKTIFKAN FLOATING MENU"

        button.setOnClickListener {
            if (!Settings.canDrawOverlays(this)) {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            } else {
                showFloatingMenu()
            }
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(button)

        setContentView(layout)
    }

    private fun showFloatingMenu() {
        val button = Button(this)
        button.text = "✨ AI"

        val params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            android.graphics.PixelFormat.TRANSLUCENT
        )

        params.gravity = Gravity.TOP or Gravity.END
        params.x = 20
        params.y = 250

        val wm = getSystemService(WINDOW_SERVICE) as WindowManager

        try {
            wm.addView(button, params)

            button.setOnClickListener {
                val menu = LinearLayout(this)
                menu.orientation = LinearLayout.VERTICAL
                menu.setPadding(20, 20, 20, 20)
                menu.setBackgroundColor(Color.WHITE)

                val options = listOf(
                    "✨ Jawab Soal Latihan",
                    "📖 Penjelasan AI",
                    "🎯 Periksa Jawaban",
                    "💬 Chat AI",
                    "❌ Tutup"
                )

                val popup = WindowManager.LayoutParams(
                    650,
                    WindowManager.LayoutParams.WRAP_CONTENT,
                    WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
                    android.graphics.PixelFormat.TRANSLUCENT
                )

                popup.gravity = Gravity.CENTER

                options.forEach { text ->
                    val item = Button(this)
                    item.text = text
                    menu.addView(item)

                    item.setOnClickListener {
                        if (text == "❌ Tutup") {
                            wm.removeView(menu)
                        } else {
                            Toast.makeText(
                                this,
                                text,
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    }
                }

                try {
                    wm.addView(menu, popup)
                } catch (e: Exception) {
                    Toast.makeText(
                        this,
                        "Menu gagal dibuka",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

        } catch (e: Exception) {
            Toast.makeText(
                this,
                "Floating gagal diaktifkan",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
