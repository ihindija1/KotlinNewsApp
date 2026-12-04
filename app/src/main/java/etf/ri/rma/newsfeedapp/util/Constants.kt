package etf.ri.rma.newsfeedapp.util

import etf.ri.rma.newsfeedapp.BuildConfig

class Constants {
    companion object {
        const val BASE_URL = "https://api.thenewsapi.com"
        val API_KEY = BuildConfig.NEWS_API_KEY
        val IMAGGA_API_KEY = BuildConfig.IMAGGA_API_KEY
        val IMAGGA_API_SECRET = BuildConfig.IMAGGA_API_SECRET
    }
}
