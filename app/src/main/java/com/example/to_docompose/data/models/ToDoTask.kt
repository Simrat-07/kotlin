package com.example.to_docompose.data.models

import androidx.room.Entity
import com.example.to_docompose.util.Constants.DATABASE_TABLE
import androidx.room.PrimaryKey


@Entity(tableName = DATABASE_TABLE)
data class ToDoTask (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val priority: Priority = TODO(),
)