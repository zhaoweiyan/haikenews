package com.lcworld.haiwainet.ui;

import android.net.Uri;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.alibaba.android.arouter.launcher.ARouter;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.ui.main.SplashActivity;
import com.lcworld.haiwainet.ui.main.WelcomeActivity;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.Set;

/**
 * URL 中转Activity
 */
public class URLReceiveActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.act_url_receive);
        ARouter.init(SoftApplication.softApplication);
        try {
            //对URI 数据分发
            Uri uri = getIntent().getData();
            if (uri == null) {
                UIManager.turnToAct(this, SplashActivity.class);
                finish();
                return;
            }
            //在此根据uri进行拦截处理需要跳转的类
            Set<String> names = uri.getQueryParameterNames();
            if (names != null && names.size() > 0) {
                Bundle bundle = new Bundle();
                String contentType = null;
                String id = null;
                String mediaId = null;
                String pgcId = null;
                String mediaType = null;
                for (String name : names) {
                    if (name.equals("contentType")) {
                        contentType = uri.getQueryParameter(name);
                    }
                    if (name.equals("id")) {
                        id = uri.getQueryParameter(name);
                    }
                    if (name.equals("mediaId")) {
                        mediaId = uri.getQueryParameter(name);
                    }
                    if (name.equals("pgcId")) {
                        pgcId = uri.getQueryParameter(name);
                    }
                    if (name.equals("mediaType")) {
                        mediaType = uri.getQueryParameter(name);
                    }
                }
                if (contentType.equals(Constants.TYPE_PERSONALDETAILS)) {
                    TransitIntent.intentPersonalActivity(false,pgcId, mediaId, mediaType);
                } else {
                    bundle.putString("id", id);
                }
                String strUri = uri.toString();


                if (strUri.contains("haiwainet://haikenews?")) {
                    bundle.putString("mediaId", mediaId);
                    bundle.putString("pgcId", pgcId);
                    bundle.putString("mediaType", mediaType);
                    TransitIntent.intentDetails(contentType, bundle);
                    finish();
                } else {
                    ARouter.getInstance().build(uri).navigation(this, new NavCallback() {
                        @Override
                        public void onArrival(Postcard postcard) {
                            finish();
                        }
                    });
                }
            } else {
                UIManager.turnToAct(this, SplashActivity.class);
                finish();
            }

        } catch (Exception e) {
            UIManager.turnToAct(this, SplashActivity.class);
            finish();
            e.printStackTrace();
        }

    }
}
