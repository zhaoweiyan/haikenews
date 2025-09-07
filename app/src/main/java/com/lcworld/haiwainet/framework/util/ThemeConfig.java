package com.lcworld.haiwainet.framework.util;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.ui.main.bean.ThemeColor;

public class ThemeConfig {
    private static final ThemeConfig ourInstance = new ThemeConfig();

    public String mainTheme = "0";
    public static String reallyTheme = "0";

    public static void setReallyTheme(String reallyTheme) {
        ThemeConfig.reallyTheme = reallyTheme;
    }

    public static String getReallyTheme() {
        return reallyTheme;
    }

    @DrawableRes
    private int homeTopBg = R.drawable.bg_home_top_occupy;

    @DrawableRes
    private int bannerLabelBg = R.drawable.bg_banner_special;

    @DrawableRes
    private int bannerIndicatorSelected = R.mipmap.huadong_xz;

    @DrawableRes
    private int firstTimeImg = R.mipmap.dysj;

    @DrawableRes
    private int imgSevenTwentyFour = R.mipmap.icon_seven_twenty_four;

    @ColorInt
    private int firstTimeColor = R.drawable.shape_3393d9ff_33d8d8d8;

    @DrawableRes
    private int labelTop = R.mipmap.top;

    @DrawableRes
    private int labelFlash = R.mipmap.label_newsflash;

    @DrawableRes
    private int labelHot = R.mipmap.label_hot;

    private String imgUrl;

    private String defaultImgUrl;

    public int getBannerLabelBg() {
        return bannerLabelBg;
    }

    public int getBannerIndicatorSelected() {
        return bannerIndicatorSelected;
    }

    public int getFirstTimeImg() {
        return firstTimeImg;
    }

    public int getImgSevenTwentyFour() {
        return imgSevenTwentyFour;
    }

    public int getFirstTimeColor() {
        return firstTimeColor;
    }

    public int getLabelTop() {
        return labelTop;
    }

    public int getLabelFalsh() {
        return labelFlash;
    }

    public int getLabelHot() {
        return labelHot;
    }

    public static ThemeConfig getInstance() {
        return ourInstance;
    }

    private ThemeConfig() {
    }

    //展示风格（0--普通的、1--红、2--灰
    public void setTheme(ThemeColor.Theme theme) {
        String style = theme.getStyle();
        mainTheme = style;
        defaultImgUrl = theme.getImgUrl();
        this.imgUrl = defaultImgUrl;
        if (!TextUtils.isEmpty(imgUrl)) {
            defaultResourceType = 1;
            resourceType = defaultResourceType;
        }
        if ("0".equals(style)) {
            firstTimeImg = R.mipmap.dysj;
            imgSevenTwentyFour = R.mipmap.icon_seven_twenty_four;
            firstTimeColor = R.drawable.shape_3393d9ff_33d8d8d8;
        } else if ("1".equals(style)) {
            bannerIndicatorSelected = R.mipmap.huadong_xz;
        } else if ("2".equals(style)) {
            bannerIndicatorSelected = R.mipmap.huadong_xz;
            firstTimeImg = R.mipmap.dysj_gray;
            imgSevenTwentyFour = R.mipmap.icon_seven_twenty_four_gray;
            firstTimeColor = R.drawable.shape_33d8d8d8;
            labelTop = R.mipmap.top_gray;
            labelFlash = R.mipmap.label_newsflash_gray;
            labelHot = R.mipmap.label_hot_gray;
            bannerLabelBg = R.drawable.bg_banner_special_gray;
        }
    }

    /**
     * 设置顶部样式，有可能是图片
     * <p>
     * sTheme  0,1  将SYSTEM_UI_FLAG_VISIBLE更换为SYSTEM_UI_FLAG_LIGHT_STATUS_BAR，解决登录后状态栏文字为白色的bug
     * sTheme  改变主题颜色 0正常1红色2飘灰
     * resourceType 0：本地资源 1：网络资源
     *
     * 做了非空判断，依然出现了 Activity.getWindow()' on a null object reference
     */
    public void setTopImg(Activity activity, ImageView imageView, String sTheme) {
        try {
            if (activity != null && activity.getWindow() != null && activity.getWindow().getDecorView() != null) {
                if (resourceType == 0) {
                    if ("0".equals(sTheme)) {
                        homeTopBg = R.drawable.bg_home_top_occupy;
                        imageView.setImageResource(homeTopBg);
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            activity.getWindow().getDecorView().setSystemUiVisibility(
                                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                        }

                    } else if ("1".equals(sTheme)) {
                        homeTopBg = R.drawable.bg_home_top_occupy_red;
                        imageView.setImageResource(homeTopBg);
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            activity.getWindow().getDecorView().setSystemUiVisibility(
                                    View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                        }
                    } else if ("2".equals(sTheme)) {
                        homeTopBg = R.drawable.bg_home_top_occupy_white;
                        imageView.setImageResource(homeTopBg);
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                            activity.getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                        }
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                        activity.getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
                    }
                    Glide.with(imageView).load(imgUrl).into(imageView);
                }
            }
        }catch (Exception e){
            e.printStackTrace();
        }


    }

    /**
     * 0：默认 1：白色
     */
    private int topType;

    /**
     * 0：本地资源 1：网络资源
     */
    private int resourceType;

    private int defaultResourceType;

    public void resetConfig() {
        resourceType = defaultResourceType;
        imgUrl = defaultImgUrl;
    }

    /**
     * 设置是哪种资源文件
     */
    public void setImgResource(String imgUrl) {
        this.resourceType = 1;
        this.imgUrl = imgUrl;
    }

    /**
     * 设置顶部滚动状态时的样式
     *
     * @param direction true:上 false:下
     *                  topType   0：默认 1：白色
     *                  resourceType      0：本地资源 1：网络资源
     */
    public void setTopScrollerImg(Activity activity, ImageView imageView, boolean direction) {
        if (direction && topType != 1) {
            imageView.setImageResource(R.drawable.bg_home_top_occupy_white);
            topType = 1;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                activity.getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
            }
        } else if (!direction && topType != 0) {
            if (resourceType == 1) {
                Glide.with(imageView).load(imgUrl).into(imageView);
            } else {
                imageView.setImageResource(homeTopBg);
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                activity.getWindow().getDecorView().setSystemUiVisibility(
                        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_VISIBLE);
            }
            topType = 0;
        }
    }

}
