package com.xsoin.babygrowth.core.data.repo

import com.xsoin.babygrowth.core.data.db.dao.ChildDao
import com.xsoin.babygrowth.core.data.db.entity.toEntity
import com.xsoin.babygrowth.core.data.db.entity.toModel
import com.xsoin.babygrowth.core.model.Child
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@Singleton
class ChildrenRepositoryImpl @Inject constructor(
    private val childDao: ChildDao
) : ChildrenRepository {

    override fun observeChildren(): Flow<List<Child>> =
        childDao.observeAll().map { entities -> entities.map { it.toModel() } }

    override suspend fun getChild(id: String): Child? = childDao.get(id)?.toModel()

    override suspend fun upsert(child: Child) {
        childDao.upsert(child.toEntity())
    }

    override suspend fun delete(id: String) {
        childDao.delete(id)
    }
}
