package com.thedone.foodapp.room

import androidx.room.Dao
import androidx.room.Query
import com.thedone.foodapp.entity.Yemekler


@Dao
interface YemeklerDao {
    @Query("SELECT * FROM yemekler")
    suspend fun tumYemekler(): List<Yemekler>


}