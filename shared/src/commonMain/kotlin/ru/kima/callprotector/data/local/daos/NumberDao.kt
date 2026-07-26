package ru.kima.callprotector.data.local.daos

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import ru.kima.callprotector.data.local.entities.NUMBER_TABLE_NAME
import ru.kima.callprotector.data.local.entities.NumberEntity

@Dao
interface NumberDao {
    @Insert
    suspend fun insertNumber(number: NumberEntity): Long

    @Update
    suspend fun updateNumber(number: NumberEntity): Int

    @Delete
    suspend fun deleteNumber(number: NumberEntity): Int

    @Query("SELECT * FROM $NUMBER_TABLE_NAME")
    fun allNumbers(): Flow<List<NumberEntity>>

    @Query("SELECT * FROM $NUMBER_TABLE_NAME WHERE number = :number")
    suspend fun findNumber(number: String): NumberEntity?
}