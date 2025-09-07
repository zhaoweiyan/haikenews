package com.lcworld.haiwainet.ui;

import android.content.Context;
import android.os.Build;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

import androidx.annotation.Nullable;

import java.io.IOException;

public class WebViewH5Utils {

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
            String assertPath = url.substring(url.indexOf("**injection**/") + "**injection**/".length(), url.length());
            try {
                response = new WebResourceResponse("application/x-font-ttf",
                        "UTF8", context.getAssets().open(assertPath)
                );
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        if (url != null && url.contains("**inweiyan**/")) {
            String assertPath = url.substring(url.indexOf("**inweiyan**/") + "**inweiyan**/".length(), url.length());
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
}
