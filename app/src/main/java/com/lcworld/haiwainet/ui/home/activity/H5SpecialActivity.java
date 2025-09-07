package com.lcworld.haiwainet.ui.home.activity;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;

import androidx.annotation.Nullable;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.NotchScreenUtil;
import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.ui.WebViewH5Utils;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.nearbyNew.WebViewActivity;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_HOME_H5SPECIALACTIVITY)
public class H5SpecialActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView {
    private WebView webView;
    private String shareUrl;
    private String title;
    private String describe;
    private String icon;
    private MoreShareDialog moreShareDialog;
    private ImageView imgLoading;

    @Override
    public void setStatusBar(int color) {
        if (NotchScreenUtil.checkNotchScreen(this)) {
            mImmersionBar.fitsSystemWindows(true)
                    .statusBarColor(R.color.white)
                    .statusBarDarkFont(true)
                    .init();
        } else {
            mImmersionBar.fitsSystemWindows(true)
                    .statusBarColor(R.color.white)
                    .statusBarDarkFont(true)
                    .init();
        }
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_special_h5);
        webView = findViewById(R.id.web_view);
        imgLoading = findViewById(R.id.img_loading);
        Glide.with(this).asGif().load(R.drawable.loading).into(imgLoading);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            shareUrl = bundle.getString("outLinkUrl");
            title = bundle.getString("title");
            describe = bundle.getString("describe");
            icon = bundle.getString("icon");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWebView1();
        } else {
            setWebView2();
        }
        setWebView();
        showMusicControl();
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
//            WebView.setWebContentsDebuggingEnabled(true);
//        }

        int statusBarHeight = 0;
        if (Build.VERSION.SDK_INT >= 19) {
            statusBarHeight = getStatusBarHeight(this) / 4;
        }
        webView.loadUrl(shareUrl + "&haike_news_platform=android" + "&haike_news_statusHeight=" + statusBarHeight);
    }

    @Override
    public void initView() {

    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

//    @OnClick({R.id.iv_subject_back,R.id.iv_share})
//    public void click(View view) {
//        switch (view.getId()) {
//            case R.id.iv_subject_back:
//                finish();
//                break;
//            case R.id.iv_share:
//                MoreShareDialog moreShareDialog = new MoreShareDialog(this, R.style.dialog_style);
//                BaseSearchBean baseSearchBean = new BaseSearchBean();
//                baseSearchBean.setTitle(title);
//                baseSearchBean.setShareUrl(shareUrl);
//                List<String> coveList = new ArrayList<>();
//                coveList.add(StringUtil.setStrText(icon));
//                baseSearchBean.setCover(coveList);
//                baseSearchBean.setSummary(describe);
//
//                moreShareDialog.setShareContent(baseSearchBean, null);
//                moreShareDialog.show();
//                break;
//        }
//    }

    private void setWebView() {
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        String appCachePath = getApplicationContext().getCacheDir().getAbsolutePath();
        settings.setCacheMode(WebSettings.LOAD_NO_CACHE);//不支持缓存
        settings.setAllowFileAccess(true);
        settings.setJavaScriptEnabled(true);
        settings.setBlockNetworkImage(true);//暂不加载图片
        /**
         * 这个漏洞是因为android api17以下也就是android4.1.0,4.2.0一下版本才会出现的漏洞，
         * 4.2.0以下可使用onJsAlert，onJsPrompt等替代使用addJavascriptInterface方法导出Java类对象以及方法进行WebView组件和JavaScript之间的通信
         * 但是google官方已通过注解解决了android4.2.0 以上版本关于这个方面的漏洞，同时android4.2.0手机相对使用较少同时使用onJsPrompt方法使用起来繁琐且易出问题，所以我们通过判断android版本去解决，只要低于android4.2.0版本的手机不使用addJavascriptInterface方法即可，听云监测和神策统计相关的漏洞也是使用相同的方法去做的处理
         */
        if (Build.VERSION.SDK_INT < 17) {
            LogUtils.d("For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
            return;
        }
        webView.addJavascriptInterface(new JsStoneInterface(), "webkit");

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onJsAlert(WebView view, String url, String message,
                                     JsResult result) {
                Log.d("test", "====alert====" + message);
                if (result != null) {
                    result.confirm();
                }
                return true;
            }

            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                /**
                 * 第一行是听云监控，监听webview  注释掉，因为这个监听听云老出现崩溃
                 */
//                NBSWebChromeClient.initJSMonitor(view, newProgress);

                super.onProgressChanged(view, newProgress);
            }
        });
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                imgLoading.setVisibility(View.GONE);
                webView.setVisibility(View.VISIBLE);
