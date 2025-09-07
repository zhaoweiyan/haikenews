package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.lcworld.haiwainet.framework.bean.PicDataBean;
import com.lcworld.haiwainet.framework.bean.PicUrlBean;
import com.lcworld.haiwainet.ui.attention.activity.LookBigPicActivity;
import com.lcworld.haiwainet.ui.home.bean.ImgBean;
import com.lcworld.haiwainet.ui.huodong.ImageWindow;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 查看大图工具类
 */
public class ViewLargerImageUtil {

    private static final int DEFAULT_ROW = 3;
    private static Context mContext;
    private int horizontalPadding = 5;  //图片之间的水平间距px
    private int verticalPadding = 5;  //图片之间的水平间距px
    private int maxRow = 3;   //最大的列数
    private boolean isListPicShow = true;    //在点击跳转前的页面是列表展示的还是单图的形式

    private View mImage;  //被点击的view
    private int mCurrentItem;  //需要打开第几张
    private static ImageWindow imageWindow;

    public static ViewLargerImageUtil getInstance(Context context) {
        mContext = context;
        imageWindow = new ImageWindow(context);
        return new ViewLargerImageUtil();
    }

    /**
     * 设置显示的位置
     */
    public void setLocation(View image, int currentItem) {
        mImage = image;
        mCurrentItem = currentItem;
    }

    /**
     * 启动页面
     */
    public void start(String[] pics) {
        ArrayList<PicUrlBean> picUrlList = new ArrayList<>();
        for (int i = 0; i < pics.length; i++) {
            PicUrlBean picUrlBean = new PicUrlBean();
            picUrlBean.imageBigUrl = pics[i];
            picUrlBean.smallImageUrl = pics[i];
            picUrlList.add(picUrlBean);
        }
        lookBigPic(picUrlList);
    }

    public void startList(List<String> pics) {
        ArrayList<PicUrlBean> picUrlList = new ArrayList<>();
        for (int i = 0; i < pics.size(); i++) {
            PicUrlBean picUrlBean = new PicUrlBean();
            picUrlBean.imageBigUrl = pics.get(i);
            picUrlBean.smallImageUrl = pics.get(i);
            picUrlList.add(picUrlBean);
        }
        lookBigPic(picUrlList);
    }

    /**
     * 启动页面
     */
    public void start(List<ImgBean> pics) {
        ArrayList<PicUrlBean> picUrlList = new ArrayList<>();
        for (int i = 0; i < pics.size(); i++) {
            PicUrlBean picUrlBean = new PicUrlBean();
            picUrlBean.imageBigUrl = pics.get(i).getImgUrl();
            picUrlBean.smallImageUrl = pics.get(i).getImgUrl();
            picUrlList.add(picUrlBean);
        }
        lookBigPic(picUrlList);
    }

    /**
     * 启动页面
     */
    public void start(String pic) {
        ArrayList<PicUrlBean> picUrlList = new ArrayList<>();
        PicUrlBean picUrlBean = new PicUrlBean();
        picUrlBean.imageBigUrl = pic;
        picUrlBean.smallImageUrl = pic;
        picUrlList.add(picUrlBean);
        lookBigPic(picUrlList);
    }

    /**
     * 大图查看，动态位置动画，需要封装 的list
     */
    private void lookBigPic(List<PicUrlBean> picUrlDataList) {
        Intent intent = new Intent(mContext, LookBigPicActivity.class);
        Bundle bundle = new Bundle();

        List<PicDataBean> picDataHavaCoords = new ArrayList<PicDataBean>();

        int xn = mCurrentItem % maxRow + 1;
        int yn = mCurrentItem / maxRow + 1;
        int h = (xn - 1) * DensityUtils.dip2px(mContext, horizontalPadding);
        int v = (yn - 1) * DensityUtils.dip2px(mContext, verticalPadding);
        int height = mImage.getHeight();
        int width = mImage.getWidth();
        int[] points = new int[2];
        mImage.getLocationInWindow(points);
        int x0 = points[0] - (width + h) * (xn - 1);
        int y0 = points[1] - (height + v) * (yn - 1);
//        给所有图片添加坐标信息
        for (int i = 0; i < picUrlDataList.size(); i++) {
            PicDataBean picDataBean = new PicDataBean();
            PicUrlBean picUrlBean = picUrlDataList.get(i);

            picDataBean.setUrl(picUrlBean);
            picDataBean.width = width;
            picDataBean.height = height;
            if (isListPicShow) {
                picDataBean.x = x0 + (i % maxRow) * (width + DensityUtils.dip2px(mContext, horizontalPadding));//依次为每张图赋值，其实就累加而已
                picDataBean.y = y0 + (i / maxRow) * (height + DensityUtils.dip2px(mContext, verticalPadding)) - AppUtils.getStatusBarHeight(mContext);
            } else {
                picDataBean.x = x0;
                picDataBean.y = y0 - AppUtils.getStatusBarHeight(mContext);
            }
            picDataHavaCoords.add(picDataBean);
        }


        bundle.putSerializable(LookBigPicActivity.PICDATALIST, (Serializable) picDataHavaCoords);
        intent.putExtras(bundle);
        intent.putExtra(LookBigPicActivity.CURRENTITEM, mCurrentItem);
        mContext.startActivity(intent);
    }


    public void startLarge(View parent, List<String> shopFaceList, int position) {
        imageWindow.showStr(parent, shopFaceList, position);
    }
}
