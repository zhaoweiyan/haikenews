package com.lcworld.haiwainet.framework.util;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.framework.spfs.SharePreferenceUtils;
import com.lcworld.haiwainet.ui.main.WelcomeActivity;

public class ActivityLifecycleUtil {
    private static int mFinalCount;

    public static void regist(Application application) {
        application.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            private final SharePreferenceUtils.SplashSp splashSp = SharePreferenceUtils.getSplashSp();

            @Override
            public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle savedInstanceState) {
                if (!(activity instanceof WelcomeActivity)) {
                    mFinalCount++;

                    if (mFinalCount <= 1) {
                        splashSp.saveAdShowTime(System.currentTimeMillis() + 60 * 60 * 1000);
                    } else if (mFinalCount > 1) {
                        splashSp.saveAdShowTime(0);
                    }
//                    splashSp.saveRootAdShowTime(System.currentTimeMillis() + 60 * 60 * 1000);
                }

            }

            @Override
            public void onActivityStarted(@NonNull Activity activity) {

            }

            @Override
            public void onActivityResumed(@NonNull Activity activity) {

            }

            @Override
            public void onActivityPaused(@NonNull Activity activity) {

            }

            @Override
            public void onActivityStopped(@NonNull Activity activity) {

            }

            @Override
            public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle outState) {

            }

            @Override
            public void onActivityDestroyed(@NonNull Activity activity) {
                if (!(activity instanceof WelcomeActivity)) {
                    mFinalCount--;
                    if (mFinalCount <= 1) {
                        splashSp.saveAdShowTime(System.currentTimeMillis() + 60 * 60 * 1000);
                    } else if (mFinalCount > 1) {
                        splashSp.saveAdShowTime(0);
                    }
//                    splashSp.saveRootAdShowTime(System.currentTimeMillis() + 60 * 60 * 1000);
                }
            }
        });
    }
}
