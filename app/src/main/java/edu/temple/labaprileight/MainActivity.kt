package edu.temple.labaprileight

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val inputTextNumber = findViewById<EditText>(R.id.countdownInputEditText)
        val startButton = findViewById<Button>(R.id.startServiceButton)

        startButton.setOnClickListener {
            val startValue = inputTextNumber.text.toString().trim().toIntOrNull()

            if (startValue == null || startValue < 0) {
                Toast.makeText(this, "Invalid input", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val intent = Intent(this, CountdownService::class.java).apply {
                putExtra(CountdownService.START_VALUE, startValue)
            }

            startService(intent)

        }

    }
}