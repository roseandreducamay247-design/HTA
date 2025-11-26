package com.example.hta

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

       val questionF = findViewById<EditText>(R.id.user_question)
        val reponseF =findViewById<EditText>(R.id.user_reponse)
        val cancelbtn =findViewById<ImageView>(R.id.imageView2)
        val savebtn =findViewById<ImageView>(R.id.imageView3)
        cancelbtn.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
        savebtn.setOnClickListener {
            val  question = questionF.text.toString()
            val reponse = reponseF.text.toString()
            val data = Intent() // create a new Intent, this is where we will put our data

            data.putExtra(
                "string1",
                question
            ) // puts one string into the Intent, with the key as 'string1'

            data.putExtra(
                "string2",
                reponse
            ) // puts another string into the Intent, with the key as 'string2

            setResult(RESULT_OK, data) // set result code and bundle data for response

            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}