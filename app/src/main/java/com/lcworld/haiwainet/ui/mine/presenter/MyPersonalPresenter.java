package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.MessageAllCountBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingListBean;
import com.lcworld.haiwainet.ui.mine.bean.UserDetailsResponse;
import com.lcworld.haiwainet.ui.mine.model.MyPersonalModel;
import com.lcworld.haiwainet.ui.mine.view.MyPersonalView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 我的 Presenter 层
 * Created by Lenovo on 2017/11/23.
 */

public class MyPersonalPresenter extends MvpRxPresenter<MyPersonalModel, MyPersonalView> {
    /**
     * 登陆或注册成功后获取用户信息
     */
    public void getUserInfo(String mediaType, String mediaId) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().getUserInfo(mediaType, mediaId).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<UserBean>>>(getView()) {


            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<List<UserBean>> userResponse) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().getUserInfoSucc(userResponse.getData());
            }
        });
    }

    public void getAuthorizationBinding(String loginType, String thirdCode, String thirdToken) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().getAuthorizationBinding(loginType, thirdCode, thirdToken).subscribe(new RxSubscriberCallBack<ThirdBindingBean>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(ThirdBindingBean thirdBindingBean) {
                if (getView() == null) {
                    return;
                }
                getView().thirdBindingSucc(thirdBindingBean);
            }
        });
    }

    public void getAuthorizationRelieve(String loginType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().getAuthorizationRelieve(loginType).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (getView() == null) {
                    return;
                }
                getView().thirdUnbindingSucc(baseResponse, loginType);
            }
        });
    }


    public void message() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().message().subscribe(new RxSubscriberCallBack<MessageAllCountBean>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(MessageAllCountBean messageAllCountBean) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                //第三方没做呢接口 10.16
                getView().message(messageAllCountBean);
            }
        });
    }

    /**
     * 三方登陆验证
     */
    public void thirdpartlogin(String loginType, String userId, String weiboToken) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().thirdpartlogin(loginType, userId, weiboToken).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> userResponse) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                //第三方没做呢接口 10.16
                getView().thirdpartloginSucc(userResponse.getData());
            }
        });
    }

    public void getAuthorizationList() {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().getAuthorizationList().subscribe(new RxSubscriberCallBack<ThirdBindingListBean>(getView()) {

            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().dismissProgressDialog();
                getView().loginError(message);
            }

            @Override
            public void onSuccess(ThirdBindingListBean thirdBindingListBean) {
                if (getView() == null) {
                    return;
                }
                getView().thirdBindingListSucc(thirdBindingListBean);
            }
        });
    }

}
