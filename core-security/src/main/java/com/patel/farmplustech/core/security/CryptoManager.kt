package com.patel.farmplustech.core.security

import android.security.keystore.KeyGenParameterSpec
import android.security.keystore.KeyProperties
import java.security.KeyStore
import javax.crypto.KeyGenerator
import javax.crypto.SecretKey
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Manages cryptographic keys securely using the Android Keystore system.
 */
@Singleton
class CryptoManager @Inject constructor() {
    private val keyStore = KeyStore.getInstance(ANDROID_KEYSTORE).apply {
        load(null)
    }

    /**
     * Gets an existing database encryption key or generates a new one securely.
     * The key never leaves the secure hardware boundary.
     */
    fun getOrCreateDatabaseKey(): ByteArray {
        val existingKey = keyStore.getKey(DB_KEY_ALIAS, null) as? SecretKey
        val secretKey = existingKey ?: createDatabaseKey()
        return secretKey.encoded
    }

    private fun createDatabaseKey(): SecretKey {
        val keyGenerator = KeyGenerator.getInstance(
            KeyProperties.KEY_ALGORITHM_AES,
            ANDROID_KEYSTORE
        )
        val keyGenParameterSpec = KeyGenParameterSpec.Builder(
            DB_KEY_ALIAS,
            KeyProperties.PURPOSE_ENCRYPT or KeyProperties.PURPOSE_DECRYPT
        )
            .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
            .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
            .setKeySize(KEY_SIZE_BITS)
            .build()

        keyGenerator.init(keyGenParameterSpec)
        return keyGenerator.generateKey()
    }

    companion object {
        private const val ANDROID_KEYSTORE = "AndroidKeyStore"
        private const val DB_KEY_ALIAS = "farmplustech_db_master_key"
        private const val KEY_SIZE_BITS = 256
    }
}
