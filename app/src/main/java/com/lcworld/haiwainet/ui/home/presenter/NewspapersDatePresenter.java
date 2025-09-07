package com.lcworld.haiwainet.ui.home.presenter;

import android.text.TextUtils;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;
import com.lcworld.haiwainet.ui.home.model.NewspapersDateModel;
import com.lcworld.haiwainet.ui.home.view.NewspapersDateView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

import mvp.cn.rx.MvpRxPresenter;
import rx.Subscriber;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述
 */

public class NewspapersDatePresenter extends MvpRxPresenter<NewspapersDateModel, NewspapersDateView> {

    /**
     * 获取最新日期
     */
    public void getDate(Boolean isHw) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            List<TitleBean> list = LitePalUtils.getInstance().getPeoplePaperDate();
            if (list != null && list.size() > 0) {
                if (getView() == null) {
                    return;
                }
                getView().setTitleData(list);
            }
        } else {
            getModel().getDate(isHw).subscribe(new Subscriber<TitleResponse>() {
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
                    List<TitleBean> list = LitePalUtils.getInstance().getPeoplePaperDate();
                    if (list != null && list.size() > 0) {
                        getView().setTitleData(list);
                    }
                }

                @Override
                public void onNext(TitleResponse mResponse) {
                    if (getView() == null) {
                        return;
                    }
                    if (mResponse != null && mResponse.getData() != null && mResponse.getData().size() > 0) {
                        getView().setTitleData(mResponse.getData());
                        LitePalUtils.getInstance().savePeoplePaperDate(mResponse.getData());
                    } else {
                        if (mResponse != null && mResponse.getResult() != null && !TextUtils.isEmpty(mResponse.getResult().getErrorMsg())) {
                            getView().showToast(mResponse.getResult().getErrorMsg());
                        }
                        List<TitleBean> list = LitePalUtils.getInstance().getPeoplePaperDate();
                        if (list != null && list.size() > 0) {
                            getView().setTitleData(list);
                        }
                    }
                }
            });

        }
    }

    /**
     * 人民日报电子报-版面接口
     */
    public void getNewsPaper(String currentDate, Boolean isHw, String show_width, String show_height) {
//        List<LayoutBean> list = LitePalUtils.getInstance().getPeoplePaperLayout(currentDate, isHw);
//        if (list != null && list.size() > 0) {
//            if (getView() == null) {
//                return;
//            }
//            getView().setLayoutData(list);
//        } else {
            setData(currentDate, isHw, show_width, show_height);
//        }
    }

    private void setData(String currentDate, Boolean isHw, String show_width, String show_height) {
        {
            if (getView() == null) {
                return;
            }
            if (!getView().nbtstat()) {
                return;
            }

            String date = currentDate;
            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd", Locale.CHINA);
                SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
                date = sdf.format(sdf1.parse(currentDate));
            } catch (ParseException e) {
                e.printStackTrace();
                return;
            }
            getView().showProgressDialog();
            getModel().getNewsPaper(date, isHw, show_width, show_height).subscribe(new Subscriber<LayoutResponse>() {
                @Override
                public void onCompleted() {
                    if (getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onError(Throwable e) {
                    LogUtils.d("e==" + e);
                    if (getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onNext(LayoutResponse mResponse) {
                    if (getView() == null) {
                        return;
                    }
                    if (mResponse == null) {
                        return;
                    }
                    if (mResponse.getData() != null) {
                        getView().setLayoutData(mResponse.getData());
                        if (mResponse.getData().size() > 0) {
                            LitePalUtils.getInstance().savePeoplePaperLayout(mResponse.getData());
                        }
                    }
                }
            });
        }
    }


}
