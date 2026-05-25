package com.patel.farmplustech.core.network

import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

import com.patel.farmplustech.core.datastore.TokenManager
import javax.inject.Inject

/**
 * Automatically invoked by OkHttp when a request fails with a 401 Unauthorized.
 * This class should attempt to refresh the JWT token and retry the request.
 */
class TokenAuthenticator @Inject constructor(
    private val tokenManager: TokenManager
) : Authenticator {
    @Suppress("ReturnCount", "MagicNumber")
    override fun authenticate(route: Route?, response: Response): Request? {
        // Prevent infinite loops if the refresh token call itself fails with 401
        if (response.request.header("Authorization") == null || responseCount(response) >= 3) {
            tokenManager.clearTokens() // Clear on complete failure
            return null // Give up, logout user
        }

        synchronized(this) {
            // NOTE: Call your refresh token API here synchronously using a separate Retrofit instance.
            // Example:
            // val newAccessToken = refreshApi.refresh(tokenManager.getRefreshToken())
            // tokenManager.saveAccessToken(newAccessToken)
            
            val newAccessToken: String? = null // Placeholder

            if (newAccessToken.isNullOrBlank()) {
                return null // Unable to refresh token
            }

            // Retry the original request with the new token
            return response.request.newBuilder()
                .header("Authorization", "Bearer $newAccessToken")
                .build()
        }
    }

    private fun responseCount(response: Response?): Int {
        var result = 1
        var currentResponse = response
        while (currentResponse?.priorResponse != null) {
            result++
            currentResponse = currentResponse.priorResponse
        }
        return result
    }
}
