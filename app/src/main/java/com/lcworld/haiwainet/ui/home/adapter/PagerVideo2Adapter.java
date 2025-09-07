package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.activity.VideoDetailActivity;
import com.lcworld.haiwainet.ui.home.manager.IOnClickTikTokCallBack;
import com.lcworld.haiwainet.ui.home.manager.TikTokView;
import com.lcworld.haiwainet.ui.home.manager.TimeListManager;
import com.lcworld.haiwainet.ui.home.manager.cache.PreloadManager;
import com.lcworld.haiwainet.ui.home.view.clearscreen.ClearScreenLayout;
import com.lcworld.haiwainet.ui.home.view.clearscreen.SlideDirection;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import java.util.ArrayList;
import java.util.List;

public class PagerVideo2Adapter extends PagerAdapter {

    private VideoDetailActivity mActivity;
    private ContentServiceBusiness business;
    /**
     * View缓存池，从ViewPager中移除的item将会存到这里面，用来复用
     */
    private List<View> mViewPool = new ArrayList<>();
    private IOnClickTikTokCallBack iOnClickTikTokCallBack;
    /**
     * 数据源
     */
    private List<BaseSearchBean> mVideoBeans;
    private AttentionListener attentionListener;
    private CountDownTimer countDownTimer;
    private int circleDownTime;

    public PagerVideo2Adapter(List<BaseSearchBean> videoBeans, ContentServiceBusiness business, VideoDetailActivity videoDetailActivity) {
        this.mVideoBeans = videoBeans;
        this.business = business;
        this.mActivity = videoDetailActivity;
    }

    @Override
    public int getCount() {
        return mVideoBeans == null ? 0 : mVideoBeans.size();
    }

    @Override
    public boolean isViewFromObject(@NonNull View view, @NonNull Object o) {
        return view == o;
    }

