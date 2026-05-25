package com.patel.farmplustech.domain.repository

/**
 * Interface for securely managing authentication tokens.
 * Placed in the domain layer to enforce clean architecture.
 */
interface TokenRepository {
    fun saveAccessToken(token: String)
    fun getAccessToken(): String?
    fun saveRefreshToken(token: String)
    fun getRefreshToken(): String?
    fun clearTokens()
}
