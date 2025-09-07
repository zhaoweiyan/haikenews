package com.lcworld.haiwainet.ui.vote;

import android.annotation.TargetApi;
import android.content.Intent;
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
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.NotchScreenUtil;
import com.aliyun.svideo.common.utils.ToastUtils;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.bumptech.glide.Glide;
import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.ui.home.activity.H5SpecialActivity;
import com.lcworld.haiwainet.ui.login.activity.LoginRegisterActivity;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.StatusBarUtil;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import butterknife.BindView;

@Route(path = ConstantUtils.ACTIVITY_URL_VOTE)
public class VoteActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView {
    public static final String VOTE_URL = "vote_url";

    private MoreShareDialog moreShareDialog;
    private WebView webView;
    private String voteUrl;

    @Override
    public void setStatusBar(int color) {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(false)
                .init();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_vote);
        webView=findViewById(R.id.webview);
        int currentapiVersion = Build.VERSION.SDK_INT;
        if (currentapiVersion >= 21) {
            setWebView1();
        } else {
            setWebView2();
        }
        setWebView();
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
//            WebView.setWebContentsDebuggingEnabled(true);
//        }
        voteUrl = getIntent().getStringExtra(VOTE_URL);
        int statusBarHeight = 0;
        if (Build.VERSION.SDK_INT >= 19) {
            statusBarHeight = StatusBarUtil.getStatusBarHeight(this) / 2;
        }
        UserBean loginInfo = UserData.getUserInfo();
        if (loginInfo != null) {
            webView.loadUrl(String.format(voteUrl + "&fromPlatform=app&media_id=%s",
                    loginInfo.getMediaId()) + "&statusBarHeight=" + statusBarHeight);
        } else {
            webView.loadUrl(voteUrl + "&fromPlatform=app" + "&statusBarHeight=" + statusBarHeight);
        }
        showMusicControl();
    }

    private void setWebView() {
        WebSettings settings = webView.getSettings();
        settings.setDomStorageEnabled(true);
        String appCachePath = getApplicationContext().getCacheDir().getAbsolutePath();
        settings.setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT < 17) {
            ToastUtils.show(this,"For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
            return;
        }
        settings.setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new JsStoneInterface(), "webkit");
        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                /**
                 * 第一行是听云监控，监听webview
                 */
//                NBSWebChromeClient.initJSMonitor(view, newProgress);
                super.onProgressChanged(view, newProgress);
            }

            @Override
            public boolean onJsAlert(WebView view, String url, String message,
                                     JsResult result) {
                Log.d("test","====alert===="+message);
                if (result != null){
                    result.confirm();
                }
                return true;
            }
        });
    }

    private void setWebView2() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                StringUtil.setSSL(handler,VoteActivity.this);
            }
        });
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private void setWebView1() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                StringUtil.setSSL(handler,VoteActivity.this);
            }
        });
        webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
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
    private int page;

    public class JsStoneInterface {
        @JavascriptInterface
        public void goBack() {
            if (!ActivitiesAdd.isActivityExist(MainActivity.class)) {
                Intent intent = new Intent(VoteActivity.this, MainActivity.class);
                startActivity(intent);
            }
            finish();
        }

        @JavascriptInterface
        public void login() {
            runOnUiThread(() -> TransitIntent.intentLoginRegister(-1));
        }

        @JavascriptInterface
        public void intoPage() {
            page++;
        }
        /**
         * 分享
         *
         * @param title
         * @param describe
         * @param shareUrl
         * @param icon
         */
        @JavascriptInterface
        public void share(String title, String describe, String shareUrl, String icon) {
            runOnUiThread(() -> {
                if (UserData.getUserInfo() == null) {
                    TransitIntent.intentLoginRegister(-1);
                } else {
                    if (moreShareDialog == null) {
                        moreShareDialog = new MoreShareDialog(VoteActivity.this);
                    }
                    moreShareDialog.setOnlyTop(true);
                    BaseSearchBean baseSearchBean = new BaseSearchBean();
                    baseSearchBean.setTitle(title);
                    List<String> cover = new ArrayList<>();
                    cover.add(icon);
                    baseSearchBean.setCover(cover);
                    baseSearchBean.setSummary(describe);
                    baseSearchBean.setShareUrl(shareUrl);
                    moreShareDialog.setShareContent(baseSearchBean, null);
                    moreShareDialog.show();
                }
            });
        }

        @JavascriptInterface
        public void playH5Video(String videoUrl, String imageUrl) {
            if (!TextUtils.isEmpty(videoUrl)) {
                runOnUiThread(() -> {
                    Intent intent = new Intent(VoteActivity.this, H5VideoActivity.class);
                    intent.putExtra("videoUrl", videoUrl);
                    intent.putExtra("imageUrl", imageUrl);
                    startActivity(intent);
                });
            }
        }

        @JavascriptInterface
        public String getUserInfo() {
            HashMap<String, String> map = new HashMap<>();
            UserBean userInfo = UserData.getUserInfo();
            if (userInfo != null) {
                map.put("mediaId", userInfo.getMediaId());
                map.put("pgcId", userInfo.getMediaId());
                map.put("mediaType", userInfo.getMediaType());
            }
            return new Gson().toJson(map);
        }
    }


        @Override
        public void onBackPressed() {
            if (webView.canGoBack()) {
                if (voteUrl != null && webView.getUrl().equals(voteUrl)) {
                    super.onBackPressed();
                } else {
                    webView.goBack();
                }
            } else {
                super.onBackPressed();
            }
        }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        webView.onPause();
    }
}
