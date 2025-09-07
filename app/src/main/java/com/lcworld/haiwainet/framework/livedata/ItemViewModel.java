package com.lcworld.haiwainet.framework.livedata;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class ItemViewModel extends ViewModel {
    private ItemLiveData itemLiveData;

    public void init() {
         itemLiveData.resetLivedata();
    }

    public ItemViewModel() {
        itemLiveData = ItemLiveData.getInstance();
    }
    public MutableLiveData<List<BaseSearchBean>> getListLiveData() {
        return itemLiveData;
    }

    public void addItem(BaseSearchBean baseSearchBean) {
        itemLiveData.setItem(baseSearchBean);
    }


    public void removeAll(){
        itemLiveData.removeAll();
    }
}






