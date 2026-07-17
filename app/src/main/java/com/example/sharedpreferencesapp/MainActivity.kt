package com.example.sharedpreferencesapp

import android.content.Context
import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var editName: EditText
    lateinit var btnSave: Button
    lateinit var txtWelcome: TextView
    lateinit var themeSwitch: Switch
    lateinit var mainLayout: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editName = findViewById(R.id.editName)
        btnSave = findViewById(R.id.btnSave)
        txtWelcome = findViewById(R.id.txtWelcome)
        themeSwitch = findViewById(R.id.themeSwitch)
        mainLayout = findViewById(R.id.mainLayout)

        val prefs = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

        val savedName = prefs.getString("username", "")
        txtWelcome.text = "Welcome $savedName"

        val darkMode = prefs.getBoolean("darkMode", false)

        applyTheme(darkMode)
        themeSwitch.isChecked = darkMode

        btnSave.setOnClickListener {

            val name = editName.text.toString()

            prefs.edit().putString("username", name).apply()

            txtWelcome.text = "Welcome $name"
        }

        themeSwitch.setOnCheckedChangeListener { _, isChecked ->

            prefs.edit().putBoolean("darkMode", isChecked).apply()

            applyTheme(isChecked)

        }

    }

    private fun applyTheme(dark: Boolean){

        if(dark){

            mainLayout.setBackgroundColor(Color.BLACK)

            txtWelcome.setTextColor(Color.WHITE)

        }

        else{

            mainLayout.setBackgroundColor(Color.WHITE)

            txtWelcome.setTextColor(Color.BLACK)

        }

    }

}