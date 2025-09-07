package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;

import java.util.HashMap;

import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.tencent.qzone.QZone;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;


/**
 * 分享
 */
public class SharePopup extends PopupWindow implements View.OnClickListener {

    private View mView;

    private Activity mActivity;
    private SelectCallBack callBack;
    private LinearLayout llWx;
    private LinearLayout llMoments;
    private LinearLayout llQq;
    private LinearLayout llQzone;
    private LinearLayout llSina;

    private String title;
    private String text;
    private String imgUrl;
    private String titleUrl;

    public SharePopup(Activity activity) {
        super(activity);
        this.mActivity = activity;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mView = inflater.inflate(R.layout.dialog_share, null);
        init();
    }


    private void init() {

        this.setContentView(mView);
        this.setWidth(ViewGroup.LayoutParams.MATCH_PARENT);
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.setFocusable(true);
        this.setAnimationStyle(R.style.AnimBottom);
        ColorDrawable dw = new ColorDrawable(0xb0000000);
        this.setBackgroundDrawable(dw);


        llWx = (LinearLayout) mView.findViewById(R.id.ll_wx);
        llWx.setOnClickListener(this);
        llMoments = (LinearLayout) mView.findViewById(R.id.ll_moments);
        llMoments.setOnClickListener(this);
        llQq = (LinearLayout) mView.findViewById(R.id.ll_qq);
        llQq.setOnClickListener(this);
        llQzone = (LinearLayout) mView.findViewById(R.id.ll_qzone);
        llQzone.setOnClickListener(this);
        llSina = (LinearLayout) mView.findViewById(R.id.ll_sina);
        llSina.setOnClickListener(this);

    }

    public void setShareContent(String title, String titleUrl, String text, String imgUrl) {
        if (!TextUtils.isEmpty(imgUrl)) {
            String[] strings = imgUrl.split(",");
            if (strings!= null && strings.length >= 1) {
                imgUrl = strings[0];
            }
            imgUrl = GlideUtil.getShareImgUrl(imgUrl);
        } else {
            imgUrl = Constants.WX_SHARE_URL;
        }
        this.title = title;
        this.text = text;
        this.imgUrl = imgUrl;
        this.titleUrl = titleUrl;
    }

    public void show(View view) {
        showAtLocation(view, Gravity.BOTTOM, 0, 0);
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.ll_sina:
                doshare(title, titleUrl, text, imgUrl,SinaWeibo.NAME);
                break;
            case R.id.ll_qzone:
                doshare(title, titleUrl, text, imgUrl,QZone.NAME);
                break;
            case R.id.ll_wx:
                doshare(title, titleUrl, text, imgUrl, Wechat.NAME);
                break;
            case R.id.ll_moments:
                doshare(title, titleUrl, text, imgUrl, WechatMoments.NAME);
                break;
            case R.id.ll_qq:
                doshare(title, titleUrl, text, imgUrl, QQ.NAME);
                break;
        }
    }


    private void doshare(String title,String titleUrl,String text,String imgUrl, String platform) {

        final OnekeyShare oks = new OnekeyShare();

        //指定分享的平台，如果为空，还是会调用九宫格的平台列表界面
        if (platform != null) {
            oks.setPlatform(platform);
        }
        //关闭sso授权
        oks.disableSSOWhenAuthorize();
        oks.setTitle(title);
        oks.setTitleUrl(titleUrl);
        if ("SinaWeibo".equals(platform)) {
            oks.setText(title + titleUrl);
        } else {
            oks.setText(title);
        }
        oks.setText(text);
        oks.setImageUrl(imgUrl);
        oks.setUrl(titleUrl);
        oks.setSite(this.mActivity.getString(R.string.app_name));
        oks.setSiteUrl(titleUrl);

        oks.setCallback(new PlatformActionListener() {
            @Override
            public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
                ToastUtil.showShort("分享成功");
            }

            @Override
            public void onError(Platform platform, int i, Throwable throwable) {
                ToastUtil.showShort("分享失败");
            }

            @Override
            public void onCancel(Platform platform, int i) {
                ToastUtil.showShort("取消分享");
            }
        });
        //启动分享
        oks.show(this.mActivity);
    }

    public interface SelectCallBack {
        /**
         * 微信0   朋友圈1   QQ好友2  QQ空间3  新浪微博4 圈子5
         */
        void onSelected(int id);

    }

}
