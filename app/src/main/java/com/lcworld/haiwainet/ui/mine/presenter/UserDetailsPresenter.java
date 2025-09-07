package com.lcworld.haiwainet.ui.mine.presenter;

import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.main.bean.PutImagesResponse;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassResponse;
import com.lcworld.haiwainet.ui.mine.model.UserDetailsModel;
import com.lcworld.haiwainet.ui.mine.view.UserDetailsView;

import java.util.List;

import mvp.cn.rx.MvpRxPresenter;

/**
 * Created by weiyan on 2021/04/15 0014.
 * 用户信息
 */

public class UserDetailsPresenter extends MvpRxPresenter<UserDetailsModel, UserDetailsView> {

    /**
     * 用户详情
     */
    public void getUserDetails(String mediaId) {
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().getUserDetails(mediaId).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getSucc(mResponse.getData());
            }
        });
    }

    /**
     * 修改用户信息
     */
    public void updateUserInfo(LoginBean loginBean) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().updateUserInfo(loginBean).subscribe(new RxSubscriberCallBack<BaseDataResponse<LoginBean>>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<LoginBean> loginResponse) {
                if (getView() == null) {
                    return;
                }
                getView().modifySucc(loginResponse.getData());
            }
        });
    }

    /**
     * //意见反馈
     *
     * @param suggestion
     * @param dicValue
     * @param imageList
     * @param dicKey
     * @param phone
     */
    public void getCoupleBack(String suggestion, String phone, List<String> imageList, String dicKey, String dicValue) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog("提交中...");
        getModel().getCoupleBack(suggestion, phone, imageList, dicKey, dicValue).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getSucce(baseResponse);
            }

        });
    }



    public void putImage(String[] files,Boolean isCompress) {

        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().putImage(files, isCompress).subscribe(new RxSubscriberCallBack<PutImagesResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(PutImagesResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().getImgSucc(mResponse.getData());
            }

        });
    }

    public void getQuestion(String indexCode,int status) {

        if (!getView().nbtstat()) {
            return;
        }
        getView().showProgressDialog();
        getModel().getQuestion(indexCode,status).subscribe(new RxSubscriberCallBack<QuestionClassResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(QuestionClassResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                if(mResponse.getData()==null){
                    return;
                }
                getView().getQuestion(mResponse.getData());
            }

        });
    }
}
