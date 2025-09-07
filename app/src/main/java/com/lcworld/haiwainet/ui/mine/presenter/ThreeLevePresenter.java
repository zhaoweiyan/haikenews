package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;
import com.lcworld.haiwainet.ui.mine.model.ThreeLevelModel;
import com.lcworld.haiwainet.ui.mine.view.ThreeLeveView;
import com.zaaach.citypicker.CityPicker;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public class ThreeLevePresenter extends MvpRxPresenter<ThreeLevelModel, ThreeLeveView> {
    //国家
    public void getCountry() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().getCountry().subscribe(new RxSubscriberCallBack<AddressResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(AddressResponse addressResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getAddress(addressResponse.getData(), Constants.COUNTRY);
            }

        });
    }

    //国家
    public void getHotCountry() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().getHotCountry().subscribe(new RxSubscriberCallBack<AddressResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(AddressResponse addressResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getHotAddress(addressResponse.getData(), Constants.COUNTRY);
            }
        });
        getView().requestCountry();
    }

    //省份
    public void getProvince(String countryName) {

        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().getProvince(countryName).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<ProvincesBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseDataResponse<List<ProvincesBean>> addressResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                getView().getProvinces(addressResponse.getData(), Constants.PROVINCE);
            }

        });
    }

    //城市
    public void getCity(String provinceId) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().stopRefresh();
            return;
        }
        getModel().getCity(provinceId).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<ProvincesBean>>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseDataResponse<List<ProvincesBean>> addressResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                getView().getProvinces(addressResponse.getData(), Constants.CITY);
            }

        });
    }

    public void getCountryCode(Double Lat, Double lon, CityPicker cityPicker) {
        getView().showProgressDialog();
        getModel().getCountryCode(Lat, lon).subscribe(new RxSubscriberCallBack<BaseDataResponse<CountryCodeBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(BaseDataResponse<CountryCodeBean> mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getCountryCode(mResponse.getData(), cityPicker);
            }

        });
    }
}
