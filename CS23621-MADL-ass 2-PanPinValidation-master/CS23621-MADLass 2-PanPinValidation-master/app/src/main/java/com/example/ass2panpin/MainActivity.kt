package com.example.ass2panpin

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPan = findViewById<EditText>(R.id.etPan)
        val etPincode = findViewById<EditText>(R.id.etPincode)
        val btnValidate = findViewById<Button>(R.id.btnValidate)

        btnValidate.setOnClickListener {
            val panInput = etPan.text.toString().trim()
            val pinInput = etPincode.text.toString().trim()

            // Regex for 10 alphanumeric characters
            val panRegex = Regex("^[A-Z0-9]{10}$", RegexOption.IGNORE_CASE)

            // Regex for exactly 6 digits
            val pinRegex = Regex("^\\d{6}$")

            when {
                // i) Check if fields are empty
                panInput.isEmpty() || pinInput.isEmpty() -> {
                    Toast.makeText(this, "Both fields are required", Toast.LENGTH_SHORT).show()
                }

                // ii) PAN Card: Alphanumeric and exactly 10 chars
                !panInput.matches(panRegex) -> {
                    etPan.error = "PAN must be 10 alphanumeric characters"
                }

                // iii) Pincode: Numeric and exactly 6 digits
                !pinInput.matches(pinRegex) -> {
                    etPincode.error = "Pincode must be exactly 6 digits"
                }

                // Validation passed
                else -> {
                    Toast.makeText(this, "Validation Successful!", Toast.LENGTH_LONG).show()
                }
            }
        }
    }
}