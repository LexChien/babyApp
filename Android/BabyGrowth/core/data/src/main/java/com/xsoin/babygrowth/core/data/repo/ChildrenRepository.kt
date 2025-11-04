package com.xsoin.babygrowth.core.data.repo

import com.xsoin.babygrowth.core.model.Child
import kotlinx.coroutines.flow.Flow

interface ChildrenRepository {
    fun observeChildren(): Flow<List<Child>>
    suspend fun getChild(id: String): Child?
    suspend fun upsert(child: Child)
    suspend fun delete(id: String)
}
