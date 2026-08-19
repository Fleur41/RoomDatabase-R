package com.sam.roomdatabase_r.day1_room

import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlin.time.Instant

@Entity
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val username: String,
    val email: String,
    @ColumnInfo(name = "full_name")
    val fullName: String,
    @Embedded(prefix = "address_")
    val address: Address,
    val createdAt: Instant
)

data class Address(
    val city: String
)

//@Entity
//data class Order(
//    val orderId: String
//)