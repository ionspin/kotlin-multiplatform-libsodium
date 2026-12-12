package com.ionspin.kotlin.crypto.kem

import com.ionspin.kotlin.crypto.GeneralLibsodiumException.Companion.ensureLibsodiumSuccess
import com.ionspin.kotlin.crypto.LibsodiumInitializer.sodiumJna

actual object MlKem768 {
    actual fun keypair() : MlKem768KeyPair {
        val publicKey = UByteArray(crypto_kem_mlkem768_PUBLICKEYBYTES)
        val secretKey = UByteArray(crypto_kem_mlkem768_SECRETKEYBYTES)
        sodiumJna.crypto_kem_mlkem768_keypair(
            publicKey.asByteArray(),
            secretKey.asByteArray()
        ).ensureLibsodiumSuccess()

        return MlKem768KeyPair(publicKey, secretKey)
    }

    actual fun seedKeypair(seed: UByteArray) : MlKem768KeyPair {
        val publicKey = UByteArray(crypto_kem_mlkem768_PUBLICKEYBYTES)
        val secretKey = UByteArray(crypto_kem_mlkem768_SECRETKEYBYTES)
        sodiumJna.crypto_kem_mlkem768_seed_keypair(
            publicKey.asByteArray(),
            secretKey.asByteArray(),
            seed.asByteArray()
        ).ensureLibsodiumSuccess()

        return MlKem768KeyPair(publicKey, secretKey)
    }

    actual fun encapsulate(publicKey : UByteArray) : MlKem768Encapsulation {
        val ciphertext = UByteArray(crypto_kem_mlkem768_CIPHERTEXTBYTES)
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        sodiumJna.crypto_kem_mlkem768_enc(
            ciphertext.asByteArray(),
            sharedSecret.asByteArray(),
            publicKey.asByteArray()
        ).ensureLibsodiumSuccess()

        return MlKem768Encapsulation(ciphertext, sharedSecret)
    }

    actual fun encapsulateDeterministic(publicKey : UByteArray, seed : UByteArray) : MlKem768Encapsulation {
        val ciphertext = UByteArray(crypto_kem_mlkem768_CIPHERTEXTBYTES)
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        sodiumJna.crypto_kem_mlkem768_enc_deterministic(
            ciphertext.asByteArray(),
            sharedSecret.asByteArray(),
            publicKey.asByteArray(),
            seed.asByteArray()
        ).ensureLibsodiumSuccess()

        return MlKem768Encapsulation(ciphertext, sharedSecret)

    }

    actual fun decapsulate(ciphertext : UByteArray, secretKey : UByteArray) : UByteArray {
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        sodiumJna.crypto_kem_mlkem768_dec(
            sharedSecret.asByteArray(),
            ciphertext.asByteArray(),
            secretKey.asByteArray()
        ).ensureLibsodiumSuccess()

        return sharedSecret
    }

}
