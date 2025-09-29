package com.sanazi.domain

import com.sanazi.domain.model.Course

interface UserRepository{
    suspend fun update(): List<Course>
    suspend fun setFavorite(id: Int, hasLike: Boolean)
}