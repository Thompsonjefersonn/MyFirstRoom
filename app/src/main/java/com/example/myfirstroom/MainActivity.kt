package com.example.myfirstroom

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.myfirstroom.database.NoteRoomDatabase
import com.example.myfirstroom.ui.theme.MyFirstRoomTheme
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async

class MainActivity : ComponentActivity() {

    private lateinit var DB: NoteRoomDatabase
    val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyFirstRoomTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
        DB = NoteRoomDatabase.getDatabase(this)

        fabAdd.setOnClickListener {
           startActivity(Intent(this , TambahData::class.java))
        }
    }

    override fun onStart(){
        super.onStart()
        CoroutineScope(Dispatchers.Main).async {
            val note = DB.noteDao().selectAll()
            Log.d("Data ROOM" , note.toString())
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyFirstRoomTheme {
        Greeting("Android")
    }
}