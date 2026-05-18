package com.example.ticketify.view.detail

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ticketify.MainActivity
import com.example.ticketify.databinding.ActivityDetailTransaksiBinding

class DetailTransaksiActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailTransaksiBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailTransaksiBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarDetailPayment)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        binding.toolbarDetailPayment.setNavigationOnClickListener {
            onBackPressed()
        }

        val nama = intent.getStringExtra("nama")
        val keberangkatan = intent.getStringExtra("keberangkatan")
        val tujuan = intent.getStringExtra("tujuan")
        val tanggal = intent.getStringExtra("tanggal")
        val telepon = intent.getStringExtra("telepon")
        val jumlahAnak = intent.getIntExtra("jumlahAnak", 0)
        val jumlahDewasa = intent.getIntExtra("jumlahDewasa", 0)
        val kelas = intent.getStringExtra("kelas")
        val totalHarga = intent.getIntExtra("totalHarga", 0)
        val metodePembayaran = intent.getStringExtra("metodePembayaran")

        binding.tvName.text = "Passenger Name    : $nama"
        binding.tvDeparture.text = "Departure                 : $keberangkatan"
        binding.tvDestination.text = "Destination               : $tujuan"
        binding.tvDepartureDate.text = "Departure Date        : $tanggal"
        binding.tvPhoneNumber.text = "Phone Number        : $telepon"
        binding.tvChildrenTicket.text = "Children Ticket         : $jumlahAnak"
        binding.tvAdultTicket.text = "Adult Ticket              : $jumlahDewasa"
        binding.tvTypeClass.text = "Type/Class               : $kelas"
        binding.tvTotalPrice.text = "Total Price                : Rp $totalHarga"
        binding.tvPaymentMethod.text = "Payment Method     : $metodePembayaran"

        binding.btnBackHome.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}
