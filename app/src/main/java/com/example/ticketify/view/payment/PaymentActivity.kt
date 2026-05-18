package com.example.ticketify.view.payment

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.ticketify.R
import com.example.ticketify.databinding.ActivityPaymentBinding
import com.example.ticketify.model.ModelDatabase
import com.example.ticketify.view.detail.DetailTransaksiActivity

class PaymentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentBinding
    private var totalPrice: Int = 0
    private lateinit var paymentMethod: String

    private val paymentMethods = arrayOf(
        "Transfer Bank MANDIRI", "Transfer Bank BCA", "Transfer Bank BNI",
        "Transfer Bank BRI", "Transfer Bank", "DANA"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarpayment)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        binding.toolbarpayment.setNavigationOnClickListener {
            onBackPressed()
        }

        val bookingDetails = intent.getSerializableExtra("bookingDetails") as ModelDatabase
        totalPrice = bookingDetails.hargaTiket
        binding.tvTotalPrice.text = "Total Price: Rp $totalPrice"

        setUpSpinner()

        binding.btnConfirmPayment.setOnClickListener {
            val intent = Intent(this, DetailTransaksiActivity::class.java).apply {
                putExtra("nama", bookingDetails.namaPenumpang)
                putExtra("keberangkatan", bookingDetails.keberangkatan)
                putExtra("tujuan", bookingDetails.tujuan)
                putExtra("tanggal", bookingDetails.tanggal)
                putExtra("telepon", bookingDetails.nomorTelepon)
                putExtra("jumlahAnak", bookingDetails.anakAnak)
                putExtra("jumlahDewasa", bookingDetails.dewasa)
                putExtra("kelas", bookingDetails.kelas)
                putExtra("totalHarga", totalPrice)
                putExtra("metodePembayaran", paymentMethod)
            }
            startActivity(intent)
            finish()
        }
    }

    private fun setUpSpinner() {
        val adapter = ArrayAdapter(
            this, android.R.layout.simple_spinner_item, paymentMethods
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerPaymentMethod.adapter = adapter

        binding.spinnerPaymentMethod.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>, view: View, position: Int, id: Long
            ) {
                paymentMethod = parent.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }
}
