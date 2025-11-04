package com.xsoin.babygrowth.core.data.db.util

import androidx.room.TypeConverter
import com.xsoin.babygrowth.core.model.Sex

class SexConverter {
    @TypeConverter
    fun fromString(value: String?): Sex? = value?.let(Sex::valueOf)

    @TypeConverter
    fun toString(value: Sex?): String? = value?.name
}
