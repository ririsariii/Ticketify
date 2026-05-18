package com.example.ticketify.view.pricelist

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.ticketify.MainActivity
import com.example.ticketify.R
import com.example.ticketify.databinding.ActivityPricelistBinding

class PricelistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPricelistBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPricelistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setUpSpinnerAdapters()

        binding.btnShowPrice.setOnClickListener {
            val transportasi = binding.spinnerTransportasi.selectedItem.toString()
            val kategori = binding.spinnerKategori.selectedItem.toString()
            val keberangkatan = binding.spinnerKeberangkatan.selectedItem.toString()
            val tujuan = binding.spinnerTujuan.selectedItem.toString()

            if (keberangkatan == tujuan) {
                Toast.makeText(
                    this,
                    "Keberangkatan dan tujuan tidak boleh sama",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                val hargaAnak = getHargaAnak(transportasi, keberangkatan, tujuan, kategori)
                val hargaDewasa = getHargaDewasa(transportasi, keberangkatan, tujuan, kategori)

                binding.tvHargaAnak.visibility = View.VISIBLE
                binding.tvHargaDewasa.visibility = View.VISIBLE
                binding.tvHargaAnak.text = "Child Ticket Price : Rp $hargaAnak"
                binding.tvHargaDewasa.text = "Adult Ticket Price : Rp $hargaDewasa"
                binding.btnBackToHome.visibility = View.VISIBLE
            }
        }

        binding.btnBackToHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    private fun setUpSpinnerAdapters() {
        val transportasiAdapter = ArrayAdapter.createFromResource(
            this, R.array.transportasi_array, android.R.layout.simple_spinner_item
        )
        transportasiAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerTransportasi.adapter = transportasiAdapter

        val kategoriAdapter = ArrayAdapter.createFromResource(
            this, R.array.kategori_array, android.R.layout.simple_spinner_item
        )
        kategoriAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerKategori.adapter = kategoriAdapter

        val tempatAdapter = ArrayAdapter.createFromResource(
            this, R.array.tempat_array, android.R.layout.simple_spinner_item
        )
        tempatAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerKeberangkatan.adapter = tempatAdapter
        binding.spinnerTujuan.adapter = tempatAdapter
    }

    private fun getHargaAnak(
        transportasi: String, keberangkatan: String, tujuan: String, kategori: String
    ): Int {
        return when (transportasi) {
            "Kapal" -> when (kategori) {
                "Eksekutif" -> when {
                    keberangkatan == "Jakarta" && tujuan == "Semarang" -> 40000
                    keberangkatan == "Jakarta" && tujuan == "Surabaya" -> 60000
                    keberangkatan == "Jakarta" && tujuan == "Bali" -> 80000
                    keberangkatan == "Semarang" && tujuan == "Jakarta" -> 40000
                    keberangkatan == "Semarang" && tujuan == "Surabaya" -> 60000
                    keberangkatan == "Semarang" && tujuan == "Bali" -> 80000
                    keberangkatan == "Surabaya" && tujuan == "Jakarta" -> 80000
                    keberangkatan == "Surabaya" && tujuan == "Semarang" -> 20000
                    keberangkatan == "Surabaya" && tujuan == "Bali" -> 40000
                    keberangkatan == "Bali" && tujuan == "Jakarta" -> 80000
                    keberangkatan == "Bali" && tujuan == "Semarang" -> 60000
                    keberangkatan == "Bali" && tujuan == "Surabaya" -> 40000
                    else -> 0
                }
                "Bisnis" -> 70000
                "Ekonomi" -> 50000
                "Eksekutif" -> 100000
                else -> 0
            }
            "Pesawat" -> when {
                keberangkatan == "Jakarta" && tujuan == "Semarang" -> 120000
                keberangkatan == "Jakarta" && tujuan == "Surabaya" -> 140000
                keberangkatan == "Jakarta" && tujuan == "Bali" -> 160000
                keberangkatan == "Semarang" && tujuan == "Jakarta" -> 120000
                keberangkatan == "Semarang" && tujuan == "Surabaya" -> 140000
                keberangkatan == "Semarang" && tujuan == "Bali" -> 160000
                keberangkatan == "Surabaya" && tujuan == "Jakarta" -> 160000
                keberangkatan == "Surabaya" && tujuan == "Semarang" -> 140000
                keberangkatan == "Surabaya" && tujuan == "Bali" -> 120000
                keberangkatan == "Bali" && tujuan == "Jakarta" -> 160000
                keberangkatan == "Bali" && tujuan == "Semarang" -> 140000
                keberangkatan == "Bali" && tujuan == "Surabaya" -> 120000
                else -> 0
            }
            "Kereta" -> when {
                keberangkatan == "Jakarta" && tujuan == "Semarang" -> 20000
                keberangkatan == "Jakarta" && tujuan == "Surabaya" -> 40000
                keberangkatan == "Jakarta" && tujuan == "Bali" -> 60000
                keberangkatan == "Semarang" && tujuan == "Jakarta" -> 20000
                keberangkatan == "Semarang" && tujuan == "Surabaya" -> 40000
                keberangkatan == "Semarang" && tujuan == "Bali" -> 60000
                keberangkatan == "Surabaya" && tujuan == "Jakarta" -> 60000
                keberangkatan == "Surabaya" && tujuan == "Semarang" -> 40000
                keberangkatan == "Surabaya" && tujuan == "Bali" -> 20000
                keberangkatan == "Bali" && tujuan == "Jakarta" -> 60000
                keberangkatan == "Bali" && tujuan == "Semarang" -> 40000
                keberangkatan == "Bali" && tujuan == "Surabaya" -> 20000
                else -> 0
            }
            else -> 0
        }
    }

    private fun getHargaDewasa(
        transportasi: String, keberangkatan: String, tujuan: String, kategori: String
    ): Int {
        return when (transportasi) {
            "Kapal" -> when (kategori) {
                "Eksekutif" -> when {
                    keberangkatan == "Jakarta" && tujuan == "Semarang" -> 400000
                    keberangkatan == "Jakarta" && tujuan == "Surabaya" -> 700000
                    keberangkatan == "Jakarta" && tujuan == "Bali" -> 1000000
                    keberangkatan == "Semarang" && tujuan == "Jakarta" -> 400000
                    keberangkatan == "Semarang" && tujuan == "Surabaya" -> 500000
                    keberangkatan == "Semarang" && tujuan == "Bali" -> 700000
                    keberangkatan == "Surabaya" && tujuan == "Jakarta" -> 700000
                    keberangkatan == "Surabaya" && tujuan == "Semarang" -> 500000
                    keberangkatan == "Surabaya" && tujuan == "Bali" -> 500000
                    keberangkatan == "Bali" && tujuan == "Jakarta" -> 1000000
                    keberangkatan == "Bali" && tujuan == "Semarang" -> 700000
                    keberangkatan == "Bali" && tujuan == "Surabaya" -> 500000
                    else -> 0
                }
                "Bisnis" -> 250000
                "Ekonomi" -> 100000
                "Eksekutiff" -> 400000
                else -> 0
            }
            "Pesawat" -> when {
                keberangkatan == "Jakarta" && tujuan == "Semarang" -> 1200000
                keberangkatan == "Jakarta" && tujuan == "Surabaya" -> 1500000
                keberangkatan == "Jakarta" && tujuan == "Bali" -> 1800000
                keberangkatan == "Semarang" && tujuan == "Jakarta" -> 1200000
                keberangkatan == "Semarang" && tujuan == "Surabaya" -> 1300000
                keberangkatan == "Semarang" && tujuan == "Bali" -> 1500000
                keberangkatan == "Surabaya" && tujuan == "Jakarta" -> 1500000
                keberangkatan == "Surabaya" && tujuan == "Semarang" -> 1300000
                keberangkatan == "Surabaya" && tujuan == "Bali" -> 1300000
                keberangkatan == "Bali" && tujuan == "Jakarta" -> 1800000
                keberangkatan == "Bali" && tujuan == "Semarang" -> 1500000
                keberangkatan == "Bali" && tujuan == "Surabaya" -> 1300000
                else -> 0
            }

            "Kereta" -> when {
                keberangkatan == "Jakarta" && tujuan == "Semarang" -> 200000
                keberangkatan == "Jakarta" && tujuan == "Surabaya" -> 500000
                keberangkatan == "Jakarta" && tujuan == "Bali" -> 800000
                keberangkatan == "Semarang" && tujuan == "Jakarta" -> 200000
                keberangkatan == "Semarang" && tujuan == "Surabaya" -> 300000
                keberangkatan == "Semarang" && tujuan == "Bali" -> 500000
                keberangkatan == "Surabaya" && tujuan == "Jakarta" -> 500000
                keberangkatan == "Surabaya" && tujuan == "Semarang" -> 300000
                keberangkatan == "Surabaya" && tujuan == "Bali" -> 300000
                keberangkatan == "Bali" && tujuan == "Jakarta" -> 800000
                keberangkatan == "Bali" && tujuan == "Semarang" -> 500000
                keberangkatan == "Bali" && tujuan == "Surabaya" -> 300000
                else -> 0
            }
            else -> 0
        }
    }
}
