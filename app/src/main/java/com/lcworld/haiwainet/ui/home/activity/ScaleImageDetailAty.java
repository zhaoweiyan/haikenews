package com.lcworld.haiwainet.ui.home.activity;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.SDcardUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.bigpic.HackyViewPager;
import com.lcworld.haiwainet.framework.widget.video.IndicatorManger;
import com.lcworld.haiwainet.ui.home.fragment.ScaleImageDetailFragment;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.youth.banner.BannerConfig;

import java.util.ArrayList;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_HOME_SCALEIMAGEDETAILATY)
public class ScaleImageDetailAty extends BaseActivity<TestModel, TestView, TestPresenter> {
    private static final String STATE_POSITION = "STATE_POSITION";
    public static final String EXTRA_IMAGE_INDEX = "image_index";
    public static final String EXTRA_IMAGE_URLS = "image_urls";
    public static final String EXTRA_IMAGE_TYPES = "image_types";
    RelativeLayout.LayoutParams layoutParams;
    @BindView(R.id.pager)
    HackyViewPager pager;
    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.tv_save)
    TextView tvSave;
    @BindView(R.id.rel_title)
    RelativeLayout relTitle;
    @BindView(R.id.indiator)
    IndicatorManger indiator;
    private int mPointWidth;// 小圆点之间的距离
    private int viewWidth;
    private int viewHeight;
    private int pagerPosition;
    private ArrayList<String> urls;
    public ArrayList<String> typeList;
    private int lastPosition;
    private int currentPosition;
    private boolean isNoBackCurrentPosition;
    private static final int PERMISSION_REQUEST_CODE = 1024;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void onCreate() {
//        requestWindowFeature(Window.FEATURE_NO_TITLE);//去掉标题栏
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_scale_image_detail);
        ButterKnife.bind(this);
        pager = findViewById(R.id.pager);
        showMusicControl();
    }

    @Override
    public void initView() {
        pagerPosition = getIntent().getIntExtra(EXTRA_IMAGE_INDEX, 0);
        lastPosition = pagerPosition;
        urls = getIntent().getStringArrayListExtra(EXTRA_IMAGE_URLS);
        isNoBackCurrentPosition = getIntent().getBooleanExtra("isNoBackCurrentPosition", false);
        ArrayList<String> types = getIntent().getStringArrayListExtra(EXTRA_IMAGE_TYPES);
        initDot(urls.size(), pagerPosition);
        ImagePagerAdapter mAdapter = new ImagePagerAdapter(getSupportFragmentManager(), urls, types);
        pager.setAdapter(mAdapter);
        // 更新下标
        pager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {

            @Override
            public void onPageScrollStateChanged(int position) {
            }

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                lastPosition = position;
                indiator.setCurrentPosition(position);
            }

            @Override
            public void onPageSelected(int state) {
                ScaleImageDetailFragment.position = state;
            }
        });
        if (savedInstanceState != null) {
            pagerPosition = savedInstanceState.getInt(STATE_POSITION);
        }
        pager.setCurrentItem(pagerPosition);
    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(STATE_POSITION, pager.getCurrentItem());
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }


    private class ImagePagerAdapter extends FragmentStatePagerAdapter {

        ArrayList<String> fileList;

        ImagePagerAdapter(FragmentManager fm, ArrayList<String> fileList, ArrayList<String> list) {
            super(fm);
            this.fileList = fileList;
            typeList = list;
        }

        @Override
        public int getCount() {
            return fileList == null ? 0 : fileList.size();
        }

        @Override
        public Fragment getItem(int position) {
            String url = fileList.get(position);
            String type = typeList.get(position);
            return ScaleImageDetailFragment.newInstance(ScaleImageDetailAty.this, url, type, isNoBackCurrentPosition);
        }

    }

    /**
     * 初始化点
     */
    private void initDot(int size, int position) {
        indiator.setIndicatorGravity(BannerConfig.CENTER);
        indiator.setIndicatorSize(size);
        indiator.start2();
        indiator.setCurrentPosition(position);
    }


    @OnClick({R.id.img_back, R.id.tv_save})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.tv_save:

                saveBitmap();

                break;
        }
    }

    private void saveBitmap() {
        if (urls == null || urls.size() <= 0) {
            return;
        }
        if (PermissionUtils.checkPermissionImage(this, PERMISSION_REQUEST_CODE)) {
            SDcardUtil.url2bitmap(this, urls.get(lastPosition), typeList.get(lastPosition));
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults); PermissonDialog.releaseInstance();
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
                //Toast.makeText(this, "get All Permisison", Toast.LENGTH_SHORT).show();
                SDcardUtil.url2bitmap(this, urls.get(lastPosition), typeList.get(lastPosition));
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
    }

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name)
                + "需要访问 \"外部存储器读写权限\",否则会影响保存图片的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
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
                //finish();
            }
        });
    }

    @Override
    public void setStatusBar(int color) {
        mImmersionBar.fitsSystemWindows(true)
                .statusBarColor(R.color.black)
                .statusBarDarkFont(false)
                .init();
    }

}