//                view.loadUrl(WebViewH5Utils.getWebViewFontsUrl());
                settings.setBlockNetworkImage(false); //开始加载图片
            }

            @Nullable
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                WebResourceResponse response = super.shouldInterceptRequest(view, url);
                return WebViewH5Utils.getWebViewFontsResponse(H5SpecialActivity.this, response, url);
            }
        });
    }

    private void setWebView2() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
//                handler.proceed();  // 接受所有网站的证书
                StringUtil.setSSL(handler, H5SpecialActivity.this);
            }
        });
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private void setWebView1() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
//                handler.proceed();  // 接受所有网站的证书
                StringUtil.setSSL(handler, H5SpecialActivity.this);
            }
        });
        webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
    }

    /**
     * WebView组件远程代码执行漏洞 Android API 小于17 (android 4.2)之前的版本，
     * 之后的版本使用了  @JavascriptInterface 已解决了反射危机，
     * 所以最好的方法是用户自己升级手机系统到android4.2以上
     */
    public class JsStoneInterface {
        @JavascriptInterface
        public void goBack() {
            finish();
        }

        /**
         * @param newsId      新闻id
         * @param contentType 稿件类型（图集，视频，普通新闻）
         * @param sourceType  稿件来源（海客号、个人账号--安卓用不到）
         */
        @JavascriptInterface
        public void pushNewsDetail(String newsId, String contentType, String sourceType, String outLink, String title, String describe, String icon) {
            if (TextUtils.isEmpty(contentType)) {
                return;
            }
            if (outLink != null && outLink.contains("http")) {
                Bundle bundle = new Bundle();
                bundle.putString("outLinkUrl", outLink);
                if (title.contains("undefined")) {
                    bundle.putString("title", "");
                } else {
                    bundle.putString("title", StringUtil.setStrText(title));
                }
                bundle.putString("describe", StringUtil.setStrText(describe));
                bundle.putString("icon", StringUtil.setStrText(icon));
                UIManager.turnToAct(H5SpecialActivity.this, WebViewActivity.class, bundle);
            } else {
                TransitIntent.intentDetailsActivity(contentType, newsId, null);
            }

        }

        @JavascriptInterface
        public void share(String title, String describe, String shareUrl, String icon, String contentId, String sensorType, String[] contentChannel, String contentTag) {
        }

        @JavascriptInterface
        public void shareSc(String title, String describe, String shareUrl, String icon, String contentId, String sensorType, String[] contentChannel, String contentTag, String publishTime, String contentType) {
            if (moreShareDialog == null) {
                moreShareDialog = new MoreShareDialog(H5SpecialActivity.this);
            }
            LogUtils.d("title=" + title + "  " + describe + "  " + shareUrl + "  " + icon + "  " + contentId + "  " + contentTag + "  ");
            moreShareDialog.setOnlyTop(true);
            BaseSearchBean baseSearchBean = new BaseSearchBean();
            baseSearchBean.setId(contentId);
            baseSearchBean.setTitle(title);
            List<String> cover = new ArrayList<>();
            cover.add(icon);
            baseSearchBean.setCover(cover);
            baseSearchBean.setSummary(describe);
            baseSearchBean.setShareUrl(shareUrl);
            if(contentChannel!=null&&contentChannel.length>0){
                int length = contentChannel.length;
                List<String> list = new ArrayList<>();
                for (int i = 0; i < length; i++) {
                    list.add(contentChannel[i]);
                }
                baseSearchBean.setChannelTitle(list);
            }
            baseSearchBean.setContentType(contentType);
            String[] tag = contentTag.split(",");
            if(tag!=null&&tag.length>0){
                List<CategoryBean> categoryList = new ArrayList<>();
                for (int i = 0; i < tag.length; i++) {
                    CategoryBean categoryBean = new CategoryBean();
                    categoryBean.setTitle(tag[i]);
                    categoryList.add(categoryBean);
                }
                baseSearchBean.setCategory(categoryList);
            }
            baseSearchBean.setCreateTime(publishTime);
            moreShareDialog.setShareContent(baseSearchBean, null);
            moreShareDialog.show();
        }
    }

    private int getStatusBarHeight(Context context) {
        Class<?> c = null;
        Object obj = null;
        Field field = null;
        int x = 0, statusBarHeight = 0;
        try {
            c = Class.forName("com.android.internal.R$dimen");
            obj = c.newInstance();
            field = c.getField("status_bar_height");
            x = Integer.parseInt(field.get(obj).toString());
            statusBarHeight = context.getResources().getDimensionPixelSize(x);
        } catch (Exception e1) {
            e1.printStackTrace();
        }
        return statusBarHeight;
    }

}
