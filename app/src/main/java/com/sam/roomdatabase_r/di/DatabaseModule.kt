package com.sam.roomdatabase_r.di

import android.content.Context
import androidx.room.Room
import com.sam.roomdatabase_r.day1_room.AadharCardDao
import com.sam.roomdatabase_r.day1_room.UserDao
import com.sam.roomdatabase_r.day1_room.UserDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideRoomDatabase(@ApplicationContext context: Context): UserDatabase {
        return Room.databaseBuilder(
            context,
            UserDatabase::class.java,
            "user_database"
        ).build()
    }

    @Provides
    @Singleton
    fun provideUserDao(userDatabase: UserDatabase): UserDao {
        return userDatabase.userDao
    }

    @Provides
    @Singleton
    fun provideAadharCardDao(userDatabase: UserDatabase): AadharCardDao {
        return userDatabase.aadharCardDao
    }


}


