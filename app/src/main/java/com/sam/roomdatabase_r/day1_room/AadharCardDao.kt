package com.sam.roomdatabase_r.day1_room

import androidx.room.Dao
import androidx.room.Upsert

@Dao
interface AadharCardDao {
    @Upsert
    suspend fun upsertAadharCard(aadharCard: AadharCard)
}