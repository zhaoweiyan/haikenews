package com.lcworld.haiwainet.framework.util;


import java.net.URLEncoder;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class DES {

    public static void main(String[] args) throws Exception {
        String password = "123456";
//        String message = "hello world";
        // 1.后台打印原密码
        System.out.println("######################################## 原数据：" + password);

        String encryptedMsg = desEncode(password);
        // 2.后台打印加密后的密码
        System.out.println("######################################## AES加密后的数据：" + encryptedMsg);
    }

    // aes加密
    public static String desEncode(String password) {
        if (password != null) {
            try {
                SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");

                DESKeySpec keySpec = new DESKeySpec("haiwainet".getBytes());

                SecretKey originKey = keyFactory.generateSecret(keySpec);

                byte[] raw = originKey.getEncoded();

                SecretKeySpec key = new SecretKeySpec(raw, "DES");

                Cipher cipher = Cipher.getInstance("DES");

                cipher.init(Cipher.ENCRYPT_MODE, key);

                byte[] encodeByte = password.getBytes("utf-8");

                byte[] byteEncode = cipher.doFinal(encodeByte);

                return URLEncoder.encode(new Base64().encode(byteEncode));
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        return "";
    }
}
