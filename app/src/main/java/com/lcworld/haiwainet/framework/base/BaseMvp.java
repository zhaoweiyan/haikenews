package com.lcworld.haiwainet.framework.base;

import com.lcworld.haiwainet.ui.nearby.presenter.BasePresenter;

import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;

public interface BaseMvp<M extends MvpModel, V extends MvpView, P extends BasePresenter> {
    M createModel();

    V createView();

    P createPresenter();
}