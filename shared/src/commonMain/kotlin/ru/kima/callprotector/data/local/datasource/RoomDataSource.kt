package ru.kima.callprotector.data.local.datasource

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import ru.kima.callprotector.data.local.CallProtectorDatabase
import ru.kima.callprotector.data.model.PhoneNumber
import ru.kima.callprotector.data.model.mappers.toEntity
import ru.kima.callprotector.data.model.mappers.toModel

class RoomDataSource(
    database: CallProtectorDatabase
) : LocalDataSource {
    private val numberDao = database.numberDao()
    override suspend fun insertNumber(number: PhoneNumber) =
        numberDao.insertNumber(number.toEntity())


    override suspend fun updateNumber(number: PhoneNumber) =
        numberDao.updateNumber(number.toEntity())


    override suspend fun deleteNumber(number: PhoneNumber) =
        numberDao.deleteNumber(number.toEntity())


    override fun allNumbers(): Flow<List<PhoneNumber>> =
        numberDao.allNumbers().map { entities ->
            entities.map { it.toModel() }
        }

    override suspend fun findNumber(number: String): PhoneNumber? =
        numberDao.findNumber(number)?.toModel()
}