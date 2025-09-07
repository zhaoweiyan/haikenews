package com.lcworld.haiwainet.ui.nearby.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * Created by 李振强 on 2019/4/1.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class PlaceResponse extends BaseResponse{


    public PlaceBean getData() {
        return data;
    }

    public void setData(PlaceBean data) {
        this.data = data;
    }

    /**
     * result : {"formatted_address":"山西省忻州市宁武县","business":"","sematic_description":"前梁山东北662米","cityCode":367,"roads":[],"location":{"lng":112.44522600515111,"lat":38.71856889922678},"poiRegions":[],"pois":[],"addressComponent":{"city_level":2,"country":"中国","town":"","distance":"","city":"忻州市","adcode":"140925","country_code_iso":"CHN","country_code_iso2":"CN","country_code":0,"province":"山西省","street":"","district":"宁武县","street_number":"","direction":""}}
     * status : 0
     */

    private PlaceBean data;


}

