package com.lcworld.haiwainet.framework.base;

import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.retrofit.ApiConfig;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.http.Body;
import retrofit2.http.POST;

public class LoadAd {
    public AdResponse adResponse;

    public LoadAd() {
        ad();
    }

    public AdResponse getAdResponse() {
        return adResponse;
    }

    /**
     * 3是新闻开平图 17是视频开屏图  18是视频首页右上角广告图
     */
    private void ad() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(SoftApplication.BASE_URL)
                .client(RetrofitUtils.getOkHttpClient())
                .build();
        AdRequest adRequest = retrofit.create(AdRequest.class);
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("sourceType", "SUT02");
        tempMap.put("size", 5);
        tempMap.put("advertCode", 3);
        Call<ResponseBody> requ = adRequest.requ(jsonRequest(tempMap));
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.execute(() -> {
            try {
                Response<ResponseBody> response = requ.execute();
                ResponseBody body = response.body();
                if (body != null) {
                    String string = body.string();
                    adResponse = new Gson().fromJson(string, AdResponse.class);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }

    private interface AdRequest {
        @POST(ApiConfig.URL_RECOMMEND)
        Call<ResponseBody> requ(@Body RequestBody body);
    }

    private static RequestBody jsonRequest(Map<String, Object> map) {
        return RequestBody.create(MediaType.parse("application/json;charset=utf-8"), new Gson().toJson(map));
    }
}
