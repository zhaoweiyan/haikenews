package com.lcworld.haiwainet.ui.huodong;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import com.lcworld.haiwainet.framework.util.StringUtil;

public class WebViewUtils {
    /**
     * 设置WebView
     *
     * @param context       上下文
     * @param webView       WebView控件
     * @param mTitleBarName
     */
    public static void  WebViewSetting(final Context context, final WebView webView, boolean viewLoadUrl, final TextView mTitleBarName) {
        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
        webSettings.setUseWideViewPort(true);//关键点
        webSettings.setLoadWithOverviewMode(true);  //因为他，导致投资协议文字变小
        webSettings.setDisplayZoomControls(false);
        webSettings.setJavaScriptEnabled(true); // 设置支持javascript脚本
        webSettings.setAllowFileAccess(true); // 允许访问文件
//        webView.setInitialScale(5);
        webSettings.setBuiltInZoomControls(true); // 设置显示缩放按钮
        webSettings.setSupportZoom(true); // 支持缩放
        webSettings.setCacheMode(WebSettings.LOAD_NO_CACHE);//不支持缓存
        webView.getSettings().setRenderPriority(WebSettings.RenderPriority.HIGH);
        webView.setScrollBarStyle(View.SCROLLBARS_INSIDE_OVERLAY);//不加上白边
        webView.getSettings().setBlockNetworkImage(false);

        webView.getSettings().setSaveFormData(false);
        webView.getSettings().setLoadsImagesAutomatically(true);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            webView.getSettings().setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);//图片展示不全，因为http
        }
//
//        /**
//         * 用WebView显示图片，可使用这个参数 设置网页布局类型： 1、LayoutAlgorithm.NARROW_COLUMNS ：
//         * 适应内容大小 2、LayoutAlgorithm.SINGLE_COLUMN:适应屏幕，内容将自动缩放
//         */
//
//        webSettings.setPluginState(WebSettings.PluginState.ON);
//        webSettings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
//        webView.getSettings().setDomStorageEnabled(true);
//        webView.getSettings().setSupportMultipleWindows(true);
//        webView.setVerticalScrollBarEnabled(false);
//        webView.setHorizontalScrollBarEnabled(false);
//        DisplayMetrics metrics = new DisplayMetrics();
////
//        WindowManager wm = (WindowManager) context.getSystemService(Context.WINDOW_SERVICE);
//        wm.getDefaultDisplay().getMetrics(metrics);
//        int mDensity = metrics.densityDpi;
////        （主要用于平板，针对特定屏幕代码调整分辨率）
//        if (mDensity == 240) {
//            webSettings.setDefaultZoom(WebSettings.ZoomDensity.FAR);
//        } else if (mDensity == 160) {
//            webSettings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
//        } else if (mDensity == 120) {
//            webSettings.setDefaultZoom(WebSettings.ZoomDensity.CLOSE);
//        } else if (mDensity == DisplayMetrics.DENSITY_XHIGH) {
//            webSettings.setDefaultZoom(WebSettings.ZoomDensity.FAR);
//        } else if (mDensity == DisplayMetrics.DENSITY_TV) {
//            webSettings.setDefaultZoom(WebSettings.ZoomDensity.FAR);
//        } else {
//            webSettings.setDefaultZoom(WebSettings.ZoomDensity.MEDIUM);
//        }
//
//        webView.setWebChromeClient(new WebChromeClient());
//
//        if (viewLoadUrl) {
//            webView.setWebViewClient(new WebViewClient() {
//                @Override
//                public boolean shouldOverrideUrlLoading(WebView view, String url) {
//                    try {
//
//                        if (!url.startsWith("http:") ||!url.startsWith("https:")) {
//
//                            Intent intent = new Intent(Intent.ACTION_VIEW,
//
//                                    Uri.parse(url));
//
//                            context.startActivity(intent);
//
//                            return true;
//
//                        }
//
//                    }
//
//                    catch (Exception e){
//
//                        return false;
//
//                    }
//                    view.loadUrl(url);
//
//                    return true;
//                }
//                @Override
//                public void onReceivedSslError(WebView view, SslErrorHandler handler, SslError error) {
//                    super.onReceivedSslError(view, handler, error);
//                    //handler.cancel(); // Android默认的处理方式
//                    //handleMessage(Message msg); // 进行其他处理
////                    handler.proceed();  // 接受所有网站的证书
//                    StringUtil.setSSL(handler, context);
//                }
//                @Override
//                public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
//                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
//                        view.loadUrl(request.getUrl().toString());
//                    } else {
//                        view.loadUrl(request.toString());
//                    }
//                    return true;
//                }
//
//                @Override
//                public void onPageFinished(WebView view, String url) {
//                    super.onPageFinished(view, url);
//                    if (view != null && !TextUtils.isEmpty(view.getTitle()) && mTitleBarName != null) {
//                        mTitleBarName.setText(view.getTitle());
//                    }
//                }
//
//                @Override
//                public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
//                    super.onReceivedError(view, errorCode, description, failingUrl);
//                    if (errorCode == WebViewClient.ERROR_CONNECT || errorCode == WebViewClient.ERROR_TIMEOUT || errorCode == WebViewClient.ERROR_HOST_LOOKUP) {
//                        view.loadData("", "text/html", "utf_8");
//                    }
//                }
//            });
//
//        }
//        webView.setDownloadListener(new DownloadListener() {
//            @Override
//            public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
//                Log.e("TAG", "WEBVIEW--DOWNLOAD--URL:" + url);
//                try {
//                    Uri uri = Uri.parse(url);
//                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
//                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
//                    context.startActivity(intent);
//                } catch (Exception e) {
//                    Log.e("TAG", "WEBVIEW--DOWNLOAD--URL--E:" + e.toString());
//                }
//
//            }
//        });
    }

}
