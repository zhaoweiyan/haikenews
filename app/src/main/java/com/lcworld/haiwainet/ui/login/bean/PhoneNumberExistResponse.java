package com.lcworld.haiwainet.ui.login.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;

/**
 * Created by yangxeu on 18/1/12.
 */

public class PhoneNumberExistResponse extends BaseResponse {

    private MobileHasExist data;

    public MobileHasExist getData() {
        return data;
    }

    public void setData(MobileHasExist data) {
        this.data = data;
    }

    public class MobileHasExist implements Serializable {
        private int mobile_has_exist;

        public int getMobile_has_exist() {
            return mobile_has_exist;
        }

        public void setMobile_has_exist(int mobile_has_exist) {
            this.mobile_has_exist = mobile_has_exist;
        }
    }
}
