package ru.kima.callprotector.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = NUMBER_TABLE_NAME)
data class NumberEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val number: String,
)