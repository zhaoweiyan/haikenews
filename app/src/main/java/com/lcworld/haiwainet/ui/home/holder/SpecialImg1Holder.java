package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TextViewLinesUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class SpecialImg1Holder extends BaseViewHolder {
    public boolean isLineChange;
    public ImageView ivMessage;
    public ViewGroup rootView;
    public View line;
    public TextView tvTitle;
    public TextView tvOrigin;
    public ImageView ivIcon;
    public ImageView ivMore;
    public View space;
    public TextView tvspecialname;
    public CheckBox cbEdit;
    public TextView tvNear;
    public TextView tvJust;
    public LinearLayout rlLabel;
    public ConstraintLayout layout;
    public RelationRefreshHolder relationRefreshHolder;
    public LinearLayout llTopFunction;
    public LinearLayout llBottomFunction;
    private TextView tvImgCount;
    private LinearLayout rlLabelCopy;
    private ImageView ivMessageCopy;
    private TextView tvNearCopy;
    private TextView tvOriginCopy;
    private TextView tvJustCopy;
    private ImageView ivMoreCopy;
    private LinearLayout llCommon;
    private LinearLayout linsNews;
    private LinearLayout linUnvideoLableCopy;
    private LinearLayout linUnvideoLable;
    private RelativeLayout rlVideoLable;
    //底部view
    private RelativeLayout rlVideoLableCopy;

    private Context context;
    private BaseViewAdapter adapter;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;

    public SpecialImg1Holder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.ivMessage = rootView.findViewById(R.id.iv_Message);
        this.line = rootView.findViewById(R.id.line);
        this.space = rootView.findViewById(R.id.spacing);
        this.layout = rootView.findViewById(R.id.layout);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.tvOrigin = rootView.findViewById(R.id.tv_origin);
        this.ivIcon = rootView.findViewById(R.id.iv_icon);
        this.ivMore = rootView.findViewById(R.id.iv_more);
        this.tvspecialname = rootView.findViewById(R.id.tv_specialname);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        this.tvNear = rootView.findViewById(R.id.tv_near);
        this.tvJust = rootView.findViewById(R.id.tv_just);
        this.rlLabel = rootView.findViewById(R.id.rl_label);
        this.llTopFunction = rootView.findViewById(R.id.ll_top_function);
        this.llBottomFunction = rootView.findViewById(R.id.ll_bottom_function);
        this.tvImgCount = rootView.findViewById(R.id.tv_img_count);
        this.rlLabelCopy = rootView.findViewById(R.id.rl_label_copy);
        this.ivMessageCopy = rootView.findViewById(R.id.iv_Message_copy);
        this.tvNearCopy = rootView.findViewById(R.id.tv_near_copy);
        this.tvJustCopy = rootView.findViewById(R.id.tv_just_copy);
        this.tvOriginCopy = rootView.findViewById(R.id.tv_origin_copy);
        this.ivMoreCopy = rootView.findViewById(R.id.iv_more_copy);
        this.llCommon = rootView.findViewById(R.id.ll_common);
        this.linsNews = rootView.findViewById(R.id.lins_news);

        this.rlVideoLable = rootView.findViewById(R.id.rl_video_lable);
        this.rlVideoLableCopy = rootView.findViewById(R.id.rl_video_lable_copy);
        this.linUnvideoLable = rootView.findViewById(R.id.lin_unvideo_lable);
        this.linUnvideoLableCopy = rootView.findViewById(R.id.lin_unvideo_lable_copy);

        relationRefreshHolder = new RelationRefreshHolder(rootView.findViewById(R.id.cl_relation), context);

        tvspecialname.setOnClickListener(v -> adapter.intoDetailPage(newsInfo, tvTitle, position));
        linsNews.setOnClickListener(v -> adapter.intoDetailPage(specialInfo, tvTitle, position));


        ContentServiceBusiness business = adapter.getBusiness();
        ivMore.setOnClickListener(v -> business.shield(newsInfo.getId(), newsInfo.getContentType(),position, adapter::remove));
        ivMoreCopy.setOnClickListener(v -> business.shield(newsInfo.getId(), newsInfo.getContentType(),position, adapter::remove));
        if (adapter.getShowTopAndBottom()) {
            llTopFunction.setVisibility(View.VISIBLE);
            llBottomFunction.setVisibility(View.VISIBLE);
            rlLabel.setVisibility(View.GONE);
            rlLabelCopy.setVisibility(View.GONE);
            topAndBottomFunctionBusiness = new TopAndBottomFunctionBusiness(context, llTopFunction, llBottomFunction, adapter);
            topAndBottomFunctionBusiness.setLikeAnimationListener(() -> {
                adapter.setBigLikeAnimation(rootView);
            });
        }
        cbEdit.setOnClickListener(v -> {
            if (adapter.getOnCheckedListener() != null) {
                newsInfo.setChecked(!newsInfo.isChecked());
                adapter.getOnCheckedListener().onChecked(newsInfo.isChecked(), position);
            }
        });
    }

    private BaseSearchBean newsInfo;
    private BaseSearchBean specialInfo;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            newsInfo = (BaseSearchBean) content;
            if(newsInfo!=null){
                if (newsInfo.isRecommendSmallImgSpecial() && newsInfo.getSpecialList()!=null&&newsInfo.getSpecialList().size() > 0) {
                    specialInfo = newsInfo.getSpecialList().get(0);
                } else {
                    specialInfo = new BaseSearchBean();
                }
            }else{
                specialInfo = new BaseSearchBean();
            }

        }
        this.position = position;
        adapter.setImgCount(tvImgCount, specialInfo);
        adapter.setDivide(position, line, space,layout,this);
        //推荐频道处设置的样式
        if (adapter instanceof RecommendAdapter) {
            RecommendAdapter recommendAdapter = (RecommendAdapter) adapter;
            recommendAdapter.setNearAndJust(newsInfo, tvNear, tvJust);
            recommendAdapter.setNearAndJust(newsInfo, tvNearCopy, tvJustCopy);
            recommendAdapter.setLabel(newsInfo.getShowType(), ivMessage, newsInfo);
            recommendAdapter.setLabel(newsInfo.getShowType(), ivMessageCopy, newsInfo);
            recommendAdapter.setRelationRefresh(relationRefreshHolder, specialInfo);
        }
        rlVideoLable.setVisibility(View.GONE);
        rlVideoLableCopy.setVisibility(View.GONE);
        linUnvideoLable.setVisibility(View.VISIBLE);
        linUnvideoLableCopy.setVisibility(View.VISIBLE);
        if (newsInfo != null) {
            if (newsInfo.isWatch()) {
                tvTitle.setTextColor(context.getResources().getColor(R.color.text_color_v1));
            } else {
                tvTitle.setTextColor(context.getResources().getColor(R.color.font_norm_black));
            }

            String title = null;
            if (adapter instanceof RecommendAdapter) {
                if (specialInfo != null && specialInfo.getRecommend_title() != null) {
                    title = specialInfo.getRecommend_title();
                }
            } else {
                if (specialInfo != null && specialInfo.getTitle() != null) {
                    title = specialInfo.getTitle();
                }
            }
            adapter.setSearchTextLight(tvTitle, StringUtil.setStrText(title));

            int titleWidth = ScreenUtil.getScreenWidth(context) - ScreenUtil.dip2px(context, 111 + 16 * 2 + 12);
            if (TextViewLinesUtil.getTextViewLines(tvTitle, titleWidth) > 2) {
                if (!isLineChange) {
                    if (adapter.getShowTopAndBottom()) {
                        rlLabelCopy.setVisibility(View.GONE);
                    } else {
                        rlLabelCopy.setVisibility(View.VISIBLE);
                    }
                    rlLabel.setVisibility(View.GONE);
                    isLineChange = true;
                }
            } else {
                if (isLineChange) {
                    rlLabelCopy.setVisibility(View.GONE);
                    if (adapter.getShowTopAndBottom()) {
                        rlLabel.setVisibility(View.GONE);
                    } else {
                        rlLabel.setVisibility(View.VISIBLE);
                    }
                    isLineChange = false;
                }
            }
            if (rlLabel.getVisibility() == View.GONE && rlLabelCopy.getVisibility() == View.GONE) {
                llCommon.setPadding(llCommon.getPaddingLeft(), llCommon.getPaddingTop(), llCommon.getPaddingRight(), 0);
            } else if (rlLabel.getVisibility() == View.VISIBLE) {
                llCommon.setPadding(llCommon.getPaddingLeft(), llCommon.getPaddingTop(), llCommon.getPaddingRight(), ScreenUtil.dip2px(context, 16));
            }
            if (specialInfo != null && specialInfo.getCover() != null && specialInfo.getCover().size() > 0) {
                GlideUtil.showImage(specialInfo.getCover().get(0), ivIcon);
            } else {
                ivIcon.setImageResource(R.mipmap.ic_video_rectangle);
            }
            if (topAndBottomFunctionBusiness != null) {
                topAndBottomFunctionBusiness.setData(specialInfo, position);
            }
            adapter.setSpecialStyle(tvspecialname, newsInfo, position,false);
            adapter.setMedia(specialInfo, position);
            adapter.setOrigin(tvNear, tvJust, tvOrigin, specialInfo);
            adapter.setOrigin(tvNearCopy, tvJustCopy, tvOriginCopy, specialInfo);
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
}
