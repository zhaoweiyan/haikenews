package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.jzvd.ListRecommendVideoStdView;
import com.lcworld.haiwainet.framework.widget.jzvd.ListVideoStdView;
import com.lcworld.haiwainet.framework.widget.video.BehavierView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;

public class VideoHolder extends BaseViewHolder {
    private View linOriginBottom;
    private TextView tvOriginName;
    private TextView videoCount;
    private RelativeLayout rlVideo;
    public ImageView iv_stop_btn;
    public ImageView ivMessage;
    public View rootView;
    public View line;
    public LinearLayout llVideo;
    public TextView tvTitle;
    public TextView tvOrigin;
    public TextView tvTime;
    public ImageView ivMore;
    public View space;
    public LinearLayout lins_root;
    public ListRecommendVideoStdView jzvdStd;
    public RelativeLayout rlJzvd;
    public RelativeLayout rlPlayCount;
    public CheckBox cbEdit;
    public TextView tvVideoLength;
    public TextView tvNear;
    public TextView tvJust;
    public TextView tv_play_count;
    public ConstraintLayout layout;
    public RelationRefreshHolder relationRefreshHolder;
    public BehavierView behaivorLyout;
    private LinearLayout llBottomFunction;
    private LinearLayout videoBottom;
    private LinearLayout llTopFunction;
    private LinearLayout rlLabel;
    private CircleImageView ivAvatar;
    private ImageView ivAttention;
    private int playCompletionTimes;
    private Context context;
    private BaseViewAdapter adapter;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;
    private PlayListner playListner;

    public VideoHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.context = context;
        this.rootView = itemView;
        this.adapter = adapter;
        this.lins_root = rootView.findViewById(R.id.lins_root);
        this.layout = rootView.findViewById(R.id.layout);
        this.line = rootView.findViewById(R.id.line);
        this.space = rootView.findViewById(R.id.spacing);
        this.rlVideo = rootView.findViewById(R.id.rl_video);
        this.llVideo = rootView.findViewById(R.id.ll_video);
        this.tv_play_count = rootView.findViewById(R.id.tv_play_count);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.tvOrigin = rootView.findViewById(R.id.tv_origin);
        this.tvTime = rootView.findViewById(R.id.tv_time);
        this.ivMore = rootView.findViewById(R.id.iv_more);
        this.ivMessage = rootView.findViewById(R.id.iv_Message);
        this.jzvdStd = rootView.findViewById(R.id.jzvd_list_video);

        this.iv_stop_btn = rootView.findViewById(R.id.iv_stop_btn);
        this.rlJzvd = rootView.findViewById(R.id.rl_jzvd);
        this.rlPlayCount = rootView.findViewById(R.id.rl_play_count);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        this.tvVideoLength = rootView.findViewById(R.id.tv_video_length);
        this.tvNear = rootView.findViewById(R.id.tv_near);
        this.tvJust = rootView.findViewById(R.id.tv_just);
        this.llBottomFunction = rootView.findViewById(R.id.ll_bottom_function);
        this.llTopFunction = rootView.findViewById(R.id.ll_top_function);
        this.rlLabel = rootView.findViewById(R.id.rl_label);
        this.videoBottom = rootView.findViewById(R.id.video_bottom);

        this.linOriginBottom = rootView.findViewById(R.id.lin_origin_bottom);
        this.tvOriginName = rootView.findViewById(R.id.tv_origin_name);
        this.videoCount = rootView.findViewById(R.id.video_count);


        relationRefreshHolder = new RelationRefreshHolder(rootView.findViewById(R.id.cl_relation), context);
        /**
         *  视频独立样式的控件
         */
        this.ivAvatar = rootView.findViewById(R.id.iv_avatar);
        this.ivAttention = rootView.findViewById(R.id.iv_attention);
        this.behaivorLyout = rootView.findViewById(R.id.behaivor_lyout);

