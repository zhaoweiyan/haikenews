package com.lcworld.haiwainet.ui.home.bean;

import java.util.List;

public class TestBean {

    /**
     * code : 200
     * message : ok
     * data : [{"country":"United States","relatedCircle":[],"channel":[{"id":"87364687141933056","title":"美国"}],"upCount":0,"mediaId":"10000","onePublish":["PRD001"],"cover":["http://haikenews.static.haiwainet.cn/image/2020/4/13/c4307004-1289-4837-95a6-c18addfd7cb6.jpg"],"breakingList":[],"coverType":null,"shareCount":0,"province":"Missouri","mediaIsIdentification":"1","mediaCount":0,"showType":"ST001","id":"E_1214794275477543206","tag":null,"contentType":"CT003","mediaName":"海外网","contentCount":0,"mediaSignature":null,"author":"夏夏","mediaStatus":"-1","mediaType":"pgc","sort":[],"priority":"1","commentCount":0,"playCount":0,"at":[],"relatedGoods":[],"sortOrder":null,"district":null,"shareUrl":"http://mk.haiwainet.cn/special_templates/hk_template/video/hknews-video/index.html?id=E_1214794275477543206&contentType=CT003","commentSwitch":"1","contentCode":"E_1214794275477543206","releaseTime":"2020-04-13 09:53:27","districtCode":null,"city":"Ralls","cityCode":null,"origin":{"mediaIcon":"http://haikenews.static.haiwainet.cn/image/2019/12/31/34ce2d9a-536a-43db-a257-8db26b3b782c.jpg","mediaIsIdentification":"1","mediaIdentificationType":"0","mediaIsPartner":"1","pgcId":"150512","mediaName":"海外网"},"relatedNews":[],"video":[{"length":"80.9","width":"1280","materialCode":"ae421fa3dd8f4ea9a8651a3584289675","url":"http://haikenews.static.haiwainet.cn/video/2020/4/13/9fc1ec19-f7dc-42bf-8558-eac4a6da933a.mp4","height":"720"}],"title":"若美国2月就听你的采取措施 会挽救更多人生命？福奇：显然是的","updateTimeStamp":"1586742845000","content":null,"mediaGender":null,"relatedTopic":[],"posterUrl":"http://haikenews.static.haiwainet.cn/poster_v6/2020/0413/191c3f17-8ff2-42ab-8aad-bd62b3cc3b83.jpg?id=E_1214794275477543206&contentType=CT003","countryCode":"USA","mediaIdentificationType":"0","pgcId":"147838","summary":"美国国家过敏症和传染病研究所主任福奇12日在接受美媒采访时说，如果早点采取措施，本可以挽救更多人的生命。他说，如果能早一点采取关停等措施，可能情况会有不同。福奇和其他卫生官员在2月中旬就建议特朗普采取\u201c保持距离\u201d等防范措施。","address":null,"relatedTopicId":null,"provinceCode":null,"docType":"video","createTimeStamp":"1586742807000","column":[{"id":"51097664514822144","title":"展会"},{"id":"51095793481945088","title":"美国要闻"},{"id":"51097751013953536","title":"新技术介绍"},{"id":"51095994804342784","title":"投资移民"},{"id":"50244977959243776","title":"美国"},{"id":"51097345647054848","title":"美国生活"},{"id":"51097494016364544","title":"推荐阅读"},{"id":"51097879678423040","title":"视频"},{"id":"51096059878969344","title":"影视娱乐"},{"id":"51097145561976832","title":"精彩瞬间"},{"id":"51096813599592448","title":"城市交流"},{"id":"51097820920418304","title":"名家访谈"},{"id":"51097560638689280","title":"中美科技"},{"id":"51097440975196160","title":"科技前沿"},{"id":"51097073919070208","title":"华美商讯"},{"id":"51096356978298880","title":"美食旅游"}],"collectCount":0,"releaseTimeStamp":"1586742807000","updateTime":"2020-04-13 09:54:05","special":[],"relatedTopicCover":null,"mediaIcon":"http://haikenews.static.haiwainet.cn/image/2019/12/30/40ea5eda-4627-4deb-9318-06c2b067cc58.png","productCode":["PRD010"],"createTime":"2020-04-13 09:53:27","relatedTopicTitle":null,"category":[],"mediaIsPartner":"1","geolocation":{"lon":-91.7115,"lat":39.6244}}]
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
         * country : United States
         * relatedCircle : []
         * channel : [{"id":"87364687141933056","title":"美国"}]
         * upCount : 0
         * mediaId : 10000
         * onePublish : ["PRD001"]
         * cover : ["http://haikenews.static.haiwainet.cn/image/2020/4/13/c4307004-1289-4837-95a6-c18addfd7cb6.jpg"]
         * breakingList : []
         * coverType : null
         * shareCount : 0
         * province : Missouri
         * mediaIsIdentification : 1
         * mediaCount : 0
         * showType : ST001
         * id : E_1214794275477543206
         * tag : null
         * contentType : CT003
         * mediaName : 海外网
         * contentCount : 0
         * mediaSignature : null
         * author : 夏夏
         * mediaStatus : -1
         * mediaType : pgc
         * sort : []
         * priority : 1
         * commentCount : 0
         * playCount : 0
         * at : []
         * relatedGoods : []
         * sortOrder : null
         * district : null
         * shareUrl : http://mk.haiwainet.cn/special_templates/hk_template/video/hknews-video/index.html?id=E_1214794275477543206&contentType=CT003
         * commentSwitch : 1
         * contentCode : E_1214794275477543206
         * releaseTime : 2020-04-13 09:53:27
         * districtCode : null
         * city : Ralls
         * cityCode : null
         * origin : {"mediaIcon":"http://haikenews.static.haiwainet.cn/image/2019/12/31/34ce2d9a-536a-43db-a257-8db26b3b782c.jpg","mediaIsIdentification":"1","mediaIdentificationType":"0","mediaIsPartner":"1","pgcId":"150512","mediaName":"海外网"}
         * relatedNews : []
         * video : [{"length":"80.9","width":"1280","materialCode":"ae421fa3dd8f4ea9a8651a3584289675","url":"http://haikenews.static.haiwainet.cn/video/2020/4/13/9fc1ec19-f7dc-42bf-8558-eac4a6da933a.mp4","height":"720"}]
         * title : 若美国2月就听你的采取措施 会挽救更多人生命？福奇：显然是的
         * updateTimeStamp : 1586742845000
         * content : null
         * mediaGender : null
         * relatedTopic : []
         * posterUrl : http://haikenews.static.haiwainet.cn/poster_v6/2020/0413/191c3f17-8ff2-42ab-8aad-bd62b3cc3b83.jpg?id=E_1214794275477543206&contentType=CT003
         * countryCode : USA
         * mediaIdentificationType : 0
         * pgcId : 147838
         * summary : 美国国家过敏症和传染病研究所主任福奇12日在接受美媒采访时说，如果早点采取措施，本可以挽救更多人的生命。他说，如果能早一点采取关停等措施，可能情况会有不同。福奇和其他卫生官员在2月中旬就建议特朗普采取“保持距离”等防范措施。
         * address : null
         * relatedTopicId : null
         * provinceCode : null
         * docType : video
         * createTimeStamp : 1586742807000
         * column : [{"id":"51097664514822144","title":"展会"},{"id":"51095793481945088","title":"美国要闻"},{"id":"51097751013953536","title":"新技术介绍"},{"id":"51095994804342784","title":"投资移民"},{"id":"50244977959243776","title":"美国"},{"id":"51097345647054848","title":"美国生活"},{"id":"51097494016364544","title":"推荐阅读"},{"id":"51097879678423040","title":"视频"},{"id":"51096059878969344","title":"影视娱乐"},{"id":"51097145561976832","title":"精彩瞬间"},{"id":"51096813599592448","title":"城市交流"},{"id":"51097820920418304","title":"名家访谈"},{"id":"51097560638689280","title":"中美科技"},{"id":"51097440975196160","title":"科技前沿"},{"id":"51097073919070208","title":"华美商讯"},{"id":"51096356978298880","title":"美食旅游"}]
         * collectCount : 0
         * releaseTimeStamp : 1586742807000
         * updateTime : 2020-04-13 09:54:05
         * special : []
         * relatedTopicCover : null
         * mediaIcon : http://haikenews.static.haiwainet.cn/image/2019/12/30/40ea5eda-4627-4deb-9318-06c2b067cc58.png
         * productCode : ["PRD010"]
         * createTime : 2020-04-13 09:53:27
         * relatedTopicTitle : null
         * category : []
         * mediaIsPartner : 1
         * geolocation : {"lon":-91.7115,"lat":39.6244}
         */

