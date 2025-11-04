package com.xsoin.babygrowth.core.data.util

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Encryption @Inject constructor() {
    fun encrypt(bytes: ByteArray): ByteArray = bytes
    fun decrypt(bytes: ByteArray): ByteArray = bytes
}
