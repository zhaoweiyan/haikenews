package com.lcworld.haiwainet.framework.livedata;

import androidx.lifecycle.MutableLiveData;

import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

public class ItemLiveData extends MutableLiveData<List<BaseSearchBean>> {
    private static ItemLiveData instance;

    public static ItemLiveData getInstance() {
        if (instance == null) {
            instance = new ItemLiveData();
        }
        return instance;
    }



    private ItemLiveData() {

    }


    public void setItem(BaseSearchBean baseSearchBean) {
        List<BaseSearchBean> value = getValue();
        if (value == null) {
            value = new ArrayList<>();
            value.add(baseSearchBean);
        } else {
            Boolean isExsit = false;
            for (BaseSearchBean mBean : value) {
                if (baseSearchBean.getId().equals(mBean.getId())) {
                    value.set(value.indexOf(mBean), baseSearchBean);
                    isExsit = true;
                    break;
                }
            }
            if (!isExsit) value.add(baseSearchBean);
        }
        postValue(value);
    }

    public void removeAll() {
        postValue(null);
    }

    public void resetLivedata() {
        instance = new ItemLiveData();
    }


}
