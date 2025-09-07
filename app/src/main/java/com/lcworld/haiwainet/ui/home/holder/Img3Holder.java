package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class Img3Holder extends BaseViewHolder {
    public ImageView ivMessage;
    public View rootView;
    public View line;
    public LinearLayout llImg3;
    public TextView tvTitle;
    public ImageView ivImg1;
    public ImageView ivImg2;
    public ImageView ivImg3;
    public TextView tvOrigin;
    public ImageView ivMore;
    public View space;
    public LinearLayout lins_root;
    public CheckBox cbEdit;
    public TextView tvNear;
    public TextView tvJust;
    public RelationRefreshHolder relationRefreshHolder;
    private LinearLayout llBottomFunction;
    private LinearLayout llTopFunction;
    private LinearLayout rlLabel;
    private TextView tvImgCount;
    public ConstraintLayout layout;
    private Context context;
    private BaseViewAdapter adapter;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;

    public Img3Holder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.context = context;
        this.rootView = itemView;
        this.adapter = adapter;
        this.lins_root = rootView.findViewById(R.id.lins_root);
        this.line = rootView.findViewById(R.id.line);
        this.space = rootView.findViewById(R.id.spacing);
        this.llImg3 = rootView.findViewById(R.id.ll_img3);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.ivImg1 = rootView.findViewById(R.id.iv_img1);
        this.ivImg2 = rootView.findViewById(R.id.iv_img2);
        this.ivImg3 = rootView.findViewById(R.id.iv_img3);
        this.tvOrigin = rootView.findViewById(R.id.tv_origin);
        this.ivMore = rootView.findViewById(R.id.iv_more);
        this.ivMessage = rootView.findViewById(R.id.iv_Message);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        this.tvNear = rootView.findViewById(R.id.tv_near);
        this.tvJust = rootView.findViewById(R.id.tv_just);
        this.layout = rootView.findViewById(R.id.layout);
        this.llBottomFunction = rootView.findViewById(R.id.ll_bottom_function);
        this.llTopFunction = rootView.findViewById(R.id.ll_top_function);
        this.rlLabel = rootView.findViewById(R.id.rl_label);
        this.tvImgCount = rootView.findViewById(R.id.tv_img_count);
        relationRefreshHolder = new RelationRefreshHolder(rootView.findViewById(R.id.cl_relation), context);

        int threeImageWidth = (AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 42)) / 3;
        int threeImageHeight = threeImageWidth * 3 / 4;
        FrameLayout.LayoutParams params1 = (FrameLayout.LayoutParams) ivImg1.getLayoutParams();
        params1.width = threeImageWidth;
        params1.height = threeImageHeight;
        FrameLayout.LayoutParams params2 = (FrameLayout.LayoutParams) ivImg2.getLayoutParams();
        params2.width = threeImageWidth;
        params2.height = threeImageHeight;
        FrameLayout.LayoutParams params3 = (FrameLayout.LayoutParams) ivImg3.getLayoutParams();
        params3.width = threeImageWidth;
        params3.height = threeImageHeight;
        ivImg1.setLayoutParams(params1);
        ivImg2.setLayoutParams(params2);
        ivImg3.setLayoutParams(params3);

        llImg3.setOnClickListener(v -> adapter.intoDetailPage(newsInfo, tvTitle, position));
        ContentServiceBusiness business = adapter.getBusiness();
        ivMore.setOnClickListener(v -> business.shield(newsInfo.getId(), newsInfo.getContentType(),position, adapter::remove));
        if (adapter.getShowTopAndBottom()) {
            llTopFunction.setVisibility(View.VISIBLE);
            llBottomFunction.setVisibility(View.VISIBLE);
            rlLabel.setVisibility(View.GONE);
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

    public Img3Holder(View itemView) {
        this(itemView, null, null);
    }

    private BaseSearchBean newsInfo;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            newsInfo = (BaseSearchBean) content;
        }
        this.position = position;
        //推荐频道处设置的样式
        adapter.setDivide(position, line, space,layout,this);
        if (adapter instanceof RecommendAdapter) {
            RecommendAdapter recommendAdapter = (RecommendAdapter) adapter;
            recommendAdapter.setNearAndJust(newsInfo, tvNear, tvJust);
            recommendAdapter.setLabel(newsInfo.getShowType(), ivMessage, newsInfo);
            recommendAdapter.setRelationRefresh(relationRefreshHolder, newsInfo);
        }
        if (!TextUtils.isEmpty(newsInfo.getTitle())) {
            if (newsInfo.isWatch()) {
                tvTitle.setTextColor(context.getResources().getColor(R.color.text_color_v1));
            } else {
                tvTitle.setTextColor(context.getResources().getColor(R.color.font_norm_black));
            }
            adapter.setSearchTextLight(tvTitle, newsInfo.getTitle());
            StringUtil.setTitleSizeAndMargin(context,tvTitle,adapter,true);
        }
        List<String> imgList = newsInfo.getCover();
        if (imgList != null) {
            GlideUtil.showImage(imgList.get(0), ivImg1);
            GlideUtil.showImage(imgList.get(1), ivImg2);
            GlideUtil.showImage(imgList.get(2), ivImg3);
        }
        adapter.setImgCount(tvImgCount, newsInfo);
        adapter.setOrigin(tvNear, tvJust, tvOrigin, newsInfo);
        if (topAndBottomFunctionBusiness != null) {
            topAndBottomFunctionBusiness.setData(newsInfo, position);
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
