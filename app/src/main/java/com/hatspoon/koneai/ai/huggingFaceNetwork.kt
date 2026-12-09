package com.hatspoon.koneai.ai

import com.google.gson.annotations.SerializedName
import okhttp3.ResponseBody
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Streaming

data class TokenResponse(
    @SerializedName("access_token") val accessToken: String
)
interface netwrok_reqesuts_hugging_face {
    @FormUrlEncoded
    @POST("oauth/token")
    suspend fun getToken(
        @Field("grant_type") grantType: String = "authorization_code",
        @Field("code") code: String,
        @Field("client_id") clientId: String,
        @Field("redirect_uri") redirectUri: String,
        @Field("code_verifier") codeVerifier: String
    ): TokenResponse

    @Streaming
    @GET("litert-community/Gemma3-1B-IT/resolve/main/{file}")
    suspend fun download_on_device_ai_model(
        @Header("Authorization") auth: String,
        @Path("file") file: String
    ): ResponseBody
}

val network_object = Retrofit.Builder()
    .baseUrl("https://huggingface.co/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()
    .create(netwrok_reqesuts_hugging_face::class.java)


