package com.lcworld.haiwainet.ui.home.bean;


import java.io.Serializable;

public class ScanLoginBean  implements Serializable {

    /**
     * code : 200
     * message : null
     * data : {"pgc":{"pgcId":137439,"correlationId":null,"name":"","password":"25d55ad283aa400af464c76d713c07ad","pgcEmail":"test@haiwainet.com","nickName":"","aboutAuthor":"","logo":"","locationCode":"","address":"","industryCode":"","identificationType":1,"cardType":null,"cardNo":"","auditStatus":"AUDIT-01","status":null,"isIdentification":null,"isPartner":null,"createTime":1571814727547,"updateTime":1571971632318,"organization":{},"company":{},"person":{}},"ugc":{"mediaId":137560,"phone":"12345678","email":"test@123.com","mediaName":"124","password":"25d55ad283aa400af464c76d713c07ad","gender":"m","sourceType":"2","icon":"http://haikenews.static.haiwainet.cn/images/2019/7/4/1702a7f2-a185-446e-be77-f1bffb9ca600.png","cover":"","address":"","latitude":null,"longitude":null,"auditStatus":"AUDIT-01","status":0,"countryCode":86,"createTime":1571896698000,"updateTime":1571971638000}}
     */

    private int code;
    private String message;
    private DataBean data;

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

    public DataBean getData() {
        return data;
    }

    public void setData(DataBean data) {
        this.data = data;
    }

    public static class DataBean {
        /**
         * pgc : {"pgcId":137439,"correlationId":null,"name":"","password":"25d55ad283aa400af464c76d713c07ad","pgcEmail":"test@haiwainet.com","nickName":"","aboutAuthor":"","logo":"","locationCode":"","address":"","industryCode":"","identificationType":1,"cardType":null,"cardNo":"","auditStatus":"AUDIT-01","status":null,"isIdentification":null,"isPartner":null,"createTime":1571814727547,"updateTime":1571971632318,"organization":{},"company":{},"person":{}}
         * ugc : {"mediaId":137560,"phone":"12345678","email":"test@123.com","mediaName":"124","password":"25d55ad283aa400af464c76d713c07ad","gender":"m","sourceType":"2","icon":"http://haikenews.static.haiwainet.cn/images/2019/7/4/1702a7f2-a185-446e-be77-f1bffb9ca600.png","cover":"","address":"","latitude":null,"longitude":null,"auditStatus":"AUDIT-01","status":0,"countryCode":86,"createTime":1571896698000,"updateTime":1571971638000}
         */

        private PgcBean pgc;
        private UgcBean ugc;

        public PgcBean getPgc() {
            return pgc;
        }

        public void setPgc(PgcBean pgc) {
            this.pgc = pgc;
        }

        public UgcBean getUgc() {
            return ugc;
        }

        public void setUgc(UgcBean ugc) {
            this.ugc = ugc;
        }

        public static class PgcBean {
            /**
             * pgcId : 137439
             * correlationId : null
             * name :
             * password : 25d55ad283aa400af464c76d713c07ad
             * pgcEmail : test@haiwainet.com
             * nickName :
             * aboutAuthor :
             * logo :
             * locationCode :
             * address :
             * industryCode :
             * identificationType : 1
             * cardType : null
             * cardNo :
             * auditStatus : AUDIT-01
             * status : null
             * isIdentification : null
             * isPartner : null
             * createTime : 1571814727547
             * updateTime : 1571971632318
             * organization : {}
             * company : {}
             * person : {}
             */

            private int pgcId;
            private Object correlationId;
            private String name;
            private String password;
            private String pgcEmail;
            private String nickName;
            private String aboutAuthor;
            private String logo;
            private String locationCode;
            private String address;
            private String industryCode;
            private int identificationType;
            private Object cardType;
            private String cardNo;
            private String auditStatus;
            private Object status;
            private Object isIdentification;
            private Object isPartner;
            private long createTime;
            private long updateTime;
            private OrganizationBean organization;
            private CompanyBean company;
            private PersonBean person;

            public int getPgcId() {
                return pgcId;
            }

            public void setPgcId(int pgcId) {
                this.pgcId = pgcId;
            }

            public Object getCorrelationId() {
                return correlationId;
            }

