package com.lcworld.haiwainet.ui.home.fragment.newspapers;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.FragmentTransaction;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.ListViewFragment;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.widget.newspapers.DatePopupWindow;
import com.lcworld.haiwainet.framework.widget.newspapers.SystemPopupWindow;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.model.NewspapersDateModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewspapersDateImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewspapersDatePresenter;
import com.lcworld.haiwainet.ui.home.view.NewspapersDateView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 读报界面
 * <p>
 * 装饰作用，不在有用
 */
@Route(path = ConstantUtils.FRAGMENT_HOME_NEWSPAPERSFRAGMENT)
public class NewspapersFragment extends ListViewFragment<NewspapersDateModel, NewspapersDateView, NewspapersDatePresenter> implements NewspapersDateView, OnClickListener {

    private int show_width = 0;// 可显示区域的宽度
    private int show_height = 0;// 可显示区域的高度
    private FrameLayout mShowLinear;// 切换容器
    private TextView tvSource;
    private LinearLayout llSource;
    private TextView tvTime;
    private LinearLayout llTime;
    private ImageView ivType;
    private TextView tvType;
    private LinearLayout llType;
    private LinearLayout llTop;

    private List<TitleBean> mTitleList;    //版面的日日期集合
    public boolean isHw = true;    // 报系切换状态值，false：人民日报，true:海外版
    public boolean isDirectory = false;   // 目录和版面切换状态值，false:版面，true:目录
    public String currDate;

    private NewspapersViewPagerFragment mLayoutFragment;// 版面
    private NewspapersListViewFragment mDirectoryFragment;// 目录

    private DatePopupWindow mPopupWindow;       // 日期pop
    private SystemPopupWindow mSysPopupWindow;   // 报系pop

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
    private SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");

    private Handler mHandler = new Handler();


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
//        setLazyLoad(true);
        mView = inflater.inflate(R.layout.fra_newspaper, container, false);
        return mView;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("isHw", isHw);
            mLayoutFragment = NewspapersViewPagerFragment.getInstance(bundle);
            mDirectoryFragment = new NewspapersListViewFragment();
            getChildFragmentManager().beginTransaction()
                    .add(R.id.newspaper_container, mLayoutFragment, "NewspapersLayout")
                    .add(R.id.newspaper_container, mDirectoryFragment, "NewspapersDirectory")
                    .commit();
        } else {
            mLayoutFragment = (NewspapersViewPagerFragment) getChildFragmentManager().findFragmentByTag("NewspapersLayout");
            mDirectoryFragment = (NewspapersListViewFragment) getChildFragmentManager().findFragmentByTag("NewspapersDirectory");
            if (mLayoutFragment == null) {
                mLayoutFragment = new NewspapersViewPagerFragment();
                getChildFragmentManager().beginTransaction()
                        .add(R.id.newspaper_container, mLayoutFragment, "NewspapersLayout").commit();
            }
            if (mDirectoryFragment == null) {
                mDirectoryFragment = new NewspapersListViewFragment();
                getChildFragmentManager().beginTransaction()
                        .add(R.id.newspaper_container, mDirectoryFragment, "NewspapersDirectory")
                        .commit();
            }
        }
    }

    @Override
    public void initView(View view) {
        tvSource = (TextView) view.findViewById(R.id.tv_source);
        llSource = (LinearLayout) view.findViewById(R.id.ll_source);
        llSource.setOnClickListener(this);
        tvTime = (TextView) view.findViewById(R.id.tv_time);
        llTime = (LinearLayout) view.findViewById(R.id.ll_time);
        llTime.setOnClickListener(this);
        ivType = (ImageView) view.findViewById(R.id.iv_type);
        tvType = (TextView) view.findViewById(R.id.tv_type);
        llType = (LinearLayout) view.findViewById(R.id.ll_type);
        llType.setOnClickListener(this);
        llTop = (LinearLayout) view.findViewById(R.id.ll_top);
        mShowLinear = (FrameLayout) view.findViewById(R.id.newspaper_container);

        mShowLinear.setPadding(DensityUtils.dip2px(mActivity, 5), DensityUtils.dip2px(mActivity, 5),
                DensityUtils.dip2px(mActivity, 5), DensityUtils.dip2px(mActivity, 5));

        if (isHw) {
            tvSource.setText(mActivity.getString(R.string.news_read_system_right));
        } else {
            tvSource.setText(mActivity.getString(R.string.news_read_system_left));
        }
        currDate = sdf.format(new Date());
        tvTime.setText(sdf1.format(new Date()));


        mTitleList = new ArrayList<>();
        setmPopupWindow();

        show_width = AppUtils.getScreenWidth(mActivity) - DensityUtils.dip2px(mActivity, 5 * 2);
        show_height = AppUtils.getScreenHeight(mActivity) - AppUtils.getStatusBarHeight(mActivity);
        SharedPrefHelper.getInstance(mActivity).saveWidth(show_width);
        SharedPrefHelper.getInstance(mActivity).saveHeight(show_height);

//        mLayoutFragment = new NewspapersLayoutFragment();
//        mDirectoryFragment = new NewspapersDirectoryFragment();

//        getChildFragmentManager().beginTransaction().replace(R.id.newspaper_container, mLayoutFragment).commit();


    }

    @Override
    public void dealLogicAfterInits() {

        getChildFragmentManager().beginTransaction().hide(mDirectoryFragment).show(mLayoutFragment).commit();
//                .add(R.id.newspaper_container, mLayoutFragment)
//                .add(R.id.newspaper_container, mDirectoryFragment)

        isDirectory = false;
        postData();
    }