        int bigImageWidth;
        int bigImageHeight;
        bigImageWidth = AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 32);
        bigImageHeight = bigImageWidth * 9 / 16;
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) rlJzvd.getLayoutParams();
        params.width = bigImageWidth;
        params.height = bigImageHeight;
        rlJzvd.setLayoutParams(params);


        setLisnter(adapter);


        /**
         * 显示上下部分则为其他大众样式卡片，标签和视频独立底部样式隐藏
         * 不显示上下部分分两种情况--一种是首页推荐页，显示标签不显示视频独立底部样式
         *                          一种是视频模块页，不显示标签显示视频独立底部样式
         */
        if (adapter.getShowTopAndBottom()) {
            llTopFunction.setVisibility(View.VISIBLE);
            if (adapter instanceof RecommendVideoAdapter) {
                videoBottom.setVisibility(View.VISIBLE);
                llBottomFunction.setVisibility(View.GONE);
            } else {
                llBottomFunction.setVisibility(View.VISIBLE);
                videoBottom.setVisibility(View.GONE);
            }

            rlLabel.setVisibility(View.GONE);
            topAndBottomFunctionBusiness = new TopAndBottomFunctionBusiness(context, llTopFunction, llBottomFunction, adapter);
            topAndBottomFunctionBusiness.setLikeAnimationListener(() -> {
                adapter.setBigLikeAnimation(rootView);
            });

        } else {
            llTopFunction.setVisibility(View.GONE);
            llBottomFunction.setVisibility(View.GONE);
            if (adapter.getRelateBottom()) {
                linOriginBottom.setVisibility(View.VISIBLE);
                videoBottom.setVisibility(View.GONE);
                rlLabel.setVisibility(View.GONE);
                jzvdStd.gotoDetail(true);
            } else {
                if (adapter.getVideoBottom()) {
                    videoBottom.setVisibility(View.VISIBLE);
                    rlLabel.setVisibility(View.GONE);
                } else {
                    videoBottom.setVisibility(View.GONE);
                    rlLabel.setVisibility(View.VISIBLE);
                }
            }

        }

        cbEdit.setOnClickListener(v -> {
            if (adapter.getOnCheckedListener() != null) {
                newsInfo.setChecked(!newsInfo.isChecked());
                adapter.getOnCheckedListener().onChecked(newsInfo.isChecked(), position);
            }
        });
    }

    public ListVideoStdView getJzvdStd() {
        return jzvdStd;
    }


    private void setLisnter(BaseViewAdapter adapter) {
        relationRefreshHolder.relationConstraintLayout.setOnClickListener(v -> {
            adapter.setCurrentPositionWhenPlaying(jzvdStd.getCurrentPositionWhenPlaying());
            adapter.intoDetailPage(newsInfo, tvTitle, position);
        });

        ContentServiceBusiness business = adapter.getBusiness();
        ivMore.setOnClickListener(v -> business.shield(newsInfo.getId(), newsInfo.getContentType(), position, adapter::remove));

        behaivorLyout.setBusiness(adapter, business, rootView);

        jzvdStd.setOnClickCover(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                adapter.intoDetailPage(newsInfo, tvTitle, position);
            }
        });
    }

    public VideoHolder(View itemView) {
        this(itemView, null, null);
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
        if (adapter instanceof RecommendAdapter && !(adapter instanceof RecommendVideoAdapter)) {
            RecommendAdapter recommendAdapter = (RecommendAdapter) adapter;
            recommendAdapter.setNearAndJust(newsInfo, tvNear, tvJust);
            recommendAdapter.setLabel(newsInfo.getShowType(), ivMessage, newsInfo);
            recommendAdapter.setRelationRefresh(relationRefreshHolder, newsInfo);
        }
        if (newsInfo != null) {
            if (newsInfo.isWatch()) {
                tvTitle.setTextColor(context.getResources().getColor(R.color.text_color_v1));
            } else {
                tvTitle.setTextColor(context.getResources().getColor(R.color.font_norm_black));
            }

            StringUtil.setTitleSizeAndMargin(context, tvTitle, adapter, true);

            adapter.setSearchTextLight(tvTitle, newsInfo.getTitle());
            if (newsInfo.getVideo() != null && newsInfo.getVideo().size() > 0 && StringUtil.isNotNull(newsInfo.getVideo().get(0).getUrl())) {
                jzvdStd.setUp(newsInfo.getVideo().get(0).getUrl(), newsInfo.getTitle(), Jzvd.SCREEN_NORMAL);
            }


            jzvdStd.positionInList = position;
            jzvdStd.topContainer.setVisibility(View.INVISIBLE);

            jzvdStd.setBaseSearchBean(newsInfo);

            if (newsInfo.getVideo() != null && newsInfo.getVideo().get(0) != null) {
                tvVideoLength.setText(StringUtil.getPlayTimeLength(newsInfo.getVideo().get(0).getLength()));
            }
            String playCount;
            if (!TextUtils.isEmpty(newsInfo.getPlayCount())) {
                playCount = newsInfo.getPlayCount();
            } else {
                playCount = "0";
            }


            String auditStatus = StringUtil.setStrText(newsInfo.getAuditStatus());
            String isMod = newsInfo.getIsMod() == null ? "0" : newsInfo.getIsMod();

            if ((auditStatus.equals(Constants.AuditStatus_NOPASS) || auditStatus.equals(Constants.AuditStatus_WAIT)) && "0".equals(isMod)) {
                tv_play_count.setVisibility(View.GONE);
            } else {
                /**
                 * 20250521 xu让去掉播放量
                 */
                //int型取值范围在-2147483648 - 2147483647之间，888888888923 次播放，肯定是不行的
                Long playCountI = Long.valueOf(StringUtil.setIntText(playCount));
//                if (playCountI < 50) {
//                    tv_play_count.setVisibility(View.GONE);
//                    videoCount.setVisibility(View.GONE);
//                } else {
//                tv_play_count.setText(StringUtil.getPlayCount(playCountI, false) + " | ");
//                videoCount.setText(StringUtil.getPlayCount(playCountI, false));
                if (adapter.getRelateBottom()) {
                    tv_play_count.setVisibility(View.GONE);
                    videoCount.setVisibility(View.VISIBLE);
                } else {
                    tv_play_count.setVisibility(View.GONE);
                    videoCount.setVisibility(View.GONE);
                }
                videoCount.setVisibility(View.GONE);
//                }

                if (adapter instanceof RecommendVideoAdapter) {
                    tv_play_count.setVisibility(View.GONE);
                }
            }

            tvOriginName.setText(StringUtil.setStrText(newsInfo.getMediaName()));
            behaivorLyout.setData(newsInfo, position);
            List<String> imgList = newsInfo.getCover();
            if (imgList != null && imgList.size() > 0) {
                GlideUtil.showHkImage(imgList.get(0), jzvdStd.posterImageView);
            } else {
                GlideUtil.showHkImage("", jzvdStd.posterImageView);
            }
            jzvdStd.setOnVideoPlayerListener(new ListVideoStdView.OnVideoPlayerListener() {
                @Override
                public void onStartPlay() {
                    if (adapter == null) return;
                    if (adapter.getRelateBottom()) {
                        adapter.setCurrentPositionWhenPlaying(jzvdStd.getCurrentPositionWhenPlaying());
                        adapter.intoDetailPage(newsInfo, tvTitle, position);
                    } else {
                        if (playListner != null) {
                            playListner.startPlay(jzvdStd, newsInfo, playCompletionTimes);
                        }
                        StringUtil.sensorUtils(newsInfo);
                        rlPlayCount.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void onStateAutoComplete() {
                    rlPlayCount.setVisibility(View.VISIBLE);
                    ++playCompletionTimes;
                    StringUtil.videoEnd(newsInfo, playCompletionTimes, jzvdStd.getCurrentPositionWhenPlaying());
                }

                @Override
                public void onStateNormal() {
                    rlPlayCount.setVisibility(View.VISIBLE);
                    jzvdStd.topContainer.setVisibility(View.INVISIBLE);
                }

                @Override
                public void changeUiShow() {
                    jzvdStd.topContainer.setVisibility(View.INVISIBLE);
                }

                @Override
                public void changeUiPause() {
                    StringUtil.videoEnd(newsInfo, playCompletionTimes, jzvdStd.getCurrentPositionWhenPlaying());
                }
            });
            adapter.setOrigin(tvNear, tvJust, tvOrigin, newsInfo);
            lins_root.setOnClickListener(v -> {
                adapter.setCurrentPositionWhenPlaying(jzvdStd.getCurrentPositionWhenPlaying());
                adapter.intoDetailPage(newsInfo, tvTitle, position);
            });
            if (topAndBottomFunctionBusiness != null) {
                topAndBottomFunctionBusiness.setData(newsInfo, position);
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

    public int getPlayCompletionTimes() {
        return playCompletionTimes;
    }
}
