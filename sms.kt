package com.example.b__60



import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class sms : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.sms)

        val etPhoneNumber = findViewById<EditText>(R.id.etPhoneNumber)
        val btnSendSMS = findViewById<Button>(R.id.btnSendSMS)

        btnSendSMS.setOnClickListener {
            val number = etPhoneNumber.text.toString().trim()
            val message = "Mobile Application Development internals"

            if (number.isNotEmpty()) {
                val uri = Uri.parse("smsto:$number") // "smsto:" opens SMS app
                val intent = Intent(Intent.ACTION_SENDTO, uri)
                intent.putExtra("sms_body", message)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Please enter a phone number", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
