package com.example.ticketify.database.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.ticketify.model.ModelDatabase

@Dao
interface DatabaseDao {
    @Query("SELECT * FROM tbl_travel")
    fun getAllData(): LiveData<List<ModelDatabase>>

    @Insert
    fun insertData(modelDatabase: ModelDatabase)

    @Delete
    fun deleteData(modelDatabase: ModelDatabase)

    @Query("DELETE FROM tbl_travel WHERE uid = :uid")
    fun deleteDataById(uid: Int)
}
