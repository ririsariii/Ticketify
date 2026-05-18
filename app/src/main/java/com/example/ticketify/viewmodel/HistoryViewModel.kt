package com.example.ticketify.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.ticketify.database.DatabaseClient
import com.example.ticketify.model.ModelDatabase
import com.example.ticketify.repository.HistoryRepository
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers

class HistoryViewModel(application: Application) : AndroidViewModel(application) {
    var dataList: LiveData<List<ModelDatabase>>
    private var historyRepository: HistoryRepository
    private val compositeDisposable = CompositeDisposable()

    fun deleteDataById(uid: Int) {
        val disposable = historyRepository.deleteDataById(uid)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()

        compositeDisposable.add(disposable)
    }

    init {
        val databaseDao = DatabaseClient.getInstance(application).appDatabase.databaseDao()
        historyRepository = HistoryRepository(databaseDao)
        dataList = historyRepository.allData
    }

    override fun onCleared() {
        super.onCleared()
        compositeDisposable.clear()
    }
}
