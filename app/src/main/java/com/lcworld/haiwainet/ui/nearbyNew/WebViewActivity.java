package com.lcworld.haiwainet.ui.nearbyNew;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.SslErrorHandler;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.AbstractTitleActivity;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.SDcardUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.bean.SharePageBean;
import com.lcworld.haiwainet.ui.login.activity.LoginRegisterActivity;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.bean.PutImagesResponse;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import cn.bertsir.zbar.utils.GetPathFromUri;
import cn.bertsir.zbar.utils.QRUtils;

@Route(path = ConstantUtils.ACTIVITY_HOME_ACTIVITY)
public class WebViewActivity extends AbstractTitleActivity<TestModel, TestView, TestPresenter> {
    private static final int REQUEST_CODE = 1001;
    private WebView mWebView;
    private String outLinkUrl;
    private ProgressBar progressBar;
    private String title;
    private String describe;
    private String icon;

    private ContentServiceBusiness business;
    private ValueCallback<Uri[]> mUploadCallbackAboveL = null;
    private Toolbar toolbarTop;
    private static final int PERMISSION_REQUEST_CODE = 1024;
    private String imageUrl = "";
    @Override
    public void onCreate() {
        setContentView(R.layout.activity_act_detail_webview);
        showMusicControl();
    }

    private void initPre() {
        if (getIntent() != null) {
            Bundle bundle = getIntent().getExtras();
            outLinkUrl = bundle.getString("outLinkUrl");
            title = bundle.getString("title");
            describe = bundle.getString("describe");
            icon = bundle.getString("icon");

            if (!StringUtil.isNullOrEmpty(title)) {
                setTitle(title);
            } else {
                setTitle("详情");
            }
            if(StringUtil.isNotNull(outLinkUrl)){
                if (outLinkUrl.contains("hideHaikeAppNav")) {
                    String urllink = outLinkUrl.replaceAll("#", "");
                    Uri uri = Uri.parse(urllink);
                    String hideHaikeAppNav = uri.getQueryParameter("hideHaikeAppNav");
                    if ("1".equals(hideHaikeAppNav)) {
                        toolbarTop.setVisibility(View.GONE);
                    } else {
                        toolbarTop.setVisibility(View.VISIBLE);
                    }
                } else {
                    toolbarTop.setVisibility(View.VISIBLE);
                }
            }else{
                ToastUtil.showShort("url为空");
            }

        }
    }

