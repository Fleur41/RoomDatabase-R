package com.sam.roomdatabase_r.day1_room

import androidx.room.Embedded
import androidx.room.Relation

data class UserAndAadharCard(
    @Embedded
    val user: User,
    @Relation(
        parentColumn = "id",
        entityColumn = "userId"
    )
    val aadharCard: AadharCard?
)
