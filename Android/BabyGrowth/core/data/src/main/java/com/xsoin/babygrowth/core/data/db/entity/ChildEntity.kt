package com.xsoin.babygrowth.core.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.xsoin.babygrowth.core.data.db.entity.ChildEntity.Companion.TABLE_NAME
import com.xsoin.babygrowth.core.model.Child
import com.xsoin.babygrowth.core.model.Sex
import kotlinx.datetime.toKotlinLocalDate
import kotlinx.datetime.toJavaLocalDate

@Entity(tableName = TABLE_NAME)
data class ChildEntity(
    @PrimaryKey val id: String,
    val name: String,
    val birthDateEpochDay: Int,
    val sex: Sex,
    val isPreterm: Boolean,
    val notes: String?
) {
    companion object {
        const val TABLE_NAME = "children"
    }
}

fun ChildEntity.toModel(): Child = Child(
    id = id,
    name = name,
    birthDate = java.time.LocalDate.ofEpochDay(birthDateEpochDay.toLong()).toKotlinLocalDate(),
    sex = sex,
    isPreterm = isPreterm,
    notes = notes
)

fun Child.toEntity(): ChildEntity = ChildEntity(
    id = id,
    name = name,
    birthDateEpochDay = birthDate.toJavaLocalDate().toEpochDay().toInt(),
    sex = sex,
    isPreterm = isPreterm,
    notes = notes
)
