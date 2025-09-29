package com.sanazi.data.database

interface UserLocalDataSource{
    suspend fun getLikes(): List<LikeState>
    suspend fun insertAll(vararg likeStates: LikeState)
}