package com.ionspin.kotlin.crypto.kem

import com.ionspin.kotlin.crypto.LibsodiumInitializer
import com.ionspin.kotlin.crypto.util.hexStringToUByteArray
import com.ionspin.kotlin.crypto.util.runTest
import com.ionspin.kotlin.crypto.util.toHexString
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class MlKem768Test {
    @Test
    fun testKEMRoundtrip() = runTest {
        LibsodiumInitializer.initializeWithCallback {

            val keyPair = MlKem768.keypair()
            val encapsulation = MlKem768.encapsulate(keyPair.publicKey)
            val sharedSecret = MlKem768.decapsulate(encapsulation.ciphertext, keyPair.secretKey)

            assertTrue(sharedSecret.contentEquals(encapsulation.sharedSecret))
        }

    }

    private fun testKatVector(d_hex: String, z_hex: String, pk_prefix_hex: String,  m_hex: String, ct_prefix_hex: String, ss_hex: String) {
        val d = d_hex.hexStringToUByteArray()
        val z = z_hex.hexStringToUByteArray()
        val m = m_hex.hexStringToUByteArray()
  
        val seed = d + z
        val keyPair = MlKem768.seedKeypair(seed)
        assertTrue(keyPair.publicKey.toHexString().startsWith(pk_prefix_hex))

        val enc = MlKem768.encapsulateDeterministic(keyPair.publicKey, m)
        assertTrue(enc.ciphertext.toHexString().startsWith(ct_prefix_hex))
        assertTrue(enc.sharedSecret.toHexString() == ss_hex)

        val dec = MlKem768.decapsulate(enc.ciphertext, keyPair.secretKey)
        assertTrue(dec.toHexString() == ss_hex)
    }

    @Test
    fun testKnownVectors() = runTest {

        val tv1_d =
        "7c9935a0b07694aa0c6d10e4db6b1add2fd81a25ccb148032dcd739936737f2d"
        val tv1_z =
        "b505d7cfad1b497499323c8686325e4792f267aafa3f87ca60d01cb54f29202a"
        val tv1_pk_prefix =
        "a8e651a1e685f22478a8954f007bc7711b930772c78f092e82878e3e937f3679"
        val tv1_m =
        "eb4a7c66ef4eba2ddb38c88d8bc706b1d639002198172a7b1942eca8f6c001ba"
        val tv1_ct_prefix =
        "3b835a5fa145387a0819c4daa1e65fbe2ba5400afcd640bbddbbe3585f24bedd"
        val tv1_ss =
        "ac865f839fef1bf3d528dd7504bed2f64b5502b0fa81d1c32763658e4aac5037"
  
        val tv2_d =
        "d60b93492a1d8c1c7ba6fc0b733137f3406cee8110a93f170e7a78658af326d9"
        val tv2_z =
        "588522d326e7f105f11c4e8d97e119e193af42dc28409f4f7572ada538b52c1f"
        val tv2_pk_prefix =
        "93c140f6c47b7e53b96f72bb18447d277cc021c144a0f7a35e30b57386a78ac9"
        val tv2_m =
        "46401015603c5e2174cb94ac742e836b516e2d570f15de0b9d0204d79ac64ba3"
        val tv2_ct_prefix =
        "4ddf4e2919943817ab3b4cb085daefe5fec774d83d96c2cee74149e25addd15f"
        val tv2_ss =
        "950492e940bfa86ac28183de02efc04017d1755106a854fbb2ac68174f705b41"
  

        LibsodiumInitializer.initializeWithCallback {
            testKatVector(tv1_d, tv1_z, tv1_pk_prefix, tv1_m, tv1_ct_prefix, tv1_ss)
            testKatVector(tv2_d, tv2_z, tv2_pk_prefix, tv2_m, tv2_ct_prefix, tv2_ss)
        }
    }

    @Test
    fun testKEMTampered() = runTest {
        LibsodiumInitializer.initializeWithCallback {

            val keyPair = MlKem768.keypair()
            val encapsulation = MlKem768.encapsulate(keyPair.publicKey)
            val tampered = encapsulation.ciphertext.copyOf()
            tampered[5] = tampered[5] xor 1U
            val sharedSecret = MlKem768.decapsulate(tampered, keyPair.secretKey)

            assertFalse(sharedSecret.contentEquals(encapsulation.sharedSecret))
        }

    }


}

