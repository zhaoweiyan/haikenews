package com.lcworld.haiwainet.ui.home.holder;

import android.os.Bundle;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.video.SmallJzvdstd;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import cn.jzvd.JZUtils;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;
import xyz.doikki.videoplayer.player.VideoView;

public class PagerVideoHolder extends RecyclerView.ViewHolder {
    private AppCompatActivity mActivty;
//    @BindView(R.id.small_video)
//    VideoView videoView;


    List<String> mShareList = new ArrayList<>();
    private boolean isCollect = false;
    private boolean isLike = false;
    private BaseSearchBean homeVideoBean;
    private int currentItem = -1;
    private boolean sendVideoPlayStatistics = false;
    private int position;
    private int playTimes = 0;
    private boolean playState;

    public PagerVideoHolder(@NonNull View itemView, AppCompatActivity mActivty) {
        super(itemView);
        this.mActivty = mActivty;
        ButterKnife.bind(this, itemView);
    }

    public void setData(BaseSearchBean baseSearchBean, int position) {
        this.homeVideoBean = baseSearchBean;
        this.position = position;
        if (homeVideoBean != null) {
            VideoBean videoBean = baseSearchBean.getVideo().get(0);
            if (!StringUtil.isNullOrEmpty(videoBean.getUrl())) {
                String videoUrl = videoBean.getUrl();
//                videoView.setUrl(videoUrl); //设置视频地址
//                videoView.start(); //开始播放，不调用则不自动播放
            }
        }
    }


    public void playClick(boolean isStartPlay) {
//        if (videoView == null) return;
//        if (mActivty == null) return;
//        try {
//            if (!playState && isStartPlay) {
//                videoView.start();
//                playState = isStartPlay;
//            } else if (playState) {
//                videoView.pause();
//                this.playState = isStartPlay;
//            }
//        } catch (
//                Exception e) {
//            e.printStackTrace();
//        }

    }

    public void setData(List<Object> payloads) {
        Bundle dataBundle = (Bundle) payloads.get(0);
        if (dataBundle != null) {
            String followType = dataBundle.getString("follow_type");
//            setFollowType(followType);
        }
    }
}
