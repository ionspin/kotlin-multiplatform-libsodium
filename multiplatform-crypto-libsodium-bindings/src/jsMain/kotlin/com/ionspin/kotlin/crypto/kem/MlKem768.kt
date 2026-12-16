package com.ionspin.kotlin.crypto.kem

import com.ionspin.kotlin.crypto.getSodium
import ext.libsodium.com.ionspin.kotlin.crypto.toUByteArray
import ext.libsodium.com.ionspin.kotlin.crypto.toUInt8Array
import org.khronos.webgl.Uint8Array

actual object MlKem768 {
    actual fun keypair() : MlKem768KeyPair {

        val result = getSodium().crypto_kem_mlkem768_keypair()

        return MlKem768KeyPair((result.publicKey as Uint8Array).toUByteArray(),
                               (result.privateKey as Uint8Array).toUByteArray())
    }

    actual fun seedKeypair(seed: UByteArray) : MlKem768KeyPair {

        val result = getSodium().crypto_kem_mlkem768_seed_keypair(
            seed.toUInt8Array()
        )

        return MlKem768KeyPair((result.publicKey as Uint8Array).toUByteArray(),
                               (result.privateKey as Uint8Array).toUByteArray())
    }

    actual fun encapsulate(publicKey : UByteArray) : MlKem768Encapsulation {

        val result = getSodium().crypto_kem_mlkem768_enc(
            publicKey.toUInt8Array()
        )

        return MlKem768Encapsulation((result.ciphertext as Uint8Array).toUByteArray(),
                                     (result.sharedSecret as Uint8Array).toUByteArray())
    }

    actual fun encapsulateDeterministic(publicKey : UByteArray, seed : UByteArray) : MlKem768Encapsulation {

        val result = getSodium().crypto_kem_mlkem768_enc_deterministic(
            publicKey.toUInt8Array(),
            seed.toUInt8Array()
        )

        return MlKem768Encapsulation((result.ciphertext as Uint8Array).toUByteArray(),
                                     (result.sharedSecret as Uint8Array).toUByteArray())

    }

    actual fun decapsulate(ciphertext : UByteArray, secretKey : UByteArray) : UByteArray {

        val result = getSodium().crypto_kem_mlkem768_dec(
            ciphertext.toUInt8Array(),
            secretKey.toUInt8Array()
        )

        return (result as Uint8Array).toUByteArray()
    }

}
