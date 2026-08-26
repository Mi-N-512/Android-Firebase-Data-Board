package com.world.send_data_to_firebase

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.ai.client.generativeai.type.content
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.world.send_data_to_firebase.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var database: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setContentView(binding.root)
        database = FirebaseDatabase.getInstance().reference.child("userData")
        binding.btnSend.setOnClickListener {
            sendData()
        }
loadFirebase()

    }

    private fun loadFirebase() {
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val datalist = mutableListOf<Data>()
                for (data in snapshot.children) {
                    val item = data.getValue(Data::class.java)
                    item?.let { datalist.add(it) }
                }
                val sortList = datalist.sortedByDescending { it.timestamp }
                val displayText = sortList.joinToString("\n") { it.content }
                binding.tvDisplay.text = displayText
            }

            override fun onCancelled(error: DatabaseError) {
                // Consider logging the error or displaying a user-friendly message
                Toast.makeText(this@MainActivity,"Failed to load" , Toast.LENGTH_LONG).show()
                Log.e(TAG, "Database Error: ${error.message}")
            }
        })
    }


    private fun sendData() {
        val inputText = binding.editinput.text.toString()
        if (inputText.isNotEmpty()) {
            val dataID = database.push().key?:return
            val data = Data(id=dataID, content = inputText, timestamp = System.currentTimeMillis())
            database.child(dataID).setValue(data).addOnSuccessListener {
                Toast.makeText(this, "com.world.send_data_to_firebase.Data inserted successfully", Toast.LENGTH_LONG).show()
                binding.editinput.text?.clear()
            }
        }else{
            Toast.makeText(this, "Please enter some text", Toast.LENGTH_LONG).show()
        }

    }
}
