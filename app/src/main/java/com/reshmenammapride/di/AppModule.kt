package com.reshmenammapride.di

import android.content.Context
import androidx.room.Room
import com.reshmenammapride.data.local.ReshmeDatabase
import com.reshmenammapride.data.local.dao.ReshmeDao
import com.reshmenammapride.data.repository.ReshmeRepositoryImpl
import com.reshmenammapride.domain.repository.ReshmeRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ReshmeDatabase {
        return Room.databaseBuilder(
            context,
            ReshmeDatabase::class.java,
            "reshme_db"
        ).build()
    }

    @Provides
    fun provideReshmeDao(database: ReshmeDatabase): ReshmeDao {
        return database.reshmeDao()
    }

    @Provides
    @Singleton
    fun provideRepository(dao: ReshmeDao): ReshmeRepository {
        return ReshmeRepositoryImpl(dao)
    }
}
