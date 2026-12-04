package com.example.peoplelistk

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.EditText
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var people: MutableList<String>
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var editName: EditText
    private lateinit var firstNames: Array<String>
    private lateinit var lastNames: Array<String>
    private var selectedPosition = AdapterView.INVALID_POSITION

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        editName = findViewById(R.id.editName)
        val lvPeople = findViewById<ListView>(R.id.people)

        firstNames = resources.getStringArray(R.array.first_names)
        lastNames = resources.getStringArray(R.array.last_names)

        people = MutableList(20) { generateRandomPerson() }

        val selectedColor = ContextCompat.getColor(this, R.color.item_selected)
        adapter = object : ArrayAdapter<String>(this, R.layout.item, people) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                val view = super.getView(position, convertView, parent)
                view.setBackgroundColor(
                    if (position == selectedPosition) selectedColor else Color.TRANSPARENT
                )
                return view
            }
        }

        lvPeople.adapter = adapter
        lvPeople.onItemClickListener = AdapterView.OnItemClickListener { _, _, position, _ ->
            selectedPosition = position
            adapter.notifyDataSetChanged()
        }
    }

    private fun generateRandomPerson(): String {
        return "${firstNames.random()} ${lastNames.random()}"
    }

    fun onAddPersonClick(view: View) {
        val text = editName.text.toString().trim()
        val person = text.ifEmpty { generateRandomPerson() }
        people.add(person)
        editName.text.clear()
        adapter.notifyDataSetChanged()
    }
}
