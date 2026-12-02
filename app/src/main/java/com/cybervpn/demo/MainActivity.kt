package com.cybervpn.demo

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import android.widget.Button
import android.graphics.Color

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Building a simple UI programmatically to test the cloud build
        val layout = android.widget.LinearLayout(this).apply {
            orientation = android.widget.LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#0A0E1A"))
            gravity = android.view.Gravity.CENTER
        }

        val title = TextView(this).apply {
            text = "⚡ CYBERVPN"
            setTextColor(Color.parseColor("#00E5FF"))
            textSize = 32f
            gravity = android.view.Gravity.CENTER
        }

        val btn = Button(this).apply {
            text = "CONNECT"
            setBackgroundColor(Color.parseColor("#00E5FF"))
            setTextColor(Color.parseColor("#0A0E1A"))
        }

        layout.addView(title)
        layout.addView(btn)
        setContentView(layout)
    }
}
