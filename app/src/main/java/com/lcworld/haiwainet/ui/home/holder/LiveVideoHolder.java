package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.airbnb.lottie.LottieAnimationView;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.jzvd.JZMediaIjk;
import com.lcworld.haiwainet.framework.widget.jzvd.LiveListVideoStdView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.LiveBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

public class LiveVideoHolder extends BaseViewHolder {

    public View rootView;
    @BindView(R.id.line)
    public View line;
    @BindView(R.id.spacing)
    public View space;
    @BindView(R.id.tv_title)
    public TextView tvTitle;
    @BindView(R.id.lins_root)
    public LinearLayout linsRoot;
    @BindView(R.id.cb_edit)
    public CheckBox cbEdit;
    @BindView(R.id.tv_play_count)
    public TextView tvPlayCount;
    @BindView(R.id.layout)
    public ConstraintLayout layout;
    @BindView(R.id.jzvd_live_hor)
    public LiveListVideoStdView jzvdLiveHor;
    @BindView(R.id.jzvd_live_vertical)
    public LiveListVideoStdView jzvdLiveVertical;
    @BindView(R.id.img_src)
    public RoundAngleImageView imgSrc;
    @BindView(R.id.ll_top_function)
    public LinearLayout llTopFunction;

    @BindView(R.id.tv_live_state)
    public TextView tvLiveState;
    @BindView(R.id.live_ing)
    public LottieAnimationView liveIng;
    @BindView(R.id.live_state__bg)
    public LinearLayout liveStateBg;

    private Context context;
    private BaseViewAdapter adapter;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;
    private PlayListner playListner;

    public LiveVideoHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        ButterKnife.bind(this, itemView);
        this.context = context;
        this.rootView = itemView;
        this.adapter = adapter;

        /**
         * 20220927  16:9因为直接设置导致界面混乱，先不设置，等测试时UI如果提出来再做
         */
//        int bigImageWidth;
//        int bigImageHeight;
//        bigImageWidth = AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 32);
//        bigImageHeight = bigImageWidth * 9 / 16;
//        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) imgSrc.getLayoutParams();
//        params.width = bigImageWidth;
//        params.height = bigImageHeight;
//        imgSrc.setLayoutParams(params);

        setLisnter(adapter);


        /**
         * 显示上下部分则为其他大众样式卡片，标签和视频独立底部样式隐藏
         * 不显示上下部分分两种情况--一种是首页推荐页，显示标签不显示视频独立底部样式
         *                          一种是视频模块页，不显示标签显示视频独立底部样式
         */
        if (adapter.getShowTopAndBottom()) {
            llTopFunction.setVisibility(View.VISIBLE);
            topAndBottomFunctionBusiness = new TopAndBottomFunctionBusiness(context, llTopFunction, null, adapter);
        } else {
            llTopFunction.setVisibility(View.GONE);
        }

