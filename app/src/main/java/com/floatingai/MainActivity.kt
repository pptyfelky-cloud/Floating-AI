package com.floatingai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(30, 40, 30, 30)
        root.setBackgroundColor(Color.rgb(15, 17, 35))

        val title = TextView(this)
        title.text = "✦ FLOATING AI"
        title.textSize = 30f
        title.setTextColor(Color.WHITE)
        title.typeface = Typeface.DEFAULT_BOLD

        val subtitle = TextView(this)
        subtitle.text = "Your Smart AI Assistant"
        subtitle.textSize = 15f
        subtitle.setTextColor(Color.LTGRAY)

        root.addView(title)
        root.addView(subtitle)

        addMenu(root, "📸  Scan Soal")
        addMenu(root, "🤖  Chat dengan AI")
        addMenu(root, "🧠  Analisis Gambar")
        addMenu(root, "📚  Penjelasan Materi")
        addMenu(root, "⚙️  Pengaturan AI")

        setContentView(root)
    }

    private fun addMenu(root: LinearLayout, text: String) {
        val button = Button(this)
        button.text = text
        button.textSize = 17f
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(Color.rgb(65, 55, 150))

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            65
        )
        params.setMargins(0, 15, 0, 0)

        root.addView(button, params)

        button.setOnClickListener {
            Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
        }
    }
}
