package com.venkat.myapplication.utils

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitUtil {

    val BASE_URL = "http://api.weatherapi.com/v1/"

    val retrofitInstance = Retrofit.Builder().baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: LocationApi by lazy {
        retrofitInstance.create(LocationApi::class.java)
    }
}


