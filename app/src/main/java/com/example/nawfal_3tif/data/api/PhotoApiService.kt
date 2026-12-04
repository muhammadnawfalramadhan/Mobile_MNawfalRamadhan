package com.example.nawfal_3tif.data.api

import com.example.nawfal_3tif.data.model.PhotoModel
import retrofit2.http.GET
import retrofit2.http.Query

interface PhotoApiService {
    @GET("list")
    suspend fun getPhotos(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 30
    ): List<PhotoModel>
}
