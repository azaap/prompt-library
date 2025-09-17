package com.example.technicaltransformerapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import com.google.gson.GsonBuilder

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Find views by their IDs from the XML layout
        val inputText: EditText = findViewById(R.id.input_text)
        val parseButton: Button = findViewById(R.id.parse_button)
        val outputText: TextView = findViewById(R.id.output_text)

        // Set a listener to be called when the button is clicked
        parseButton.setOnClickListener {
            val userInput = inputText.text.toString()

            // Call our parser from the Parser object
            val parsedResult = Parser.parseResponseStyle(userInput)

            if (parsedResult != null) {
                // Use Gson to pretty-print the data class for nice formatting
                val gson = GsonBuilder().setPrettyPrinting().create()
                val jsonOutput = gson.toJson(parsedResult)
                outputText.text = jsonOutput
            } else {
                outputText.text = "No command recognized."
            }
        }
    }
}
