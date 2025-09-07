package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;
import com.lcworld.haiwainet.ui.home.model.NewspapersModel;
import com.lcworld.haiwainet.ui.home.view.NewspapersView;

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

public class NewspapersPresenter extends MvpRxPresenter<NewspapersModel, NewspapersView> {

    /**
     * 人民日报电子报-版面接口
     */
    public void getNewsPaper(String currentDate, Boolean isHw, String show_width, String show_height) {
//        if (isHw) {
//            List<LayoutBean> list = LitePalUtils.getInstance().getPeoplePaperLayout(currentDate,isHw);
//            if (list != null && list.size() > 0) {
//                if (getView() == null) {
//                    return;
//                }
//                getView().setLayoutData(list);
//            } else {
                setData(currentDate, isHw, show_width, show_height);
//            }
//        } else {
//            setData(currentDate, isHw, show_width, show_height);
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
//                        if (isHw) {
                            LitePalUtils.getInstance().savePeoplePaperLayout(mResponse.getData());
//                        }
                    }
                }
            });
        }
    }


}
