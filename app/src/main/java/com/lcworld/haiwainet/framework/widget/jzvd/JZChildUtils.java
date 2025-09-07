package com.lcworld.haiwainet.framework.widget.jzvd;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;

import cn.jzvd.JZUtils;
import cn.jzvd.Jzvd;

public class JZChildUtils  extends JZUtils {

    public static void saveProgress(Context context, Object url, long progress) {
        if (!Jzvd.SAVE_PROGRESS) return;
        if (progress < 1000) {
            progress = 0;
        }
        SharedPreferences spn = context.getSharedPreferences("JZVD_PROGRESS",
                Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = spn.edit();
        editor.putLong("newVersion:" + url.toString(), progress).apply();
    }
}
