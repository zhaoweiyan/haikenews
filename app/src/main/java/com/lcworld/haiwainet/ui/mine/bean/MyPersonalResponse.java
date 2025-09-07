package com.lcworld.haiwainet.ui.mine.bean;

import com.google.gson.annotations.SerializedName;
import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * 我的Response层
 * Created by Lenovo on 2017/11/23.
 */

public class MyPersonalResponse extends BaseResponse {
    /**
     * data : {"siteId":1,"status":1,"createTime":1510384970000,"lastModifyTime":1510384970000,"memberId":9,"memberName":"15801602859","email":"","password":"123456","lastLoginIp":null,"lastLoginTime":null,"loginCount":null,"registerIp":null,"realName":"g","pseudonym":"g","phoneNo":"g","countryId":null,"provinceId":null,"cityId":null,"countryName":null,"provinceName":"g","cityName":"北京市","lon":"116.38","lat":"39.90","nowLon":"79.23","nowLat":"168.32","sex":"女","nickName":"刘云豹","avatar":null,"weChatNo":"g","qqNo":"g","weiBoNo":"g","address":"北京","id":9}
     * fCount : 1
     * gCount : 1
     * tCount : 14
     */

    private DataBean data;
    private int fCount;
    private int gCount;
    private int tCount;
    private int messageCount;
    private int signCount;
    private String concernType;
    private String qqUuid;
    private String weChatUuid;
    private String weiBoUuid;

    public String getQqUuid() {
        return qqUuid;
    }

    public void setQqUuid(String qqUuid) {
        this.qqUuid = qqUuid;
    }

    public String getWeChatUuid() {
        return weChatUuid;
    }

    public void setWeChatUuid(String weChatUuid) {
        this.weChatUuid = weChatUuid;
    }

    public String getWeiBoUuid() {
        return weiBoUuid;
    }

    public void setWeiBoUuid(String weiBoUuid) {
        this.weiBoUuid = weiBoUuid;
    }

    public String getConcernType() {
        return concernType;
    }

    public void setConcernType(String concernType) {
        this.concernType = concernType;
    }

    private List<SignBean> signs;

    public List<SignBean> getSigns() {
        return signs;
    }

    public int getSignCount() {
        return signCount;
    }

    public void setSignCount(int signCount) {
        this.signCount = signCount;
    }

    public void setSigns(List<SignBean> signs) {
        this.signs = signs;
    }

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public int getMessageCount() {
        return messageCount;
    }

    public void setMessageCount(int messageCount) {
        this.messageCount = messageCount;
    }

    public int getFCount() {
        return fCount;
    }

    public void setFCount(int fCount) {
        this.fCount = fCount;
    }

    public int getGCount() {
        return gCount;
    }

    public void setGCount(int gCount) {
        this.gCount = gCount;
    }

    public int getTCount() {
        return tCount;
    }

    public void setTCount(int tCount) {
        this.tCount = tCount;
    }

    public static class DataBean {
        /**
         * siteId : 1
         * status : 1
         * createTime : 1510384970000
         * lastModifyTime : 1510384970000
         * memberId : 9
         * memberName : 15801602859
         * email :
         * password : 123456
         * lastLoginIp : null
         * lastLoginTime : null
         * loginCount : null
         * registerIp : null
         * realName : g
         * pseudonym : g
         * phoneNo : g
         * countryId : null
         * provinceId : null
         * cityId : null
         * countryName : null
         * provinceName : g
         * cityName : 北京市
         * lon : 116.38
         * lat : 39.90
         * nowLon : 79.23
         * nowLat : 168.32
         * sex : 女
         * nickName : 刘云豹
         * avatar : null
         * weChatNo : g
         * qqNo : g
         * weiBoNo : g
         * address : 北京
         * id : 9
         */

        private int siteId;
        @SerializedName("status")
        private int statusX;
        private long createTime;
        private long lastModifyTime;
        private long memberId;
        private String memberName;
        private String email;
        private String password;
        private String lastLoginIp;
        private String lastLoginTime;
        private String loginCount;
        private String registerIp;
        private String realName;
        private String pseudonym;
        private String phoneNo;
        private String countryId;
        private String provinceId;
        private String cityId;
        private String countryName;
        private String provinceName;
        private String cityName;
        private String lon;
        private String lat;
        private String nowLon;
        private String nowLat;
        private String sex;
        private String nickName;
        private String avatar;
        private String weChatNo;
        private String qqNo;
        private String weiBoNo;
        private String address;
        private long id;
        private String signature;

        public String getSignature() {
            return signature;
        }

        public void setSignature(String signature) {
            this.signature = signature;
        }

        private String weChatUuid;
        private String qqUuid;
        private String weiBoUuid;

        public String getWeChatUuid() {
            return weChatUuid;
        }

        public void setWeChatUuid(String weChatUuid) {
            this.weChatUuid = weChatUuid;
        }

        public String getQqUuid() {
            return qqUuid;
        }

        public void setQqUuid(String qqUuid) {
            this.qqUuid = qqUuid;
        }

        public String getWeiBoUuid() {
            return weiBoUuid;
        }

        public void setWeiBoUuid(String weiBoUuid) {
            this.weiBoUuid = weiBoUuid;
        }

        public int getSiteId() {
            return siteId;
        }

        public void setSiteId(int siteId) {
            this.siteId = siteId;
        }

        public int getStatusX() {
            return statusX;
        }

