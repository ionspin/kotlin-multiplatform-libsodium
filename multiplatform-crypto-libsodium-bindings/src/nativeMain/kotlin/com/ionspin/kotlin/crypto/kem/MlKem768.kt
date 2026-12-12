package com.ionspin.kotlin.crypto.kem

import com.ionspin.kotlin.crypto.GeneralLibsodiumException.Companion.ensureLibsodiumSuccess
import com.ionspin.kotlin.crypto.util.toPtr
import kotlinx.cinterop.pin
import libsodium.crypto_kem_mlkem768_keypair
import libsodium.crypto_kem_mlkem768_seed_keypair
import libsodium.crypto_kem_mlkem768_enc
import libsodium.crypto_kem_mlkem768_enc_deterministic
import libsodium.crypto_kem_mlkem768_dec


actual object MlKem768 {
    actual fun keypair() : MlKem768KeyPair {
        val publicKey = UByteArray(crypto_kem_mlkem768_PUBLICKEYBYTES)
        val secretKey = UByteArray(crypto_kem_mlkem768_SECRETKEYBYTES)

        val publicKeyPinned = publicKey.pin()
        val secretKeyPinned = secretKey.pin()

        try {
            crypto_kem_mlkem768_keypair(
                publicKeyPinned.toPtr(),
                secretKeyPinned.toPtr()
            ).ensureLibsodiumSuccess()
        } finally {
            publicKeyPinned.unpin()
            secretKeyPinned.unpin()
        }

        return MlKem768KeyPair(publicKey, secretKey)
    }

    actual fun seedKeypair(seed: UByteArray) : MlKem768KeyPair {
        val publicKey = UByteArray(crypto_kem_mlkem768_PUBLICKEYBYTES)
        val secretKey = UByteArray(crypto_kem_mlkem768_SECRETKEYBYTES)

        val publicKeyPinned = publicKey.pin()
        val secretKeyPinned = secretKey.pin()
        val seedPinned = seed.pin()

        try {
            crypto_kem_mlkem768_seed_keypair(
                publicKeyPinned.toPtr(),
                secretKeyPinned.toPtr(),
                seedPinned.toPtr()
            ).ensureLibsodiumSuccess()
        } finally {
            publicKeyPinned.unpin()
            secretKeyPinned.unpin()
            seedPinned.unpin()
        }

        return MlKem768KeyPair(publicKey, secretKey)
    }

    actual fun encapsulate(publicKey : UByteArray) : MlKem768Encapsulation {
        val ciphertext = UByteArray(crypto_kem_mlkem768_CIPHERTEXTBYTES)
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        val ciphertextPinned = ciphertext.pin()
        val sharedSecretPinned = sharedSecret.pin()
        val publicKeyPinned = publicKey.pin()

        try {
            crypto_kem_mlkem768_enc(
                ciphertextPinned.toPtr(),
                sharedSecretPinned.toPtr(),
                publicKeyPinned.toPtr()
            ).ensureLibsodiumSuccess()
        } finally {
            ciphertextPinned.unpin()
            sharedSecretPinned.unpin()
            publicKeyPinned.unpin()
        }

        return MlKem768Encapsulation(ciphertext, sharedSecret)
    }

    actual fun encapsulateDeterministic(publicKey : UByteArray, seed : UByteArray) : MlKem768Encapsulation {
        val ciphertext = UByteArray(crypto_kem_mlkem768_CIPHERTEXTBYTES)
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        val ciphertextPinned = ciphertext.pin()
        val sharedSecretPinned = sharedSecret.pin()
        val publicKeyPinned = publicKey.pin()
        val seedPinned = seed.pin()

        try {
            crypto_kem_mlkem768_enc_deterministic(
                ciphertextPinned.toPtr(),
                sharedSecretPinned.toPtr(),
                publicKeyPinned.toPtr(),
                seedPinned.toPtr()
            ).ensureLibsodiumSuccess()
        } finally {
            ciphertextPinned.unpin()
            sharedSecretPinned.unpin()
            publicKeyPinned.unpin()
            seedPinned.unpin()
        }

        return MlKem768Encapsulation(ciphertext, sharedSecret)

    }

    actual fun decapsulate(ciphertext : UByteArray, secretKey : UByteArray) : UByteArray {
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        val sharedSecretPinned = sharedSecret.pin()
        val ciphertextPinned = ciphertext.pin()
        val secretKeyPinned = secretKey.pin()

        try {
            crypto_kem_mlkem768_dec(
                sharedSecretPinned.toPtr(),
                ciphertextPinned.toPtr(),
                secretKeyPinned.toPtr()
            ).ensureLibsodiumSuccess()
        } finally {
            sharedSecretPinned.unpin()
            ciphertextPinned.unpin()
            secretKeyPinned.unpin()
        }

        return sharedSecret
    }

}
