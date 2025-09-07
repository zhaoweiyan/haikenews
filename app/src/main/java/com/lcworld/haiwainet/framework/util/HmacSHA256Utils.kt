package com.lcworld.haiwainet.framework.util

import java.security.InvalidKeyException
import java.security.NoSuchAlgorithmException
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec

class HmacSHA256Utils {
    companion object {

        fun hmacSHA256Data(originValue: String): String? {
            val SECRET_KEY = "hww-advert-123"

            try {
                // 创建 HmacSHA256 算法的 Mac 实例
                val mac = Mac.getInstance("HmacSHA256")

                // 初始化密钥
                val secretKeySpec = SecretKeySpec(SECRET_KEY.toByteArray(), "HmacSHA256")
                mac.init(secretKeySpec)

                // 计算签名
                val signatureBytes = mac.doFinal(originValue.toByteArray())

                // 将字节数组转换为十六进制字符串
                val hexString = StringBuilder()
                for (b in signatureBytes) {
                    val hex = Integer.toHexString(0xff and b.toInt())
                    if (hex.length == 1) {
                        hexString.append('0')
                    }
                    hexString.append(hex)
                }
                return hexString.toString()
            } catch (e: NoSuchAlgorithmException) {
                e.printStackTrace()
            } catch (e: InvalidKeyException) {
                e.printStackTrace()
            }
            return null
        }
    }


}