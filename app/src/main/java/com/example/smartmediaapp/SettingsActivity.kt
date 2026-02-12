package com.example.smartmediaapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val cbNotifications = findViewById<CheckBox>(R.id.cbNotifications)
        val rgTheme = findViewById<RadioGroup>(R.id.rgTheme)
        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)
        val btnSave = findViewById<Button>(R.id.btnSave)

        // Setup Spinner
        val categories = arrayOf("Nature", "Animals", "Technology")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = adapter

        btnSave.setOnClickListener {
            val notificationsEnabled = cbNotifications.isChecked
            val selectedThemeId = rgTheme.checkedRadioButtonId
            val selectedTheme = findViewById<RadioButton>(selectedThemeId)?.text ?: "Unknown"
            val selectedCategory = spinnerCategory.selectedItem.toString()

            val message = "Saved: Notifs=$notificationsEnabled, Theme=$selectedTheme, Cat=$selectedCategory"
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}
