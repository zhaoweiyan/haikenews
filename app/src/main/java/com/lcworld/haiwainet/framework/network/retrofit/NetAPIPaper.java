package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.PaperDetailResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDriectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;

import java.util.Map;

import retrofit2.http.FieldMap;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;
import rx.Observable;

/**
 * Created by hh on 2017/5/12.
 */

public interface NetAPIPaper {

    /**
     * 版面和往期接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_PREPAPER)
    Observable<TitleResponse> getDate(@FieldMap Map<String, Object> map);

    /**
     * 人民日报电子报-版面接口或者目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GETLIST)
    Observable<DirectoryResponse> getDirectorylist(@FieldMap Map<String, Object> map);

    /**
     * 人民日报电子报目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GETLIST)
    Observable<LayoutResponse> getLayoutlist(@FieldMap Map<String, Object> map);



    /**
     * 人民日报电子报详情接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GET_DETAILS)
    Observable<PaperDetailResponse> getdetail(@FieldMap Map<String, Object> map);


    /**
     * 人民日报海外版电子报-版面接口或者目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_HW_GETNEWS)
    Observable<HWDriectoryResponse> getHWDirectorylist(@FieldMap Map<String, Object> map);

    /**
     * 人民日报海外版电子报-版面接口或者目录接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_HW_GETNEWS)
    Observable<HWLayoutResponse> getHWLayoutlist(@FieldMap Map<String, Object> map);

    /**
     * 人民日报海外版详情接口
     */
    @FormUrlEncoded
    @POST(ApiConfig.URL_GET_HW_DETAILS)
    Observable<HWPaperDetailResponse> getHwdetail(@FieldMap Map<String, Object> map);

}
