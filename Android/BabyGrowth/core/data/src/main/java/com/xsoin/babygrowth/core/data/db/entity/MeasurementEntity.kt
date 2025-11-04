package com.xsoin.babygrowth.core.data.db.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.xsoin.babygrowth.core.data.db.entity.MeasurementEntity.Companion.TABLE_NAME
import com.xsoin.babygrowth.core.model.Measurement
import kotlinx.datetime.toKotlinLocalDate
import kotlinx.datetime.toJavaLocalDate

@Entity(
    tableName = TABLE_NAME,
    foreignKeys = [
        ForeignKey(
            entity = ChildEntity::class,
            parentColumns = ["id"],
            childColumns = ["childId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("childId"), Index("dateEpochDay")]
)
data class MeasurementEntity(
    @PrimaryKey val id: String,
    val childId: String,
    val dateEpochDay: Int,
    val heightCm: Double?,
    val weightKg: Double?,
    val headCircumferenceCm: Double?,
    val note: String?
) {
    companion object {
        const val TABLE_NAME = "measurements"
    }
}

fun MeasurementEntity.toModel(): Measurement = Measurement(
    id = id,
    childId = childId,
    date = java.time.LocalDate.ofEpochDay(dateEpochDay.toLong()).toKotlinLocalDate(),
    heightCm = heightCm,
    weightKg = weightKg,
    headCircumferenceCm = headCircumferenceCm,
    note = note
)

fun Measurement.toEntity(): MeasurementEntity = MeasurementEntity(
    id = id,
    childId = childId,
    dateEpochDay = date.toJavaLocalDate().toEpochDay().toInt(),
    heightCm = heightCm,
    weightKg = weightKg,
    headCircumferenceCm = headCircumferenceCm,
    note = note
)
