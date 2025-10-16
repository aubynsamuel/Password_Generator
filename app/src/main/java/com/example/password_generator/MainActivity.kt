package com.example.password_generator

import android.content.ClipData
import android.content.ClipboardManager
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val generateButton = findViewById<Button>(R.id.generate)
        val textField = findViewById<TextView>(R.id.password)
        val copyButton = findViewById<Button>(R.id.copy)
        var lengthField = findViewById<EditText>(R.id.passwordLength)

        val allCharacters: String = "abcdefghijklmnopqrstuvwxyz1234567890!@#$%&^*()_+"
        var password: String = ""

        generateButton.setOnClickListener {
            var passwordLength = lengthField.text.toString()
            if (passwordLength.isEmpty()) {
                Toast.makeText(this, "Please Enter Password Length", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            password = ""
            for (i in 1..passwordLength.toInt()) {
                password += allCharacters.random()
            }
            textField.text = password
            generateButton.setText("Regenerate")
        }

        fun copyTextToClipboard(text: String) {
            val clipboard = getSystemService(CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("Copied Text", text)
            clipboard.setPrimaryClip(clip)

        }
        copyButton.setOnClickListener {
            copyTextToClipboard(password)
        }

    }
}