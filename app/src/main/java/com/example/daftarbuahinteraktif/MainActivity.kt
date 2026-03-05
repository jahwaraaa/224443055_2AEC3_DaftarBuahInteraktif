package com.example.daftarbuahinteraktif

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var editTextBuah: EditText
    private lateinit var buttonTambah: Button

    // Data awal (15 buah) - mutable agar bisa ditambah
    private val daftarBuah = mutableListOf(
        "Apel", "Pisang", "Jeruk", "Mangga", "Anggur",
        "Semangka", "Melon", "Pepaya", "Jambu", "Nanas",
        "Durian", "Rambutan", "Manggis", "Salak", "Markisa"
    )

    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ambil komponen dari XML
        listView = findViewById(R.id.listViewBuah)
        editTextBuah = findViewById(R.id.editTextBuah)
        buttonTambah = findViewById(R.id.buttonTambah)

        // Adapter ListView (simple_list_item_1)
        adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, daftarBuah)
        listView.adapter = adapter

        // Klik item: tampilkan toast
        listView.setOnItemClickListener { parent, _, position, _ ->
            val buahTerpilih = parent.getItemAtPosition(position) as String
            Toast.makeText(this, "Anda memilih $buahTerpilih", Toast.LENGTH_SHORT).show()
        }

        // Tombol tambah buah
        buttonTambah.setOnClickListener {
            val buahBaru = editTextBuah.text.toString().trim()

            if (buahBaru.isNotEmpty()) {
                daftarBuah.add(buahBaru)              // tambah ke list
                adapter.notifyDataSetChanged()        // refresh ListView
                editTextBuah.text.clear()             // kosongkan input
            } else {
                Toast.makeText(this, "Masukkan nama buah terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}