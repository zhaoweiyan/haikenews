package com.lcworld.haiwainet.ui.nearbyNew;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.NotchScreenUtil;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.WebViewH5Utils;
import com.lcworld.haiwainet.ui.home.activity.NewsDetailsActivity;
import com.lcworld.haiwainet.ui.home.bean.SharePageBean;
import com.lcworld.haiwainet.ui.home.bean.ShowDetailPageBean;
import com.lcworld.haiwainet.ui.home.view.MyWebView;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Route(path = ConstantUtils.ACTIVITY_HOME_CONSULWEBVIEWACTIVITY)
public class ConsulWebViewActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView, View.OnClickListener, MyWebView.OnPageWebListener {
    private MyWebView webView;
    private String shareUrl;
    private TextView tv_title;
    private MoreShareDialog moreShareDialog;
    private ImageView img_back;
    private ImageView img_more;

    private Handler mHandle = new Handler() {
        @Override
        public void handleMessage(@NonNull Message msg) {
            TransitIntent.intentLoginActivity(ConsulWebViewActivity.this, Constants.TYPE_ARTICLE);
        }
    };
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
        setContentView(R.layout.activity_act_consul_detail_webview);
        EventBus.getDefault().register(this);
        webView = findViewById(R.id.web_view);
        img_back = findViewById(R.id.img_back);
        tv_title = findViewById(R.id.tv_title);
        img_more = findViewById(R.id.img_more);
        img_back.setOnClickListener(this);
        img_more.setOnClickListener(this);
        webView.setOnPageWebListener(this);
        tv_title.setText("安全提醒");
        StringUtil.setTypeFaceBold(tv_title, this);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            shareUrl = bundle.getString("outLinkUrl");
        }
        if (Build.VERSION.SDK_INT >= 21) {
            setWebView1();
        } else {
            setWebView2();
        }
        setWebView();
        showMusicControl();

        int statusBarHeight = 0;
        if (Build.VERSION.SDK_INT >= 19) {
            statusBarHeight = getStatusBarHeight(this) / 4;
        }
        if (!TextUtils.isEmpty(shareUrl)) {
            webView.loadUrl(shareUrl);
        }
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

    private void setWebView() {
        /**
         * 这个漏洞是因为android api17以下也就是android4.1.0,4.2.0一下版本才会出现的漏洞，
         * 4.2.0以下可使用onJsAlert，onJsPrompt等替代使用addJavascriptInterface方法导出Java类对象以及方法进行WebView组件和JavaScript之间的通信
         * 但是google官方已通过注解解决了android4.2.0 以上版本关于这个方面的漏洞，同时android4.2.0手机相对使用较少同时使用onJsPrompt方法使用起来繁琐且易出问题，所以我们通过判断android版本去解决，只要低于android4.2.0版本的手机不使用addJavascriptInterface方法即可，听云监测和神策统计相关的漏洞也是使用相同的方法去做的处理
         */
        if (Build.VERSION.SDK_INT < 17) {
            LogUtils.d("For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
            return;
        }

        webView.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onJsAlert(WebView view, String url, String message,
                                     JsResult result) {
                Log.d("test","====alert===="+message);
                if (result != null){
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
                webView.setVisibility(View.VISIBLE);
//                view.loadUrl(WebViewH5Utils.getWebViewFontsUrl());
            }

            @Nullable
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                WebResourceResponse response = super.shouldInterceptRequest(view, url);
                return WebViewH5Utils.getWebViewFontsResponse(ConsulWebViewActivity.this, response, url);
            }
        });
    }

    private void setWebView2() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
//                handler.proceed();  // 接受所有网站的证书
                StringUtil.setSSL(handler, ConsulWebViewActivity.this);
            }
        });
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private void setWebView1() {
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
//                handler.proceed();  // 接受所有网站的证书
                StringUtil.setSSL(handler, ConsulWebViewActivity.this);
            }
        });
        webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.img_more:
                if (moreShareDialog == null) {
                    moreShareDialog = new MoreShareDialog(ConsulWebViewActivity.this);
                }
                moreShareDialog.setOnlyTop(true);
                BaseSearchBean baseSearchBean = new BaseSearchBean();
                List<String> cover = new ArrayList<>();
                baseSearchBean.setCover(cover);
                baseSearchBean.setShareUrl(shareUrl);
                baseSearchBean.setTitle("安全提醒");
                baseSearchBean.setSummary("海客新闻  因你更精彩");
                moreShareDialog.setShareContent(baseSearchBean, null);
                moreShareDialog.show();
                break;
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

    @Override
    public void sharePage(SharePageBean sharePageBean) {
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(ConsulWebViewActivity.this);
        }
        List<String> mShareList = new ArrayList<>();
        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(true);
        BaseSearchBean baseSearchBean = new BaseSearchBean();
        baseSearchBean.setPosterUrl(sharePageBean.getPosterUrl());
        baseSearchBean.setTitle("安全提醒");
        baseSearchBean.setSummary("海客新闻  因你更精彩");
        baseSearchBean.isShareContent(true);
        baseSearchBean.setShareUrl(sharePageBean.getLinkUrl());
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                moreShareDialog.showHaibao(baseSearchBean);
            }
        });

    }

    @Override
    public void showDetailPage(ShowDetailPageBean detailPageBean) {
        Bundle bundle = new Bundle();
        bundle.putString("id", detailPageBean.getContentId());
        TransitIntent.intentNewsDetailsActivity(bundle);
    }

    @Override
    public void goLogin() {
        mHandle.sendEmptyMessageDelayed(0,100);
    }
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_ || event.getCode() == MessageEvent.LOGIN_LOGOUT) {
                if (!TextUtils.isEmpty(shareUrl)) {
                    webView.loadUrl(shareUrl);
                }
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}
