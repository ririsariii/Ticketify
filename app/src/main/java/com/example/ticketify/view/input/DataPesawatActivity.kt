package com.example.ticketify.view.input

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.graphics.Color
import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.WindowManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.DatePicker
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.ticketify.R
import com.example.ticketify.databinding.ActivityInputDataBinding
import com.example.ticketify.view.payment.PaymentActivity
import com.example.ticketify.viewmodel.InputDataViewModel
import com.example.ticketify.model.ModelDatabase
import java.text.SimpleDateFormat
import java.util.*

class DataPesawatActivity : AppCompatActivity() {

    private lateinit var binding: ActivityInputDataBinding
    private lateinit var inputDataViewModel: InputDataViewModel

    private val strAsal = arrayOf("Jakarta", "Semarang", "Surabaya", "Bali")
    private val strTujuan = arrayOf("Jakarta", "Semarang", "Surabaya", "Bali")
    private val strKelas = arrayOf("Eksekutif", "Bisnis", "Ekonomi")

    private lateinit var sAsal: String
    private lateinit var sTujuan: String
    private lateinit var sTanggal: String
    private lateinit var sNama: String
    private lateinit var sTelp: String
    private lateinit var sKelas: String

    private var hargaDewasa = 0
    private var hargaAnak = 0
    private var hargaKelas = 0
    private var hargaTotalDewasa = 0
    private var hargaTotalAnak = 0
    private var hargaTotal = 0
    private var jmlDewasa = 0
    private var jmlAnak = 0
    private var countAnak = 0
    private var countDewasa = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityInputDataBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setStatusBar()
        setToolbar()
        setInitView()
        setViewModel()
        setSpinnerAdapter()
        setJmlPenumpang()
        setInputData()
    }

    private fun setViewModel() {
        inputDataViewModel = ViewModelProvider(
            this, ViewModelProvider.AndroidViewModelFactory
                .getInstance(this.application)
        ).get(InputDataViewModel::class.java)
    }

    private fun setToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowTitleEnabled(false)
    }

    private fun setInitView() {
        binding.inputTanggal.setOnClickListener {
            val tanggalJemput = Calendar.getInstance()
            val date = DatePickerDialog.OnDateSetListener { _, year, monthOfYear, dayOfMonth ->
                tanggalJemput[Calendar.YEAR] = year
                tanggalJemput[Calendar.MONTH] = monthOfYear
                tanggalJemput[Calendar.DAY_OF_MONTH] = dayOfMonth
                val strFormatDefault = "d MMMM yyyy"
                val simpleDateFormat = SimpleDateFormat(strFormatDefault, Locale.getDefault())
                binding.inputTanggal.setText(simpleDateFormat.format(tanggalJemput.time))
            }
            DatePickerDialog(
                this@DataPesawatActivity, date,
                tanggalJemput[Calendar.YEAR],
                tanggalJemput[Calendar.MONTH],
                tanggalJemput[Calendar.DAY_OF_MONTH]
            ).show()
        }
    }

    private fun setSpinnerAdapter() {
        val adapterAsal = ArrayAdapter(this, android.R.layout.simple_spinner_item, strAsal)
        adapterAsal.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spBerangkat.adapter = adapterAsal

        val adapterTujuan = ArrayAdapter(this, android.R.layout.simple_spinner_item, strTujuan)
        adapterTujuan.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spTujuan.adapter = adapterTujuan

        val adapterKelas = ArrayAdapter(this, android.R.layout.simple_spinner_item, strKelas)
        adapterKelas.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spKelas.adapter = adapterKelas

        binding.spBerangkat.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                sAsal = parent.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        binding.spTujuan.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                sTujuan = parent.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }

        binding.spKelas.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                sKelas = parent.getItemAtPosition(position).toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {}
        }
    }

    private fun setJmlPenumpang() {
        // add anak
        binding.imageAdd1.setOnClickListener {
            countAnak += 1
            binding.tvJmlAnak.text = countAnak.toString()
        }

        // min anak
        binding.imageMinus1.setOnClickListener {
            if (countAnak > 0) {
                countAnak -= 1
                binding.tvJmlAnak.text = countAnak.toString()
            }
        }

        // add dewasa
        binding.imageAdd2.setOnClickListener {
            countDewasa += 1
            binding.tvJmlDewasa.text = countDewasa.toString()
        }

        // min dewasa
        binding.imageMinus2.setOnClickListener {
            if (countDewasa > 0) {
                countDewasa -= 1
                binding.tvJmlDewasa.text = countDewasa.toString()
            }
        }
    }

    private fun setInputData() {
        binding.btnCheckout.setOnClickListener {
            setPerhitunganHargaTiket()
            sNama = binding.inputNama.text.toString()
            sTanggal = binding.inputTanggal.text.toString()
            sTelp = binding.inputTelepon.text.toString()
            if (sNama.isEmpty() || sTanggal.isEmpty() || sTelp.isEmpty()
                || sAsal.isEmpty() || sTujuan.isEmpty() || countDewasa == 0
                || hargaTotal == 0 || sKelas.isEmpty()
            ) {
                Toast.makeText(
                    this@DataPesawatActivity,
                    "Mohon lengkapi data pemesanan!",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                if (sAsal == sTujuan) {
                    Toast.makeText(
                        this@DataPesawatActivity,
                        "Asal dan Tujuan tidak boleh sama!",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    inputDataViewModel.setInputData(
                        sNama, sAsal, sTujuan, sTanggal, sTelp,
                        countAnak, countDewasa, hargaTotal, sKelas, "1"
                    )

                    val bookingDetails = ModelDatabase().apply {
                        namaPenumpang = sNama
                        keberangkatan = sAsal
                        tujuan = sTujuan
                        tanggal = sTanggal
                        hargaTiket = hargaTotal
                        anakAnak = countAnak
                        dewasa = countDewasa
                        nomorTelepon = sTelp
                        kelas = sKelas
                        status = "1"
                    }

                    val intent = Intent(this@DataPesawatActivity, PaymentActivity::class.java).apply {
                        putExtra("bookingDetails", bookingDetails)
                    }
                    startActivity(intent)
                }
            }
        }
    }

    private fun setPerhitunganHargaTiket() {
        // set Asal & Tujuan
        when {
            sAsal == "Jakarta" && sTujuan == "Semarang" -> {
                hargaDewasa = 1200000
                hargaAnak = 700000
            }
            sAsal == "Jakarta" && sTujuan == "Surabaya" -> {
                hargaDewasa = 1500000
                hargaAnak = 800000
            }
            sAsal == "Jakarta" && sTujuan == "Bali" -> {
                hargaDewasa = 1800000
                hargaAnak = 1000000
            }
            sAsal == "Semarang" && sTujuan == "Jakarta" -> {
                hargaDewasa = 1200000
                hargaAnak = 700000
            }
            sAsal == "Semarang" && sTujuan == "Surabaya" -> {
                hargaDewasa = 1300000
                hargaAnak = 600000
            }
            sAsal == "Semarang" && sTujuan == "Bali" -> {
                hargaDewasa = 1500000
                hargaAnak = 800000
            }
            sAsal == "Surabaya" && sTujuan == "Jakarta" -> {
                hargaDewasa = 1500000
                hargaAnak = 700000
            }
            sAsal == "Surabaya" && sTujuan == "Semarang" -> {
                hargaDewasa = 1300000
                hargaAnak = 650000
            }
            sAsal == "Surabaya" && sTujuan == "Bali" -> {
                hargaDewasa = 1300000
                hargaAnak = 650000
            }
            sAsal == "Bali" && sTujuan == "Jakarta" -> {
                hargaDewasa = 1800000
                hargaAnak = 1000000
            }
            sAsal == "Bali" && sTujuan == "Semarang" -> {
                hargaDewasa = 1500000
                hargaAnak = 800000
            }
            sAsal == "Bali" && sTujuan == "Surabaya" -> {
                hargaDewasa = 1300000
                hargaAnak = 650000
            }
        }

        // set Kelas Penumpang
        hargaKelas = when (sKelas) {
            "Eksekutif" -> 500000
            "Bisnis" -> 500000
            "Ekonomi" -> 100000
            else -> 0
        }

        jmlDewasa = countDewasa
        jmlAnak = countAnak
        hargaTotalDewasa = jmlDewasa * hargaDewasa
        hargaTotalAnak = jmlAnak * hargaAnak
        hargaTotal = hargaTotalDewasa + hargaTotalAnak + hargaKelas
    }

    private fun setStatusBar() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            window.decorView.systemUiVisibility =
                View.SYSTEM_UI_FLAG_LAYOUT_STABLE or View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWindowFlag(this, WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS, false)
            window.statusBarColor = Color.TRANSPARENT
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }

    companion object {
        fun setWindowFlag(activity: Activity, bits: Int, on: Boolean) {
            val window = activity.window
            val layoutParams = window.attributes
            if (on) {
                layoutParams.flags = layoutParams.flags or bits
            } else {
                layoutParams.flags = layoutParams.flags and bits.inv()
            }
            window.attributes = layoutParams
        }
    }
}
