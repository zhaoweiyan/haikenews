package com.lcworld.haiwainet.ui.huodong.bean;

import com.zaaach.citypicker.citycode.AddressDictionaryBean;

public class ProvinceBean extends AddressDictionaryBean {

    private String code;
    private String codeThree;
    private String countryCnFullname;
    private String countryEnFullname;
    private String countryEnName;
    private int current;
    private String imeiCode;
    private String latitude;
    private String longitude;
    private String name;
    private String phoneCode;
    private String productCode;
    private String productId;

    private String countryCnName;//": "中国",
    private String codeTwo;//": "ZM",

    public String getCountryCnName() {
        return countryCnName;
    }

    public void setCountryCnName(String countryCnName) {
        this.countryCnName = countryCnName;
    }

    public String getCodeTwo() {
        return codeTwo;
    }

    public void setCodeTwo(String codeTwo) {
        this.codeTwo = codeTwo;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCodeThree() {
        return codeThree;
    }

    public void setCodeThree(String codeThree) {
        this.codeThree = codeThree;
    }

    public String getCountryCnFullname() {
        return countryCnFullname;
    }

    public void setCountryCnFullname(String countryCnFullname) {
        this.countryCnFullname = countryCnFullname;
    }

    public String getCountryEnFullname() {
        return countryEnFullname;
    }

    public void setCountryEnFullname(String countryEnFullname) {
        this.countryEnFullname = countryEnFullname;
    }

    public String getCountryEnName() {
        return countryEnName;
    }

    public void setCountryEnName(String countryEnName) {
        this.countryEnName = countryEnName;
    }


    public void setCurrent(int current) {
        this.current = current;
    }


    public String getImeiCode() {
        return imeiCode;
    }

    public void setImeiCode(String imeiCode) {
        this.imeiCode = imeiCode;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }
}
