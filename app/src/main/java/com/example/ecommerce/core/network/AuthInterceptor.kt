package com.example.ecommerce.core.network

import com.example.ecommerce.core.utils.Constants
import javax.inject.Inject
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor @Inject constructor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .addHeader("token", Constants.TEMP_TOKEN)
            .build()
        return chain.proceed(request)
    }
}