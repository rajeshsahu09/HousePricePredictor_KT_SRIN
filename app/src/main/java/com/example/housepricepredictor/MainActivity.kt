package com.example.housepricepredictor

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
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

        val area = findViewById<EditText>(R.id.area)
        val bedrooms = findViewById<EditText>(R.id.bedrooms)
        val bathrooms = findViewById<EditText>(R.id.bathrooms)
        val stories = findViewById<EditText>(R.id.stories)
        val mainroad = findViewById<EditText>(R.id.mainroad)
        val guestroom = findViewById<EditText>(R.id.guestroom)
        val basement = findViewById<EditText>(R.id.basement)
        val hotwaterheating = findViewById<EditText>(R.id.hotwaterheating)
        val airconditioning = findViewById<EditText>(R.id.airconditioning)
        val parking = findViewById<EditText>(R.id.parking)
        val prefarea = findViewById<EditText>(R.id.prefarea)
        val furnishingstatus = findViewById<EditText>(R.id.furnishingstatus)

        val lr_out = findViewById<TextView>(R.id.lr_out)
        val nn_out = findViewById<TextView>(R.id.nn_out)

        findViewById<Button>(R.id.lr).setOnClickListener {
            val data = HouseData(
                area.text.toString().toDouble(),
                bedrooms.text.toString().toDouble(),
                bathrooms.text.toString().toDouble(),
                stories.text.toString().toDouble(),
                mainroad.text.toString().toInt(),
                guestroom.text.toString().toInt(),
                basement.text.toString().toInt(),
                hotwaterheating.text.toString().toInt(),
                airconditioning.text.toString().toInt(),
                parking.text.toString().toDouble(),
                prefarea.text.toString().toInt(),
                furnishingstatus.text.toString().toInt(),
            )

            val scaleData = Utils.transform(data)
            val predictedPrice = LinearRegression.predict(scaleData)
            lr_out.text = predictedPrice.toString()
        }

        findViewById<Button>(R.id.nn).setOnClickListener {
            val data = HouseData(
                area.text.toString().toDouble(),
                bedrooms.text.toString().toDouble(),
                bathrooms.text.toString().toDouble(),
                stories.text.toString().toDouble(),
                mainroad.text.toString().toInt(),
                guestroom.text.toString().toInt(),
                basement.text.toString().toInt(),
                hotwaterheating.text.toString().toInt(),
                airconditioning.text.toString().toInt(),
                parking.text.toString().toDouble(),
                prefarea.text.toString().toInt(),
                furnishingstatus.text.toString().toInt(),
            )
            val scaledData = Utils.transform(data)
            Log.i("Rajesh", "onCreate: ${scaledData.toString()}")
            val predictedPrice = ANN().predict(this, scaledData)
            nn_out.text = predictedPrice.toString()
        }
    }
}