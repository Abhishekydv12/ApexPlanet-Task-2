
package com.example.apexplanettask1

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val saveButton = findViewById<Button>(R.id.saveProfileButton)

        saveButton.setOnClickListener {
            Toast.makeText(this, "Profile Saved!", Toast.LENGTH_SHORT).show()
        }
    }
}