//    @Override
//    public void onSaveInstanceState(Bundle outState) {
//        FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
//        transaction.remove(mLayoutFragment);
//        transaction.remove(mDirectoryFragment);
//        transaction.commitAllowingStateLoss();
//        super.onSaveInstanceState(outState);
//    }


    @Override
    public NewspapersDatePresenter createPresenter() {
        return new NewspapersDatePresenter();
    }

    @Override
    public NewspapersDateModel createModel() {
        return new NewspapersDateImpl();
    }

    public void setmPopupWindow() {
        mSysPopupWindow = new SystemPopupWindow(mActivity, new SystemPopupWindow.MyCallBack() {
            @Override
            public void callback(boolean bln) {
                isHw = bln;
                if (isHw) {
                    tvSource.setText(mActivity.getString(R.string.news_read_system_right));
                } else {
                    tvSource.setText(mActivity.getString(R.string.news_read_system_left));
                }
                postData();
            }
        });
        mPopupWindow = new DatePopupWindow(mActivity, new DatePopupWindow.OnItemClickListener() {
            @Override
            public void listener(int pos) {
                if (mTitleList != null && mTitleList.size() != 0) {
                    currDate = mTitleList.get(pos).getTitle();
                    tvTime.setText(currDate);
//                    if (isDirectory) {
//                        mDirectoryFragment.refreshData(isHw, currDate, mLayoutFragment.getCurrentPage());
//                    } else {
//                        mLayoutFragment.refreshData(isHw, currDate, mDirectoryFragment.getCurrentItem());
//                    }
                }
            }
        });
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_source:
                mSysPopupWindow.showPopWindow(llTop);
                break;
            case R.id.ll_time:
                mPopupWindow.showPopWindow(llTop);
                if (mTitleList != null && mTitleList.size() != 0) {
//                    mPopupWindow.setValue(mHandler, mTitleList, new int[]{mLayoutFragment.show_width, mLayoutFragment.show_height});
                }
                break;
            case R.id.ll_type:    //切换版面
                if (isDirectory) {
                    // 界面从目录切到版面
                    isDirectory = false;
                    tvType.setText(getString(R.string.news_read_catalog));
                    ivType.setImageResource(R.mipmap.catalog);
                    FragmentTransaction mTransaction = getChildFragmentManager().beginTransaction();
                    if (!mLayoutFragment.isAdded()) {
                        mTransaction.add(R.id.newspaper_container, mLayoutFragment);
                    }
                    mTransaction.hide(mDirectoryFragment).show(mLayoutFragment).commit();
//                    mLayoutFragment.refreshData(isHw, currDate, mDirectoryFragment.getCurrentItem());

                    mShowLinear.setPadding(DensityUtils.dip2px(mActivity, 5),
                            DensityUtils.dip2px(mActivity, 5),
                            DensityUtils.dip2px(mActivity, 5),
                            DensityUtils.dip2px(mActivity, 5));
                } else {
                    // 界面从版面切到目录
                    isDirectory = true;
                    tvType.setText(getString(R.string.news_read_salacious));
                    ivType.setImageResource(R.mipmap.page);
                    FragmentTransaction mTransaction = getChildFragmentManager().beginTransaction();
                    if (!mDirectoryFragment.isAdded()) {
                        mTransaction.add(R.id.newspaper_container, mDirectoryFragment);
                    }
                    mTransaction.hide(mLayoutFragment).show(mDirectoryFragment).commit();
//                    mDirectoryFragment.refreshData(isHw, currDate, mLayoutFragment.getCurrentPage());
                    mShowLinear.setPadding(0, 0, 0, 0);
                }
                break;
        }
    }

    /**
     * 获取人民日报日期信息
     */
    public void postData() {
        getPresenter().getDate(isHw);
    }

    @Override
    public void setTitleData(List<TitleBean> list) {
        mTitleList.clear();
        if (list != null) {
            mTitleList.addAll(list);
        }
        // 设置日期
        mPopupWindow.setSysFlag(isHw);
//        mPopupWindow.setValue(mHandler, mTitleList, new int[]{mLayoutFragment.show_width, mLayoutFragment.show_height});
        if (mTitleList != null && mTitleList.size() != 0) {
            // 设置当前日期
            currDate = mTitleList.get(0).getTitle();
            tvTime.setText(currDate);
            // 改变版面的显示数据
//            if (!isDirectory) {
//                mLayoutFragment.refreshData(isHw, mTitleList.get(0).getTitle(), mDirectoryFragment.getCurrentItem());
//            } else {
//                mDirectoryFragment.refreshData(isHw, mTitleList.get(0).getTitle(), mLayoutFragment.getCurrentPage());
//            }
        }
    }

    @Override
    public void setLayoutData(List<LayoutBean> list) {

    }

    @Override
    public void request() {

    }

//    @Override
//    protected void onFragmentFirstVisible() {
//        super.onFragmentFirstVisible();
//        dealLogicAfterInits();
//    }


}
