package com.dmserg.filessync.drive

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object GoogleDriveApi {
    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://www.googleapis.com/drive/v3/")
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
    }

    val service: GoogleDriveService by lazy {
        retrofit.create(GoogleDriveService::class.java)
    }
}
