package com.lcworld.haiwainet.ui.mine.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.ListViewActivity;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.adapter.ProvincesAdapter;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;
import com.lcworld.haiwainet.ui.mine.model.ThreeLevelModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.ThreeLeveImpl;
import com.lcworld.haiwainet.ui.mine.presenter.ThreeLevePresenter;
import com.lcworld.haiwainet.ui.mine.view.ThreeLeveView;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.zaaach.citypicker.CityPicker;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;

import java.util.ArrayList;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/6/17.
 * 描述 城市列表
 */
public class CityActivity extends ListViewActivity<ThreeLevelModel, ThreeLeveView, ThreeLevePresenter> implements ThreeLeveView {

    private TitleBarView titlebarView;
    private ListView lvContent;

    private ProvincesAdapter adapter;
    private List<ProvincesBean> mList;
    private List<ProvincesBean> mHotList;
    private String provinceName;
    private String provinceId;
    private String countryName;
    private String countryId;
    private SharedPrefHelper mPreference;
    private CustomSmartRefreshLayout smartRefreshLayout;
    @Override
    public void onCreate() {
        setContentView(R.layout.act_mime_country);
        showMusicControl();
    }

    @Override
    public ThreeLevelModel createModel() {
        return new ThreeLeveImpl();
    }

    @Override
    public ThreeLevePresenter createPresenter() {
        return new ThreeLevePresenter();
    }

    @Override
    public void initView() {
        mPreference = SharedPrefHelper.getInstance(this);

        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            countryName = bundle.getString("countryName");
            countryId = bundle.getString("countryId");
            provinceName = bundle.getString("provinceName");
            provinceId = bundle.getString("provinceId");
        }

        titlebarView = (TitleBarView) findViewById(R.id.titlebar_view);
        lvContent = (ListView) findViewById(R.id.lv_content);
        smartRefreshLayout = (CustomSmartRefreshLayout) findViewById(R.id.smart_refresh_layout);
    }

    @Override
    public void dealLogicAfterInits() {
        inidAdapter();
        showProgressDialog();
        initListView(smartRefreshLayout, lvContent);
    }

    public void inidAdapter() {
        mList = new ArrayList<>();
        mHotList = new ArrayList<>();
        adapter = new ProvincesAdapter(this);
        adapter.setItemList(mList);
        lvContent.setAdapter(adapter);

        adapter.setMyCallBack(new ProvincesAdapter.MyCallback() {

            @Override
            public void itemClick(String name, String countryId,String isHaveChild) {
                Intent intent = new Intent();
                intent.putExtra("cityName", name);
                setResult(Activity.RESULT_OK, intent);
                finish();
            }
        });
    }

    @Override
    public void request() {
        isRefreshing = true;
        getPresenter().getCity(provinceId);
    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
    }


    @Override
    public void getAddress(List<AddressDictionaryBean> list, String type) {

    }

    @Override
    public void getHotAddress(List<AddressDictionaryBean> list, String type) {
    }

    @Override
    public void getProvinces(List<ProvincesBean> list, String type) {

        stopRefreshLoad();
        if (currentPage == 1) {
            //如果是第一页则先清空之前集合数据
            mList.clear();
        }
        if (list != null && list.size() == Constants.PAGE_SIZE) {
            //如果请求的当前页数据满足10条，则允许继续上拉加载
            currentPage++;
            smartRefreshLayout.setEnableLoadMore(true);
        } else {
            //如果请求的当前页数据不满10条，则禁止上拉加载
            smartRefreshLayout.setEnableLoadMore(false);
        }

        mList.addAll(list);

        if (mList.size() <= 0) {
            Intent intent = new Intent();
            intent.putExtra("cityName", "");
            setResult(Activity.RESULT_OK, intent);
            finish();
        } else {
            adapter.notifyDataSetChanged();
        }

    }

    @Override
    public void getCountryCode(CountryCodeBean countryCodeBean, CityPicker cityPicker) {

    }

    /**
     * 基本信息
     */
    @Override
    public void getSucc(UserBean bean) {

    }

    @Override
    public void stopRefresh() {
        isRefreshing = false;
        stopRefreshLoad();
    }

    @Override
    public void requestCountry() {

    }


    public void stopRefreshLoad(){
        smartRefreshLayout.finishRefresh();
        smartRefreshLayout.finishLoadMore(10);
    }
}
