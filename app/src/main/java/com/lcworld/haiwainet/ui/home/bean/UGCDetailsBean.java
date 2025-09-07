package com.lcworld.haiwainet.ui.home.bean;

import java.util.List;

public class UGCDetailsBean {

    /**
     * code : 200
     * message : ok
     * data : [{"contentCode":"71","country":"中国","releaseTime":"2019-01-01 10:10:10","districtCode":"110101","relatedCircle":[{"id":"1"},{"title":"圈子1"},{"cover":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"}],"city":"北京","cityCode":"1101","mediaId":"101","content":"新鲜事内容","cover":["https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"],"mediaGender":"f","relatedType":"CT001","relatedTopic":[{"cover":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg","id":"1","title":"话题1"}],"province":"北京","countryCode":"86","showType":"ST001","id":"71","contentType":"CT007","mediaName":"ugc媒体号101","mediaSignature":"ugc媒体号签名","address":"北京市东城区仓南胡同14号","relatedMediaId":"1","docType":"fresh","provinceCode":"11","realMediaId":"101","mediaType":"ugc","updateTime":"2019-01-01 10:10:10","relatedCover":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg","sort":[],"priority":"1","relatedId":"1","mediaIcon":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg","productCode":"PRD001","at":[{"mediaType":"pgc","mediaId":"1","mediaName":"pgc媒体号1"}],"createTime":"2019-01-01 10:10:10","freshType":"1","sortOrder":"1","district":"东城区额","relatedCode":"1","anonymous":"0","shareUrl":"www.baidu.com","imageList":[{"sort":"1","url":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"},{"sort":"2","url":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"},{"sort":"3","url":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"}],"relatedTitle":"图文1","geolocation":{"lon":11.111,"lat":11.111},"relatedMediaType":"pgc","commentSwitch":"1"}]
     * meta : {"total":1,"size":10,"pages":1,"current":1}
     */

    private int code;
    private String message;
    private MetaBean meta;
    private List<DataBean> data;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public MetaBean getMeta() {
        return meta;
    }

    public void setMeta(MetaBean meta) {
        this.meta = meta;
    }

    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class MetaBean {
        /**
         * total : 1
         * size : 10
         * pages : 1
         * current : 1
         */

        private int total;
        private int size;
        private int pages;
        private int current;

        public int getTotal() {
            return total;
        }

        public void setTotal(int total) {
            this.total = total;
        }

        public int getSize() {
            return size;
        }

        public void setSize(int size) {
            this.size = size;
        }

        public int getPages() {
            return pages;
        }

        public void setPages(int pages) {
            this.pages = pages;
        }

        public int getCurrent() {
            return current;
        }

        public void setCurrent(int current) {
            this.current = current;
        }
    }

    public static class DataBean {
        /**
         * contentCode : 71
         * country : 中国
         * releaseTime : 2019-01-01 10:10:10
         * districtCode : 110101
         * relatedCircle : [{"id":"1"},{"title":"圈子1"},{"cover":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"}]
         * city : 北京
         * cityCode : 1101
         * mediaId : 101
         * content : 新鲜事内容
         * cover : ["https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"]
         * mediaGender : f
         * relatedType : CT001
         * relatedTopic : [{"cover":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg","id":"1","title":"话题1"}]
         * province : 北京
         * countryCode : 86
         * showType : ST001
         * id : 71
         * contentType : CT007
         * mediaName : ugc媒体号101
         * mediaSignature : ugc媒体号签名
         * address : 北京市东城区仓南胡同14号
         * relatedMediaId : 1
         * docType : fresh
         * provinceCode : 11
         * realMediaId : 101
         * mediaType : ugc
         * updateTime : 2019-01-01 10:10:10
         * relatedCover : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
         * sort : []
         * priority : 1
         * relatedId : 1
         * mediaIcon : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
         * productCode : PRD001
         * at : [{"mediaType":"pgc","mediaId":"1","mediaName":"pgc媒体号1"}]
         * createTime : 2019-01-01 10:10:10
         * freshType : 1
         * sortOrder : 1
         * district : 东城区额
         * relatedCode : 1
         * anonymous : 0
         * shareUrl : www.baidu.com
         * imageList : [{"sort":"1","url":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"},{"sort":"2","url":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"},{"sort":"3","url":"https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg"}]
         * relatedTitle : 图文1
         * geolocation : {"lon":11.111,"lat":11.111}
         * relatedMediaType : pgc
         * commentSwitch : 1
         */

