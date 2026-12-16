package com.ionspin.kotlin.crypto.kem

const val crypto_kem_mlkem768_PUBLICKEYBYTES = 1184
const val crypto_kem_mlkem768_SECRETKEYBYTES = 2400
const val crypto_kem_mlkem768_CIPHERTEXTBYTES = 1088
const val crypto_kem_mlkem768_SHAREDSECRETBYTES = 32
const val crypto_kem_mlkem768_SEEDBYTES = 64

data class MlKem768KeyPair(val publicKey : UByteArray, val secretKey : UByteArray)
data class MlKem768Encapsulation(val ciphertext : UByteArray, val sharedSecret : UByteArray)

expect object MlKem768 {
    fun keypair() : MlKem768KeyPair
    fun seedKeypair(seed: UByteArray) : MlKem768KeyPair
    fun encapsulate(publicKey : UByteArray) : MlKem768Encapsulation
    fun encapsulateDeterministic(publicKey : UByteArray, seed : UByteArray) : MlKem768Encapsulation
    fun decapsulate(ciphertext : UByteArray, secretKey : UByteArray) : UByteArray
}

