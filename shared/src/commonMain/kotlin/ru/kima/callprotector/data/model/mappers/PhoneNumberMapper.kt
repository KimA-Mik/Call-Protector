package ru.kima.callprotector.data.model.mappers

import ru.kima.callprotector.data.local.entities.NumberEntity
import ru.kima.callprotector.data.model.PhoneNumber

fun PhoneNumber.toEntity(): NumberEntity {
    return NumberEntity(
        id = this.id,
        number = this.number,
    )
}

fun NumberEntity.toModel(): PhoneNumber {
    return PhoneNumber(
        id = this.id,
        number = this.number,
    )
}