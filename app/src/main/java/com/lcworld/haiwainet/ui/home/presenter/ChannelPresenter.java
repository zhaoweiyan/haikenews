package com.lcworld.haiwainet.ui.home.presenter;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;
import com.lcworld.haiwainet.ui.home.bean.NewChannelData;
import com.lcworld.haiwainet.ui.home.model.ChannelModel;
import com.lcworld.haiwainet.ui.home.response.NewChannelResponse;
import com.lcworld.haiwainet.ui.home.view.ChannelView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class ChannelPresenter extends MvpRxPresenter<ChannelModel, ChannelView> {

    /**
     * 获取频道
     */
    public void column(Context context, String productCode) {
        if (getView() == null) {
            return;
        }

        if (UserData.getNowToken() != null) {
            getView().showProgressDialog();
            getColumn(context, productCode);
        } else {
            NewChannelData response = LitePalUtils.getInstance().getChannel();
            if (response != null) {
                getView().setData(response.getShowList(), response.getHiddenList(), null, null, 0);
            }else{
                getColumn(context, productCode);
            }
        }

    }

    private void getColumn(Context context, String productCode) {
        getModel().column(context, productCode).subscribe(new Subscriber<NewChannelResponse>() {
            @Override
            public void onCompleted() {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onError(Throwable e) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                NewChannelData response = LitePalUtils.getInstance().getChannel();
                if (response != null) {
                    getView().setData(response.getShowList(), response.getHiddenList(), null, null, 0);
                }
            }

            @Override
            public void onNext(NewChannelResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if (mResponse != null) {
                    if ("200".equals(mResponse.getCode()) && mResponse.getData() != null) {
                        getView().setData(mResponse.getData().getShowList(), mResponse.getData().getHiddenList(), null, null, 0);
                    } else if (!TextUtils.isEmpty(mResponse.getMessage())) {
                        getView().showToast(mResponse.getMessage());
                    }
                }
            }
        });
    }

    public void saveCloumns(List<NewChannelBean> cloumIds) {
        if (getView() == null) {
            return;
        }
        getModel().saveColumn(cloumIds).subscribe(new Subscriber<BaseResponse>() {
            @Override
            public void onCompleted() {

            }

            @Override
            public void onError(Throwable e) {
                Log.e("TAG", "e" + e.getMessage());
            }

            @Override
            public void onNext(BaseResponse mResponse) {
                Log.e("TAG", "hhhhhhhhhhhhhh");
            }
        });
    }
}
