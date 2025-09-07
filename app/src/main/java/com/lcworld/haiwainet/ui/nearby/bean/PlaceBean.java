package com.lcworld.haiwainet.ui.nearby.bean;

import java.util.List;

/**
 * Created by 李振强 on 2019/4/1.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class PlaceBean {

        /**
         * result : {"formatted_address":"河北省保定市阜平县","business":"","sematic_description":"小铁工南853米","cityCode":307,"roads":[],"location":{"lng":114.41154490205204,"lat":39.02646669270659},"poiRegions":[],"pois":[],"addressComponent":{"city_level":2,"country":"中国","town":"","distance":"","city":"保定市","adcode":"130624","country_code_iso":"CHN","country_code_iso2":"CN","country_code":0,"province":"河北省","street":"","district":"阜平县","street_number":"","direction":""}}
         * status : 0
         */

        private ResultBean result;
        private int status;

        public ResultBean getResult() {
            return result;
        }

        public void setResult(ResultBean result) {
            this.result = result;
        }

        public int getStatus() {
            return status;
        }

        public void setStatus(int status) {
            this.status = status;
        }

        public static class ResultBean {
            /**
             * formatted_address : 河北省保定市阜平县
             * business :
             * sematic_description : 小铁工南853米
             * cityCode : 307
             * roads : []
             * location : {"lng":114.41154490205204,"lat":39.02646669270659}
             * poiRegions : []
             * pois : []
             * addressComponent : {"city_level":2,"country":"中国","town":"","distance":"","city":"保定市","adcode":"130624","country_code_iso":"CHN","country_code_iso2":"CN","country_code":0,"province":"河北省","street":"","district":"阜平县","street_number":"","direction":""}
             */

            private String formatted_address;
            private String business;
            private String sematic_description;
            private int cityCode;
            private LocationBean location;
            private AddressComponentBean addressComponent;
            private List<?> roads;
            private List<?> poiRegions;
            private List<?> pois;

            public String getFormatted_address() {
                return formatted_address;
            }

            public void setFormatted_address(String formatted_address) {
                this.formatted_address = formatted_address;
            }

            public String getBusiness() {
                return business;
            }

            public void setBusiness(String business) {
                this.business = business;
            }

            public String getSematic_description() {
                return sematic_description;
            }

            public void setSematic_description(String sematic_description) {
                this.sematic_description = sematic_description;
            }

            public int getCityCode() {
                return cityCode;
            }

            public void setCityCode(int cityCode) {
                this.cityCode = cityCode;
            }

            public LocationBean getLocation() {
                return location;
            }

            public void setLocation(LocationBean location) {
                this.location = location;
            }

            public AddressComponentBean getAddressComponent() {
                return addressComponent;
            }

            public void setAddressComponent(AddressComponentBean addressComponent) {
                this.addressComponent = addressComponent;
            }

            public List<?> getRoads() {
                return roads;
            }

            public void setRoads(List<?> roads) {
                this.roads = roads;
            }

            public List<?> getPoiRegions() {
                return poiRegions;
            }

            public void setPoiRegions(List<?> poiRegions) {
                this.poiRegions = poiRegions;
            }

            public List<?> getPois() {
                return pois;
            }

            public void setPois(List<?> pois) {
                this.pois = pois;
            }

            public static class LocationBean {
                /**
                 * lng : 114.41154490205204
                 * lat : 39.02646669270659
                 */

                private double lng;
                private double lat;

                public double getLng() {
                    return lng;
                }

                public void setLng(double lng) {
                    this.lng = lng;
                }

                public double getLat() {
                    return lat;
                }

                public void setLat(double lat) {
                    this.lat = lat;
                }
            }

            public static class AddressComponentBean {
                /**
                 * city_level : 2
                 * country : 中国
                 * town :
                 * distance :
                 * city : 保定市
                 * adcode : 130624
                 * country_code_iso : CHN
                 * country_code_iso2 : CN
                 * country_code : 0
                 * province : 河北省
                 * street :
                 * district : 阜平县
                 * street_number :
                 * direction :
                 */

                private int city_level;
                private String country;
                private String town;
                private String distance;
                private String city;
                private String adcode;
                private String country_code_iso;
                private String country_code_iso2;
                private int country_code;
                private String province;
                private String street;
                private String district;
                private String street_number;
                private String direction;

                public int getCity_level() {
                    return city_level;
                }

                public void setCity_level(int city_level) {
                    this.city_level = city_level;
                }

                public String getCountry() {
                    return country;
                }

                public void setCountry(String country) {
                    this.country = country;
                }

                public String getTown() {
                    return town;
                }

                public void setTown(String town) {
                    this.town = town;
                }

                public String getDistance() {
                    return distance;
                }

                public void setDistance(String distance) {
                    this.distance = distance;
                }

                public String getCity() {
                    return city;
                }

                public void setCity(String city) {
                    this.city = city;
                }

                public String getAdcode() {
                    return adcode;
                }

                public void setAdcode(String adcode) {
                    this.adcode = adcode;
                }

                public String getCountry_code_iso() {
                    return country_code_iso;
                }

                public void setCountry_code_iso(String country_code_iso) {
                    this.country_code_iso = country_code_iso;
                }

                public String getCountry_code_iso2() {
                    return country_code_iso2;
                }

                public void setCountry_code_iso2(String country_code_iso2) {
                    this.country_code_iso2 = country_code_iso2;
                }

                public int getCountry_code() {
                    return country_code;
                }

                public void setCountry_code(int country_code) {
                    this.country_code = country_code;
                }

                public String getProvince() {
                    return province;
                }

                public void setProvince(String province) {
                    this.province = province;
                }

                public String getStreet() {
                    return street;
                }

                public void setStreet(String street) {
                    this.street = street;
                }

                public String getDistrict() {
                    return district;
                }

                public void setDistrict(String district) {
                    this.district = district;
                }

                public String getStreet_number() {
                    return street_number;
                }

                public void setStreet_number(String street_number) {
                    this.street_number = street_number;
                }

                public String getDirection() {
                    return direction;
                }

                public void setDirection(String direction) {
                    this.direction = direction;
                }
            }
        }
    }

