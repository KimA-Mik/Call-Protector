package ru.kima.callprotector.data.local

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase

fun getDatabaseBuilder(context: Context): RoomDatabase.Builder<CallProtectorDatabase> {
    val appContext = context.applicationContext
    val dbFile = appContext.getDatabasePath("database.db")
    return Room.databaseBuilder<CallProtectorDatabase>(
        context = appContext,
        name = dbFile.absolutePath
    )
}