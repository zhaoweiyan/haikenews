package com.lcworld.haiwainet.ui.home.bean;

/**
 * Created by yangxeu on 18/2/3.
 */

public class PushBean {

    /**
     * android : {"title":"","extras":{"data":"阿道夫"},"alert":"韩检察厅8日向法院提出申请，要求冻结朴槿惠的二手房和几百万存款。若批准，朴槿惠将无法变卖或转让财产。"}
     */

    private AndroidBean android;

    public AndroidBean getAndroid() {
        return android;
    }

    public void setAndroid(AndroidBean android) {
        this.android = android;
    }

    public static class AndroidBean {
        /**
         * title :
         * extras : {"data":"阿道夫"}
         * alert : 韩检察厅8日向法院提出申请，要求冻结朴槿惠的二手房和几百万存款。若批准，朴槿惠将无法变卖或转让财产。
         */

        private String title;
        private ExtrasBean extras;
        private String alert;

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public ExtrasBean getExtras() {
            return extras;
        }

        public void setExtras(ExtrasBean extras) {
            this.extras = extras;
        }

        public String getAlert() {
            return alert;
        }

        public void setAlert(String alert) {
            this.alert = alert;
        }

        public static class ExtrasBean {
            /**
             * data : {}
             */

            private String data;

            public String getData() {
                return data;
            }

            public void setData(String data) {
                this.data = data;
            }
        }
    }
}