        private String contentCode;
        private String country;
        private String releaseTime;
        private String districtCode;
        private String city;
        private String cityCode;
        private String mediaId;
        private String content;
        private String mediaGender;
        private String relatedType;
        private String province;
        private String countryCode;
        private String showType;
        private String id;
        private String contentType;
        private String mediaName;
        private String mediaSignature;
        private String address;
        private String relatedMediaId;
        private String docType;
        private String provinceCode;
        private String realMediaId;
        private String mediaType;
        private String updateTime;
        private String relatedCover;
        private String priority;
        private String relatedId;
        private String mediaIcon;
        private String productCode;
        private String createTime;
        private String freshType;
        private String sortOrder;
        private String district;
        private String relatedCode;
        private String anonymous;
        private String shareUrl;
        private String relatedTitle;
        private GeolocationBean geolocation;
        private String relatedMediaType;
        private String commentSwitch;
        private List<String> cover;
        private List<RelatedCircleBean> relatedCircle;
        private List<RelatedTopicBean> relatedTopic;
        private List<AtBean> at;
        private List<?> sort;
        private List<ImageListBean> imageList;

        public String getContentCode() {
            return contentCode;
        }

        public void setContentCode(String contentCode) {
            this.contentCode = contentCode;
        }

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public String getReleaseTime() {
            return releaseTime;
        }

        public void setReleaseTime(String releaseTime) {
            this.releaseTime = releaseTime;
        }

        public String getDistrictCode() {
            return districtCode;
        }

