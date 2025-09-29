package com.sanazi.data.net

import com.sanazi.domain.model.Course

interface UserRemoteDataSource {
    suspend fun getCourses(): List<Course>
}