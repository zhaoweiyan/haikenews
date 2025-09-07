package com.luck.picture.lib.widget.bottomsheetbehavior;


import com.luck.picture.lib.entity.LocalMedia;

import java.util.ArrayList;
import java.util.List;

public class Utils {
    private static List<LocalMedia> selectMedias;
    private static boolean isDayNight;
    private static boolean isOrigin;


    public static List<LocalMedia> getSelectMedias() {
        if (selectMedias == null) {
            selectMedias = new ArrayList<>();
        }
        return selectMedias;
    }

    public static void setSelectMedias(List<LocalMedia> selectMedias) {
        Utils.selectMedias = selectMedias;
    }

    public static boolean getDayNight() {
        return isDayNight;
    }

    public static void setDayNight(boolean dayNight) {
        Utils.isDayNight = dayNight;
    }

    public static boolean getIsOrigin() {
        return isOrigin;
    }

    public static void setIsOrigin(boolean isOrigin) {
        Utils.isOrigin = isOrigin;
    }
}