        public void setDistrictCode(String districtCode) {
            this.districtCode = districtCode;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getCityCode() {
            return cityCode;
        }

        public void setCityCode(String cityCode) {
            this.cityCode = cityCode;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getMediaGender() {
            return mediaGender;
        }

        public void setMediaGender(String mediaGender) {
            this.mediaGender = mediaGender;
        }

        public String getRelatedType() {
            return relatedType;
        }

        public void setRelatedType(String relatedType) {
            this.relatedType = relatedType;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getCountryCode() {
            return countryCode;
        }

        public void setCountryCode(String countryCode) {
            this.countryCode = countryCode;
        }

        public String getShowType() {
            return showType;
        }

        public void setShowType(String showType) {
            this.showType = showType;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getContentType() {
            return contentType;
        }

        public void setContentType(String contentType) {
            this.contentType = contentType;
        }

        public String getMediaName() {
            return mediaName;
        }

        public void setMediaName(String mediaName) {
            this.mediaName = mediaName;
        }

        public String getMediaSignature() {
            return mediaSignature;
        }

        public void setMediaSignature(String mediaSignature) {
            this.mediaSignature = mediaSignature;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getRelatedMediaId() {
            return relatedMediaId;
        }

        public void setRelatedMediaId(String relatedMediaId) {
            this.relatedMediaId = relatedMediaId;
        }

        public String getDocType() {
            return docType;
        }

        public void setDocType(String docType) {
            this.docType = docType;
        }

        public String getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(String provinceCode) {
            this.provinceCode = provinceCode;
        }

        public String getRealMediaId() {
            return realMediaId;
        }

        public void setRealMediaId(String realMediaId) {
            this.realMediaId = realMediaId;
        }

        public String getMediaType() {
            return mediaType;
        }

        public void setMediaType(String mediaType) {
            this.mediaType = mediaType;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public String getRelatedCover() {
            return relatedCover;
        }

        public void setRelatedCover(String relatedCover) {
            this.relatedCover = relatedCover;
        }

        public String getPriority() {
            return priority;
        }

        public void setPriority(String priority) {
            this.priority = priority;
        }

        public String getRelatedId() {
            return relatedId;
        }

        public void setRelatedId(String relatedId) {
            this.relatedId = relatedId;
        }

        public String getMediaIcon() {
            return mediaIcon;
        }

        public void setMediaIcon(String mediaIcon) {
            this.mediaIcon = mediaIcon;
        }

        public String getProductCode() {
            return productCode;
        }

        public void setProductCode(String productCode) {
            this.productCode = productCode;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public String getFreshType() {
            return freshType;
        }

        public void setFreshType(String freshType) {
            this.freshType = freshType;
        }

        public String getSortOrder() {
            return sortOrder;
        }

        public void setSortOrder(String sortOrder) {
            this.sortOrder = sortOrder;
        }

        public String getDistrict() {
            return district;
        }

        public void setDistrict(String district) {
            this.district = district;
        }

        public String getRelatedCode() {
            return relatedCode;
        }

        public void setRelatedCode(String relatedCode) {
            this.relatedCode = relatedCode;
        }

        public String getAnonymous() {
            return anonymous;
        }

        public void setAnonymous(String anonymous) {
            this.anonymous = anonymous;
        }

        public String getShareUrl() {
            return shareUrl;
        }

        public void setShareUrl(String shareUrl) {
            this.shareUrl = shareUrl;
        }

        public String getRelatedTitle() {
            return relatedTitle;
        }

        public void setRelatedTitle(String relatedTitle) {
            this.relatedTitle = relatedTitle;
        }

        public GeolocationBean getGeolocation() {
            return geolocation;
        }

        public void setGeolocation(GeolocationBean geolocation) {
            this.geolocation = geolocation;
        }

        public String getRelatedMediaType() {
            return relatedMediaType;
        }

        public void setRelatedMediaType(String relatedMediaType) {
            this.relatedMediaType = relatedMediaType;
        }

        public String getCommentSwitch() {
            return commentSwitch;
        }

        public void setCommentSwitch(String commentSwitch) {
            this.commentSwitch = commentSwitch;
        }

        public List<RelatedCircleBean> getRelatedCircle() {
            return relatedCircle;
        }

        public void setRelatedCircle(List<RelatedCircleBean> relatedCircle) {
            this.relatedCircle = relatedCircle;
        }

        public List<String> getCover() {
            return cover;
        }

        public void setCover(List<String> cover) {
            this.cover = cover;
        }

        public List<RelatedTopicBean> getRelatedTopic() {
            return relatedTopic;
        }

        public void setRelatedTopic(List<RelatedTopicBean> relatedTopic) {
            this.relatedTopic = relatedTopic;
        }

        public List<?> getSort() {
            return sort;
        }

        public void setSort(List<?> sort) {
            this.sort = sort;
        }

        public List<AtBean> getAt() {
            return at;
        }

        public void setAt(List<AtBean> at) {
            this.at = at;
        }

        public List<ImageListBean> getImageList() {
            return imageList;
        }

        public void setImageList(List<ImageListBean> imageList) {
            this.imageList = imageList;
        }

        public static class GeolocationBean {
            /**
             * lon : 11.111
             * lat : 11.111
             */

            private double lon;
            private double lat;

            public double getLon() {
                return lon;
            }

            public void setLon(double lon) {
                this.lon = lon;
            }

            public double getLat() {
                return lat;
            }

            public void setLat(double lat) {
                this.lat = lat;
            }
        }

        public static class RelatedCircleBean {
            /**
             * id : 1
             * title : 圈子1
             * cover : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
             */

            private String id;
            private String title;
            private String cover;

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }

            public String getCover() {
                return cover;
            }

            public void setCover(String cover) {
                this.cover = cover;
            }
        }

        public static class RelatedTopicBean {
            /**
             * cover : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
             * id : 1
             * title : 话题1
             */

            private String cover;
            private String id;
            private String title;

            public String getCover() {
                return cover;
            }

            public void setCover(String cover) {
                this.cover = cover;
            }

            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getTitle() {
                return title;
            }

            public void setTitle(String title) {
                this.title = title;
            }
        }

        public static class AtBean {
            /**
             * mediaType : pgc
             * mediaId : 1
             * mediaName : pgc媒体号1
             */

            private String mediaType;
            private String mediaId;
            private String mediaName;

            public String getMediaType() {
                return mediaType;
            }

            public void setMediaType(String mediaType) {
                this.mediaType = mediaType;
            }

            public String getMediaId() {
                return mediaId;
            }

            public void setMediaId(String mediaId) {
                this.mediaId = mediaId;
            }

            public String getMediaName() {
                return mediaName;
            }

            public void setMediaName(String mediaName) {
                this.mediaName = mediaName;
            }
        }

        public static class ImageListBean {
            /**
             * sort : 1
             * url : https://imgsa.baidu.com/forum/w%3D580%3B/sign=5dd4463e12950a7b75354ecc3aea63d9/bf096b63f6246b601defaf7ce4f81a4c500fa2d0.jpg
             */

            private String sort;
            private String url;

            public String getSort() {
                return sort;
            }

            public void setSort(String sort) {
                this.sort = sort;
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
