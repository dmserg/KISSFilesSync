package com.dmserg.filessync.drive

import com.squareup.moshi.Json
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

interface GoogleDriveService {
    @GET("files")
    suspend fun listFiles(
        @Header("Authorization") authHeader: String,
        @Query("q") query: String? = null, // e.g. "mimeType='application/vnd.google-apps.folder'"
        @Query("spaces") spaces: String = "drive",
        @Query("fields") fields: String = "files(id,name,mimeType,parents)"
    ): FileListResponse
}

data class FileListResponse(
    @Json(name = "files") val files: List<DriveFile>
)

data class DriveFile(
    val id: String,
    val name: String,
    @Json(name = "mimeType") val mimeType: String,
    val parents: List<String>?
)
