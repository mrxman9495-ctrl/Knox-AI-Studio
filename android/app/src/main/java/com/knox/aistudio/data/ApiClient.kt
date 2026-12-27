package com.knox.aistudio.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

// Emulator: http://10.0.2.2:8000/
// Physical phone: use your computer's LAN IP, e.g. http://192.168.1.10:8000/
private const val BASE_URL = "http://10.0.2.2:8000/"

data class GenerateRequest(
    val prompt: String,
    val duration_seconds: Int = 5,
    val aspect_ratio: String = "16:9",
    val image_url: String? = null
)
data class GenerationJob(
    val id: String,
    val status: String,
    val prompt: String,
    val provider: String? = null,
    val result_url: String? = null,
    val message: String? = null
)

interface KnoxApi {
    @POST("v1/generations")
    suspend fun createGeneration(@Body request: GenerateRequest): GenerationJob

    @GET("v1/generations/{id}")
    suspend fun getGeneration(@Path("id") id: String): GenerationJob
}

object ApiClient {
    val api: KnoxApi by lazy {
        Retrofit.Builder().baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build().create(KnoxApi::class.java)
    }
}
