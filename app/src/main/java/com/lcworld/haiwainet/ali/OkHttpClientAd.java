package com.lcworld.haiwainet.ali;


import android.util.Log;

import java.io.IOException;
import java.util.List;

import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class OkHttpClientAd {

    public static byte[] sendPost( String url, byte[] requestByte, int socketTimeout, int connectTimeout, int connectRequestTimeout) {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .connectTimeout(connectTimeout, java.util.concurrent.TimeUnit.MILLISECONDS)
                .readTimeout(socketTimeout, java.util.concurrent.TimeUnit.MILLISECONDS)
                .writeTimeout(socketTimeout, java.util.concurrent.TimeUnit.MILLISECONDS)
                .build();

        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
        RequestBody body = RequestBody.create(mediaType, requestByte);
        Request request = new Request.Builder()
                .url(url)
                .post(body)
                .build();

        try (Response response = client.newCall(request).execute()) {
            return response.body().bytes();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static String sendGet(String url, int socketTimeout, int connectTimeout) {
        OkHttpClient client = new OkHttpClient().newBuilder()
                .connectTimeout(connectTimeout, java.util.concurrent.TimeUnit.MILLISECONDS)
                .readTimeout(socketTimeout, java.util.concurrent.TimeUnit.MILLISECONDS)
                .writeTimeout(socketTimeout, java.util.concurrent.TimeUnit.MILLISECONDS)
                .build();

        // 构建 GET 请求
        Request request = new Request.Builder()
                .url(url) // 替换为你的接口 URL
                .build();
// 发送请求并处理响应

        try (Response response = client.newCall(request).execute()) {

            if (!response.isSuccessful()) {

                throw new IOException("Unexpected code " + response);

            }
            String responseStr= response.body().string();
            Log.d("tag", "responseStr=" +responseStr);
            return responseStr;
            // 获取并打印响应体

        } catch (IOException e) {

            e.printStackTrace();

        }
        return null;
    }

    public static String sendVurls(List<String> processedUrls, int socketTimeout, int connectTimeout) {
        OkHttpClient client = new OkHttpClient();
        for (String url : processedUrls) {
            Request request = new Request.Builder().url(url).get().build();
            try {
                Response response = client.newCall(request).execute();
                if (response.isSuccessful()) {
                    System.out.println("Feedback success for url: " + url);
                } else {
                    System.out.println("Feedback failed with code: " + response.code() + " for url: " + url);
                    // Native API 重试逻辑
                    int retryCount = 0;
                    while (!response.isSuccessful() && retryCount < 10) {
                        response = client.newCall(request).execute();
                        if (response.isSuccessful()) {
                            System.out.println("Retry success for url: " + url);
                            break;
                        } else {
                            System.out.println("Retry failed with code: " + response.code() + " for url: " + url);
                            retryCount++;
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
