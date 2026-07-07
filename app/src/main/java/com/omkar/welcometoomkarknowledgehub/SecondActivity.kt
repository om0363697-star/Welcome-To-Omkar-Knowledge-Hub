package com.omkar.welcometoomkarknowledgehub

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.net.Uri
import android.widget.Button
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val btnCall = findViewById<Button>(R.id.btnCall)

        btnCall.setOnClickListener {

            val intent = Intent(Intent.ACTION_DIAL)
            intent.data = Uri.parse("tel:+918262924412")
            startActivity(intent)

        }

        val cardView= findViewById<CardView>(R.id.card1)
        cardView.setOnClickListener {
            // open a new activity

            intent= Intent(applicationContext, ThirdActivity::class.java)
            startActivity(intent)
        }

        val cardView_1= findViewById<CardView>(R.id.card2)
        cardView_1.setOnClickListener {
            // open a new activity

            intent= Intent(applicationContext, FourthActivity::class.java)
            startActivity(intent)
        }

        val cardView_2= findViewById<CardView>(R.id.card3)
        cardView_2.setOnClickListener {
            // open a new activity

            intent= Intent(applicationContext, FifthActivity::class.java)
            startActivity(intent)
        }

        val cardView_3= findViewById<CardView>(R.id.card4)
        cardView_3.setOnClickListener {
            // open a new activity

            intent= Intent(applicationContext, SixthAtivity::class.java)
            startActivity(intent)
        }
        val cardView_4= findViewById<CardView>(R.id.card5)
        cardView_4.setOnClickListener {
            // open a new activity

            intent= Intent(applicationContext, SeventhActivity::class.java)
            startActivity(intent)
        }

        val cardView_5= findViewById<CardView>(R.id.card6)
        cardView_5.setOnClickListener {
            // open a new activity

            intent= Intent(applicationContext, EightActivity::class.java)
            startActivity(intent)
        }




    }
}