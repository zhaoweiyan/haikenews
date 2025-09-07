package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;

import okhttp3.RequestBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

public interface UserService {

    @POST(ApiConfig.URL_REFRESH_TOKEN)
    Call<BaseDataResponse<TokenBean>> upgradeToken(@Body RequestBody body);

}
