package net.youssfi.httpandroidapp

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.ContextMenu
import android.view.MenuItem
import android.view.MotionEvent
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import java.util.Calendar

class Activite1ThirdActivity : AppCompatActivity() {

    private lateinit var touchOutput: TextView
    private lateinit var dateOutput: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_activite1_third)

        val rootLayout = findViewById<ConstraintLayout>(R.id.activity1_third)
        val touchZone = findViewById<View>(R.id.touchZone)
        touchOutput = findViewById(R.id.touchOutput)
        val contextMenuTarget = findViewById<TextView>(R.id.contextMenuTarget)
        val btnDatePicker = findViewById<Button>(R.id.btnDatePicker)
        dateOutput = findViewById(R.id.dateOutput)

        // 1. OnTouch Coordinates Tracking
        touchZone.setOnTouchListener { _, event ->
            val x = event.x
            val y = event.y
            when (event.action) {
                MotionEvent.ACTION_DOWN -> touchOutput.text = "Tactile : Appui à X=${x.toInt()}, Y=${y.toInt()}"
                MotionEvent.ACTION_MOVE -> touchOutput.text = "Tactile : Mouvement à X=${x.toInt()}, Y=${y.toInt()}"
                MotionEvent.ACTION_UP -> touchOutput.text = "Tactile : Relâché à X=${x.toInt()}, Y=${y.toInt()}"
            }
            true
        }

        // 2. Register for Context Menu
        registerForContextMenu(contextMenuTarget)

        // 3. Date Selection via DatePickerDialog (OndateSet)
        btnDatePicker.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate = String.format("%02d/%02d/%d", selectedDay, selectedMonth + 1, selectedYear)
                    dateOutput.text = formattedDate
                    Toast.makeText(this, "Date sélectionnée : $formattedDate", Toast.LENGTH_SHORT).show()
                },
                year,
                month,
                day
            )
            datePickerDialog.show()
        }

        // Swipe Gesture navigation back
        rootLayout.setOnTouchListener(object : OnSwipeTouchListener(this) {
            override fun onSwipeRight() {
                finish()
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
            }
        })
    }

    // Context Menu configuration
    override fun onCreateContextMenu(menu: ContextMenu?, v: View?, menuInfo: ContextMenu.ContextMenuInfo?) {
        super.onCreateContextMenu(menu, v, menuInfo)
        menu?.setHeaderTitle("Actions Contextuelles")
        menu?.add(0, 1, 0, "Action A")
        menu?.add(0, 2, 0, "Action B")
        menu?.add(0, 3, 0, "Action C")
    }

    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            1 -> {
                Toast.makeText(this, "Action A exécutée", Toast.LENGTH_SHORT).show()
                true
            }
            2 -> {
                Toast.makeText(this, "Action B exécutée", Toast.LENGTH_SHORT).show()
                true
            }
            3 -> {
                Toast.makeText(this, "Action C exécutée", Toast.LENGTH_SHORT).show()
                true
            }
            else -> super.onContextItemSelected(item)
        }
    }
}
