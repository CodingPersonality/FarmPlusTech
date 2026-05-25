package com.patel.farmplustech.domain.connectivity

import kotlinx.coroutines.flow.Flow

enum class NetworkStatus {
    Available, Unavailable, Losing, Lost
}

/**
 * Interface representing network connectivity observation.
 * This belongs in the domain layer so use-cases can observe network state
 * without depending on Android-specific implementations.
 */
interface ConnectivityObserver {
    fun observe(): Flow<NetworkStatus>
    fun isOnline(): Boolean
}
