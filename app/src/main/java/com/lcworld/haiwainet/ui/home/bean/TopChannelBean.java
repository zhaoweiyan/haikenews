package com.lcworld.haiwainet.ui.home.bean;


import androidx.fragment.app.Fragment;

import com.lcworld.haiwainet.ui.video.bean.ColumnBean;

import java.io.Serializable;

/**
 * Created by Administrator on 2018/2/3.
 */

public class TopChannelBean implements Serializable {
    private static final long serialVersionUID = 622912318153145561L;
    private String name;
    private Fragment fragment;
    private String columnId;
    private NewChannelBean bean;
    private ColumnBean columnBean;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public ColumnBean getColumnBean() {
        return columnBean;
    }

    public void setColumnBean(ColumnBean columnBean) {
        this.columnBean = columnBean;
    }

    public NewChannelBean getBean() {
        return bean;
    }

    public void setBean(NewChannelBean bean) {
        this.bean = bean;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Fragment getFragment() {
        return fragment;
    }

    public void setFragment(Fragment fragment) {
        this.fragment = fragment;
    }

    public String getColumnId() {
        return columnId;
    }

    public void setColumnId(String columnId) {
        this.columnId = columnId;
    }
}
