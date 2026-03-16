package com.sitidom.app.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meters")
data class Meter(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val type: String,
    val value: Double,
    val date: Long,
    val previousValue: Double = 0.0
)