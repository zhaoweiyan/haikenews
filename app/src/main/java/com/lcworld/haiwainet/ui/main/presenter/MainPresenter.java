package com.lcworld.haiwainet.ui.main.presenter;

import android.content.Context;
import android.text.TextUtils;

import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.SharePreferenceUtils;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.video.SpalshJzvdstd;
import com.lcworld.haiwainet.ui.home.bean.AdResponse;
import com.lcworld.haiwainet.ui.home.bean.AdVertIdBean;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.main.bean.ProtocolBeanAbstract;
import com.lcworld.haiwainet.ui.main.model.MainModle;
import com.lcworld.haiwainet.ui.main.view.MainView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by JokerWan on 2018/6/5.
 * WeChat: wjc398556712
 * Function:
 */

public class MainPresenter extends MvpRxPresenter<MainModle, MainView> {
    /**
     *
     */
    public void visitorLogin(Context mContext) {

        if (UserData.getSgcLoginInfo() != null) return;

        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().visitorLogin(mContext).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() != null) {
                    getView().showToast(message);
                }
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> protocolBean) {
                if (protocolBean != null && protocolBean.getData() != null) {
                    UserData.setSgcLoginInfo(protocolBean.getData());
                }
            }

        });
    }

    public void getProductProtocol() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().getProductProtocol().subscribe(new RxSubscriberCallBack<ProtocolBeanAbstract>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() != null)
                    getView().showToast(message);
            }

            @Override
            public void onSuccess(ProtocolBeanAbstract protocolBeanAbstract) {
                if (getView() != null)
                    getView().setProductProtocol(protocolBeanAbstract);
            }

        });
    }

    public void getSplashContent(SpalshJzvdstd spalshJzvdstd, float ratio) {
        getModel().getSplashAd(3, ratio).subscribe(new RxSubscriberCallBack<AdResponse>(null) {

            @Override
            public void onFailed(String message) {
                getAdVert(1);
            }

            @Override
            public void onSuccess(AdResponse mResponse) {
                SharePreferenceUtils.SplashSp sp = SharePreferenceUtils.getSplashSp();
                if (mResponse != null && mResponse.getData() != null && mResponse.getData().getContentMaterialList() != null && mResponse.getData().getContentMaterialList().size() > 0) {
                    sp.saveAdContent(new Gson().toJson(mResponse.getData()));
                } else {
                    sp.removeAdContent();
                }
                getAdVert(1);
            }
        });
    }

    public void getAdVert(int id) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().getAdVert(id).subscribe(new RxSubscriberCallBack<BaseDataResponse<AdVertBean>>(getView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<AdVertBean> baseResponse) {
                SharePreferenceUtils.SplashSp sp = SharePreferenceUtils.getSplashSp();
                if (baseResponse.getData() != null) {
                    AdContentBean cacheAdContentBean = null;
                    if (StringUtil.isNotNull(sp.getAdContent())) {
                        cacheAdContentBean = new Gson().fromJson(sp.getAdContent(), AdContentBean.class);
                    }
                    cacheAdContentBean = StringUtil.adVertToAdContentBean(cacheAdContentBean, baseResponse.getData());
                    sp.saveAdContent(new Gson().toJson(cacheAdContentBean));
                }

            }
        });
    }

    public void getJPushMessage(Context mContext) {
        long lastTime = SharedPrefHelper.getInstance(SoftApplication.softApplication).getJpushLasttime();
        getModel().getJPushMessage(mContext, lastTime).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<PushData>>>(null) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<PushData>> mResponse) {
                if (mResponse != null && mResponse.getData() != null && mResponse.getData().size() > 0 && getView() != null) {
                    getView().getJPushMessageSucc(mResponse.getData());
                }
            }
        });
    }
}