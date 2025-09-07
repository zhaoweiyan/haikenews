package com.lcworld.haiwainet.ui.home.view;

import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.TopCircleCardBean;

import java.util.List;

import mvp.cn.common.DoClickRefreshMvpView;


/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */
public interface RecommendView extends DoClickRefreshMvpView {

    void getTopCircleSucc(TopCircleCardBean topCircleCardBean);


    void getSpecialVideoSucc(List<BaseSearchBean> baseSearchBean);

    /**
     * 推荐
     */
    void setData(List<BaseSearchBean> data, int action);

    void stopRefresh(int action);

    void setAdData(AdContentBean data);
    void setAdDataFail();

    void setAdVertDataTop(AdVertBean adVertBean);
    void setAdVertDataRandom(AdVertBean adVertBean);
    void setAdVertDataTopFail();
    void setAdVertDataRandomFail();
    void setTopDataFail();

    void setTopData(List<BaseSearchBean> data);
    void setAdPaper(AdVertBean adVertBean);
}
