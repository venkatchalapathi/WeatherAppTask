package com.venkat.myapplication.utils

import com.venkat.myapplication.model.LocationResponse
import retrofit2.http.GET
import retrofit2.http.Query
import javax.annotation.processing.Generated

interface LocationApi {

    @GET("current.json")
    suspend fun getLocationData(@Query("key") key: String,
                                @Query("q") query: String): LocationResponse

}