    @NonNull
    @Override
    public Object instantiateItem(@NonNull ViewGroup container, int position) {
        Context context = container.getContext();
        View view = null;
        if (mViewPool.size() > 0) {//取第一个进行复用
            view = mViewPool.get(0);
            mViewPool.remove(0);
        }

        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.item_tik_tok, container, false);
            viewHolder = new ViewHolder(view);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }

        BaseSearchBean item = mVideoBeans.get(position);
        //开始预加载
        PreloadManager.getInstance(context).addPreloadTask(StringUtil.getVideoUrl(item), position);
        if (position > 0) {
            Glide.with(context)
                    .load(StringUtil.getCoverUrl(item))
                    .placeholder(android.R.color.white)
                    .into(viewHolder.mThumb);
        }
        viewHolder.mTikTokView.setBusiness(business);
        viewHolder.mTikTokView.setMedia(item, position);
        lisnter(viewHolder.mTikTokView);
        viewHolder.mPosition = position;
        container.addView(view);
        /**
         *     // 添加需要滑动清屏的View
         *     addClearViews(View... views)
         *
         *     // 移除需要滑动清屏的View
         *     removeClearViews(View... views)
         *
         *     // 移除所有需要滑动清屏的View
         *     removeAllClearViews()
         *
         *     // 设置滑动方向（左滑 or 右滑）
         *     setSlideDirection(SlideDirection direction)
         *
         *     // 设置滑动监听器
         *     setOnSlideListener(OnSlideClearListener slideListener)
         *
         *     // 滑动开关
         *     setEnabled(boolean enable)
         *
         *     // 清屏（有动画）
         *     clearWithAnim()
         *     // 清屏（无动画）
         *     clearWithoutAnim()
         *     // 还原（有动画）
         *     restoreWithAnim()
         *     // 还原（无动画）
         *     restoreWithoutAnim()
         */
        viewHolder.mPlayerContainer.setSlideDirection(SlideDirection.RIGHT);
        viewHolder.mPlayerContainer.addClearViews(viewHolder.mTikTokView);
        viewHolder.mPlayerContainer.setOnSlideListener(new ClearScreenLayout.OnSlideClearListener() {
            @Override
            public void onCleared() {
                viewHolder.tvRestore.setVisibility(View.VISIBLE);
                viewHolder.clearScreenBack.setVisibility(View.VISIBLE);
                viewHolder.mTikTokView.setAlphaValue(0.3f);
            }

            @Override
            public void onClearing(int translate) {
                viewHolder.tvRestore.setVisibility(View.GONE);
                viewHolder.clearScreenBack.setVisibility(View.GONE);
                float scaleX = 0f;
                if (translate >= 0) {
                    scaleX = (float) translate / ScreenUtil.getScreenWidth(context);
                }
                float adjustedScaleX = scaleX * 0.3f;
                if (scaleX == 0) {
                    viewHolder.mTikTokView.setAlphaValue(1.0f);
                } else {
                    viewHolder.mTikTokView.setAlphaValue(0.3f - adjustedScaleX);
                }

            }

            @Override
            public void onRestored() {
                viewHolder.tvRestore.setVisibility(View.GONE);
                viewHolder.clearScreenBack.setVisibility(View.GONE);
                viewHolder.mTikTokView.setAlphaValue(1.0f);
            }
        });
        viewHolder.tvRestore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                viewHolder.mPlayerContainer.restoreWithAnim();
            }
        });
        viewHolder.clearScreenBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (mActivity != null) mActivity.finish();
            }
        });
        return view;
    }

    private void lisnter(TikTokView mTikTokView) {
        mTikTokView.setOnMoreShareLisnter(new IOnClickTikTokCallBack() {
            @Override
            public void titleClick(@NonNull Object obj, int position) {
                if (iOnClickTikTokCallBack != null) {
                    iOnClickTikTokCallBack.titleClick(obj, position);
                }
            }

            @Override
            public void commentClick(@NonNull Object obj, int position) {
                if (iOnClickTikTokCallBack != null) {
                    iOnClickTikTokCallBack.commentClick(obj, position);
                }
            }

            @Override
            public void audioClick(@NonNull Object obj, int position) {
                if (iOnClickTikTokCallBack != null) {
                    iOnClickTikTokCallBack.audioClick(obj, position);
                }
            }

            @Override
            public void likeClick(@NonNull Object obj, int position) {
                if (iOnClickTikTokCallBack != null) {
                    iOnClickTikTokCallBack.likeClick(obj, position);
                }
            }

            @Override
            public void collectClick(@NonNull Object obj, int position) {
                if (iOnClickTikTokCallBack != null) {
                    iOnClickTikTokCallBack.collectClick(obj, position);
                }
            }

            @Override
            public void shareMoreClick(@NonNull Object obj, int position) {
                if (iOnClickTikTokCallBack != null) {
                    iOnClickTikTokCallBack.shareMoreClick(obj, position);
                }
            }
        });

        mTikTokView.setAttentionListner(new AttentionListener() {
            @Override
            public void attention(int position, String type) {
                if (attentionListener != null) attentionListener.attention(position, type);
            }
        });
    }

    public void setAttentionListner(AttentionListener attentionListner) {
        this.attentionListener = attentionListner;
    }

    @Override
    public void destroyItem(@NonNull ViewGroup container, int position, @NonNull Object object) {
        View itemView = (View) object;
        container.removeView(itemView);
        BaseSearchBean item = mVideoBeans.get(position);
        //取消预加载
        PreloadManager.getInstance(container.getContext()).removePreloadTask(StringUtil.getVideoUrl(item));
        //保存起来用来复用
        mViewPool.add(itemView);
    }

    public void setOnMoreShareLisnter(IOnClickTikTokCallBack iOnClickTikTokCallBack) {
        this.iOnClickTikTokCallBack = iOnClickTikTokCallBack;
    }

    public void startDownTime(BaseSearchBean bean, ViewHolder viewHolder) {
        if (viewHolder == null) {
            return;
        }
        if (viewHolder != null && viewHolder.mPlayerContainer != null) {
            viewHolder.mPlayerContainer.restoreWithoutAnim();
        }
        LogUtils.d("标题==" + bean.getTitle());
        initCountDownTimer(bean, viewHolder);
    }

    private void initCountDownTimer(BaseSearchBean bean, ViewHolder viewHolder) {
        if (viewHolder == null) return;
        TikTokView mTikTokView = viewHolder.mTikTokView;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
        if (TimeListManager.endDateCanVisible(bean)) {
            TimeListManager.updateCountdownText(bean.getVotes().get(0).getEndDate(), mTikTokView.flVote, viewHolder.mTikTokView.tvTime);
        }
        viewHolder.mTikTokView.ivIconCircle.setVisibility(View.VISIBLE);
        viewHolder.mTikTokView.linVideoCircle.setVisibility(View.GONE);

        circleDownTime = 5;
        /**
         * 为了使用同一个倒计时器，所以复用了countDownTimer
         * 这里设置5秒是为了最起码圈子的循环是开始状态，倒计时5秒才结束
         * 因为话题的倒计时最小展示的是分钟，所以这里不用太考虑这5秒对投票展示时长的影响
         */
        LogUtils.d("标题==" + TimeListManager.getEndDate(bean));
        if (TimeListManager.getEndDate(bean) > 5000l) {
            countDownTimer = new CountDownTimer(TimeListManager.getEndDate(bean), 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    if (circleDownTime > 0) {
                        circleDownTime--;
                        TimeListManager.updateCircleView(bean, circleDownTime, mTikTokView.linVideoCircle, mTikTokView.ivCircle, mTikTokView.ivIconCircle, mTikTokView.tvCircle);
                    }
                    LogUtils.d("millisUntilFinished==" + millisUntilFinished);
                    TimeListManager.updateCountdownText(millisUntilFinished, mTikTokView.flVote, mTikTokView.tvTime);
                }

                @Override
                public void onFinish() {
                }
            };
            countDownTimer.start();
        } else {
            countDownTimer = new CountDownTimer(5000, 1000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    LogUtils.d("millisUntilFinished==circle=" + millisUntilFinished);
                    if (circleDownTime > 0) {
                        circleDownTime--;
                        TimeListManager.updateCircleView(bean, circleDownTime, mTikTokView.linVideoCircle, mTikTokView.ivCircle, mTikTokView.ivIconCircle, mTikTokView.tvCircle);
                    }
                }

                @Override
                public void onFinish() {
                }
            };
            countDownTimer.start();
        }
    }


    /**
     * 借鉴ListView item复用方法
     */
    public static class ViewHolder {

        public int mPosition;
        public ImageView mThumb;//封面图
        public TikTokView mTikTokView;
        public SeekBar seekBar2;
        public TextView tvRestore;
        public LinearLayout clearScreenBack;
        public ClearScreenLayout mPlayerContainer;

        ViewHolder(View itemView) {
            mTikTokView = itemView.findViewById(R.id.tiktok_View);
            mThumb = mTikTokView.findViewById(R.id.iv_thumb);
            seekBar2 = mTikTokView.findViewById(R.id.seekBar2);
            mPlayerContainer = itemView.findViewById(R.id.container);
            tvRestore = itemView.findViewById(R.id.tv_restore);
            clearScreenBack = itemView.findViewById(R.id.clear_screen_back);
            itemView.setTag(this);
        }
    }
}
