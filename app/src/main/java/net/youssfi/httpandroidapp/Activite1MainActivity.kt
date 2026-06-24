package net.youssfi.httpandroidapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class Activite1MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_activite1_main)

        val rootLayout = findViewById<ConstraintLayout>(R.id.activity1)
        val btnClick = findViewById<Button>(R.id.click)
        val tvLongText = findViewById<TextView>(R.id.longText)

        // Simple Click
        btnClick.setOnClickListener {
            Toast.makeText(this, "Button click", Toast.LENGTH_SHORT).show()
            tvLongText.text = "Simple Click On Button"
        }

        // Long Click
        btnClick.setOnLongClickListener {
            Toast.makeText(this, "Button Long click", Toast.LENGTH_SHORT).show()
            tvLongText.text = "Long Click On Button"
            true
        }

        // Swipe Left to navigate to Screen 2
        rootLayout.setOnTouchListener(object : OnSwipeTouchListener(this) {
            override fun onSwipeLeft() {
                val intent = Intent(this@Activite1MainActivity, Activite1SecondActivity::class.java)
                startActivity(intent)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            }
        })
    }
}
