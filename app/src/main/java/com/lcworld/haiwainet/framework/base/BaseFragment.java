package com.lcworld.haiwainet.framework.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.livedata.BaseViewModel;
import com.lcworld.haiwainet.framework.livedata.ItemViewModel;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.widget.dialog.CustomerDialog;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.umeng.analytics.MobclickAgent;

import java.util.ArrayList;
import java.util.List;

import butterknife.ButterKnife;
import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;
import mvp.cn.rx.MvpRxFragment;
import mvp.cn.rx.MvpRxPresenter;

/**
 * Fragment的基类
 */
public abstract class BaseFragment<M extends MvpModel, V extends MvpView, P extends MvpRxPresenter<M, V>> extends
        MvpRxFragment<M, V, P> {

    public View mView;
    protected BaseActivity mActivity;
    protected boolean isFragmentVisible;
    protected boolean isReuseView;
    protected boolean isFirstVisible;
    protected boolean isLazyLoad = false;

    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.mActivity = (BaseActivity) activity;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        mView = onCreateView(inflater, container);
        ButterKnife.bind(this,mView);
        initView(mView);
        return mView;
    }


    @Override
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        if (!isLazyLoad()) {
            super.onViewCreated(view, savedInstanceState);
            savedInstanceState(savedInstanceState);
            dealLogicAfterInits();
        } else {
            //如果setUserVisibleHint()在rootView创建前调用时，那么
            //就等到rootView创建完后才回调onFragmentVisibleChange(true)
            //保证onFragmentVisibleChange()的回调发生在rootView创建完成之后，以便支持ui操作
            if (mView == null) {
                mView = view;
                if (getUserVisibleHint()) {
                    if (isFirstVisible) {
                        onFragmentFirstVisible();
                        isFirstVisible = false;
                    }
                    onFragmentVisibleChange(true);
                    isFragmentVisible = true;
                }
            }
            super.onViewCreated(isReuseView ? mView : view, savedInstanceState);
        }

    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initVariable();
    }

    /**
     * 设置布局
     */
    public abstract View onCreateView(LayoutInflater inflater, ViewGroup container);

    /**
     * 初始化
     */
    public abstract void initView(View view);

    /**
     * 获取savedInstanceState
     */
    public void savedInstanceState(Bundle savedInstanceState) {

    }

    /**
     * 在初始化之后处理的逻辑
     */
    public abstract void dealLogicAfterInits();

    public void onResume() {
        super.onResume();
        MobclickAgent.onPageStart(this.getClass().getSimpleName()); // 统计页面
    }

    public void onPause() {
        super.onPause();
        MobclickAgent.onPageEnd(this.getClass().getSimpleName()); // 统计页面
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        initVariable();
    }

    private void initVariable() {
        isFirstVisible = true;
        isFragmentVisible = false;
        mView = null;
        isReuseView = true;
    }

    /**
     * 设置是否使用 view 的复用，默认开启
     * view 的复用是指，ViewPager 在销毁和重建 Fragment 时会不断调用 onCreateView() -> onDestroyView()
     * 之间的生命函数，这样可能会出现重复创建 view 的情况，导致界面上显示多个相同的 Fragment
     * view 的复用其实就是指保存第一次创建的 view，后面再 onCreateView() 时直接返回第一次创建的 view
     *
     * @param isReuse
     */
    protected void reuseView(boolean isReuse) {
        isReuseView = isReuse;
    }


    private CustomerDialog progressDialog;

    /**
     * 短时间显示Toast
     *
     * @param info 显示的内容
     */
    public void showToast(String info) {
        if(mActivity==null){
            return;
        }
        if (isVisible()) {
            Toast.makeText(mActivity, info, Toast.LENGTH_SHORT).show();
        }
    }

    /**
     * 长时间显示Toast
     *
     * @param info 显示的内容
     */
    public void showToastLong(String info) {
        if(mActivity==null){
            return;
        }
        if (isVisible()) {
            Toast.makeText(mActivity, info, Toast.LENGTH_LONG).show();
        }

    }

    /**
     * 显示正在加载的进度条
     */
    public void showProgressDialog() {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
            progressDialog = null;
        }
        if(mActivity!=null){
            progressDialog = new CustomerDialog(mActivity, R.style.dialog_style);
            progressDialog.setMessage("加载中...");
            try {
                progressDialog.show();
            } catch (WindowManager.BadTokenException exception) {
                exception.printStackTrace();
            }
        }

    }

    public void showProgressDialog(String msg) {
        if (progressDialog != null && progressDialog.isShowing()) {
            progressDialog.dismiss();
            progressDialog = null;
        }
        if(mActivity==null){
            return;
        }
        progressDialog = new CustomerDialog(mActivity, R.style.dialog_style);
        progressDialog.setMessage(msg);
        try {
            progressDialog.show();
        } catch (WindowManager.BadTokenException exception) {
            exception.printStackTrace();
        }
    }

    /**
     * 隐藏正在加载的进度条
     */
    public void dismissProgressDialog() {
        if (null != progressDialog && progressDialog.isShowing() == true) {
            progressDialog.dismiss();
            progressDialog = null;
        }
    }

    @Override
    public boolean nbtstat() {
        if(mActivity==null){
            return false;
        }
        boolean bln = AppUtils.hasNetwork(mActivity);
        if (!bln) {
            showToast("请检查网络");
        }
        return bln;
    }

    //setUserVisibleHint()在Fragment创建时会先被调用一次，传入isVisibleToUser = false
    //如果当前Fragment可见，那么setUserVisibleHint()会再次被调用一次，传入isVisibleToUser = true
    //如果Fragment从可见->不可见，那么setUserVisibleHint()也会被调用，传入isVisibleToUser = false
    //总结：setUserVisibleHint()除了Fragment的可见状态发生变化时会被回调外，在new Fragment()时也会被回调
    //如果我们需要在 Fragment 可见与不可见时干点事，用这个的话就会有多余的回调了，那么就需要重新封装一个
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        //setUserVisibleHint()有可能在fragment的生命周期外被调用
        if (mView == null) {
            return;
        }
        if (isFirstVisible && isVisibleToUser) {
            onFragmentFirstVisible();
            isFirstVisible = false;
        }
        if (isVisibleToUser) {
            onFragmentVisibleChange(true);
            isFragmentVisible = true;
            return;
        }
        if (isFragmentVisible) {
            isFragmentVisible = false;
            onFragmentVisibleChange(false);
        }
    }

    protected void setLazyLoad(boolean lazyLoad) {
        this.isLazyLoad = lazyLoad;
    }

    protected boolean isLazyLoad() {
        return isLazyLoad;
    }

    /**
     * 去除setUserVisibleHint()多余的回调场景，保证只有当fragment可见状态发生变化时才回调
     * 回调时机在view创建完后，所以支持ui操作，解决在setUserVisibleHint()里进行ui操作有可能报null异常的问题
     * <p>
     * 可在该回调方法里进行一些ui显示与隐藏，比如加载框的显示和隐藏
     *
     * @param isVisible true  不可见 -> 可见
     *                  false 可见  -> 不可见
     */
    protected void onFragmentVisibleChange(boolean isVisible) {

    }

    /**
     * 在fragment首次可见时回调，可在这里进行加载数据，保证只在第一次打开Fragment时才会加载数据，
     * 这样就可以防止每次进入都重复加载数据
     * 该方法会在 onFragmentVisibleChange() 之前调用，所以第一次打开时，可以用一个全局变量表示数据下载状态，
     * 然后在该方法内将状态设置为下载状态，接着去执行下载的任务
     * 最后在 onFragmentVisibleChange() 里根据数据下载状态来控制下载进度ui控件的显示与隐藏
     */
    protected void onFragmentFirstVisible() {

    }

    protected boolean isFragmentVisible() {
        return isFragmentVisible;
    }


}