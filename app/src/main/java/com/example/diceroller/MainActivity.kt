package com.example.diceroller // Make sure this matches your package name!

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView // We now need ImageView, not TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find our UI elements from the XML layout
        val rollButton: Button = findViewById(R.id.roll_button)
        // Find the ImageView instead of the TextView
        val diceImage: ImageView = findViewById(R.id.dice_image)

        // Set an action for when the button is clicked
        rollButton.setOnClickListener {
            // Generate a random number from 1 to 6
            val rollResult = (1..6).random()

            // Choose the correct dice image based on the random number
            val drawableResource = when (rollResult) {
                1 -> R.drawable.dice_1
                2 -> R.drawable.dice_2
                3 -> R.drawable.dice_3
                4 -> R.drawable.dice_4
                5 -> R.drawable.dice_5
                else -> R.drawable.dice_6
            }

            // Update the ImageView to show the new dice image
            diceImage.setImageResource(drawableResource)
        }
    }
}