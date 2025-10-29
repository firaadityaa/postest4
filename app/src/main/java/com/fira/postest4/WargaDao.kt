package com.fira.postest4

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.fira.postest4.Warga

@Dao
interface WargaDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    fun insert(warga: Warga)

    @Update
    fun update(warga: Warga)

    @Query("SELECT * from warga ORDER BY id ASC")
    fun getAllWarga(): LiveData<List<Warga>>


    @Query("SELECT * FROM warga WHERE id = :NIK")
    fun getWargaById(NIK: Int): Warga

    @Query("DELETE FROM warga")
    fun deleteAll()

    @Query("DELETE FROM sqlite_sequence WHERE name = 'Warga'")
    fun resetAutoIncrement()
}