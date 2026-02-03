package com.example.dowthing

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_second)
        val currentUsername = intent.getStringExtra("username")
        supportActionBar?.title = "Welcome, $currentUsername"
        val greetingText = findViewById<TextView>(R.id.greetingText)
        greetingText.text = "Welcome, $currentUsername!\nGlad to have you !"
    }
}