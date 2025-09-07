package com.lcworld.haiwainet.ui.nearby.presenter;

import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;

public interface Presenter<M extends MvpModel, V extends MvpView> {
    /**
     * 注册Model层
     *
     * @param model
     */
    void registerModel(M model);

    /**
     * 注册View层
     *
     * @param view
     */
    void registerView(V view);

    /**
     * 获取View
     *
     * @return
     */
    V getView();

    /**
     * 销毁动作（如Activity、Fragment的卸载）
     */
    void destroy();
}