        private String country;
        private int upCount;
        private String mediaId;
        private Object coverType;
        private int shareCount;
        private String province;
        private String mediaIsIdentification;
        private int mediaCount;
        private String showType;
        private String id;
        private Object tag;
        private String contentType;
        private String mediaName;
        private int contentCount;
        private Object mediaSignature;
        private String author;
        private String mediaStatus;
        private String mediaType;
        private String priority;
        private int commentCount;
        private int playCount;
        private Object sortOrder;
        private Object district;
        private String shareUrl;
        private String commentSwitch;
        private String contentCode;
        private String releaseTime;
        private Object districtCode;
        private String city;
        private Object cityCode;
        private OriginBean origin;
        private String title;
        private String updateTimeStamp;
        private Object content;
        private Object mediaGender;
        private String posterUrl;
        private String countryCode;
        private String mediaIdentificationType;
        private String pgcId;
        private String summary;
        private Object address;
        private Object relatedTopicId;
        private Object provinceCode;
        private String docType;
        private String createTimeStamp;
        private int collectCount;
        private String releaseTimeStamp;
        private String updateTime;
        private Object relatedTopicCover;
        private String mediaIcon;
        private String createTime;
        private Object relatedTopicTitle;
        private String mediaIsPartner;
        private GeolocationBean geolocation;
        private List<?> relatedCircle;
        private List<ChannelBean> channel;
        private List<String> onePublish;
        private List<String> cover;
        private List<?> breakingList;
        private List<?> sort;
        private List<?> at;
        private List<?> relatedGoods;
        private List<?> relatedNews;
        private List<VideoBean> video;
        private List<?> relatedTopic;
        private List<ColumnBean> column;
        private List<?> special;
        private List<String> productCode;
        private List<?> category;

