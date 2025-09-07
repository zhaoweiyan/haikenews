package com.lcworld.haiwainet.ui.home.manager;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Animation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.mediainfoview.TikTokMediaInfoView;
import com.lcworld.haiwainet.ui.home.activity.SearchActivity;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.controller.IControlComponent;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.util.PlayerUtils;

public class TikTokView extends FrameLayout implements IControlComponent {
    private Context mContext;
    @BindView(R.id.iv_thumb)
    ImageView thumb;
    @BindView(R.id.play_btn)
    ImageView mPlayBtn;
    @BindView(R.id.tv_yuanchuang)
    TextView tvYuanchuang;
    @BindView(R.id.tv_create_time)
    TextView tvCreateTime;

    @BindView(R.id.tv_title)
    public TextView tvTitleBottom;


    @BindView(R.id.tiktok_mediainfo_bottom)
    TikTokMediaInfoView tikTokMediaInfoBottom;

    @BindView(R.id.title_container)
    public LinearLayout mTitleContainer;
    @BindView(R.id.view_top)
    View viewTop;
    @BindView(R.id.back)
    LinearLayout back;
    @BindView(R.id.tv_search)
    TextView tvSearch;
    @BindView(R.id.ll_search)
    LinearLayout llSearch;

    @BindView(R.id.iv_collect)
    ImageView ivCollect;
    @BindView(R.id.lin_like)
    LinearLayout linLike;
    @BindView(R.id.iv_like)
    ImageView ivLike;
    @BindView(R.id.tv_like_num)
    TextView tvLikeNum;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.iv_favorite)
    LottieAnimationView ivFavorite;
    @BindView(R.id.rl_favorite)
    RelativeLayout rlFavorite;
    @BindView(R.id.tv_full_screen)
    TextView tvFullScreen;
    @BindView(R.id.cons_root)
    ConstraintLayout consRoot;

    @BindView(R.id.tv_time)
    public TextView tvTime;
    @BindView(R.id.fl_vote)
    public FrameLayout flVote;
    @BindView(R.id.iv_vote)
    public ImageView ivVote;

    @BindView(R.id.fl_circle)
    public FrameLayout flCircle;
    @BindView(R.id.lin_video_circle)
    public LinearLayout linVideoCircle;
    @BindView(R.id.iv_icon_circle)
    public ImageView ivIconCircle;
    @BindView(R.id.tv_circle)
    public TextView tvCircle;
    @BindView(R.id.iv_circle)
    public ImageView ivCircle;


    private ControlWrapper mControlWrapper;
    private final int mScaledTouchSlop;
    private int mStartX, mStartY;
    private IOnClickTikTokCallBack iOnClickTikTokCallBack;
    private BaseSearchBean baseBean;
    private int position = -1;
    private ContentServiceBusiness business;
    private AttentionListener attentionListener;
    private int playCompletionTimes = 0;

    public TikTokView(@NonNull Context context) {
        super(context);
        this.mContext = context;
    }

    public TikTokView(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
    }

    public TikTokView(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mContext = context;
    }

    {
        View view = LayoutInflater.from(getContext()).inflate(R.layout.layout_tiktok_controller, this, true);
        ButterKnife.bind(this, view);
        AppUtils.setViewHeight(viewTop, AppUtils.getStatusBarHeight(getContext()) + ScreenUtil.dip2px(getContext(), 5));
        ivFavorite.setComposition(LottieComposition.Factory.fromFileSync(getContext(), "middle_like.json"));

        setLisnter();

        mScaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private void setLisnter() {
        setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mControlWrapper != null) {
                    mControlWrapper.togglePlay();
                }
            }
        });

        ivFavorite.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                setLikeState(baseBean);
            }
        });
    }

    @OnClick({R.id.back, R.id.ll_search, R.id.iv_more, R.id.ll_collect,
            R.id.rl_favorite, R.id.ll_share, R.id.iv_audio, R.id.ll_comment,
            R.id.tv_full_screen, R.id.tv_title, R.id.fl_circle, R.id.fl_vote})
    void click(View view) {
        switch (view.getId()) {
            case R.id.back:
                Activity activity = PlayerUtils.scanForActivity(getContext());
                if (activity != null && !mControlWrapper.isFullScreen()) {
                    activity.finish();
                }
                break;
            case R.id.ll_search:
                Bundle bundle = new Bundle();
                bundle.putInt(SearchActivity.CURRENTPAGE, 2);
                TransitIntent.SearchActivity(bundle);
                break;
            case R.id.iv_audio:
                if (iOnClickTikTokCallBack != null && baseBean != null) {
                    iOnClickTikTokCallBack.audioClick(baseBean, position);
                }
                break;
            case R.id.iv_more:
            case R.id.ll_share:
                if (iOnClickTikTokCallBack != null && baseBean != null) {
                    iOnClickTikTokCallBack.shareMoreClick(baseBean, position);
                }
                break;
            case R.id.ll_collect:
                if (iOnClickTikTokCallBack != null && baseBean != null) {
                    iOnClickTikTokCallBack.collectClick(baseBean, position);
                }
                break;
            case R.id.ll_comment:
                if (iOnClickTikTokCallBack != null && baseBean != null) {
                    iOnClickTikTokCallBack.commentClick(baseBean, position);
                }
                break;
            case R.id.rl_favorite:
                ivFavorite.setVisibility(View.VISIBLE);
                tvLikeNum.setTextColor(Color.parseColor("#FF3E35"));
                ivLike.setVisibility(View.INVISIBLE);
                ivFavorite.playAnimation();
                if (iOnClickTikTokCallBack != null && baseBean != null) {
                    iOnClickTikTokCallBack.likeClick(baseBean, position);
                }
                break;
            case R.id.tv_title:
                if (iOnClickTikTokCallBack != null && baseBean != null) {
                    iOnClickTikTokCallBack.titleClick(baseBean, position);
                }
                break;
            case R.id.tv_full_screen:
                Activity activity1 = PlayerUtils.scanForActivity(getContext());
                mControlWrapper.toggleFullScreen(activity1);
                break;
            case R.id.fl_circle:
                if (baseBean != null && baseBean.getRelatedCircle() != null && baseBean.getRelatedCircle().size() > 0 && baseBean.getRelatedCircle().get(0) != null) {
                    TransitIntent.intentCircleDetailActivtiy(baseBean.getRelatedCircle().get(0).getId());
                }
                break;
            case R.id.fl_vote:
                if (baseBean != null && baseBean.getVotes() != null && baseBean.getVotes().size() > 0 && baseBean.getVotes().get(0) != null) {
                    TransitIntent.intentVote(baseBean.getVotes().get(0) .getContentUrl());
                }
                break;
        }
    }

    public void setOnMoreShareLisnter(IOnClickTikTokCallBack iOnClickTikTokCallBack) {
        this.iOnClickTikTokCallBack = iOnClickTikTokCallBack;
    }

    public void setAttentionListner(AttentionListener attentionListner) {
        this.attentionListener = attentionListner;
    }

    public void setMedia(BaseSearchBean item, int positionItem) {
        if (item == null) return;
        this.position = positionItem;
        setItemMedia(item);
    }

    public void setItemMedia(BaseSearchBean item) {
        this.baseBean = item;
        setTextFullScreen(item);
        tvTitleBottom.setText(StringUtil.setStrText(item.getTitle()));
        if ("0".equals(StringUtil.setStrText(item.getIsOriginal()))) {
            tvYuanchuang.setVisibility(View.VISIBLE);
        } else {
            tvYuanchuang.setVisibility(GONE);
        }
        if (item.getTag() != null && item.getTag().size() > 0 && item.getTag().get(0) != null) {
            tvSearch.setText(item.getTag().get(0));
        } else {
            tvSearch.setText("搜索");
        }

        /**
         *
         * 创建时间和观看人数
         *  不限了吧，现在正常情况下不会有这种--勇哥 20210926
         * 数值超出整型太多，出现不显示状况，可以理解（已和岳岳沟通）
         *  20250521 xu让去掉播放量
         */
//        String playCount = null;
//        Long playCountI = 0l;
//        if (!TextUtils.isEmpty(item.getPlayCount())) {
//            playCountI = Long.parseLong(item.getPlayCount());
//            playCount = StringUtil.getPlayCount(playCountI, false);
//        }

        StringBuilder sb = new StringBuilder();

        if (!TextUtils.isEmpty(item.getReleaseTime())) {
            sb.append(DateUtil.getTiktokDate(item.getReleaseTime()));
        }

//        if (!TextUtils.isEmpty(playCount)) {
//            if (sb.length() > 0) {
//                sb.append(" · ");
//            }
//            sb.append(playCount);
//        }

        if (sb.length() > 0) {
            tvCreateTime.setVisibility(View.VISIBLE);
            tvCreateTime.setText(sb.toString());
        } else {
            tvCreateTime.setVisibility(GONE);
        }

//        if (item.getUpSwitch() != null && item.getUpSwitch().equals("0")) {
//            llLike.setVisibility(View.INVISIBLE);
//        }

        if (tikTokMediaInfoBottom != null) {
            tikTokMediaInfoBottom.setMedia(item, business, position);
            tikTokMediaInfoBottom.setAttentionListner((position, type) -> {
                if (attentionListener != null) attentionListener.attention(position, type);
            });
        }

        setCollectState(item);
        setLikeState(item);
        setComment(item);
        TimeListManager.setVote(item, flVote, ivVote);
        TimeListManager.setCircle(item, flCircle, ivCircle, ivIconCircle, tvCircle);
    }

    private void setTextFullScreen(BaseSearchBean item) {
        if (item != null && item.getVideo() != null && item.getVideo().size() > 0 && item.getVideo().get(0) != null && item.getVideo().get(0).getWidth() != null && item.getVideo().get(0).getHeight() != null) {
            VideoBean videoBean = item.getVideo().get(0);
            int height = Integer.parseInt(videoBean.getHeight());
            setIs16V9(height, StringUtil.is16VS9(item), item.getVideo().get(0));
        } else {
            setIs16V9(0, false, null);
        }

    }

    private void setIs16V9(int heightVideo, boolean is16VS9, VideoBean videoBean) {
        int dp172 = ScreenUtil.dip2px(mContext, 172);
        int dp40 = ScreenUtil.dip2px(mContext, 40);//播放器的高度
        int dp10 = ScreenUtil.dip2px(mContext, 10);
        RelativeLayout.LayoutParams layoutParamsThumb = (RelativeLayout.LayoutParams) thumb.getLayoutParams();
        int screenWidth = AppUtils.getScreenWidth(mContext);
        int screenHeight = AppUtils.getScreenHeight(mContext);
        if (!is16VS9) {
            tvFullScreen.setVisibility(GONE);
            layoutParamsThumb.height = RelativeLayout.LayoutParams.MATCH_PARENT;
            if (screenWidth > 0 && videoBean != null && videoBean.getWidth() != null && videoBean.getHeight() != null) {
                try {
                    layoutParamsThumb.width = screenWidth;
                    layoutParamsThumb.height = screenWidth * Integer.parseInt(StringUtil.setIntText(videoBean.getHeight())) / Integer.parseInt(StringUtil.setIntText(videoBean.getWidth()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            layoutParamsThumb.addRule(RelativeLayout.CENTER_VERTICAL, RelativeLayout.TRUE);
        } else {
            tvFullScreen.setVisibility(VISIBLE);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) tvFullScreen.getLayoutParams();
            int height;
            if (screenWidth > 0) {
                height = screenWidth * 9 / 16;
                layoutParams.topMargin = dp172 + dp10 + height;
                /**
                 * 图片
                 */
                layoutParamsThumb.width = screenWidth;
                layoutParamsThumb.height = height;
                layoutParamsThumb.topMargin = dp172;
            } else {
                layoutParams.topMargin = dp172 + dp10 + heightVideo;
                /**
                 * 图片
                 */
                layoutParamsThumb.height = heightVideo;
                layoutParamsThumb.topMargin = dp172;
            }
            tvFullScreen.setLayoutParams(layoutParams);
            layoutParamsThumb.addRule(RelativeLayout.ALIGN_PARENT_TOP, RelativeLayout.TRUE);
        }
        thumb.setLayoutParams(layoutParamsThumb);

        /**
         * 播放按钮的位置
         * RelativeLayout.CENTER_IN_PARENT 经常失效
         */
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) mPlayBtn.getLayoutParams();
        if (!is16VS9) {
            // 添加规则以将按钮在父视图的水平和垂直方向上居中
//            layoutParams.addRule(RelativeLayout.CENTER_IN_PARENT, RelativeLayout.TRUE);
            layoutParams.topMargin = screenHeight / 2 - dp40;
        } else {
//            layoutParams.addRule(RelativeLayout.ALIGN_PARENT_TOP, RelativeLayout.TRUE);
            if (screenWidth > 0) {
                layoutParams.topMargin = dp172 + (screenWidth * 9 / 16) / 2 - dp40;
            }
        }
        mPlayBtn.setLayoutParams(layoutParams);
    }

    /**
     * 设置评论数展示
     */
    private void setComment(BaseSearchBean item) {
        if (item == null) {
            return;
        }
        String strCommentCount = StringUtil.setIntText(item.getCommentCount());
        Integer commentCount = Integer.valueOf(strCommentCount);
        if (commentCount <= 0) {
            tvCommentNum.setText("评论");
        } else {
            tvCommentNum.setText(StringUtil.setDiscussionNum(item.getCommentCount()));
        }

    }

    private void setLikeState(BaseSearchBean item) {
        this.baseBean = item;
        if (item.getUpSwitch() != null && item.getUpSwitch().equals("0")) {
            rlFavorite.setVisibility(View.INVISIBLE);
        } else {
            rlFavorite.setVisibility(View.VISIBLE);
        }
        if (!TextUtils.isEmpty(item.getUpCount())) {
            if ("0".equals(item.getUpCount())) {
                tvLikeNum.setText("点赞");
            } else {
                tvLikeNum.setText(StringUtil.setDiscussionNum(item.getUpCount()));
            }
        } else {
            tvLikeNum.setText("点赞");
        }
        if (!ivFavorite.isAnimating()) {
            ivLike.setVisibility(View.VISIBLE);
            ivFavorite.setVisibility(View.INVISIBLE);
            if (item.isUp != null && item.isUp) {
                ivLike.setSelected(true);
                tvLikeNum.setTextColor(Color.parseColor("#FF3E35"));
            } else {
                ivLike.setSelected(false);
                tvLikeNum.setTextColor(Color.parseColor("#FFFFFF"));
            }
        }

    }

    public void setCollectState(BaseSearchBean item) {
        this.baseBean = item;
        ivCollect.setSelected(item.isCollect);
    }

    /**
     * 解决点击和VerticalViewPager滑动冲突问题
     */
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        int action = event.getAction();
        switch (action) {
            case MotionEvent.ACTION_DOWN:
                mStartX = (int) event.getX();
                mStartY = (int) event.getY();
                return true;
            case MotionEvent.ACTION_UP:
                int endX = (int) event.getX();
                int endY = (int) event.getY();
                if (Math.abs(endX - mStartX) < mScaledTouchSlop
                        && Math.abs(endY - mStartY) < mScaledTouchSlop) {
                    performClick();
                }
                break;
        }
        return false;
    }

    @Override
    public void attach(@NonNull ControlWrapper controlWrapper) {
        mControlWrapper = controlWrapper;
    }

    @Override
    public View getView() {
        return this;
    }

    public void setBusiness(ContentServiceBusiness business) {
        this.business = business;
    }

    @Override
    public void onVisibilityChanged(boolean isVisible, Animation anim) {
    }

    @Override
    public void onPlayStateChanged(int playState) {
        switch (playState) {
            case VideoView.STATE_IDLE:
                thumb.setVisibility(VISIBLE);
                break;
            case VideoView.STATE_PLAYING:
                thumb.setVisibility(GONE);
                mPlayBtn.setVisibility(GONE);
                break;
            case VideoView.STATE_PAUSED:
                thumb.setVisibility(GONE);
                mPlayBtn.setVisibility(VISIBLE);
                break;
            case VideoView.STATE_PREPARED:
                break;
            case VideoView.STATE_ERROR:
                Toast.makeText(getContext(), R.string.dkplayer_error_message, Toast.LENGTH_SHORT).show();
                break;
        }
    }

    public void setAlphaValue(float alpha) {
        if (consRoot != null) consRoot.setAlpha(alpha);
        if (mTitleContainer != null) mTitleContainer.setAlpha(alpha);
    }

    @Override
    public void onPlayerStateChanged(int playerState) {
        setVisibility(VISIBLE);
    }

    @Override
    public void setProgress(int duration, int position) {
        if (position >= (duration - 200) && baseBean != null) {
            playCompletionTimes++;
            StringUtil.videoEnd(baseBean, playCompletionTimes, duration);
        }
    }

    @Override
    public void onLockStateChanged(boolean isLocked) {

    }

}