    @Override
    public void initView() {
        toolbarTop = findViewById(R.id.toolbar);
        super.initTitle(toolbarTop);
        setLeftIcon(R.mipmap.titlebar_back);
        setRightIcon(R.mipmap.more_top_bar);
        showLine();
        setView();
        business = new ContentServiceBusiness(this, this);
        EventBus.getDefault().register(this);
        registerForContextMenu(mWebView);
    }

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        final WebView.HitTestResult webViewHitTestResult = mWebView.getHitTestResult();
        if (webViewHitTestResult.getType() == WebView.HitTestResult.IMAGE_TYPE ||
                webViewHitTestResult.getType() == WebView.HitTestResult.SRC_IMAGE_ANCHOR_TYPE) {
            menu.add(0, 1, 0, "保存图片")
                    .setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem menuItem) {
                            String imageUrl = webViewHitTestResult.getExtra();
                            if (URLUtil.isValidUrl(imageUrl)) {
                                WebViewActivity.this.imageUrl = imageUrl;
                                Log.d("test","===image==="+imageUrl);
                                if (PermissionUtils.checkPermissionImage(WebViewActivity.this, PERMISSION_REQUEST_CODE)) {
                                    String imageType = ".jpg";
                                    if (imageUrl.contains(".gif")){
                                        imageType = ".gif";
                                    }
                                    SDcardUtil.url2bitmap(WebViewActivity.this, imageUrl, imageType);
                                }
                            } else {
                                ToastUtil.showShort("下载失败");
                            }
                            return false;
                        }
                    });
        }
    }

    @Override
    protected void titleRightClick(View view) {
        MoreShareDialog moreShareDialog = new MoreShareDialog(this, R.style.dialog_style);
        BaseSearchBean baseSearchBean = new BaseSearchBean();
        baseSearchBean.setTitle(mWebView.getTitle());
        baseSearchBean.setShareUrl(outLinkUrl);
        List<String> coveList = new ArrayList<>();
        coveList.add(StringUtil.setStrText(icon));
        baseSearchBean.setCover(coveList);
        baseSearchBean.setSummary(describe);

        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.show();

//        SensorsShareBean shareBean = SensorsUtils.getShareBean("", title, "", null, "");
//        SensorsUtils.shareClick(shareBean);
    }

    private void setView() {
        mWebView = findViewById(R.id.web_view);
        progressBar = findViewById(R.id.progressBar);
    }

    @Override
    public void dealLogicAfterInits() {
        initPre();
        initWebView();
    }


    private void initWebView() {
        int currentapiVersion = Build.VERSION.SDK_INT;
        if (currentapiVersion >= 21) {
            setWebView1();
        } else {
            setWebView2();
        }
        setWebView();
        if (!TextUtils.isEmpty(outLinkUrl)) {
            mWebView.loadUrl(outLinkUrl);
        }

    }

    private void setWebView() {
        WebSettings settings = mWebView.getSettings();
        settings.setDomStorageEnabled(true);
        String appCachePath = getApplicationContext().getCacheDir().getAbsolutePath();
        settings.setCacheMode(WebSettings.LOAD_NO_CACHE);
        settings.setAllowFileAccess(true);
        settings.setJavaScriptEnabled(true);
        settings.setUserAgentString(settings.getUserAgentString()+";hkAndroid");
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setGeolocationEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        /**
         * 把他注释掉，防止点击卡片无反应
         */
        mWebView.addJavascriptInterface(new JsStoneInterface(), "webkit");
        mWebView.setWebChromeClient(new WebChromeClient() {
            @Override
            public void onProgressChanged(WebView view, int newProgress) {
                if (newProgress == 100) {
                    progressBar.setVisibility(View.GONE);//加载完网页进度条消失
                } else {
                    progressBar.setVisibility(View.VISIBLE);//开始加载网页时显示进度条
                    progressBar.setProgress(newProgress);//设置进度值
                }
            }

            @Override
            public void onReceivedTitle(WebView view, String title) {
                super.onReceivedTitle(view, title);
                setTitle(title);
            }

            //            @Override
//            public boolean onJsAlert(WebView view, String url, String message,
//                                     JsResult result) {
//                Log.d("test","====alert===="+message);
//                if (result != null){
//                    result.confirm();
//                }
//                return true;
//            }

            /**
             * return super.onJsAlert(view, url, message, result);   这样能弹出alert
             *
             *
             */
            @Override
            public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                return super.onJsAlert(view, url, message, result);
            }
            @Override
            public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> filePathCallback, FileChooserParams fileChooserParams) {
                mUploadCallbackAboveL = filePathCallback;
                fromAlbum();
                return true;
            }
        });
    }

    /**
     * 从相册选择
     */
    private void fromAlbum() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
        startActivityForResult(Intent.createChooser(intent, "capture"), REQUEST_CODE);
    }

    private void setWebView2() {
        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                //handler.cancel(); // Android默认的处理方式
//                handler.proceed();  // 接受所有网站的证书
                //handleMessage(Message msg); // 进行其他处理
                StringUtil.setSSL(handler, WebViewActivity.this);
            }
        });
    }

    @TargetApi(Build.VERSION_CODES.LOLLIPOP)
    private void setWebView1() {
        mWebView.setWebViewClient(new WebViewClient() {
            @Override
            public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
                //handler.cancel(); // Android默认的处理方式
//                handler.proceed();  // 接受所有网站的证书
                //handleMessage(Message msg); // 进行其他处理
                StringUtil.setSSL(handler, WebViewActivity.this);
            }
        });
        mWebView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_ || event.getCode() == MessageEvent.LOGIN_FAIL_) {
                String resultCode = "";
                if (event.getCode() == MessageEvent.LOGIN_SUCC_){
                    resultCode = "200";
                }else{
                    resultCode = "401";
                }
                HashMap map = new HashMap();
                map.put("code",resultCode);
                String json = new Gson().toJson(map);
                Log.d("test","====json===="+json);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
                    mWebView.evaluateJavascript("javascript:goLogin(\'" +json + "\')", new ValueCallback<String>() {
                        @Override
                        public void onReceiveValue(String value) { //此处为 js 返回的结果
                        }
                    });
                } else {
                    mWebView.loadUrl("javascript:goLogin(:\'" +json+ "\')");
                }

            }
        }
    }

    public class JsStoneInterface {
        @JavascriptInterface
        public void goBack() {
            finish();
        }

        @JavascriptInterface
        public void goLogin() {
            LogUtils.d("startActivity4");
            Log.d("test","====goLogin====");
            runOnUiThread(() -> TransitIntent.intentLoginActivity(WebViewActivity.this, null));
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
            MoreShareDialog moreShareDialog = new MoreShareDialog(WebViewActivity.this);
            moreShareDialog.setOnlyTop(true);
            BaseSearchBean baseSearchBean = new BaseSearchBean();
            baseSearchBean.setTitle(title);
            baseSearchBean.setSummary(describe);
            baseSearchBean.setShareUrl(shareUrl);
            List<String> cover = new ArrayList<>();
            cover.add(icon);
            baseSearchBean.setCover(cover);
            moreShareDialog.setShareContent(baseSearchBean, null);
            moreShareDialog.show();
        }

        /**
         * 交互H5用户信息
         *
         * @return
         */
        @JavascriptInterface
        public String getUserInfo() {
            Log.d("test","====getuserinfo====");
            HashMap<String, Object> map = new HashMap<>();
            UserBean userInfo = UserData.getUserInfo();
            if (userInfo != null && UserData.getNowToken() != null) {
                map.put("code", 200);
                map.put("mediaId", userInfo.getMediaId());
                map.put("mediaType", userInfo.getMediaType());
                map.put("mediaIcon", userInfo.getIcon());
                map.put("mediaName", userInfo.getName());
                map.put("token", UserData.getNowToken().getToken());
            } else {
                map.put("token", "");
            }
            return new Gson().toJson(map);
        }
        @JavascriptInterface
        public void saveImageFromUrl(String imageUrl) {
            AlertDialog.Builder builder = new AlertDialog.Builder(WebViewActivity.this);
            builder.setTitle("提示");
            builder.setMessage("保存图片到本地");
            builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {


                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                    WebViewActivity.this.imageUrl = imageUrl;
                    if (PermissionUtils.checkPermissionImage(WebViewActivity.this, PERMISSION_REQUEST_CODE)) {
                        String imageType = ".jpg";
                        if (imageUrl.contains(".gif")){
                            imageType = ".gif";
                        }
                        SDcardUtil.url2bitmap(WebViewActivity.this, imageUrl, imageType);
                    }
                }
            });
            builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
                // 自动dismiss
                @Override
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            AlertDialog dialog = builder.create();
            dialog.show();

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
                String imageType = ".jpg";
                if (imageUrl.contains(".gif")){
                    imageType = ".gif";
                }
                SDcardUtil.url2bitmap(this, imageUrl, imageType);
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
    protected void onPause() {
        mWebView.onPause();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mWebView.onResume();
    }

    @Override
    protected void onDestroy() {
        if (mWebView != null) {
            mWebView.setWebChromeClient(null);
            mWebView.setWebViewClient(null);
            mWebView.getSettings().setJavaScriptEnabled(false);
            mWebView.clearCache(true);
            mWebView.removeAllViews();
            mWebView.destroy();
        }
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE) {
            // 经过上边(1)、(2)两个赋值操作，此处即可根据其值是否为空来决定采用哪种处理方法
            if (mUploadCallbackAboveL != null) {
                chooseAbove(resultCode, data);
            } else {
                ToastUtil.showShort("发生错误");
            }
        }
    }

    /**
     * Android API >= 21(Android 5.0) 版本的回调处理
     *
     * @param resultCode 选取文件或拍照的返回码
     * @param data       选取文件或拍照的返回结果
     */
    private void chooseAbove(int resultCode, Intent data) {
        if (RESULT_OK == resultCode) {

            if (data != null) {
                // 这里是针对从文件中选图片的处理
                Uri[] results;
                Uri uriData = data.getData();
                if (uriData != null) {
                    mUploadCallbackAboveL.onReceiveValue(new Uri[]{uriData});
                } else {
                    mUploadCallbackAboveL.onReceiveValue(null);
                }
            }
        } else {
            mUploadCallbackAboveL.onReceiveValue(null);
        }
        mUploadCallbackAboveL = null;
    }

    //    @Override
//    public void onBackPressed() {
//        if (mWebView.canGoBack()) {
//            if (outLinkUrl != null && mWebView.getUrl().equals(outLinkUrl)) {
//                super.onBackPressed();
//            } else {
//                mWebView.goBack();
//            }
//        } else {
//            super.onBackPressed();
//        }
//    }
//
//    @Override
//    protected void titleLeftClick(View view) {
//        if (mWebView.canGoBack()) {
//            if (mWebView.canGoBack()) {
//                if (outLinkUrl != null && mWebView.getUrl().equals(outLinkUrl)) {
//                    finish();
//                } else {
//                    mWebView.goBack();
//                }
//            } else {
//                finish();
//            }
//        }
//    }
}
