package com.lcworld.haiwainet.ui.home.bean;

/**
 * 作者 Wang
 * 日期 2017/11/17.
 * 描述 搜索类型道实体类
 */

public class SearchBean {

    private String name;
    private boolean isCheck;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isCheck() {
        return isCheck;
    }

    public void setCheck(boolean check) {
        isCheck = check;
    }

    public SearchBean(String name,boolean isCheck){
        this.name=name;
        this.isCheck=isCheck;
    }

}
