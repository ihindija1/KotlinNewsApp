package etf.ri.rma.newsfeedapp.data.network

import etf.ri.rma.newsfeedapp.BuildConfig
import etf.ri.rma.newsfeedapp.data.ImaggaRetrofitInstance
import etf.ri.rma.newsfeedapp.data.network.api.ImagaApiService
import etf.ri.rma.newsfeedapp.data.network.exception.InvalidImageURLException
import etf.ri.rma.newsfeedapp.dto.ImaggaResponse

class ImagaDAO(private var apiService: ImagaApiService = ImaggaRetrofitInstance.api) {

    // Keš za tagove slika
    private val tagCache = mutableMapOf<String, List<String>>()

    // Validacija URL-a
    private fun isValidUrl(url: String): Boolean =
        url.startsWith("http://") || url.startsWith("https://")

    suspend fun getTags(imageUrl: String): List<String> {
        if (BuildConfig.PORTFOLIO_DEMO) return emptyList()
        if (!isValidUrl(imageUrl)) throw InvalidImageURLException()

        // Ako su tagovi već dohvaćeni, koristi ih iz keša
        return tagCache.getOrPut(imageUrl) {
            val response: ImaggaResponse = apiService.getTags(imageUrl)
            response.result?.tags?.map { it.tag.en } ?: emptyList()
        }
    }

    fun setApiService(api: ImagaApiService) {
        this.apiService = api
    }
}
