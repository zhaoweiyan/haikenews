package com.lcworld.haiwainet.ui.mine.activity;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;

import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;

import androidx.annotation.NonNull;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.github.promeg.pinyinhelper.Pinyin;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.ListViewActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;
import com.lcworld.haiwainet.ui.mine.model.ThreeLevelModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.ThreeLeveImpl;
import com.lcworld.haiwainet.ui.mine.presenter.ThreeLevePresenter;
import com.lcworld.haiwainet.ui.mine.view.ThreeLeveView;
import com.zaaach.citypicker.CityPicker;
import com.zaaach.citypicker.LocationListener;
import com.zaaach.citypicker.adapter.OnPickListener;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.model.CountryBean;

import java.util.ArrayList;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/6/17.
 * 描述 国家列表
 */
public class CountryActivity extends ListViewActivity<ThreeLevelModel, ThreeLeveView, ThreeLevePresenter> implements ThreeLeveView {

//    private TitleBarView titlebarView;
//    private XListView lvContent;

    private List<AddressDictionaryBean> mList;
    private List<City> mHotList;
    //    private LocationUtils imageLoadUtils;
    private static final int REQUEST_PROVINCE = 0;
    private String countryNameStr;
    private String countryIdStr;
    public static final int SELECT_COUNTRY = 111;
    private boolean isFromRecommend = false;
    private boolean is_location = true;
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private CountryBean countryBean;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_mime_country);
        showMusicControl();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            isFromRecommend = bundle.getBoolean("is_from_recommend");
            is_location = bundle.getBoolean("is_location");
        }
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
//        titlebarView = (TitleBarView) findViewById(R.id.titlebar_view);
//        lvContent = (XListView) findViewById(R.id.lv_content);
        findViewById(R.id.titlebar_view).setVisibility(View.GONE);
        findViewById(R.id.lv_content).setVisibility(View.GONE);
        findViewById(R.id.view).setVisibility(View.GONE);
        findViewById(R.id.container).setVisibility(View.VISIBLE);
    }

    private void showCountries(List<AddressDictionaryBean> list) {
        List<City> cities = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            City city = new City();
            city.setName(list.get(i).getCountryCnName() == null ? "" : list.get(i).getCountryCnName());
            city.setPinyin(list.get(i).getCountryCnName() == null || "其他".equals(list.get(i).getCountryCnName()) ? "#" : Pinyin.toPinyin(list.get(i).getCountryCnName(), ""));
            city.setCountryId(list.get(i).getCodeTwo() + "");
            if (isFromRecommend) {
                city.setIsHaveChild(list.get(i).getCountryCnName().equals("中国") ? "0" : "0");
            } else {
                city.setIsHaveChild(list.get(i).getCountryCnName().equals("中国") ? "1" : "0");
            }
            cities.add(city);
        }
        CityPicker cityPicker = CityPicker.getInstance();
        cityPicker.isLocation(is_location)
                .setFragmentManager(getSupportFragmentManager())    //此方法必须调用
                .setContainer(R.id.container)
                .setLocationCuntry(countryBean)
                .setCountries(cities)
                .setHotCountries(mHotList)
                .setOnPickListener(new OnPickListener() {
                    @Override
                    public void onPick(int position, City data) {
                        countryNameStr = data.getName();
                        countryIdStr = data.getCountryId();
                        if (isFromRecommend) {
                            data.setIsHaveChild(data.getName().equals("中国") ? "0" : "0");
                        } else {
                            data.setIsHaveChild(data.getName().equals("中国") ? "1" : "0");
                        }
                        if (Integer.parseInt(data.getIsHaveChild()) > 0) {
                            Bundle bundle = new Bundle();
                            bundle.putString("countryName", countryNameStr);
                            bundle.putString("countryId", countryIdStr);
                            UIManager.turnToActForresult(CountryActivity.this, ProvinceActivity.class, REQUEST_PROVINCE, bundle);
                        } else {
                            if (!TextUtils.isEmpty(countryNameStr) && "其他".equals(countryNameStr)) {
//                                Bundle bundle = new Bundle();
//                                bundle.putInt("type", 2);
//                                UIManager.turnToActForresult(CountryActivity.this, MapActivity.class, SELECT_COUNTRY, bundle);
                            } else {
                                Intent intent = new Intent();
                                intent.putExtra("countryName", countryNameStr);
                                SharedPrefHelper.getInstance(CountryActivity.this).saveCountryCode(countryIdStr);
                                intent.putExtra("countryId", countryIdStr);
                                setResult(Activity.RESULT_OK, intent);
                                finish();
                            }
                        }
                    }

                    @Override
                    public void onLocate() {
                    }

                    @Override
                    public void pickLocationAddress() {
                        if (UNBDLocationUtil.getInstance().getLocations(CountryActivity.this) != null) {
                            showProgressDialog();
                            Location locations = UNBDLocationUtil.getInstance().getLocations(CountryActivity.this);
                            getPresenter().getCountryCode(locations.getLatitude(), locations.getLongitude(), cityPicker);
                        }
                    }
                })
                .setLocationListener(new LocationListener() {
                    @Override
                    public String onLocation() {
                        Location locations = UNBDLocationUtil.getInstance().getLocations(CountryActivity.this);
                        if (locations != null) {
                            return UNBDLocationUtil.getInstance().convertAddress(CountryActivity.this, locations.getLatitude(), locations.getLongitude());
                        } else {
                            return null;
                        }
                    }
                })
                .show();
    }

    private void setCountryName(CountryCodeBean countryCodeBean, CityPicker cityPicker) {
        dismissProgressDialog();
        String countryCode = StringUtil.setStrText(countryCodeBean.getPhoneCode());
        SharedPrefHelper.getInstance(CountryActivity.this).saveCountryCode(countryCode);
        countryBean.setCountryName(StringUtil.setStrText(countryCodeBean.getCountryName()));
        countryBean.setCountryCode2(StringUtil.setStrText(countryCodeBean.getCountryCode2()));
        countryBean.setPhoneCode(StringUtil.setStrText(countryCodeBean.getPhoneCode()));
        if (cityPicker == null) {
            request();
        } else {
            cityPicker.setReLocationCuntry(countryBean);
        }
    }

    @Override
    public void dealLogicAfterInits() {
        inidAdapter();
        countryBean = new CountryBean();
        if (PermissionUtils.checkPermissionLocation(this, PERMISSION_REQUEST_CODE)) {
            if (UNBDLocationUtil.getInstance().getLocations(CountryActivity.this) != null) {
                showProgressDialog();
                Location locations = UNBDLocationUtil.getInstance().getLocations(CountryActivity.this);
                getPresenter().getCountryCode(locations.getLatitude(), locations.getLongitude(), null);
            } else {
                defultCountry();
            }
        }
    }

    public void inidAdapter() {
        mList = new ArrayList<>();
        mHotList = new ArrayList<>();
    }

    @Override
    public void request() {
        isRefreshing = true;
        getPresenter().getHotCountry();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.dismissProgressDialog();
    }


    @Override
    public void getAddress(List<AddressDictionaryBean> list, String type) {
        isRefreshing = false;
//        lvContent.stop();
//        if (list != null && list.size() == Constants.PAGE_SIZE) {
//            //如果请求的当前页数据满足10条，则允许继续上拉加载
//            lvContent.setPullLoadEnable(true);
//        } else {
//            //如果请求的当前页数据不满10条，则禁止上拉加载
//            lvContent.setPullLoadEnable(false);
//        }
        if (currentPage == 1) {
            //如果是第一页则先清空之前集合数据
            mList.clear();
        }
//        if (isFromRecommend) {
//            AddressDictionaryBean bean = new AddressDictionaryBean();
//            bean.setId("0");
//            bean.setCountryCnName("其他");
////            bean.setIsHaveChild(0);
//            list.add(bean);
//        }
        mList.addAll(list);
//        adapter.notifyDataSetChanged();
        showCountries(list);
    }

    @Override
    public void getHotAddress(List<AddressDictionaryBean> list, String type) {
        for (int i = 0; i < list.size(); i++) {
            City city = new City();
            city.setName(list.get(i).getCountryCnName() == null ? "" : list.get(i).getCountryCnName());
            city.setPinyin(list.get(i).getCountryCnName() == null || "其他".equals(list.get(i).getCountryCnName()) ? "#" : Pinyin.toPinyin(list.get(i).getCountryCnName(), ""));
            city.setCountryId(list.get(i).getCodeTwo() + "");
            if (isFromRecommend) {
                city.setIsHaveChild(list.get(i).getCountryCnName().equals("中国") ? "0" : "0");
            } else {
                city.setIsHaveChild(list.get(i).getCountryCnName().equals("中国") ? "1" : "0");
            }
            mHotList.add(city);
        }
    }

    @Override
    public void getProvinces(List<ProvincesBean> list, String type) {

    }

    @Override
    public void getCountryCode(CountryCodeBean countryCodeBean, CityPicker cityPicker) {
        setCountryName(countryCodeBean, cityPicker);
    }

    @Override
    public void getSucc(UserBean bean) {

    }

    @Override
    public void stopRefresh() {
        isRefreshing = false;
//        lvContent.stop();
    }

    @Override
    public void requestCountry() {
        presenter.getCountry();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_PROVINCE && resultCode == Activity.RESULT_OK) {
            if (data != null && data.getStringExtra("provinceName") != null) {
                if (data.getStringExtra("cityName") != null) {
                    data.putExtra("cityName", data.getStringExtra("cityName"));
                }
                data.putExtra("provinceName", data.getStringExtra("provinceName"));
            } else {
                data.putExtra("countryName", countryNameStr);
                SharedPrefHelper.getInstance(CountryActivity.this).saveCountryCode(countryIdStr);
                data.putExtra("countryId", countryIdStr);
            }
            setResult(Activity.RESULT_OK, data);
            finish();
        } else if (requestCode == SELECT_COUNTRY && resultCode == Activity.RESULT_OK) {
            setResult(Activity.RESULT_OK, data);
            finish();
        }
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                showProgressDialog();
                if (UNBDLocationUtil.getInstance().getLocations(CountryActivity.this) != null) {
                    Location locations = UNBDLocationUtil.getInstance().getLocations(CountryActivity.this);
                    getPresenter().getCountryCode(locations.getLatitude(), locations.getLongitude(), null);
                }
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
    }

    /**
     * 系统授权设置的弹框
     */
    AlertDialog openAppDetDialog;

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name)
                + "需要访问 \"位置读写权限\",否则会影响获取位置的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
        builder.setPositiveButton("去设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                intent.addCategory(Intent.CATEGORY_DEFAULT);
                intent.setData(Uri.parse("package:" + getPackageName()));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
                startActivity(intent);
            }
        });
        builder.setCancelable(false);
        builder.setNegativeButton("暂不设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                defultCountry();
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }

    private void defultCountry() {
        SharedPrefHelper.getInstance(CountryActivity.this).saveCountryCode("86");
        countryBean.setCountryName("中国");
        countryBean.setCountryCode2("CN");
        countryBean.setPhoneCode("86");
        request();
    }

}
