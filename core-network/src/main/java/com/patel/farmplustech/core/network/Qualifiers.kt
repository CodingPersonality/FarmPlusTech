package com.patel.farmplustech.core.network

import javax.inject.Qualifier

/**
 * Qualifier for the main API OkHttpClient.
 * Use this to distinguish between multiple OkHttpClient instances (e.g., Main, Auth, Logging).
 */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainOkHttp

/**
 * Qualifier for the main API Retrofit instance.
 * Use this to distinguish between multiple Retrofit instances connecting to different base URLs.
 */
@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MainRetrofit
