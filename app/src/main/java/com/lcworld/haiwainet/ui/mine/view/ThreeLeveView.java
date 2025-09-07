package com.lcworld.haiwainet.ui.mine.view;

import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;

import java.util.List;

import com.zaaach.citypicker.CityPicker;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;
import mvp.cn.common.MvpView;

/**
 * Created by Administrator on 2017/11/14 0014.
 */

public interface ThreeLeveView extends MvpView {

    public void getAddress(List<AddressDictionaryBean> list,String type);
    void getHotAddress(List<AddressDictionaryBean> list,String type);
    public void getProvinces(List<ProvincesBean> list, String type);
    public void getCountryCode(CountryCodeBean countryCodeBean, CityPicker cityPicker);

    /**
     * 基本信息
     */
    public void getSucc(UserBean bean);

    public void stopRefresh();
    void requestCountry();

}
