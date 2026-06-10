package com.example.campsitecommandcenterapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailedViewActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detailed_view)

        // Connect XML views to Kotlin
        val gearListText = findViewById<TextView>(R.id.gearList)
        val displayButton = findViewById<Button>(R.id.btnDisplay)
        val backButton = findViewById<Button>(R.id.btnBackHome)

        // Campsite gear data
        val gear = arrayOf(
            "Item: Tent\nCategory: Shelter\nQuantity: 2\nNotes: Waterproof",
            "Item: Sleeping Bag\nCategory: Bedding\nQuantity: 3\nNotes: Winter Rated",
            "Item: Flashlight\nCategory: Lighting\nQuantity: 4\nNotes: LED Rechargeable",
            "Item: Stove\nCategory: Cooking\nQuantity: 1\nNotes: Gas Powered",
            "Item: Rope\nCategory: Equipment\nQuantity: 2\nNotes: 20 metres long"
        )

        // Display full gear list
        displayButton.setOnClickListener {

            var fullList = ""

            for (item in gear) {
                fullList += item + "\n\n"
            }

            gearListText.text = fullList
        }

        // Return to Main Screen
        backButton.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)

            finish()
        }
    }
}