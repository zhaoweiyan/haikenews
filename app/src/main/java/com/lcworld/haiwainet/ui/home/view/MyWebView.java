package com.lcworld.haiwainet.ui.home.view;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.annotation.Nullable;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.SDcardUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.WebViewH5Utils;
import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.home.bean.NoticeAppStatusBean;
import com.lcworld.haiwainet.ui.home.bean.SharePageBean;
import com.lcworld.haiwainet.ui.home.bean.ShowDetailPageBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.nearbyNew.WebViewActivity;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class MyWebView extends WebView {
    private MyWebView viewRoot;
    private Context mContext;
    private boolean isLoadFinish;
    private String eventType;
    private String requestType;
    private String requestValue;
    private Context context;
    private Gson gson;
    private String contentId;
    private String contentType;
    private String audioId;

    public MyWebView(Context context) {
        super(context);
        this.context = context;
        viewRoot = this;
    }

    public MyWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
        viewRoot = this;
    }

    public MyWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.context = context;
        viewRoot = this;
    }

//    public String getProcessName(Context context) {
//        if (context == null) return null;
//        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
//        for (ActivityManager.RunningAppProcessInfo processInfo : manager.getRunningAppProcesses()) {
//            if (processInfo.pid == android.os.Process.myPid()) {
//                return processInfo.processName;
//            }
//        }
//        return null;
//    }

