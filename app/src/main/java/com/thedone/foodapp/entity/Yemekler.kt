package com.thedone.foodapp.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.Expose
import org.jetbrains.annotations.NotNull
import com.google.gson.annotations.SerializedName


@Entity(tableName = "yemekler")
data class Yemekler(

    @PrimaryKey @SerializedName("yemek_id") @Expose var yemek_id: Int,
    @SerializedName("yemek_adi") @Expose var yemek_adi: String,
    @SerializedName("yemek_resim_adi") @Expose var yemek_resim_adi: String,
    @SerializedName("yemek_fiyat") @Expose var yemek_fiyat: Int,
) {}