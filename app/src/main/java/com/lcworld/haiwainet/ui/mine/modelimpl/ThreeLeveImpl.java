package com.lcworld.haiwainet.ui.mine.modelimpl;

import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.ui.mine.model.ThreeLevelModel;

import rx.Observable;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class ThreeLeveImpl implements ThreeLevelModel {

    //国家列表
    @Override
    public Observable getCountry() {
        Observable observable = RetrofitUtils.getBaseAppInstance().getCountry();
        return observable;
    }

    @Override
    public Observable getHotCountry() {
        Observable observable = RetrofitUtils.getBaseAppInstance().getHotCountry();
        return observable;
    }

    @Override
    public Observable getRecommendCountry() {
        Observable observable = RetrofitUtils.getBaseAppInstance().getRecommendCountry();
        return observable;
    }

    //省份列表
    @Override
    public Observable getProvince(String countryCode) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getProvince(countryCode);
        return observable;
    }

    //国外城市
    @Override
    public Observable getProvinceUnCN(String countryCode) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getProvinceUnCN(countryCode);
        return observable;
    }

    //城市列表
    @Override
    public Observable getCity(String provinceId) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getCity(provinceId);
        return observable;
    }

    //中国+86
    @Override
    public Observable getCountryCode(Double Lat, Double lon) {
        Observable observable = RetrofitUtils.getBaseAppInstance().getCountryCode( Lat,  lon);
        return observable;
    }


}
