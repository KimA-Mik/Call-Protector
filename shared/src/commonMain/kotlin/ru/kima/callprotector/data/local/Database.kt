package ru.kima.callprotector.data.local

import androidx.room.ConstructedBy
import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.RoomDatabaseConstructor
import androidx.sqlite.driver.bundled.BundledSQLiteDriver
import kotlinx.coroutines.Dispatchers
import ru.kima.callprotector.data.local.daos.NumberDao
import ru.kima.callprotector.data.local.entities.NumberEntity

@Database(entities = [NumberEntity::class], version = 1)
@ConstructedBy(AppDatabaseConstructor::class)
abstract class CallProtectorDatabase : RoomDatabase() {
    abstract fun numberDao(): NumberDao
}

expect object AppDatabaseConstructor : RoomDatabaseConstructor<CallProtectorDatabase> {
    override fun initialize(): CallProtectorDatabase
}

fun getRoomDatabase(
    builder: RoomDatabase.Builder<CallProtectorDatabase>
): CallProtectorDatabase {
    return builder
        .setDriver(BundledSQLiteDriver())
        .setQueryCoroutineContext(Dispatchers.IO)
        .build()
}