package com.patel.farmplustech.core.network

import okhttp3.Interceptor
import okhttp3.Response

import com.patel.farmplustech.core.datastore.TokenManager
import javax.inject.Inject

/**
 * Intercepts all outgoing network requests and attaches the authorization bearer token.
 */
class AuthInterceptor @Inject constructor(
    private val tokenManager: TokenManager
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val token = tokenManager.getAccessToken()

        val requestBuilder = chain.request().newBuilder()

        // Only attach token if it exists and request doesn't already have one
        if (!token.isNullOrBlank() && chain.request().header("Authorization") == null) {
            requestBuilder.addHeader("Authorization", "Bearer $token")
        }

        return chain.proceed(requestBuilder.build())
    }
}
