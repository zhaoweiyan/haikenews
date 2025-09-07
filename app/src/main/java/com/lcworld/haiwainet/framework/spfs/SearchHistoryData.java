package com.lcworld.haiwainet.framework.spfs;

import android.text.TextUtils;

import com.blankj.utilcode.util.SPUtils;
import com.google.gson.reflect.TypeToken;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;
import com.lcworld.haiwainet.ui.main.activity.GsonUtils;

import java.util.ArrayList;
import java.util.List;

public class SearchHistoryData {

    private static String HISTORY_WORD = "history_word";

    public static List<SearchWordBean> getHistoryWord() {
        String myInfoStr = SPUtils.getInstance(HISTORY_WORD).getString(HISTORY_WORD);
        if (TextUtils.isEmpty(myInfoStr)) {
            return new ArrayList<>();
        } else {
            return GsonUtils.parse(myInfoStr, new TypeToken<List<SearchWordBean>>() {
            }.getType());
        }
    }

    public static void setHistoryWord(List<SearchWordBean> mList) {
        if (mList == null) {
            SPUtils instance = SPUtils.getInstance(HISTORY_WORD);
            instance.put(HISTORY_WORD, "");
        } else {
            SPUtils.getInstance(HISTORY_WORD).put(HISTORY_WORD, GsonUtils.parseString(mList));
        }
    }

    public static void setClearHistoryWord() {
        SPUtils.getInstance(HISTORY_WORD).clear();
    }

    public static void addHistoryWord(SearchWordBean searchWordBean) {

    }
}
