package etf.ri.rma.newsfeedapp.data

import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.util.Constants.Companion.IMAGGA_API_KEY
import etf.ri.rma.newsfeedapp.util.Constants.Companion.IMAGGA_API_SECRET

import okhttp3.Credentials
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ImaggaRetrofitInstance {
    private const val BASE_URL = "https://api.imagga.com/v2/"



    private val client = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val original = chain.request()
            val request = original.newBuilder()
                .header("Authorization", Credentials.basic(IMAGGA_API_KEY, IMAGGA_API_SECRET))
                .build()
            chain.proceed(request)
        }
        .build()

    val api: ImagaApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ImagaApiService::class.java)
    }
}