package com.lcworld.haiwainet.ui.home.bean.newspapers.directory;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/10.
 * 描述
 */

public class HWDriectoryResponse {

    private ResultBean result;
    private List<HWDirectoryBean> data;

    public ResultBean getResult() {
        return result;
    }

    public void setResult(ResultBean result) {
        this.result = result;
    }

    public List<HWDirectoryBean> getData() {
        return data;
    }

    public void setData(List<HWDirectoryBean> data) {
        this.data = data;
    }

    public static class ResultBean {

        private String code;
        private String msg;
        private long etag;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        public String getMsg() {
            return msg;
        }

        public void setMsg(String msg) {
            this.msg = msg;
        }

        public long getEtag() {
            return etag;
        }

        public void setEtag(long etag) {
            this.etag = etag;
        }
    }
}
