package com.venkat.myapplication.model

import com.venkat.myapplication.utils.RetrofitUtil

class LocationRepository {

    val retrofitUtil = RetrofitUtil.api

    val apiKey = "520916eb3f46442ca1c12926221402"

    suspend fun getLocation(): Result<LocationResponse> {
        return  try{
            val response = retrofitUtil.getLocationData(apiKey,"Visakhapatnam")
            Result.success(response)
        }catch (e:Exception){
            Result.failure(e)
        }
    }

}