package com.lcworld.haiwainet.ui.main.bean;

import java.io.Serializable;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/10/16
 * Description :
 */
public class ArticleLabelBean implements Serializable {

    private static final long serialVersionUID = -3568996559153265768L;

    public String labelName;

    public long labelId;

    public boolean isSelected = false;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public String getLabelName() {
        return labelName;
    }

    public void setLabelName(String labelName) {
        this.labelName = labelName;
    }

    public long getLabelId() {
        return labelId;
    }

    public void setLabelId(long labelId) {
        this.labelId = labelId;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
