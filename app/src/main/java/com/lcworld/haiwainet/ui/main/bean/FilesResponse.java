package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

/**
 * 作者 Wang
 * 日期 2017/11/16.
 * 描述
 */

public class FilesResponse extends BaseResponse {
    private FilesBean data;

    public FilesBean getData() {
        return data;
    }

    public void setData(FilesBean data) {
        this.data = data;
    }

    public class FilesBean {
        private String url;
        private String fileId;

        public String getUrl() {
            return url;
        }

        public void setUrl(String url) {
            this.url = url;
        }

        public String getFileId() {
            return fileId;
        }

        public void setFileId(String fileId) {
            this.fileId = fileId;
        }
    }
}
