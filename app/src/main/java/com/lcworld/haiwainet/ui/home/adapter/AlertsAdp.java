package com.lcworld.haiwainet.ui.home.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.airbnb.lottie.LottieComposition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.databinding.ItemAlertsBinding;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TextViewLinesUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder2;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.AlertsLikeListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

import mvp.cn.common.MvpView;

public class AlertsAdp extends BaseRecyclerViewAdapter<FirstTimeBean.DataBean> {

    private Activity mContext;
    private List<FirstTimeBean.DataBean> contentMaterialList;
    private MoreShareDialog moreShareDialog;
    private ContentServiceBusiness business;
    private int textWidth;
    private TextView textView;
    private int textViewLines;

    public AlertsAdp(Activity context, MvpView mvpView) {
        super(context);
        this.mContext = context;
        textWidth = ScreenUtil.getScreenWidth(context) - ScreenUtil.dip2px(context, 64);
        if (business == null) {
            business = new ContentServiceBusiness(context, mvpView);
        }
        textView = new TextView(context);
        textView.setWidth(textWidth);
        textView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 16);
    }

    public void setData(List<FirstTimeBean.DataBean> contentMaterialList) {
        this.contentMaterialList = contentMaterialList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return contentMaterialList != null ? contentMaterialList.size() : 0;
    }

    @Override
    public BaseViewHolder2 onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(mContext), R.layout.item_alerts, parent, false);
        return new HolderContent(binding.getRoot());
    }

    @Override
    public void onBindViewHolder(BaseViewHolder2 holder, final int position) {
        ItemAlertsBinding binding = DataBindingUtil.getBinding(holder.itemView);
        FirstTimeBean.DataBean bean = contentMaterialList.get(position);
        String formatTime = DateUtil.getStringTime(bean.getSendTime());
        String title = bean.getTitle();
        if (position == contentMaterialList.size() - 1) {
            binding.viewBottom.setVisibility(View.VISIBLE);
        } else {
            binding.viewBottom.setVisibility(View.GONE);
        }
        binding.tvOriginName.setText(StringUtil.setStrText(bean.getOriginName()));
        if (bean.getIsPrimary() == 1) {
            binding.img.setImageResource(R.drawable.bg_alerts_red_round);
            binding.tvTime.setTextColor(mContext.getResources().getColor(R.color.color_FF3E35));
        } else {
            binding.img.setImageResource(R.drawable.bg_alerts_blue_round);
            binding.tvTime.setTextColor(mContext.getResources().getColor(R.color.a19191B_60));
        }
        if (bean != null && bean.isUp()) {
            binding.ivLike.setImageResource(R.mipmap.zan_like_red);
        } else {
            binding.ivLike.setImageResource(R.mipmap.icon_alerts_like);
        }
        binding.ivLike.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (AppUtils.isFastClickNoToast()) {
                    sendLike(binding, bean);
                }
            }
        });
        binding.llComment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jumpDetail(bean);
            }
        });
        binding.ivLike.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView(binding, bean);
            }
        });
        binding.llContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jumpDetail(bean);
            }
        });

        String time = StringUtil.setStrText(formatTime);
        binding.tvTime.setText(time);
        StringUtil.setTypeFaceBiao(binding.tvTime, mContext);
        time = "";
        title = replaceBlank(time + "【" + StringUtil.setStrText(title) + "】");
        binding.tvTitle.setText(title + replaceBlank(bean.getContent()));
        textView.setText(title);
        int textViewLines = TextViewLinesUtil.getTextViewLines(textView, textWidth);
        binding.tvTitle.setSpannableString(textViewLines, Typeface.DEFAULT_BOLD, Typeface.DEFAULT, time, title, replaceBlank(title + bean.getContent()), bean.getIsPrimary());
        binding.imgShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMoreDialog(bean, true);
            }
        });
    }


    public class HolderContent extends BaseViewHolder2 {

        public HolderContent(View itemView) {
            super(itemView);
        }
    }

    protected void showMoreDialog(FirstTimeBean.DataBean dataBean, boolean onlyTop) {
        if (dataBean == null) {
            return;
        }
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(mContext);
        }
        List<String> mShareList = new ArrayList<>();
        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(onlyTop);
        BaseSearchBean baseSearchBean = new BaseSearchBean();
        baseSearchBean.setId(dataBean.getContentCode());
        baseSearchBean.setTitle(dataBean.getTitle());
        baseSearchBean.setPosterUrl(dataBean.getPosterUrl());
        List<String> cover = new ArrayList<>();
        cover.add(dataBean.getMaterial_Url());
        baseSearchBean.setCover(cover);
        baseSearchBean.setSummary(dataBean.getContent());
        baseSearchBean.setContentType(dataBean.getContentType());
        baseSearchBean.setShareUrl(dataBean.getLinkUrl());
        baseSearchBean.isShareContent(true);
//        moreShareDialog.setShareContent(baseSearchBean, null);
//        moreShareDialog.show();
        moreShareDialog.showHaibao(baseSearchBean);
    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    private void sendLike(ItemAlertsBinding binding, FirstTimeBean.DataBean bean) {
        binding.ivLike.setComposition(LottieComposition.Factory.fromFileSync(mContext, "middle_like.json"));
        binding.ivLike.playAnimation();
        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setType(1);
        likeOrCommentBean.setContentType(bean.getContentType());
        likeOrCommentBean.setRelationId(bean.getContentCode());
        likeOrCommentBean.setRelatedPgcId(bean.getToPgcId());
        likeOrCommentBean.setRelatedMediaId(bean.getToMediaId());
        likeOrCommentBean.setRelatedMediaType(bean.getToMediaType());
        business.like(likeOrCommentBean, new AlertsLikeListener() {
            @Override
            public void alertsLike(boolean isSuccess, int type, int position) {
                if (!isSuccess) {
                    if (!binding.ivLike.isAnimating()) {
                        updateLikeView(binding, bean);
                    }
                } else {
                    bean.setUp(type != 0);
                    if (!binding.ivLike.isAnimating()) {
                        updateLikeView(binding, bean);
                    }
                }
            }
        });
    }

    /**
     * 设置点赞样式
     */
    public void updateLikeView(ItemAlertsBinding binding, FirstTimeBean.DataBean bean) {
        if (bean != null && bean.isUp()) {
            binding.ivLike.setImageResource(R.mipmap.zan_like_red);
        } else {
            binding.ivLike.setImageResource(R.mipmap.icon_alerts_like);
        }
    }

    private void jumpDetail(FirstTimeBean.DataBean dataBean) {
        if (dataBean == null || dataBean.getContentType() == null) {
            return;
        }
        TransitIntent.intentDetailsActivity(dataBean.getContentType(), dataBean.getContentCode(), dataBean);
    }

    public String replaceBlank(String str) {
        String dest = "";
        if (str != null) {
            dest = str.replaceAll("\n|\r", "");
        }
        return dest;
    }
}