        public void setStatusX(int statusX) {
            this.statusX = statusX;
        }

        public long getCreateTime() {
            return createTime;
        }

        public void setCreateTime(long createTime) {
            this.createTime = createTime;
        }

        public long getLastModifyTime() {
            return lastModifyTime;
        }

        public void setLastModifyTime(long lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
        }

        public long getMemberId() {
            return memberId;
        }

        public void setMemberId(int memberId) {
            this.memberId = memberId;
        }

        public String getMemberName() {
            return memberName;
        }

        public void setMemberName(String memberName) {
            this.memberName = memberName;
        }

        public String getEmail() {
            return email;
        }

        public void setEmail(String email) {
            this.email = email;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }


        public String getLastLoginIp() {
            return lastLoginIp;
        }

        public void setLastLoginIp(String lastLoginIp) {
            this.lastLoginIp = lastLoginIp;
        }

        public String getLastLoginTime() {
            return lastLoginTime;
        }

        public void setLastLoginTime(String lastLoginTime) {
            this.lastLoginTime = lastLoginTime;
        }

        public String getLoginCount() {
            return loginCount;
        }

        public void setLoginCount(String loginCount) {
            this.loginCount = loginCount;
        }

        public String getRegisterIp() {
            return registerIp;
        }

        public void setRegisterIp(String registerIp) {
            this.registerIp = registerIp;
        }

        public String getCountryId() {
            return countryId;
        }

        public void setCountryId(String countryId) {
            this.countryId = countryId;
        }

        public String getProvinceId() {
            return provinceId;
        }

        public void setProvinceId(String provinceId) {
            this.provinceId = provinceId;
        }

        public String getCityId() {
            return cityId;
        }

        public void setCityId(String cityId) {
            this.cityId = cityId;
        }

        public String getCountryName() {
            return countryName;
        }

        public void setCountryName(String countryName) {
            this.countryName = countryName;
        }

        public String getRealName() {
            return realName;
        }

        public void setRealName(String realName) {
            this.realName = realName;
        }

        public String getPseudonym() {
            return pseudonym;
        }

        public void setPseudonym(String pseudonym) {
            this.pseudonym = pseudonym;
        }

        public String getPhoneNo() {
            return phoneNo;
        }

        public void setPhoneNo(String phoneNo) {
            this.phoneNo = phoneNo;
        }



        public String getProvinceName() {
            return provinceName;
        }

        public void setProvinceName(String provinceName) {
            this.provinceName = provinceName;
        }

        public String getCityName() {
            return cityName;
        }

        public void setCityName(String cityName) {
            this.cityName = cityName;
        }

        public String getLon() {
            return lon;
        }

        public void setLon(String lon) {
            this.lon = lon;
        }

        public String getLat() {
            return lat;
        }

        public void setLat(String lat) {
            this.lat = lat;
        }

        public String getNowLon() {
            return nowLon;
        }

        public void setNowLon(String nowLon) {
            this.nowLon = nowLon;
        }

        public String getNowLat() {
            return nowLat;
        }

        public void setNowLat(String nowLat) {
            this.nowLat = nowLat;
        }

        public String getSex() {
            return sex;
        }

        public void setSex(String sex) {
            this.sex = sex;
        }

        public String getNickName() {
            return nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }

        public void setMemberId(long memberId) {
            this.memberId = memberId;
        }

        public String getAvatar() {
            return avatar;
        }

        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }

        public void setId(long id) {
            this.id = id;
        }

        public String getWeChatNo() {
            return weChatNo;
        }

        public void setWeChatNo(String weChatNo) {
            this.weChatNo = weChatNo;
        }

        public String getQqNo() {
            return qqNo;
        }

        public void setQqNo(String qqNo) {
            this.qqNo = qqNo;
        }

        public String getWeiBoNo() {
            return weiBoNo;
        }

        public void setWeiBoNo(String weiBoNo) {
            this.weiBoNo = weiBoNo;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public long getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }
    }
//    /**
//     * data : {"siteId":1,"status":1,"createTime":1510384970000,"lastModifyTime":1510384970000,"memberId":9,"memberName":"15801602859","email":"","password":"123456","lastLoginIp":null,"lastLoginTime":null,"loginCount":null,"registerIp":null,"realName":"g","pseudonym":"g","phoneNo":"g","countryId":null,"provinceId":null,"cityId":null,"countryName":null,"provinceName":"g","cityName":"北京市","lon":"116.38","lat":"39.90","nowLon":"79.23","nowLat":"168.32","sex":"女","nickName":"刘云豹","avatar":null,"weChatNo":"g","qqNo":"g","weiBoNo":"g","address":"北京","id":9}
//     * fCount : 1
//     * gCount : 1
//     * tCount : 14
//     */
//    private List<MyPersonalBean> data;
//
//    private int fCount;
//    private int gCount;
//    private int tCount;
//
//    public List<MyPersonalBean> getData() {
//        return data;
//    }
//
//    public void setData(List<MyPersonalBean> data) {
//        this.data = data;
//    }
//
//    public int getFCount() {
//        return fCount;
//    }
//
//    public void setFCount(int fCount) {
//        this.fCount = fCount;
//    }
//
//    public int getGCount() {
//        return gCount;
//    }
//
//    public void setGCount(int gCount) {
//        this.gCount = gCount;
//    }
//
//    public int getTCount() {
//        return tCount;
//    }
//
//    public void setTCount(int tCount) {
//        this.tCount = tCount;
//    }

}
