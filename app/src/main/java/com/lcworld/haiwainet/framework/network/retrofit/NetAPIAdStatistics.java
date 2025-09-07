package com.lcworld.haiwainet.framework.network.retrofit;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;

import java.util.Map;

import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.QueryMap;
import rx.Observable;

/**
 * Created by hh on 2017/5/12.
 */

public interface NetAPIAdStatistics {

    /**
     * 单独广告统计点击
     */
    @GET(ApiConfig.AD_STATISTICS_CLICK)
    Observable<BaseResponse> getAdVertStatisticsClick(@QueryMap Map<String, Object> map);
    /**
     * 单独广告统计阅读
     */
    @GET(ApiConfig.AD_STATISTICS_READ)
    Observable<BaseResponse> advertStatisticsRead(@QueryMap Map<String, Object> map);
    /**
     * 单独广告统计播放
     */
    @GET(ApiConfig.AD_STATISTICS_PLAY)
    Observable<BaseResponse> advertStatisticsPlay(@QueryMap Map<String, Object> map);
    /**
     * 单独广告有效阅读
     */
    @GET(ApiConfig.AD_STATISTICS_VALID_READ)
    Observable<BaseResponse> advertStatisticsValidRead(@QueryMap Map<String, Object> map);

}
