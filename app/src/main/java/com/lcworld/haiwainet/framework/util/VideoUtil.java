package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;

import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.ServerConstants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

/**
 * Created by zhao on 18/1/23.
 */

public class VideoUtil {

    public static String getAudioName(BaseSearchBean baseSearchBean) {
        if (baseSearchBean != null) {
            if (baseSearchBean.getAppAudioBean() != null) {
                return StringUtil.setStrText(baseSearchBean.getAppAudioBean().getAudioName());
            } else {
                return StringUtil.setStrText(baseSearchBean.getTitle());
            }
        } else {
            return "";
        }
    }

    /**
     * 音频挂件url
     *
     * @param baseSearchBean
     * @return
     */
    public static String getPendantAudioUrl(BaseSearchBean baseSearchBean) {
        if (baseSearchBean != null) {
            if (baseSearchBean.getAppAudioBean() != null) {
                return StringUtil.setStrText(baseSearchBean.getAppAudioBean().getAudioUrl());
            } else {
                return getAudioUrl(baseSearchBean);
            }
        } else {
            return "";
        }
    }

    /**
     * 音频详情url
     *
     * @param baseSearchBean
     * @return
     */
    public static String getAudioUrl(BaseSearchBean baseSearchBean) {
        if (baseSearchBean != null && baseSearchBean.getVideo() != null && baseSearchBean.getVideo().size() > 0) {
            VideoBean videoBean = baseSearchBean.getVideo().get(0);
            if (videoBean != null) {
                if (StringUtil.isNotNull(videoBean.getAudioUrl())) {
                    return videoBean.getAudioUrl();
                } else if (StringUtil.isNotNull(videoBean.getUrl())) {
                    return videoBean.getUrl();
                } else {
                    return "";
                }
            } else {
                return "";
            }
        } else {
            return "";
        }
    }


    public static String getContentId(Context mContext) {
        BaseSearchBean baseBean = SharedPrefHelper.getInstance(mContext).getAudioBean();
        if (baseBean != null) {
            if (baseBean.getAppAudioBean() != null) {
                return StringUtil.setStrText(baseBean.getAppAudioBean().getContentId());
            } else {
                return StringUtil.setStrText(baseBean.getId());
            }
        } else {
            return "";
        }
    }
}
