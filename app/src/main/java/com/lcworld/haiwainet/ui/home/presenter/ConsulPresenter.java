package com.lcworld.haiwainet.ui.home.presenter;

import android.content.Context;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.ChildChannelResponse;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.modelimpl.ConsulModel;
import com.lcworld.haiwainet.ui.home.view.ConsulView;
import com.lcworld.haiwainet.ui.nearby.model.DiscoverModel;
import com.lcworld.haiwainet.ui.nearby.presenter.BasePresenter;
import com.lcworld.haiwainet.ui.nearby.view.DiscoverBannerView;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 附近的人
 */

public class ConsulPresenter extends BasePresenter<ConsulModel, ConsulView> {
    public void consulChannel(String channelCode) {
        model.consulChannel(channelCode).subscribe(new RxSubscriberCallBack<ChildChannelResponse>(getView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(ChildChannelResponse childChannelResponse) {
                if(getView()==null){
                    return;
                }
                getView().setChannelData(childChannelResponse.getData());
            }
        });
    }
    public void securityReminder(String contentType, String columnId, String sort, BaseSwitch baseSwitch) {
        model.securityReminder(contentType, columnId, sort, baseSwitch).subscribe(new RxSubscriberCallBack<SecurityReminderBean>(getView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(SecurityReminderBean securityReminderBean) {
                if(getView()==null){
                    return;
                }
                getView().setSecurityReminderData(securityReminderBean.getData());
            }
        });
    }
    @Override
    protected void onViewDestroy() {

    }
    public void queryOtherNews(int pageNum, String contentType, String channelId, String columnId, String circleId, String sort, String mediaId, String mediaType, BaseSwitch baseSwitch) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            getView().dismissProgressDialog();
            getView().stopRefresh();
            return;
        }

        model.queryOtherNews(pageNum, contentType, channelId, columnId, "", circleId, sort, mediaId, mediaType, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
            }

            @Override
            public void onSuccess(BaseSearchResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().stopRefresh();
                List<BaseSearchBean> data = mResponse.getData();
                if (pageNum == 1 && data != null && data.size() > 0 && StringUtil.isNotNull(channelId)) {
                    LitePalUtils.getInstance().saveOtherNewsCache(mResponse, channelId);
                }
                getView().setData(data);
            }
        });
    }
}
