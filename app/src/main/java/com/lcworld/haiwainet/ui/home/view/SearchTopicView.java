package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 搜索新鲜事
 */
public interface SearchTopicView extends SearchBaseView {

    public void setData(List<BaseSearchBean> list);

}
