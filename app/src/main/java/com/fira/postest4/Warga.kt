package com.fira.postest4

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Warga(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "nama")
    val nama: String,

    @ColumnInfo(name = "nik")
    val nik: Int,

    @ColumnInfo(name = "kab")
    val kab: String,

    @ColumnInfo(name = "kec")
    val kec: String,

    @ColumnInfo(name = "desa")
    val desa: String,

    @ColumnInfo(name = "rt")
    val rt: Int,

    @ColumnInfo(name = "rw")
    val rw: Int,

    @ColumnInfo(name = "jk")
    val jk: String,

    @ColumnInfo(name = "status")
    val status: String
)
