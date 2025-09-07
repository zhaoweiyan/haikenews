package com.zaaach.citypicker.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

public class Utils {
    private static boolean isSearch;

    public static boolean getIsSearch() {
        return isSearch;
    }

    public static void setIsSearch(boolean isSearch) {
        Utils.isSearch = isSearch;
    }
}
