//package com.example.loginapp
//
//class ApiService {
//    package com.example.loginapp
//
//    import retrofit2.http.GET
//    import retrofit2.http.Query
//
//    interface ApiService {
//        @GET("api/Verify")
//        suspend fun verifyAgent(
//            @Query("mobileno") mobile: String
//        ): ApiResponse
//    }
//
//}
package com.example.loginapp

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api/Verify")
    suspend fun verifyAgent(
        @Query("mobileno") mobile: String
    ): ApiResponse
}
