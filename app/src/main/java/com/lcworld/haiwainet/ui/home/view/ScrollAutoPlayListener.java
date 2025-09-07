package com.lcworld.haiwainet.ui.home.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.holder.LiveVideoHolder;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;

import static android.media.session.PlaybackState.STATE_PLAYING;

import cn.jzvd.Jzvd;

/**
 * 滑动播放
 */
public class ScrollAutoPlayListener extends RecyclerView.OnScrollListener {
    private Boolean isAutoPlay = false;
    private int firstVisibleItem = 0;
    private int lastVisibleItem = 0;
    private int visibleCount = 0;
    private Context context;
    private ScrollStateLisnter scrollStateLisnter;
    private boolean isStopLoadMore = false;
    private ArrayList<BaseSearchBean> baseSearchList;

    /**
     * 新鲜事没做列表播放功能，所以，不能自动播放
     *
     * @param context
     */
    public ScrollAutoPlayListener(Context context, Boolean isAutoPlay) {
        this.context = context;
        this.isAutoPlay = isAutoPlay;
    }

    public void stopLoadMore(boolean b) {
        this.isStopLoadMore = b;
    }

    public void setBaseSearchBean(ArrayList<BaseSearchBean> mList) {
        this.baseSearchList = mList;
    }

    /**
     * 被处理的视频状态标签
     */
    private enum VideoTagEnum {

        /**
         * 自动播放视频
         */
        TAG_AUTO_PLAY_VIDEO,

        /**
         * 暂停视频
         */
        TAG_PAUSE_VIDEO
    }

    @Override
    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        super.onScrollStateChanged(recyclerView, newState);
        switch (newState) {
            case RecyclerView.SCROLL_STATE_IDLE://停止滚动
                /**
                 * 目前是只有直播列表自动播放
                 */
                if (isAutoPlay) {
                    autoPlayVideo(recyclerView, VideoTagEnum.TAG_AUTO_PLAY_VIDEO);
                }
                if (scrollStateLisnter != null) {
                    scrollStateLisnter.getScrollState(RecyclerView.SCROLL_STATE_IDLE);
                }
            default:
//                    autoPlayVideo(recyclerView, VideoTagEnum.TAG_PAUSE_VIDEO);//滑动时暂停视频 需要可以加上
                break;
        }

    }

    @Override
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        super.onScrolled(recyclerView, dx, dy);
//        dx > 0 时为手指向左滚动,列表滚动显示右面的内容
//        dx < 0 时为手指向右滚动,列表滚动显示左面的内容
//        dy > 0 时为手指向上滚动,列表滚动显示下面的内容
//        dy < 0 时为手指向下滚动,列表滚动显示上面的内容

        if (dy > 0 && !isStopLoadMore) {
            if (scrollStateLisnter != null) {
                scrollStateLisnter.getScrollState(RecyclerView.SCROLL_STATE_DRAGGING);
            }
        }
        if (isStopLoadMore) {
            isStopLoadMore = false;
        }
    }

    /**
     * 循环遍历 可见区域的播放器
     * 然后通过 getLocalVisibleRect(rect)方法计算出哪个播放器完全显示出来
     * <p>
     * getLocalVisibleRect相关链接：http://www.cnblogs.com/ai-developers/p/4413585.html
     *
     * @param recyclerView
     * @param handleVideoTag 视频需要进行状态
     *                       视频播放不再随着滑动播放，所以20221021号整改，改成只有直播列表自动播放
     */
    private void autoPlayVideo(RecyclerView recyclerView, VideoTagEnum handleVideoTag) {
        LinearLayoutManager layoutManager = (LinearLayoutManager) recyclerView.getLayoutManager();
        int firstVisiblePosition = layoutManager.findFirstVisibleItemPosition();
        // 隐藏其他item的TextView
        for (int i = 0; i < recyclerView.getChildCount(); i++) {
            View child = recyclerView.getChildAt(i);
            RecyclerView.ViewHolder otherHolder = recyclerView.getChildViewHolder(child);
            if (otherHolder instanceof LiveVideoHolder) {
                LiveVideoHolder otherYourHolder = (LiveVideoHolder) otherHolder;
                otherYourHolder.jzvdLiveVertical.setVisibility(View.GONE);
                otherYourHolder.jzvdLiveHor.setVisibility(View.GONE);
            }
        }
        if (firstVisiblePosition == 0) {
            firstVisiblePosition = 1;
        }
        RecyclerView.ViewHolder viewHolder = recyclerView.findViewHolderForAdapterPosition(firstVisiblePosition);
        if (viewHolder instanceof LiveVideoHolder) {
            LiveVideoHolder myViewHolder = (LiveVideoHolder) viewHolder;
            BaseSearchBean baseSearchBean = baseSearchList.get(firstVisiblePosition);
            if (baseSearchBean != null
                    && Constants.TYPE_LIVE.equals(StringUtil.setStrText(baseSearchBean.getContentType()))
                    && "4".equals(baseSearchBean.getLiveStatus())) {
                boolean isVerticalVideo = StringUtil.setStrText(baseSearchBean.getScreenType()).equals("2");
                ListVideoStdView homeGSYVideoPlayer = null;
                if (isVerticalVideo) {
                    homeGSYVideoPlayer = myViewHolder.jzvdLiveVertical;
                    myViewHolder.jzvdLiveVertical.setVisibility(View.VISIBLE);
                } else {
                    homeGSYVideoPlayer = myViewHolder.jzvdLiveHor;
                    myViewHolder.jzvdLiveHor.setVisibility(View.VISIBLE);
                }
                handleVideo(handleVideoTag, homeGSYVideoPlayer);
            }
        }
    }

    /**
     * 视频状态处理
     *
     * @param handleVideoTag     视频需要进行状态
     * @param homeGSYVideoPlayer JZVideoPlayer播放器
     */
    private void handleVideo(VideoTagEnum handleVideoTag, ListVideoStdView
            homeGSYVideoPlayer) {
        if (homeGSYVideoPlayer == null) {
            return;
        }
        switch (handleVideoTag) {
            case TAG_AUTO_PLAY_VIDEO:
                if ((homeGSYVideoPlayer.state != STATE_PLAYING)) {
                    /**
                     * 进行播放--0302王勇提出禁止自动播放
                     * 只有baseSearchList里直播类型才会播放，等待接口出来后做判断  20220923
                     */
                    homeGSYVideoPlayer.startVideoBegin(true);
                }
                break;
            case TAG_PAUSE_VIDEO:
                if ((homeGSYVideoPlayer.state != STATE_PLAYING)) {
                    // 模拟点击,暂停视频
                    homeGSYVideoPlayer.startButton.performClick();
                }
                break;
            default:
                break;
        }
    }

    public interface ScrollStateLisnter {
        public void getScrollState(int state);

    }

    public void onScrollStateLisnter(ScrollStateLisnter scrollStateLisnter) {
        this.scrollStateLisnter = scrollStateLisnter;
    }

}
