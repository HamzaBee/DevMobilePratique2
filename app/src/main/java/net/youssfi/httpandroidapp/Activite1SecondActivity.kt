package net.youssfi.httpandroidapp

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

class Activite1SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_activite1_second)

        val rootLayout = findViewById<ConstraintLayout>(R.id.activity1_second)
        val editTextWatcher = findViewById<EditText>(R.id.editTextWatcher)
        val textChangeOutput = findViewById<TextView>(R.id.textChangeOutput)
        val itemSpinner = findViewById<Spinner>(R.id.itemSpinner)
        val spinnerOutput = findViewById<TextView>(R.id.spinnerOutput)

        // 1. Live TextChange Event using TextWatcher
        editTextWatcher.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                textChangeOutput.text = "Résultat en direct : $s"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // 2. Spinner Selection Event
        val items = arrayOf("Option A", "Option B", "Option C", "Option D")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, items)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        itemSpinner.adapter = adapter

        itemSpinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                spinnerOutput.text = "Sélection : ${items[position]}"
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
                spinnerOutput.text = "Sélection : Aucune"
            }
        }

        // Swipe Gestures for Navigation
        rootLayout.setOnTouchListener(object : OnSwipeTouchListener(this) {
            override fun onSwipeLeft() {
                val intent = Intent(this@Activite1SecondActivity, Activite1ThirdActivity::class.java)
                startActivity(intent)
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left)
            }

            override fun onSwipeRight() {
                finish()
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right)
            }
        })
    }
}
