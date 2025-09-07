package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;

import java.util.List;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 国家
 */

public class CountryCodeBean extends BaseResponse {

    String countryName;//":"中国","
    String countryNumber;//":156,"
    String countryCode2;//":"CN","
    String countryCode3;//":"CHN","
    String phoneCode;//":"86","
    String address;//":"北京市朝阳区朝阳路"}}

    public String getCountryName() {
        return countryName;
    }

    public void setCountryName(String countryName) {
        this.countryName = countryName;
    }

    public String getCountryNumber() {
        return countryNumber;
    }

    public void setCountryNumber(String countryNumber) {
        this.countryNumber = countryNumber;
    }

    public String getCountryCode2() {
        return countryCode2;
    }

    public void setCountryCode2(String countryCode2) {
        this.countryCode2 = countryCode2;
    }

    public String getCountryCode3() {
        return countryCode3;
    }

    public void setCountryCode3(String countryCode3) {
        this.countryCode3 = countryCode3;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
