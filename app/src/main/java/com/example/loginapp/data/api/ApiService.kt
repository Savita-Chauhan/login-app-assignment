package com.example.loginapp.data.api

import com.example.loginapp.model.VerifyResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("Verify")
    suspend fun verifyAgent(
        @Query("mobileno") mobile: String
    ): VerifyResponse

}
