package ru.yandex.practicum.sprint9koh35

import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.FrameLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton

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

//        val test = findViewById<EditText>(R.id.edit_text).addTextChangedListener(
//            object : TextWatcher {
//                override fun afterTextChanged(s: Editable?) {
//                    Log.d("MainActivity","Editable $s ")
//                    if (s.isNullOrEmpty()) {
//                        Log.d("MainActivity","it is empty ")
//                    }
//                }
//
//                override fun beforeTextChanged(
//                    s: CharSequence?,
//                    start: Int,
//                    count: Int,
//                    after: Int
//                ) {
//                    Log.d("MainActivity","beforeTextChanged $s ")
//                }
//
//                override fun onTextChanged(
//                    s: CharSequence?,
//                    start: Int,
//                    before: Int,
//                    count: Int
//                ) {
//                    Log.d("MainActivity","onTextChanged $s ")
//
//                }
//
//            }
//        )


    }

    override fun onResume() {
        super.onResume()
        val button = Button(this)
//        button.width = 100
//        button.height = 50
//        button.setBackgroundColor(Color.BLACK)
//
//        button.setBackgroundColor(Color.BLACK)
//        button.setBackgroundColor(Color.BLACK)
//        button.setBackgroundColor(Color.BLACK)
//
//        findViewById<FrameLayout>(R.id.main).addView(button)
    }
}