// GANTI BARIS INI SESUAI DENGAN NAMA PAKET ANDA
package com.example.myapplication

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Button

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // METODE 1: setOnClickListener (Cara yang Direkomendasikan)
        // Menangani klik untuk tombol dengan ID 'tombol_via_kotlin'
        val tombolKotlin = findViewById<Button>(R.id.tombol_via_kotlin)

        tombolKotlin.setOnClickListener {
            // Membuat Intent untuk pindah dari MainActivity ke DetailActivity
            val intent = Intent(this, DetailActivity::class.java)
            // Menjalankan Intent untuk membuka halaman baru
            startActivity(intent)
        }
    }

    // METODE 2: android:onClick (Cara Lama)
    // Fungsi ini dipanggil dari atribut android:onClick="onTombolXmlClicked" di file XML.
    fun onTombolXmlClicked(view: View) {
        // Logikanya sama persis, membuat dan menjalankan Intent
        val intent = Intent(this, DetailActivity::class.java)
        startActivity(intent)
    }
}