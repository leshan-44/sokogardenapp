package com.example.tembosokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import org.w3c.dom.Text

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

        val signin=findViewById<Button>(R.id.signin)

        signin.setOnClickListener{
            val intent= Intent(this, Signin::class.java)
            startActivity(intent)
        }

        val signup=findViewById<Button>(R.id.signup)

        signup.setOnClickListener {
            val intent= Intent(this, Signup::class.java)
            startActivity(intent)
        }

        val about=findViewById<TextView>(R.id.about)
         about.setOnClickListener {
             val intent= Intent(this, About::class.java)
             startActivity(intent)
         }

        val logout=findViewById<Button>(R.id.logout)

        val sharedPreferences=getSharedPreferences("loginPrefs",MODE_PRIVATE)
        val isLoggedIn=sharedPreferences.getBoolean("isLoggedIn",false)

        if(isLoggedIn){
            signin.visibility= View.GONE
            signup.visibility=View.GONE
            logout.visibility= View.VISIBLE
        }
        else{
            signin.visibility=View.VISIBLE
            signup.visibility= View.VISIBLE
            logout.visibility= View.GONE
        }

        logout.setOnClickListener {
            val editor=sharedPreferences.edit()
            editor.putBoolean("isLoggedIn",false)
            editor.apply()

            signin.visibility=View.VISIBLE
            signup.visibility= View.VISIBLE
            logout.visibility= View.GONE

        }



        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)

        val progressBar=findViewById<ProgressBar>(R.id.progressbar)

        val api="https://leshan.alwaysdata.net/api/get_product"

        val helper=ApiHelper(applicationContext)

        helper.loadProducts(api,recyclerView,progressBar)

    }
}


