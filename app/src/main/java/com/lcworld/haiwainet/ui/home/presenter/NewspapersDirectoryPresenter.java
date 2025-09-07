package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDriectoryResponse;
import com.lcworld.haiwainet.ui.home.model.NewspapersDirectoryModel;
import com.lcworld.haiwainet.ui.home.view.NewspapersDirectoryView;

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

public class NewspapersDirectoryPresenter extends MvpRxPresenter<NewspapersDirectoryModel, NewspapersDirectoryView> {

    /**
     * 人民日报电子报-目录接口
     */
    public void getDirectorylist(String currentDate,String show_width,String show_height) {
        List<DirectoryBean> list = LitePalUtils.getInstance().getPeoplePaperDir(currentDate);
        if(list != null && list.size() > 0) {
            if(getView() == null) {
                return;
            }
            getView().setDirectoryData(list);
        } else {
            if(getView() == null) {
                return;
            }
            if (!getView().nbtstat()){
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
            getModel().getDirectorylist(date,show_width,show_height).subscribe(new Subscriber<DirectoryResponse>() {
                @Override
                public void onCompleted() {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onError(Throwable e) {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onNext(DirectoryResponse mResponse) {
                    if(getView() == null) {
                        return;
                    }
                    if (mResponse==null) {
                        return;
                    }
                    if (mResponse.getData()!=null){
                        getView().setDirectoryData(mResponse.getData());
                        LitePalUtils.getInstance().savePeoplePaperDir(mResponse.getData());
                    }
                }
            });
        }
    }

    /**
     * 人民日报海外版电子报-目录接口
     */
    public void getDirectoryHWlist(final String currentDate, String show_width, String show_height) {
        List<HWDirectoryBean> list = LitePalUtils.getInstance().getHWPaperDir(currentDate);
        if(list != null && list.size() > 0) {
            if(getView() == null) {
                return;
            }
            getView().setDirectoryHWData(list);
        } else {
            if(getView() == null) {
                return;
            }
            if (!getView().nbtstat()){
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
            getModel().getHWDirectorylist(date,show_width,show_height).subscribe(new Subscriber<HWDriectoryResponse>() {
                @Override
                public void onCompleted() {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onError(Throwable e) {
                    if(getView() == null) {
                        return;
                    }
                    getView().dismissProgressDialog();
                }

                @Override
                public void onNext(HWDriectoryResponse mResponse) {
                    if(getView() == null) {
                        return;
                    }
                    if (mResponse==null) {
                        return;
                    }
                    if (mResponse.getData()!=null){
                        getView().setDirectoryHWData(mResponse.getData());
                        LitePalUtils.getInstance().saveHWPaperDir(mResponse.getData(), currentDate);
                    }
                }
            });
        }
    }

}