            public void setCorrelationId(Object correlationId) {
                this.correlationId = correlationId;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public String getPassword() {
                return password;
            }

            public void setPassword(String password) {
                this.password = password;
            }

            public String getPgcEmail() {
                return pgcEmail;
            }

            public void setPgcEmail(String pgcEmail) {
                this.pgcEmail = pgcEmail;
            }

            public String getNickName() {
                return nickName;
            }

            public void setNickName(String nickName) {
                this.nickName = nickName;
            }

            public String getAboutAuthor() {
                return aboutAuthor;
            }

            public void setAboutAuthor(String aboutAuthor) {
                this.aboutAuthor = aboutAuthor;
            }

            public String getLogo() {
                return logo;
            }

            public void setLogo(String logo) {
                this.logo = logo;
            }

            public String getLocationCode() {
                return locationCode;
            }

            public void setLocationCode(String locationCode) {
                this.locationCode = locationCode;
            }

            public String getAddress() {
                return address;
            }

            public void setAddress(String address) {
                this.address = address;
            }

            public String getIndustryCode() {
                return industryCode;
            }

            public void setIndustryCode(String industryCode) {
                this.industryCode = industryCode;
            }

            public int getIdentificationType() {
                return identificationType;
            }

            public void setIdentificationType(int identificationType) {
                this.identificationType = identificationType;
            }

            public Object getCardType() {
                return cardType;
            }

            public void setCardType(Object cardType) {
                this.cardType = cardType;
            }

            public String getCardNo() {
                return cardNo;
            }

            public void setCardNo(String cardNo) {
                this.cardNo = cardNo;
            }

            public String getAuditStatus() {
                return auditStatus;
            }

            public void setAuditStatus(String auditStatus) {
                this.auditStatus = auditStatus;
            }

            public Object getStatus() {
                return status;
            }

            public void setStatus(Object status) {
                this.status = status;
            }

            public Object getIsIdentification() {
                return isIdentification;
            }

            public void setIsIdentification(Object isIdentification) {
                this.isIdentification = isIdentification;
            }

            public Object getIsPartner() {
                return isPartner;
            }

            public void setIsPartner(Object isPartner) {
                this.isPartner = isPartner;
            }

            public long getCreateTime() {
                return createTime;
            }

            public void setCreateTime(long createTime) {
                this.createTime = createTime;
            }

            public long getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(long updateTime) {
                this.updateTime = updateTime;
            }

            public OrganizationBean getOrganization() {
                return organization;
            }

            public void setOrganization(OrganizationBean organization) {
                this.organization = organization;
            }

            public CompanyBean getCompany() {
                return company;
            }

            public void setCompany(CompanyBean company) {
                this.company = company;
            }

            public PersonBean getPerson() {
                return person;
            }

            public void setPerson(PersonBean person) {
                this.person = person;
            }

            public static class OrganizationBean {
            }

            public static class CompanyBean {
            }

            public static class PersonBean {
            }
        }

        public static class UgcBean {
            /**
             * mediaId : 137560
             * phone : 12345678
             * email : test@123.com
             * mediaName : 124
             * password : 25d55ad283aa400af464c76d713c07ad
             * gender : m
             * sourceType : 2
             * icon : http://haikenews.static.haiwainet.cn/images/2019/7/4/1702a7f2-a185-446e-be77-f1bffb9ca600.png
             * cover :
             * address :
             * latitude : null
             * longitude : null
             * auditStatus : AUDIT-01
             * status : 0
             * countryCode : 86
             * createTime : 1571896698000
             * updateTime : 1571971638000
             */

            private int mediaId;
            private String phone;
            private String email;
            private String mediaName;
            private String password;
            private String gender;
            private String sourceType;
            private String icon;
            private String cover;
            private String address;
            private Object latitude;
            private Object longitude;
            private String auditStatus;
            private int status;
            private int countryCode;
            private long createTime;
            private long updateTime;

            public int getMediaId() {
                return mediaId;
            }

            public void setMediaId(int mediaId) {
                this.mediaId = mediaId;
            }

            public String getPhone() {
                return phone;
            }

            public void setPhone(String phone) {
                this.phone = phone;
            }

            public String getEmail() {
                return email;
            }

            public void setEmail(String email) {
                this.email = email;
            }

            public String getMediaName() {
                return mediaName;
            }

            public void setMediaName(String mediaName) {
                this.mediaName = mediaName;
            }

            public String getPassword() {
                return password;
            }

            public void setPassword(String password) {
                this.password = password;
            }

            public String getGender() {
                return gender;
            }

            public void setGender(String gender) {
                this.gender = gender;
            }

            public String getSourceType() {
                return sourceType;
            }

            public void setSourceType(String sourceType) {
                this.sourceType = sourceType;
            }

            public String getIcon() {
                return icon;
            }

            public void setIcon(String icon) {
                this.icon = icon;
            }

            public String getCover() {
                return cover;
            }

            public void setCover(String cover) {
                this.cover = cover;
            }

            public String getAddress() {
                return address;
            }

            public void setAddress(String address) {
                this.address = address;
            }

            public Object getLatitude() {
                return latitude;
            }

            public void setLatitude(Object latitude) {
                this.latitude = latitude;
            }

            public Object getLongitude() {
                return longitude;
            }

            public void setLongitude(Object longitude) {
                this.longitude = longitude;
            }

            public String getAuditStatus() {
                return auditStatus;
            }

            public void setAuditStatus(String auditStatus) {
                this.auditStatus = auditStatus;
            }

            public int getStatus() {
                return status;
            }

            public void setStatus(int status) {
                this.status = status;
            }

            public int getCountryCode() {
                return countryCode;
            }

            public void setCountryCode(int countryCode) {
                this.countryCode = countryCode;
            }

            public long getCreateTime() {
                return createTime;
            }

            public void setCreateTime(long createTime) {
                this.createTime = createTime;
            }

            public long getUpdateTime() {
                return updateTime;
            }

            public void setUpdateTime(long updateTime) {
                this.updateTime = updateTime;
            }
        }
    }
}
