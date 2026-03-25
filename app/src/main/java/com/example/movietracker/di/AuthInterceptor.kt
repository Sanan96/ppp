package com.example.movietracker.di

import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        var request = chain.request()
        val builder = request.newBuilder()
            .addHeader(
                "Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI0MWMwMTE1NzI1YmRjM2NjZTEzOTU0NWVkODU5ZDYxOCIsIm5iZiI6MTc2MjgwMTk5My4xNjcsInN1YiI6IjY5MTIzOTQ5YTc3MGZmMzhjNWMwNjM3NiIsInNjb3BlcyI6WyJhcGlfcmVhZCJdLCJ2ZXJzaW9uIjoxfQ.GDidIWHnNGmDUIkGlrH4gUzTRVrzNQxXPoYCFHi1HSY"
                )
            .addHeader( "accept", "application/json")
        request = builder.build()
        return chain.proceed(request)
    }
}
