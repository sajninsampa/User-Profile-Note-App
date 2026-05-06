package com.example.skincarenote

import android.R
import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "notes")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id :Int =0,
    val name: String,
    val address: String,
    val phone:String,
    val email: String
)