        public String getCountry() {
            return country;
        }

        public void setCountry(String country) {
            this.country = country;
        }

        public int getUpCount() {
            return upCount;
        }

        public void setUpCount(int upCount) {
            this.upCount = upCount;
        }

        public String getMediaId() {
            return mediaId;
        }

        public void setMediaId(String mediaId) {
            this.mediaId = mediaId;
        }

        public Object getCoverType() {
            return coverType;
        }

        public void setCoverType(Object coverType) {
            this.coverType = coverType;
        }

        public int getShareCount() {
            return shareCount;
        }

        public void setShareCount(int shareCount) {
            this.shareCount = shareCount;
        }

        public String getProvince() {
            return province;
        }

        public void setProvince(String province) {
            this.province = province;
        }

        public String getMediaIsIdentification() {
            return mediaIsIdentification;
        }

        public void setMediaIsIdentification(String mediaIsIdentification) {
            this.mediaIsIdentification = mediaIsIdentification;
        }

        public int getMediaCount() {
            return mediaCount;
        }

        public void setMediaCount(int mediaCount) {
            this.mediaCount = mediaCount;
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

        public Object getTag() {
            return tag;
        }

        public void setTag(Object tag) {
            this.tag = tag;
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

        public int getContentCount() {
            return contentCount;
        }

        public void setContentCount(int contentCount) {
            this.contentCount = contentCount;
        }

        public Object getMediaSignature() {
            return mediaSignature;
        }

        public void setMediaSignature(Object mediaSignature) {
            this.mediaSignature = mediaSignature;
        }

        public String getAuthor() {
            return author;
        }

        public void setAuthor(String author) {
            this.author = author;
        }

        public String getMediaStatus() {
            return mediaStatus;
        }

        public void setMediaStatus(String mediaStatus) {
            this.mediaStatus = mediaStatus;
        }

        public String getMediaType() {
            return mediaType;
        }

        public void setMediaType(String mediaType) {
            this.mediaType = mediaType;
        }

        public String getPriority() {
            return priority;
        }

        public void setPriority(String priority) {
            this.priority = priority;
        }

        public int getCommentCount() {
            return commentCount;
        }

        public void setCommentCount(int commentCount) {
            this.commentCount = commentCount;
        }

        public int getPlayCount() {
            return playCount;
        }

        public void setPlayCount(int playCount) {
            this.playCount = playCount;
        }

        public Object getSortOrder() {
            return sortOrder;
        }

        public void setSortOrder(Object sortOrder) {
            this.sortOrder = sortOrder;
        }

        public Object getDistrict() {
            return district;
        }

        public void setDistrict(Object district) {
            this.district = district;
        }

        public String getShareUrl() {
            return shareUrl;
        }

        public void setShareUrl(String shareUrl) {
            this.shareUrl = shareUrl;
        }

        public String getCommentSwitch() {
            return commentSwitch;
        }

        public void setCommentSwitch(String commentSwitch) {
            this.commentSwitch = commentSwitch;
        }

        public String getContentCode() {
            return contentCode;
        }

        public void setContentCode(String contentCode) {
            this.contentCode = contentCode;
        }

        public String getReleaseTime() {
            return releaseTime;
        }

        public void setReleaseTime(String releaseTime) {
            this.releaseTime = releaseTime;
        }

        public Object getDistrictCode() {
            return districtCode;
        }

        public void setDistrictCode(Object districtCode) {
            this.districtCode = districtCode;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public Object getCityCode() {
            return cityCode;
        }

        public void setCityCode(Object cityCode) {
            this.cityCode = cityCode;
        }

        public OriginBean getOrigin() {
            return origin;
        }

        public void setOrigin(OriginBean origin) {
            this.origin = origin;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getUpdateTimeStamp() {
            return updateTimeStamp;
        }

        public void setUpdateTimeStamp(String updateTimeStamp) {
            this.updateTimeStamp = updateTimeStamp;
        }

        public Object getContent() {
            return content;
        }

        public void setContent(Object content) {
            this.content = content;
        }

        public Object getMediaGender() {
            return mediaGender;
        }

        public void setMediaGender(Object mediaGender) {
            this.mediaGender = mediaGender;
        }

        public String getPosterUrl() {
            return posterUrl;
        }

        public void setPosterUrl(String posterUrl) {
            this.posterUrl = posterUrl;
        }

        public String getCountryCode() {
            return countryCode;
        }

        public void setCountryCode(String countryCode) {
            this.countryCode = countryCode;
        }

        public String getMediaIdentificationType() {
            return mediaIdentificationType;
        }

        public void setMediaIdentificationType(String mediaIdentificationType) {
            this.mediaIdentificationType = mediaIdentificationType;
        }

        public String getPgcId() {
            return pgcId;
        }

        public void setPgcId(String pgcId) {
            this.pgcId = pgcId;
        }

        public String getSummary() {
            return summary;
        }

        public void setSummary(String summary) {
            this.summary = summary;
        }

        public Object getAddress() {
            return address;
        }

        public void setAddress(Object address) {
            this.address = address;
        }

        public Object getRelatedTopicId() {
            return relatedTopicId;
        }

        public void setRelatedTopicId(Object relatedTopicId) {
            this.relatedTopicId = relatedTopicId;
        }

        public Object getProvinceCode() {
            return provinceCode;
        }

        public void setProvinceCode(Object provinceCode) {
            this.provinceCode = provinceCode;
        }

        public String getDocType() {
            return docType;
        }

        public void setDocType(String docType) {
            this.docType = docType;
        }

        public String getCreateTimeStamp() {
            return createTimeStamp;
        }

        public void setCreateTimeStamp(String createTimeStamp) {
            this.createTimeStamp = createTimeStamp;
        }

        public int getCollectCount() {
            return collectCount;
        }

        public void setCollectCount(int collectCount) {
            this.collectCount = collectCount;
        }

        public String getReleaseTimeStamp() {
            return releaseTimeStamp;
        }

        public void setReleaseTimeStamp(String releaseTimeStamp) {
            this.releaseTimeStamp = releaseTimeStamp;
        }

        public String getUpdateTime() {
            return updateTime;
        }

        public void setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
        }

        public Object getRelatedTopicCover() {
            return relatedTopicCover;
        }

        public void setRelatedTopicCover(Object relatedTopicCover) {
            this.relatedTopicCover = relatedTopicCover;
        }

        public String getMediaIcon() {
            return mediaIcon;
        }

        public void setMediaIcon(String mediaIcon) {
            this.mediaIcon = mediaIcon;
        }

        public String getCreateTime() {
            return createTime;
        }

        public void setCreateTime(String createTime) {
            this.createTime = createTime;
        }

        public Object getRelatedTopicTitle() {
            return relatedTopicTitle;
        }

        public void setRelatedTopicTitle(Object relatedTopicTitle) {
            this.relatedTopicTitle = relatedTopicTitle;
        }

        public String getMediaIsPartner() {
            return mediaIsPartner;
        }

        public void setMediaIsPartner(String mediaIsPartner) {
            this.mediaIsPartner = mediaIsPartner;
        }

        public GeolocationBean getGeolocation() {
            return geolocation;
        }

        public void setGeolocation(GeolocationBean geolocation) {
            this.geolocation = geolocation;
        }

        public List<?> getRelatedCircle() {
            return relatedCircle;
        }

        public void setRelatedCircle(List<?> relatedCircle) {
            this.relatedCircle = relatedCircle;
        }

        public List<ChannelBean> getChannel() {
            return channel;
        }

        public void setChannel(List<ChannelBean> channel) {
            this.channel = channel;
        }

        public List<String> getOnePublish() {
            return onePublish;
        }

        public void setOnePublish(List<String> onePublish) {
            this.onePublish = onePublish;
        }

        public List<String> getCover() {
            return cover;
        }

        public void setCover(List<String> cover) {
            this.cover = cover;
        }

        public List<?> getBreakingList() {
            return breakingList;
        }

        public void setBreakingList(List<?> breakingList) {
            this.breakingList = breakingList;
        }

        public List<?> getSort() {
            return sort;
        }

        public void setSort(List<?> sort) {
            this.sort = sort;
        }

        public List<?> getAt() {
            return at;
        }

        public void setAt(List<?> at) {
            this.at = at;
        }

        public List<?> getRelatedGoods() {
            return relatedGoods;
        }

        public void setRelatedGoods(List<?> relatedGoods) {
            this.relatedGoods = relatedGoods;
        }

        public List<?> getRelatedNews() {
            return relatedNews;
        }

        public void setRelatedNews(List<?> relatedNews) {
            this.relatedNews = relatedNews;
        }

        public List<VideoBean> getVideo() {
            return video;
        }

        public void setVideo(List<VideoBean> video) {
            this.video = video;
        }

        public List<?> getRelatedTopic() {
            return relatedTopic;
        }

        public void setRelatedTopic(List<?> relatedTopic) {
            this.relatedTopic = relatedTopic;
        }

        public List<ColumnBean> getColumn() {
            return column;
        }

        public void setColumn(List<ColumnBean> column) {
            this.column = column;
        }

        public List<?> getSpecial() {
            return special;
        }

        public void setSpecial(List<?> special) {
            this.special = special;
        }

        public List<String> getProductCode() {
            return productCode;
        }

        public void setProductCode(List<String> productCode) {
            this.productCode = productCode;
        }

        public List<?> getCategory() {
            return category;
        }

        public void setCategory(List<?> category) {
            this.category = category;
        }

        public static class OriginBean {
            /**
             * mediaIcon : http://haikenews.static.haiwainet.cn/image/2019/12/31/34ce2d9a-536a-43db-a257-8db26b3b782c.jpg
             * mediaIsIdentification : 1
             * mediaIdentificationType : 0
             * mediaIsPartner : 1
             * pgcId : 150512
             * mediaName : 海外网
             */

            private String mediaIcon;
            private String mediaIsIdentification;
            private String mediaIdentificationType;
            private String mediaIsPartner;
            private String pgcId;
            private String mediaName;

            public String getMediaIcon() {
                return mediaIcon;
            }

            public void setMediaIcon(String mediaIcon) {
                this.mediaIcon = mediaIcon;
            }

            public String getMediaIsIdentification() {
                return mediaIsIdentification;
            }

            public void setMediaIsIdentification(String mediaIsIdentification) {
                this.mediaIsIdentification = mediaIsIdentification;
            }

            public String getMediaIdentificationType() {
                return mediaIdentificationType;
            }

            public void setMediaIdentificationType(String mediaIdentificationType) {
                this.mediaIdentificationType = mediaIdentificationType;
            }

            public String getMediaIsPartner() {
                return mediaIsPartner;
            }

            public void setMediaIsPartner(String mediaIsPartner) {
                this.mediaIsPartner = mediaIsPartner;
            }

            public String getPgcId() {
                return pgcId;
            }

            public void setPgcId(String pgcId) {
                this.pgcId = pgcId;
            }

            public String getMediaName() {
                return mediaName;
            }

            public void setMediaName(String mediaName) {
                this.mediaName = mediaName;
            }
        }

        public static class GeolocationBean {
            /**
             * lon : -91.7115
             * lat : 39.6244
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

        public static class ChannelBean {
            /**
             * id : 87364687141933056
             * title : 美国
             */

            private String id;
            private String title;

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

        public static class VideoBean {
            /**
             * length : 80.9
             * width : 1280
             * materialCode : ae421fa3dd8f4ea9a8651a3584289675
             * url : http://haikenews.static.haiwainet.cn/video/2020/4/13/9fc1ec19-f7dc-42bf-8558-eac4a6da933a.mp4
             * height : 720
             */

            private String length;
            private String width;
            private String materialCode;
            private String url;
            private String height;

            public String getLength() {
                return length;
            }

            public void setLength(String length) {
                this.length = length;
            }

            public String getWidth() {
                return width;
            }

            public void setWidth(String width) {
                this.width = width;
            }

            public String getMaterialCode() {
                return materialCode;
            }

            public void setMaterialCode(String materialCode) {
                this.materialCode = materialCode;
            }

            public String getUrl() {
                return url;
            }

            public void setUrl(String url) {
                this.url = url;
            }

            public String getHeight() {
                return height;
            }

            public void setHeight(String height) {
                this.height = height;
            }
        }

        public static class ColumnBean {
            /**
             * id : 51097664514822144
             * title : 展会
             */

            private String id;
            private String title;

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
    }
}
