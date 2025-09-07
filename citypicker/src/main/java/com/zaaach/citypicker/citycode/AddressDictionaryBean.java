package com.zaaach.citypicker.citycode;

import android.text.TextUtils;

import com.zaaach.citypicker.utils.PinyinUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 国家
 */

public class AddressDictionaryBean {

    private String current;//": 1,
    private String size;//": 10,
    private String productId;//": null,
    private String productCode;//": null,
    private String imeiCode;//": null,
    private String productName;//": null,
    private String id;//": 1,
    private String codeTwo;//": "AD",
    private String codeThree;//": "AND",
    private String number;//": 20,
    private String countryEnFullname;//": null,
    private String countryEnName;//": "Andorra",
    private String countryCnFullname;//": null,
    private String countryCnName;//": "安道尔",
    private String phoneCode;//": "376",
    private String haveProvinces;//": null,
    private String longitude;//": null,
    private String latitude;//": null,
    private String locationUse;//": null,
    private String isHaveChild;//": null,
    private String status;//": 1

    private String nationalFlag;//国家图片
    private String pinyin;
    //威岩自己加的--为了在留学那选择国家
    public Boolean isSelect = false;

    public String getNationalFlag() {
        return nationalFlag;
    }

    public void setNationalFlag(String nationalFlag) {
        this.nationalFlag = nationalFlag;
    }

    public String getCurrent() {
        return current;
    }

    public void setCurrent(String current) {
        this.current = current;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductCode() {
        return productCode;
    }

    public void setProductCode(String productCode) {
        this.productCode = productCode;
    }

    public String getImeiCode() {
        return imeiCode;
    }

    public void setImeiCode(String imeiCode) {
        this.imeiCode = imeiCode;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodeTwo() {
        return codeTwo;
    }

    public void setCodeTwo(String codeTwo) {
        this.codeTwo = codeTwo;
    }

    public String getCodeThree() {
        return codeThree;
    }

    public void setCodeThree(String codeThree) {
        this.codeThree = codeThree;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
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

    public String getCountryCnFullname() {
        return countryCnFullname;
    }

    public void setCountryCnFullname(String countryCnFullname) {
        this.countryCnFullname = countryCnFullname;
    }

    public String getCountryCnName() {
        return countryCnName;
    }

    public void setCountryCnName(String countryCnName) {
        this.countryCnName = countryCnName;
    }

    public String getPhoneCode() {
        return phoneCode;
    }

    public void setPhoneCode(String phoneCode) {
        this.phoneCode = phoneCode;
    }

    public String getHaveProvinces() {
        return haveProvinces;
    }

    public void setHaveProvinces(String haveProvinces) {
        this.haveProvinces = haveProvinces;
    }

    public String getLongitude() {
        return longitude;
    }

    public void setLongitude(String longitude) {
        this.longitude = longitude;
    }

    public String getLatitude() {
        return latitude;
    }

    public void setLatitude(String latitude) {
        this.latitude = latitude;
    }

    public String getLocationUse() {
        return locationUse;
    }

    public void setLocationUse(String locationUse) {
        this.locationUse = locationUse;
    }

    public String getIsHaveChild() {
        return isHaveChild;
    }

    public void setIsHaveChild(String isHaveChild) {
        this.isHaveChild = isHaveChild;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    /***
     * 获取悬浮栏文本，（#、定位、热门 需要特殊处理）
     * @return
     */
    public String getSection() {
        if (TextUtils.isEmpty(countryCnName)) {
            return "#";
        }
        pinyin = PinyinUtils.getFirstPinYin(countryCnName);
        if (TextUtils.isEmpty(pinyin)) {
            return "#";
        } else {
            String c = pinyin.substring(0, 1);
            Pattern p = Pattern.compile("[a-zA-Z]");
            Matcher m = p.matcher(c);
            if (m.matches()) {
                return c.toUpperCase();
            }
            //在添加定位和热门数据时设置的section就是‘定’、’热‘开头
            else if (TextUtils.equals(c, "定") || TextUtils.equals(c, "热")) {
                return pinyin;
            } else {
                return "#";
            }
        }
    }
}
