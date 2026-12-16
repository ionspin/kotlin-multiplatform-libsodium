package com.ionspin.kotlin.crypto.kem

import com.ionspin.kotlin.crypto.GeneralLibsodiumException.Companion.ensureLibsodiumSuccess
import com.ionspin.kotlin.crypto.util.toPtr
import kotlinx.cinterop.usePinned
import libsodium.crypto_kem_mlkem768_keypair
import libsodium.crypto_kem_mlkem768_seed_keypair
import libsodium.crypto_kem_mlkem768_enc
import libsodium.crypto_kem_mlkem768_enc_deterministic
import libsodium.crypto_kem_mlkem768_dec


actual object MlKem768 {
    actual fun keypair() : MlKem768KeyPair {
        val publicKey = UByteArray(crypto_kem_mlkem768_PUBLICKEYBYTES)
        val secretKey = UByteArray(crypto_kem_mlkem768_SECRETKEYBYTES)

        publicKey.usePinned { publicKeyPinned ->
            secretKey.usePinned { secretKeyPinned ->
                crypto_kem_mlkem768_keypair(
                    publicKeyPinned.toPtr(),
                    secretKeyPinned.toPtr()
                ).ensureLibsodiumSuccess()
            }
        }

        return MlKem768KeyPair(publicKey, secretKey)
    }

    actual fun seedKeypair(seed: UByteArray) : MlKem768KeyPair {
        val publicKey = UByteArray(crypto_kem_mlkem768_PUBLICKEYBYTES)
        val secretKey = UByteArray(crypto_kem_mlkem768_SECRETKEYBYTES)

        publicKey.usePinned { publicKeyPinned ->
            secretKey.usePinned { secretKeyPinned ->
                seed.usePinned { seedPinned ->
                    crypto_kem_mlkem768_seed_keypair(
                        publicKeyPinned.toPtr(),
                        secretKeyPinned.toPtr(),
                        seedPinned.toPtr()
                    ).ensureLibsodiumSuccess()
                }
            }
        }

        return MlKem768KeyPair(publicKey, secretKey)
    }

    actual fun encapsulate(publicKey : UByteArray) : MlKem768Encapsulation {
        val ciphertext = UByteArray(crypto_kem_mlkem768_CIPHERTEXTBYTES)
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        ciphertext.usePinned { ciphertextPinned ->
            sharedSecret.usePinned { sharedSecretPinned ->
                publicKey.usePinned { publicKeyPinned ->
                    crypto_kem_mlkem768_enc(
                        ciphertextPinned.toPtr(),
                        sharedSecretPinned.toPtr(),
                        publicKeyPinned.toPtr()
                    ).ensureLibsodiumSuccess()
                }
            }
        }

        return MlKem768Encapsulation(ciphertext, sharedSecret)
    }

    actual fun encapsulateDeterministic(publicKey : UByteArray, seed : UByteArray) : MlKem768Encapsulation {
        val ciphertext = UByteArray(crypto_kem_mlkem768_CIPHERTEXTBYTES)
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        ciphertext.usePinned { ciphertextPinned ->
            sharedSecret.usePinned { sharedSecretPinned ->
                publicKey.usePinned { publicKeyPinned ->
                    seed.usePinned { seedPinned ->
                        crypto_kem_mlkem768_enc_deterministic(
                            ciphertextPinned.toPtr(),
                            sharedSecretPinned.toPtr(),
                            publicKeyPinned.toPtr(),
                            seedPinned.toPtr()
                        ).ensureLibsodiumSuccess()
                    }
                }
            }
        }

        return MlKem768Encapsulation(ciphertext, sharedSecret)

    }

    actual fun decapsulate(ciphertext : UByteArray, secretKey : UByteArray) : UByteArray {
        val sharedSecret = UByteArray(crypto_kem_mlkem768_SHAREDSECRETBYTES)

        sharedSecret.usePinned { sharedSecretPinned ->
            ciphertext.usePinned { ciphertextPinned ->
                secretKey.usePinned { secretKeyPinned ->
                    crypto_kem_mlkem768_dec(
                        sharedSecretPinned.toPtr(),
                        ciphertextPinned.toPtr(),
                        secretKeyPinned.toPtr()
                    ).ensureLibsodiumSuccess()
                }
            }
        }

        return sharedSecret
    }

}
