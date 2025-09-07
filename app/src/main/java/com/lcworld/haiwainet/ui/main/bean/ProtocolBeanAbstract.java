package com.lcworld.haiwainet.ui.main.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;

import java.io.Serializable;

public class ProtocolBeanAbstract extends BaseResponse {

    private DataBean data;

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * protocol :
         */

        private String protocol;
        private UserAgreementBean userAgreement;
        private UserAgreementBean privacyPolicy;

        public String getProtocol() {
            return protocol;
        }

        public void setProtocol(String protocol) {
            this.protocol = protocol;
        }

        public UserAgreementBean getUserAgreement() {
            return userAgreement;
        }

        public void setUserAgreement(UserAgreementBean userAgreement) {
            this.userAgreement = userAgreement;
        }

        public UserAgreementBean getPrivacyPolicy() {
            return privacyPolicy;
        }

        public void setPrivacyPolicy(UserAgreementBean privacyPolicy) {
            this.privacyPolicy = privacyPolicy;
        }

        public static class UserAgreementBean implements Serializable {
            private String title;
            private String url;

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }
        }
    }
}
