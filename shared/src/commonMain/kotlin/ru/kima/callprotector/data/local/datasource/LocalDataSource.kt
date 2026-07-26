package ru.kima.callprotector.data.local.datasource

import kotlinx.coroutines.flow.Flow
import ru.kima.callprotector.data.model.PhoneNumber

interface LocalDataSource {
    suspend fun insertNumber(number: PhoneNumber): Long
    suspend fun updateNumber(number: PhoneNumber): Int
    suspend fun deleteNumber(number: PhoneNumber): Int
    fun allNumbers(): Flow<List<PhoneNumber>>
    suspend fun findNumber(number: String): PhoneNumber?
}