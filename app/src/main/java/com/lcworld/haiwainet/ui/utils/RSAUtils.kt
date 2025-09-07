package com.lcworld.haiwainet.ui.utils

import android.util.Base64
import java.security.KeyFactory
import java.security.interfaces.RSAPublicKey
import java.security.spec.X509EncodedKeySpec
import javax.crypto.Cipher

class RSAUtils {

    companion object {
    fun rsaEncode(str: String): String? {
        val publicKey ="MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCjpAnoi6TqnZ+Vt7WUF3A6z0VuHW92xokcOgqL\n" +
                "jf9W23kCu4Z++Zoo8M6RsNw5xzwQHY1UCfLmjv8wI22qpBJ1agb3BAO6V5kKgfv2p+pMrpDFweVH\n" +
                "TSz7iKOCP6t1UV5qVXzAknm5tzneermHpzm6OyxpWyQB+UQWSoDB+7F6swIDAQAB"
            var outStr = ""
        try {
            // base64编码的公钥
            val decoded: ByteArray = Base64.decode(publicKey, Base64.DEFAULT)
            val pubKey = KeyFactory.getInstance("RSA")
                .generatePublic(X509EncodedKeySpec(decoded)) as RSAPublicKey
            // RSA加密
            val cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding")
            cipher.init(Cipher.ENCRYPT_MODE, pubKey)
            outStr = Base64.encodeToString(
                cipher.doFinal(str.toByteArray(charset("UTF-8"))),
                Base64.DEFAULT
            )
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return outStr
    }
    }


}