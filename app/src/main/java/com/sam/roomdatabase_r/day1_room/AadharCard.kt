package com.sam.roomdatabase_r.day1_room

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class AadharCard(
    @PrimaryKey
//    val id: Long = 0,
    val id: String,
    val userId: Long,
)
