package com.example.hta

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class MainActivity : AppCompatActivity() {
    val resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        val data: Intent? = result.data
        if (data != null) { // Check that we have data returned
            val question = data.getStringExtra("string1") // 'string1' needs to match the key we used when we put the string in the Intent
            val reponse = data.getStringExtra("string2")

            // Log the value of the strings for easier debugging
            Log.i("MainActivity", "string1: $question")
            Log.i("MainActivity", "string2: $reponse")
            findViewById<TextView>(R.id.quetion).text=question
            findViewById<TextView>(R.id.reponse).text=reponse
        } else {
            Log.i("MainActivity", "Returned null data from AddCardActivity")
        }
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val questiontext=findViewById<TextView>(R.id.quetion)
        val reponsetext=findViewById<TextView>(R.id.reponse)
        val add=findViewById<ImageView>(R.id.imageView)

        add.setOnClickListener {
            val intent = Intent(this, MainActivity2::class.java)
            resultLauncher.launch(intent)

        }

        questiontext.setOnClickListener {
            questiontext.visibility= View.INVISIBLE
            reponsetext.visibility= View.VISIBLE
        }
        reponsetext.setOnClickListener {
            questiontext.visibility= View.VISIBLE
            reponsetext.visibility=View.INVISIBLE
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}