        cbEdit.setOnClickListener(v -> {
            if (adapter.getOnCheckedListener() != null) {
                newsInfo.setChecked(!newsInfo.isChecked());
                adapter.getOnCheckedListener().onChecked(newsInfo.isChecked(), position);
            }
        });
    }


    private void setLisnter(BaseViewAdapter adapter) {

    }


    private BaseSearchBean newsInfo;
    private int position;

    public BaseSearchBean getNewsInfo() {
        return newsInfo;
    }

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            newsInfo = (BaseSearchBean) content;
        }
        this.position = position;
        //推荐频道处设置的样式
        adapter.setDivide(position, line, space, layout, this);
        if (newsInfo != null) {
            if (newsInfo.isWatch()) {
                tvTitle.setTextColor(context.getResources().getColor(R.color.text_color_v1));
            } else {
                tvTitle.setTextColor(context.getResources().getColor(R.color.font_norm_black));
            }
            adapter.setSearchTextLight(tvTitle, newsInfo.getTitle());
            List<String> imgList = newsInfo.getCover();

            //5是暂停直播，也保留画中画
            if (!"4".equals(newsInfo.getLiveStatus()) && !"5".equals(newsInfo.getLiveStatus())) {
//                jzvdLiveVertical.setVisibility(View.GONE);
//                jzvdLiveHor.setVisibility(View.GONE);
                tvPlayCount.setVisibility(View.GONE);
                if (imgList != null && imgList.size() > 0) {
                    GlideUtil.showHkImage(imgList.get(0), imgSrc);
                } else {
                    GlideUtil.showHkImage("", imgSrc);
                }
            } else {
                boolean isVerticalVideo = StringUtil.setStrText(newsInfo.getScreenType()).equals("2");
                if (newsInfo.getLive() != null && newsInfo.getLive().size() > 0 && newsInfo.getLive().get(0) != null && StringUtil.isNotNull(newsInfo.getLive().get(0).getUrl())) {
                    LiveBean liveBean = newsInfo.getLive().get(0);
                    if (isVerticalVideo) {
//                        jzvdLiveVertical.setVisibility(View.VISIBLE);
//                        jzvdLiveHor.setVisibility(View.GONE);
                        jzvdLiveVertical.setUp(liveBean.getUrl(), newsInfo.getTitle(), Jzvd.SCREEN_NORMAL, JZMediaIjk.class);
                    } else {
//                        jzvdLiveVertical.setVisibility(View.GONE);
//                        jzvdLiveHor.setVisibility(View.VISIBLE);
                        /**
                         * 其他内核播放rtmp格式直播出现播放失败，只能使用aliyun播放内核，和阿里云没关系，只是一种播放内核方式
                         * JZMediaIjk也能播放rtmp
                         */
                        jzvdLiveHor.setUp(liveBean.getUrl(), newsInfo.getTitle(), Jzvd.SCREEN_NORMAL,JZMediaIjk.class);
                    }
                }

                if (imgList != null && imgList.size() > 0) {
                    if (isVerticalVideo) {
                        GlideUtil.showHkImage(imgList.get(0), jzvdLiveVertical.posterImageView);
                    } else {
                        GlideUtil.showHkImage(imgList.get(0), jzvdLiveHor.posterImageView);
                    }
                    GlideUtil.showHkImage(imgList.get(0), imgSrc);
                } else {
                    if (isVerticalVideo) {
                        GlideUtil.showHkImage("", jzvdLiveVertical.posterImageView);
                    } else {
                        GlideUtil.showHkImage("", jzvdLiveHor.posterImageView);
                    }
                    GlideUtil.showHkImage("", imgSrc);
                }

                if (newsInfo.getIsOnlineCount() == 1) {
                    tvPlayCount.setVisibility(View.VISIBLE);
                } else {
                    tvPlayCount.setVisibility(View.GONE);
                }
                Long playCountI = Long.valueOf(StringUtil.setIntText(newsInfo.getViewPersonBeautify()));
                tvPlayCount.setText(StringUtil.getPlayCount(playCountI, false, true));
            }
            jzvdLiveHor.topContainer.setVisibility(View.INVISIBLE);
            jzvdLiveVertical.topContainer.setVisibility(View.INVISIBLE);

            tvTitle.setOnClickListener(v -> {
                adapter.intoDetailPage(newsInfo, tvTitle, position);
            });
            imgSrc.setOnClickListener(v -> {
                adapter.intoDetailPage(newsInfo, tvTitle, position);
            });
            if (topAndBottomFunctionBusiness != null) {
                topAndBottomFunctionBusiness.setData(newsInfo, position);
            }


            if (StringUtil.isNotNull(newsInfo.getLiveStatus())) {
                switch (newsInfo.getLiveStatus()) {//----- 暂停的直播封面图上，显示“直播中”的标记
                    case "3":
                        //3：未开始，
                        tvLiveState.setText("未开始");
                        liveStateBg.setBackground(context.getResources().getDrawable(R.drawable.shape_3c98ff));
                        liveIng.setVisibility(View.GONE);
                        break;
                    case "4":
                    case "5":
                        // 4:直播中, appointment_bg
                        tvLiveState.setText("直播中");
                        liveStateBg.setBackground(context.getResources().getDrawable(R.drawable.appointment_bg));
                        liveIng.setVisibility(View.VISIBLE);
                        liveIng.setImageAssetsFolder("images");
                        liveIng.playAnimation();
                        break;
                    case "6":
                        // 6:已结束,
                        tvLiveState.setText("已结束");
                        liveStateBg.setBackground(context.getResources().getDrawable(R.drawable.shape_laffffff));
                        liveIng.setVisibility(View.GONE);
                        break;
                    case "8":
                        // 8回放
                        tvLiveState.setText("回放");
                        liveStateBg.setBackground(context.getResources().getDrawable(R.drawable.shape_b3111010));
                        liveIng.setVisibility(View.GONE);
                        break;
                    default:
                        tvLiveState.setText("");
                        liveStateBg.setBackground(null);
                        liveIng.setVisibility(View.GONE);
                        break;
                }
            } else {
                tvLiveState.setText("");
                liveStateBg.setBackground(null);
                liveIng.setVisibility(View.GONE);
            }
        }
        if (adapter.isShowCheckBox()) {
            cbEdit.setVisibility(View.VISIBLE);
            cbEdit.setChecked(newsInfo.isChecked());
        } else {
            cbEdit.setVisibility(View.GONE);
        }

    }

    @Override
    public void setData(List<Object> payloads) {
        if (topAndBottomFunctionBusiness != null) {
            topAndBottomFunctionBusiness.setData(payloads);
        }
    }

    public void setPlayListner(PlayListner playListner) {
        this.playListner = playListner;
    }

    public interface PlayListner {
        void startPlay(JzvdStd jzvdStd, BaseSearchBean item, int playTimes);
    }
}
