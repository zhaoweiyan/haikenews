package com.lcworld.haiwainet.ui.mine.model;

import mvp.cn.rx.MvpModel;
import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface ThreeLevelModel extends MvpModel {
    Observable getCountry();//国家列表

    Observable getHotCountry();//热门国家列表

    Observable getRecommendCountry();

    Observable getProvinceUnCN(String countryCode);//国外城市

    Observable getProvince(String countryCode);//省份列表

    Observable getCity(String provinceId);//城市列表
    Observable getCountryCode(Double Lat, Double lon);//中国+86

}
