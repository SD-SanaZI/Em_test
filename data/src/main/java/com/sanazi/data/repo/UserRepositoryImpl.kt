package com.sanazi.data.repo

import com.sanazi.data.database.LikeState
import com.sanazi.data.database.UserLocalDataSource
import com.sanazi.data.net.UserRemoteDataSource
import com.sanazi.domain.UserRepository
import com.sanazi.domain.model.Course
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val localDataSource: UserLocalDataSource,
    private val remoteDataSource: UserRemoteDataSource
) : UserRepository {
    override suspend fun update(): List<Course> {
        return withContext(Dispatchers.IO) {
            val netCourses = remoteDataSource.getCourses()
            val newCourses = netCourses.map { course ->
                course.copy(
                    hasLike = localDataSource.getLikes()
                        .firstOrNull { it.uid == course.id }
                        ?.hasLike ?: course.hasLike
                )
            }
            return@withContext newCourses
        }
    }

    override suspend fun setFavorite(id: Int, hasLike: Boolean){
        localDataSource.insertAll(LikeState(id, hasLike))
    }
}