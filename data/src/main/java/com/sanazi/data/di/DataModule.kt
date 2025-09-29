package com.sanazi.data.di

import android.content.Context
import com.sanazi.data.database.DatabaseBuilder
import com.sanazi.data.database.LikeRoomDatabase
import com.sanazi.data.database.UserLocalDataSource
import com.sanazi.data.database.UserLocalDataSourceImpl
import com.sanazi.data.net.UserRemoteDataSource
import com.sanazi.data.net.UserRemoteDataSourceImpl
import com.sanazi.data.repo.UserRepositoryImpl
import com.sanazi.domain.UserRepository
import dagger.Module
import dagger.Provides

@Module
class DataModule {

    @Provides
    fun provideDb(context: Context): LikeRoomDatabase =
        DatabaseBuilder.getInstance(context)

    @Provides
    fun provideLocal(db: LikeRoomDatabase): UserLocalDataSource = UserLocalDataSourceImpl(db)

    @Provides
    fun provideNet(): UserRemoteDataSource = UserRemoteDataSourceImpl()

    @Provides
    fun provideRepo(
        localDataSource: UserLocalDataSource,
        remoteDataSource: UserRemoteDataSource
    ): UserRepository = UserRepositoryImpl(
        localDataSource,
        remoteDataSource
    )
}