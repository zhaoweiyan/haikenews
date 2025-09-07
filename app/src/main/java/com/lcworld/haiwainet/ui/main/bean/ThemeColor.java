package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * Created by cheng on 2018/3/1.
 */

public class ThemeColor extends BaseResponse {
    private Theme data;

    public Theme getData() {
        return data;
    }

    public void setData(Theme data) {
        this.data = data;
    }

    public class Theme {
        private String imgUrl;
        private String style;

        public String getImgUrl() {
            return imgUrl;
        }

        public void setImgUrl(String imgUrl) {
            this.imgUrl = imgUrl;
        }

        public String getStyle() {
            return style;
        }

        public void setStyle(String style) {
            this.style = style;
        }
    }
}
