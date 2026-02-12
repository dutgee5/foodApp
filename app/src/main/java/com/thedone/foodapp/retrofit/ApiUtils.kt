package com.thedone.foodapp.retrofit


//baseUrl
class ApiUtils {
    companion object {
        val BASE_URL = "http://kasimadalan.pe.hu/"

        fun getYemeklerDaoInterface(): YemeklerDaoInterface {
            return RetrefitClient.getClient(BASE_URL).create(YemeklerDaoInterface::class.java)

        }
    }
}