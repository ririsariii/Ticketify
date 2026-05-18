package com.example.ticketify.repository

import com.example.ticketify.database.dao.DatabaseDao
import com.example.ticketify.model.ModelDatabase
import io.reactivex.rxjava3.core.Completable
import androidx.lifecycle.LiveData

class HistoryRepository(private val databaseDao: DatabaseDao) {

    val allData: LiveData<List<ModelDatabase>> = databaseDao.getAllData()

    fun deleteDataById(uid: Int): Completable {
        return Completable.fromAction {
            databaseDao.deleteDataById(uid)
        }
    }
}
