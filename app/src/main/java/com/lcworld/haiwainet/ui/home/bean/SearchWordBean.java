package com.lcworld.haiwainet.ui.home.bean;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

/**
 * 作者 Wang
 * 日期 2017/12/13.
 * 描述 搜索热词记录
 */

public class SearchWordBean extends DataSupport implements Serializable {


    /**
     * "createTime": "2019-01-01 10:10:10",
     * "weight": 1,
     * "id": "XGZbcW0BDUPUI-KN69rA",
     * "hot": 1,
     * "word": "bb",
     * "status": 1
     */
    private String createTime;
    private int weight;
    private String id;
    private int hot;
    private String word;
    private int status;

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getHot() {
        return hot;
    }

    public void setHot(int hot) {
        this.hot = hot;
    }

    public String getWord() {
        return word;
    }

    public void setWord(String word) {
        this.word = word;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }
}