//    public void setProcess() {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
//            String processName = getProcessName(mContext);
//            if (processName != null && !"com.lcworld.haiwainet".equals(processName)) {//判断不等于默认进程名称
//                WebView.setDataDirectorySuffix(processName);
//            }
//        }
//    }

    @Override
    protected void onFinishInflate() {
        super.onFinishInflate();
        try {
            init(context);
        } catch (Exception e) {
            e.printStackTrace();
        }
        gson = new Gson();
    }

    public void setAudio(String contentId, String contentType) {
        this.contentId = contentId;
        this.contentType = contentType;
//        this.audioId = audioId;
    }

    private void init(Context context) {
        if ((context instanceof Activity)) {
            WebSettings webSettings = this.getSettings();
            String ua = webSettings.getUserAgentString();
            if (Build.VERSION.SDK_INT < 17) {
                ToastUtil.showShort("For applications targeted to API level JELLY_BEAN or below, this feature NOT SUPPORTED");
                return;
            }
            webSettings.setUserAgentString(ua + "; hkAndroid");
            webSettings.setJavaScriptCanOpenWindowsAutomatically(false);
            //设置支持JS
            addJavascriptInterface(new JsToJava(), "webkit");
            webSettings.setJavaScriptEnabled(true);
            // 设置支持本地存储
            webSettings.setDatabaseEnabled(true);
            //设置支持DomStorage
            webSettings.setDomStorageEnabled(true);
            //设置适应屏幕
            webSettings.setUseWideViewPort(true);

            webSettings.setLoadWithOverviewMode(true);
            webSettings.setSupportZoom(true);
            webSettings.setBuiltInZoomControls(true);
            webSettings.setDisplayZoomControls(false);
            webSettings.setJavaScriptEnabled(true);
//            setLayerType(View.LAYER_TYPE_NONE, null);//硬件加速            //支持视频播放

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                webSettings.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
            }
            webSettings.setPluginState(WebSettings.PluginState.ON);
            webSettings.setUseWideViewPort(true); // 关键点
            webSettings.setAllowFileAccess(true); // 允许访问文件
            webSettings.setSupportZoom(true); // 支持缩放
            webSettings.setLoadWithOverviewMode(true);
            webSettings.setCacheMode(WebSettings.LOAD_NO_CACHE); // 不加载缓存内容
            setWebChromeClient(new WebChromeClient() {
                @Override
                public void onProgressChanged(WebView view, int newProgress) {

                    /**
                     * 第一行是听云监控，监听webview  注释掉，因为这个监听听云老出现崩溃
                     */
//                    NBSWebChromeClient.initJSMonitor(view, newProgress);

                    if (listener != null) {
                        listener.onProgressChanged(newProgress);
                    }
                    if (newProgress == 100 && !isLoadFinish) {
                        isLoadFinish = true;
                        evaluateJavascript("javascript:hk.onLaunch()", new ValueCallback<String>() {
                            @Override
                            public void onReceiveValue(String value) {

                            }
                        });
                    }
                }

                @Override
                public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
                    Log.d("test","====alert===="+message);
                    if (result != null){
                        result.confirm();
                    }
                    return true;
                }

//                @Override
//                public boolean onJsAlert(WebView view, String url, String message, JsResult result) {
//                    return super.onJsAlert(view, url, message, result);
//                }
            });
            setWebViewClient(new WebViewClient() {
                @Override
                public boolean shouldOverrideUrlLoading(WebView view, String url) {
                    view.loadUrl(url);
                    return true;
                }

                @Override
                public void onPageFinished(WebView view, String url) {
//                    view.loadUrl(WebViewH5Utils.getWebViewFontsUrl());
                }

                @Nullable
                @Override
                public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                    WebResourceResponse response = super.shouldInterceptRequest(view, url);
                    return WebViewH5Utils.getWebViewFontsResponse(context, response, url);
                }

                @Override
                public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                }
            });
        }


    }


    public void setEvent(String eventType, String requestType) {
        this.eventType = eventType;
        this.requestType = requestType;
    }

    public void setRequestValue(String requestValue) {
        this.requestValue = requestValue;
    }

    @Override
    public void onPause() {
//        super.onPause();
        evaluateJavascript("javascript:hk.onHide()", new ValueCallback<String>() {
            @Override
            public void onReceiveValue(String value) {

            }
        });
    }
    /**
     * webview渲染购买的字体，在2024年4月8号不再使用购买字体，所以在注释，但是保留代码，防止后期再加上
     *
     * @return
     */
    public static String getWebViewFontsUrl() {
        return "javascript:!function(){" +
                "s=document.createElement('style');s.innerHTML="
                + "\"@font-face{font-family:fz_biao_ys;src:url('**injection**/fonts/fz_biao_ys.ttf');}@font-face{font-family:fzcysk;src:url('**inweiyan**/fonts/fzcysk.ttf');}\";"
                + "document.getElementsByTagName('head')[0].appendChild(s);}()";
    }

    public static WebResourceResponse getWebViewFontsResponse(Context context, WebResourceResponse response, String url) {
        if (url != null && url.contains("**injection**/")) {
            String assertPath = url.substring(url.indexOf("**injection**/") + "**injection**/".length());
            try {
                response = new WebResourceResponse("application/x-font-ttf",
                        "UTF8", context.getAssets().open(assertPath)
                );
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (url != null && url.contains("**inweiyan**/")) {
            String assertPath = url.substring(url.indexOf("**inweiyan**/") + "**inweiyan**/".length());
            try {
                response = new WebResourceResponse("application/x-font-ttf",
                        "UTF8", context.getAssets().open(assertPath)
                );
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return response;
    }

    @Override
    public void onResume() {
//        super.onResume();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.KITKAT) {
            evaluateJavascript("javascript:hk.onShow()", new ValueCallback<String>() {
                @Override
                public void onReceiveValue(String value) {

                }
            });
        } else {
            loadUrl("javascript:hk.onShow()");
        }
    }

    @SuppressWarnings("unused")
    private class JsToJava {
        //这里需要加@JavascriptInterface，4.2之后提供给javascript调用的函数必须带有@JavascriptInterface
        @JavascriptInterface
        public void jumpPersonalDetails(String params) {

        }

        /**
         * 交互H5用户信息
         * @param params
         * @return
         */
        @JavascriptInterface
        public String getUserInfo(String params) {
            HashMap<String, Object> map = new HashMap<>();
            UserBean userInfo = UserData.getUserInfo();
            if (userInfo != null) {
                map.put("code", 200);
                map.put("mediaId", userInfo.getMediaId());
                map.put("mediaType", userInfo.getMediaType());
                map.put("mediaIcon", userInfo.getIcon());
                map.put("mediaName", userInfo.getName());
            } else {
                map.put("code", 401);
                map.put("message", "此用户未登录");
            }
            return new Gson().toJson(map);
        }

        /**
         * 交互H5系统信息
         * @param params
         * @return
         */
        @JavascriptInterface
        public String getSystemInfo(String params) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("code", 200);
            map.put("platform", "Android");
            map.put("model", AppUtils.getUserAgent(mContext));
            map.put("productName", "HaiKeNews");
            return new Gson().toJson(map);
        }

        /**
         * 跳转用户详情
         * @param params
         */
        @JavascriptInterface
        public void nativeJump(String params) {
            if (listener != null) {
                NoticeAppStatusBean noticeAppStatusBean = gson.fromJson(params, NoticeAppStatusBean.class);
                listener.intentPersonalActivity(noticeAppStatusBean.getUrl());
            }
        }

        /**
         * 图片列表
         * @param params
         */
        @JavascriptInterface
        public void previewImage(String params) {
            if (listener != null) {
                NoticeAppStatusBean noticeAppStatusBean = gson.fromJson(params, NoticeAppStatusBean.class);
                listener.scaleImg(noticeAppStatusBean.getUrls(), noticeAppStatusBean.getCurrent());
            }
        }

        /**
         *
         * @param params
         */
        @JavascriptInterface
        public void goLogin(String params) {
            if (listener != null) {
                listener.goLogin();
            }
            if (pageWebListener != null) {
                pageWebListener.goLogin();
            }
        }

        /**
         * 关注状态
         * @param params
         */
        @JavascriptInterface
        public void noticeApp(String params) {
            NoticeAppStatusBean noticeAppStatusBean = gson.fromJson(params, NoticeAppStatusBean.class);
            String eventType = noticeAppStatusBean.getEventType();
            if (eventType.equals("attentionStatus")) {
                if (listener != null) {
                    String isAttention = noticeAppStatusBean.getIsAttention();
                    listener.noticeApp(eventType, isAttention);
                }
            }
        }

        /**
         *用户信息token给H5
         * @param params
         * @return
         */
        @JavascriptInterface
        public String secretKey(String params) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("code", 200);
            if(UserData.getNowToken()!=null){
                map.put("token", UserData.getNowToken().getToken());
            }
            map.put("secret", "ViEL1JR+FvKr8Vbo/Dq8v69VoigfFGZ5XgREL5ymi6TnWgGOT7Aw9P4my1vEcPWo6a0Vrgt97oif0QBVRMrSlGKQGQA6CWfcPoYARP8nNYjqrLtae/3qNKNRZP4Oam282VDcB5sCZbsPOJgYSCz9xAZLihERBCnel/mE7sE6ciQ=");
            map.put("autograph", "12345678");
            return new Gson().toJson(map);
        }

        /**
         * 播放音乐
         * @param params
         */
        @JavascriptInterface
        public void appAudioPlayer(String params) {
            AppAudioBean appAudioBean = gson.fromJson(params, AppAudioBean.class);
            if (listener != null) {
                listener.appAudioPlayer(appAudioBean);
            }
        }

        /**
         *
         * @param params
         */
        @JavascriptInterface
        public void showDetailPage(String params) {
            ShowDetailPageBean detailPageBean = gson.fromJson(params, ShowDetailPageBean.class);
            if (pageWebListener != null) {
                pageWebListener.showDetailPage(detailPageBean);
            }
        }

        @JavascriptInterface
        public void sharePage(String params) {
            SharePageBean sharePageBean = gson.fromJson(params, SharePageBean.class);
            if (pageWebListener != null) {
                pageWebListener.sharePage(sharePageBean);
            }
        }

        @JavascriptInterface
        public String audioPlayerStatus(String params) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("contentId", contentId);
            map.put("contentType", contentType);
            if(SoftApplication.getPlayService()!=null){
                map.put("audioId", SoftApplication.getPlayService().getAudioId());
                map.put("audioName", SoftApplication.getPlayService().getPlayingTitle());
                String audioStatus = SoftApplication.getPlayService().isPlaying() ? "play" : "pause";
                map.put("audioStatus", audioStatus);
            }

            return new Gson().toJson(map);
        }

        @JavascriptInterface
        public void saveImageFromUrl(String imageUrl) {
            if (listener != null) {
                listener.saveImageFromUrl(imageUrl);
            }
        }

    }

    private OnPageWebListener pageWebListener;
    private OnWebListener listener;

    public void setOnPageWebListener(OnPageWebListener webListener) {
        this.pageWebListener = webListener;
    }

    public void setOnWebListener(OnWebListener webListener) {
        this.listener = webListener;
    }

    public interface OnWebListener extends LoginListener{
        void intentPersonalActivity(String param);

        void onProgressChanged(int progress);

        void noticeApp(String eventType, String status);

        void scaleImg(ArrayList<String> urls, int current);

        void saveImageFromUrl(String url);

        void appAudioPlayer(AppAudioBean appAudioBean);
    }

    public interface OnPageWebListener extends LoginListener{

        void sharePage(SharePageBean sharePageBean);

        void showDetailPage(ShowDetailPageBean detailPageBean);
    }
    public interface LoginListener {
        void goLogin();
    }
}