package com.lcworld.haiwainet.ui.mine.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;

import java.util.List;

/**
 * Created by Administrator on 2017/11/14 0014.
 * 国家
 */

public class AddressResponse extends BaseResponse {

    private List<AddressDictionaryBean> data;

    public List<AddressDictionaryBean> getData() {
        return data;
    }

    public void setData(List<AddressDictionaryBean> data) {
        this.data = data;
    }
}
