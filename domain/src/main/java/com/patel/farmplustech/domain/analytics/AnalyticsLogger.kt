package com.patel.farmplustech.domain.analytics

/**
 * A generic interface for logging analytics events.
 * This abstracts away specific implementations like Firebase Analytics or Mixpanel.
 */
interface AnalyticsLogger {
    fun logEvent(eventName: String, params: Map<String, Any> = emptyMap())
    fun setUserProperty(propertyName: String, value: String)
    fun setUserId(userId: String?)
}
