package com.lcworld.haiwainet.ui.attention.bean;

import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.nearby.bean.TopicsBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/20.
 * 描述 关注列表解析类
 */
public class AttentionResponse extends BaseResponse {

    /**
     * status : 200
     * message : success
     * data : [{"siteId":null,"status":null,"createTime":1509621744000,"lastModifyTime":1509621747000,"countryId":1,"countryName":"中国","id":1}]
     */

    private List<TopicsBean> data;
    private String concern;    //y取data获取关注列表   n取peoples取推荐的人
    private List<SearchHaikeHaoBean> peoples;
    private String concernCount;

    public String getConcern() {
        return concern;
    }

    public void setConcern(String concern) {
        this.concern = concern;
    }

    public List<SearchHaikeHaoBean> getPeoples() {
        return peoples;
    }

    public void setPeoples(List<SearchHaikeHaoBean> peoples) {
        this.peoples = peoples;
    }

    public List<TopicsBean> getData() {
        return data;
    }


    public void setData(List<TopicsBean> data) {
        this.data = data;
    }


    public String getConcernCount() {
        return concernCount;
    }

    public void setConcernCount(String concernCount) {
        this.concernCount = concernCount;
    }



}
