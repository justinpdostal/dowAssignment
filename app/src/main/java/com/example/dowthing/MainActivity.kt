package com.example.dowthing

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private lateinit var myButton: Button
    private lateinit var username: EditText
    private lateinit var password: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        lifecycleLog("On create")
        setContentView(R.layout.activity_main)


        myButton = findViewById(R.id.loginButton)
        username = findViewById(R.id.usernamePlain)
        password = findViewById(R.id.passwordType)
        myButton.isEnabled = false
        username.addTextChangedListener(myTextWatcher)
        password.addTextChangedListener(myTextWatcher)
        myButton.setOnClickListener {
            val enteredUsername = username.text.toString()
            val mySecondScreenIntent = Intent(this, SecondActivity::class.java)
            mySecondScreenIntent.putExtra("username", enteredUsername)
            startActivity(mySecondScreenIntent)
        }
    }

    override fun onPause() {
        super.onPause()
        lifecycleLog("in onPause")
    }

    override fun onResume() {
        super.onResume()
        lifecycleLog("in onResume")
    }

    override fun onDestroy() {
        super.onDestroy()
        lifecycleLog("in onDestroy")
    }

    private fun lifecycleLog(msg: String) {
        Log.d("LifecycleLog", msg)
    }


    private val myTextWatcher: TextWatcher = object : TextWatcher {
        override fun afterTextChanged(s: Editable?) {
        }

        override fun beforeTextChanged(
            s: CharSequence?,
            start: Int,
            count: Int,
            after: Int
        ) {
        }

        override fun onTextChanged(
            s: CharSequence?,
            start: Int,
            before: Int,
            count: Int
        ) {
            val inputtedUsername = username.text.toString()
            val inputtedPassword = password.text.toString()
            val enableButton = inputtedUsername.isNotBlank() && inputtedPassword.isNotBlank()
            myButton.isEnabled = enableButton
        }
    }
}