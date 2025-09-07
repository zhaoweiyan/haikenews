package com.lcworld.haiwainet.ui.mine.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.ListViewActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.StringUtil;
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
 * 描述 省份列表
 */
public class ProvinceActivity extends ListViewActivity<ThreeLevelModel, ThreeLeveView, ThreeLevePresenter> implements ThreeLeveView {

    private TitleBarView titlebarView;
    private ListView lvContent;

    private ProvincesAdapter adapter;
    private List<ProvincesBean> mList;
    private String countryName;
    private String countryId;
    private static final int REQUEST_CITY = 0;

    private String provinceNameStr;
    private String provinceIdStr;
    private CustomSmartRefreshLayout smartRefreshLayout;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_mime_country);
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
        showMusicControl();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            countryName = bundle.getString("countryName");
            countryId = bundle.getString("countryId");
        }

        titlebarView = (TitleBarView) findViewById(R.id.titlebar_view);
        smartRefreshLayout = (CustomSmartRefreshLayout) findViewById(R.id.smart_refresh_layout);
        lvContent = (ListView) findViewById(R.id.lv_content);

    }

    @Override
    public void dealLogicAfterInits() {
        inidAdapter();
        showProgressDialog();
        initListView(smartRefreshLayout,lvContent);
    }

    public void inidAdapter() {
        mList = new ArrayList<>();
        adapter = new ProvincesAdapter(this);
        adapter.setItemList(mList);
        lvContent.setAdapter(adapter);

        adapter.setMyCallBack(new ProvincesAdapter.MyCallback() {
            @Override
            public void itemClick(String provinceName, String provinceId,String isHaveChild) {
                provinceIdStr = provinceId;
                provinceNameStr = provinceName;
                if (countryId != null && "CN".equals(countryId)) {
                    if("1".equals(isHaveChild)){
                        Bundle bundle = new Bundle();
                        bundle.putString("countryName", countryName);
                        bundle.putString("countryId", countryId);
                        bundle.putString("provinceName", provinceNameStr);
                        bundle.putString("provinceId", provinceIdStr);
                        UIManager.turnToActForresult(ProvinceActivity.this, CityActivity.class, REQUEST_CITY, bundle);
                    }else{
                        intentToResult();
                    }
                } else {
                    intentToResult();
                }

            }
        });
    }

    private void intentToResult() {
        Intent intent = new Intent();
        intent.putExtra("provinceName", provinceNameStr);
        intent.putExtra("provinceId", provinceIdStr);
        setResult(Activity.RESULT_OK, intent);
        finish();
    }

    @Override
    public void request() {
        isRefreshing = true;
        getPresenter().getProvince(countryId);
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
        if (list != null && list.size() == Constants.PAGE_SIZE) {
            //如果请求的当前页数据满足10条，则允许继续上拉加载
            smartRefreshLayout.setEnableLoadMore(true);
        } else {
            //如果请求的当前页数据不满10条，则禁止上拉加载
            smartRefreshLayout.setEnableLoadMore(false);
        }
        if (currentPage == 1) {
            //如果是第一页则先清空之前集合数据
            mList.clear();
        }

        mList.addAll(list);

        if (mList.size() <= 0) {
            Intent intent = new Intent();
            intent.putExtra("provinceName", "");
            intent.putExtra("provinceId", "");
            setResult(Activity.RESULT_OK, intent);
            finish();
        } else {
            adapter.notifyDataSetChanged();
        }

    }

    @Override
    public void getCountryCode(CountryCodeBean countryCodeBean, CityPicker cityPicker) {

    }

    @Override
    public void getSucc(UserBean bean) {

    }

    @Override
    public void stopRefresh() {
        isRefreshing = false;
        stopRefreshLoad();
    }



    public void stopRefreshLoad(){
        smartRefreshLayout.finishRefresh();
        smartRefreshLayout.finishLoadMore(10);
    }

    @Override
    public void requestCountry() {

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CITY && resultCode == Activity.RESULT_OK) {
            if (data != null && data.getStringExtra("cityName") != null) {
                data.putExtra("cityName", data.getStringExtra("cityName"));
                data.putExtra("provinceName", StringUtil.setStrText(provinceNameStr));
                setResult(Activity.RESULT_OK, data);
                finish();
            }
        }
    }


}
