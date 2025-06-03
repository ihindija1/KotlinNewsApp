package etf.ri.rma.newsfeedapp.data.network.api

import etf.ri.rma.newsfeedapp.dto.ImaggaResponse
import etf.ri.rma.newsfeedapp.dto.NewsResponse

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApiService {
    @GET("/v1/news/top")
    suspend fun getTopStoriesByCategory(
        @Query("categories") category: String,
        @Query("country") countryCode: String = "us",
        @Query("page") pageNumber: Int = 1,
        @Query("api_token") apiToken: String = etf.ri.rma.newsfeedapp.util.Constants.API_KEY
    ): Response<NewsResponse>

    @GET("/v1/news/all")
    suspend fun getAllStories(
        @Query("q") searchQuery: String,
        @Query("page") pageNumber: Int = 1,
        @Query("api_token") apiToken: String = etf.ri.rma.newsfeedapp.util.Constants.API_KEY
    ): Response<NewsResponse>

    @GET("/v1/news/similar")
    suspend fun getSimilarStories(
        @Query("uuid") uuid: String,
        @Query("api_token") apiToken: String =etf.ri.rma.newsfeedapp.util.Constants.API_KEY
    ): Response<NewsResponse>

    @GET("tags")
    suspend fun getTags(
        @Query("image_url") imageUrl: String
    ): ImaggaResponse
}