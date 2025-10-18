package com.example.movies_app.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

//object RetrofitBuilder {
//    val api: MoviesApiService by lazy {
//        Retrofit.Builder()
//            .baseUrl("https://s3-eu-west-1.amazonaws.com/")
//            .addConverterFactory(GsonConverterFactory.create())
//            .build()
//            .create(MoviesApiService::class.java)
//    }
//}