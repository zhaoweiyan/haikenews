package com.lcworld.haiwainet.ui.update.api;


import com.lcworld.haiwainet.framework.network.ServerConstants;
import com.lcworld.haiwainet.framework.network.retrofit.NetAPI;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * author: Yangbin
 * time  : 2016/11/10 18:02
 * desc  : Network
 */

public class Network {

    private static volatile Network mInstance;
    private NetAPI mApi;

    private Network() {

    }

    public static Network getInstance() {
        if (mInstance == null) {
            synchronized (Network.class) {
                if (mInstance == null) {
                    mInstance = new Network();
                }
            }
        }
        return mInstance;
    }

    public NetAPI getApi() {
        OkHttpClient okHttpClient = new OkHttpClient.Builder().
                connectTimeout(60, TimeUnit.SECONDS).
                readTimeout(60, TimeUnit.SECONDS).
                writeTimeout(60, TimeUnit.SECONDS).build();
        if (mApi == null) {
            synchronized (Network.class) {
                if (mApi == null) {
                    Retrofit retrofit = new Retrofit.Builder()
                            //使用自定义的mGsonConverterFactory//192.168.0.4:8080
                            .baseUrl(ServerConstants.API_IMAGE)
                            .addConverterFactory(GsonConverterFactory.create())
                            .client(okHttpClient)
                            .build();
                    mApi = retrofit.create(NetAPI.class);
                }
            }
        }
        return mApi;
    }
}
