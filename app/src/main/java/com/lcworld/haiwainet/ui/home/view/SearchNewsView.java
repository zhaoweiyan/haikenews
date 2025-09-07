package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 搜索新闻
 */
public interface SearchNewsView extends SearchBaseView {

    public void setData(List<BaseSearchBean> list);

    /**
     * 不感兴趣设置成功
     */
    public void setNewUninterested();

    public void setHaikeData(List<SearchHaikeHaoBean> list);

}
