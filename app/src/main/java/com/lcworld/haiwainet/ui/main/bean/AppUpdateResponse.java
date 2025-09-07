package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.util.List;

/**
 * Created by yangxeu on 18/2/5.
 */

public class AppUpdateResponse extends BaseResponse {
    private AppVersionCheckBean data;

    public AppVersionCheckBean getData() {
        return data;
    }

    public void setData(AppVersionCheckBean data) {
        this.data = data;
    }

    public class AppVersionCheckBean {
        private boolean haveUpdated;
        private boolean forceUpgrade;
        private String appUrl;
        private String changeLog;
        private List<String> changeLogList;
        public String getChangeLog() {
            return changeLog;
        }

        public void setChangeLog(String changeLog) {
            this.changeLog = changeLog;
        }

        public boolean isHaveUpdated() {
            return haveUpdated;
        }

        public void setHaveUpdated(boolean haveUpdated) {
            this.haveUpdated = haveUpdated;
        }

        public boolean isForceUpgrade() {
            return forceUpgrade;
        }

        public void setForceUpgrade(boolean forceUpgrade) {
            this.forceUpgrade = forceUpgrade;
        }

        public String getAppUrl() {
            return appUrl;
        }

        public void setAppUrl(String appUrl) {
            this.appUrl = appUrl;
        }

        public List<String> getChangeLogList() {
            return changeLogList;
        }

        public void setChangeLogList(List<String> changeLogList) {
            this.changeLogList = changeLogList;
        }
    }
}
