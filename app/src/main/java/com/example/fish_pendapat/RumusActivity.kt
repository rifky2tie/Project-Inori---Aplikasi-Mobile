package com.example.fish_pendapat

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RumusActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.e("onCreate", "RumusActivity dibuat pertama kali")
        setContentView(R.layout.activity_rumus)

        // Input Segitiga
        val etAlas = findViewById<EditText>(R.id.editTextAlasSegitiga)
        val etTinggi = findViewById<EditText>(R.id.editTextTinggiSegitiga)
        val btnSegitiga = findViewById<Button>(R.id.buttonSegitiga)
        val tvHasilSegitiga = findViewById<TextView>(R.id.textViewHasilSegitiga)

        // Input Persegi
        val etSisi = findViewById<EditText>(R.id.editTextSisiPersegi)
        val btnPersegi = findViewById<Button>(R.id.buttonPersegi)
        val tvHasilPersegi = findViewById<TextView>(R.id.textViewHasilPersegi)

        // Hitung Luas Segitiga
        btnSegitiga.setOnClickListener {
            val alas = etAlas.text.toString().toDoubleOrNull() ?: 0.0
            val tinggi = etTinggi.text.toString().toDoubleOrNull() ?: 0.0
            val luas = 0.5 * alas * tinggi
            tvHasilSegitiga.text = "Luas Segitiga = $luas"
        }

        // Hitung Keliling Persegi
        btnPersegi.setOnClickListener {
            val sisi = etSisi.text.toString().toDoubleOrNull() ?: 0.0
            val keliling = 4 * sisi
            tvHasilPersegi.text = "Keliling Persegi = $keliling"
        }
    }
    override fun onStart() {
        super.onStart()
        Log.e("onStart", "onStart: RumusActivity terlihat di layar")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.e("onDestroy", "RumusActivity dihapus dari stack")
    }
}