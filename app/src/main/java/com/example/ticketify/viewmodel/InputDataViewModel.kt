package com.example.ticketify.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import com.example.ticketify.database.DatabaseClient
import com.example.ticketify.model.ModelDatabase
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers

class InputDataViewModel(application: Application) : AndroidViewModel(application) {

    private val databaseDao = DatabaseClient.getInstance(application)?.appDatabase?.databaseDao()
    private val compositeDisposable = CompositeDisposable()

    fun setInputData(
        nama: String,
        asal: String,
        tujuan: String,
        tanggal: String,
        telp: String,
        anak: Int,
        dewasa: Int,
        hargaTotal: Int,
        kelas: String,
        status: String
    ) {
        val modelDatabase = ModelDatabase().apply {
            namaPenumpang = nama
            keberangkatan = asal
            this.tujuan = tujuan
            this.tanggal = tanggal
            nomorTelepon = telp
            anakAnak = anak
            this.dewasa = dewasa
            hargaTiket = hargaTotal
            this.kelas = kelas
            this.status = status
        }

        val disposable = Completable.fromAction {
            databaseDao?.insertData(modelDatabase)
                ?: throw IllegalStateException("DatabaseDao is not initialized")
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe({
                // Success
            }, { error ->
                // Handle error
                error.printStackTrace()
            })

        compositeDisposable.add(disposable)
    }

    override fun onCleared() {
        super.onCleared()
        compositeDisposable.clear()
    }
}
