package com.lcworld.haiwainet.ui.home.bean;

import java.io.Serializable;
import java.util.List;


/**
 * Created by Administrator on 2018/1/18.
 */

public class NewChannelData implements Serializable {

    private List<NewChannelBean> hiddenList;
    private List<NewChannelBean> showList;

    public NewChannelData() {
    }

    public List<NewChannelBean> getHiddenList() {
        return hiddenList;
    }

    public void setHiddenList(List<NewChannelBean> hiddenList) {
        this.hiddenList = hiddenList;
    }

    public List<NewChannelBean> getShowList() {
        return showList;
    }

    public void setShowList(List<NewChannelBean> showList) {
        this.showList = showList;
    }
}
