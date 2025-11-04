package com.xsoin.babygrowth

import com.xsoin.babygrowth.core.model.Child
import com.xsoin.babygrowth.core.model.Sex
import kotlinx.datetime.LocalDate
import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlin.test.Test
import kotlin.test.assertTrue

class SerializationTest {
    private val json = Json { encodeDefaults = true }

    @Serializable
    data class Wrapper(
        val child: Child
    )

    @Test
    fun childSerializesBirthDateAsIsoString() {
        val child = Child(
            id = "child-1",
            name = "測試",
            birthDate = LocalDate(2020, 5, 20),
            sex = Sex.MALE
        )

        val payload = json.encodeToString(Wrapper(child))
        assertTrue("2020-05-20" in payload)
    }
}
