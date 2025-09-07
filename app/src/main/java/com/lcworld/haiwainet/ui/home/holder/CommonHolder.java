package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class CommonHolder extends BaseViewHolder {
    private  LinearLayout llCommon;
    public ImageView ivMessage;
    public View rootView;
    public View line;
    public TextView tvTitle;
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
    public ConstraintLayout layout;
    private Context context;
    private BaseViewAdapter adapter;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;

    public CommonHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.context = context;
        this.rootView = itemView;
        this.adapter = adapter;
        this.lins_root = rootView.findViewById(R.id.lins_root);
        this.llCommon = rootView.findViewById(R.id.ll_common);
        this.layout = rootView.findViewById(R.id.layout);
        this.space = rootView.findViewById(R.id.spacing);
        this.line = rootView.findViewById(R.id.line);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.tvOrigin = rootView.findViewById(R.id.tv_origin);
        this.ivMore = rootView.findViewById(R.id.iv_more);
        this.ivMessage = rootView.findViewById(R.id.iv_Message);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        this.tvNear = rootView.findViewById(R.id.tv_near);
        this.tvJust = rootView.findViewById(R.id.tv_just);
        this.llBottomFunction = rootView.findViewById(R.id.ll_bottom_function);
        this.llTopFunction = rootView.findViewById(R.id.ll_top_function);
        this.rlLabel = rootView.findViewById(R.id.rl_label);
        relationRefreshHolder = new RelationRefreshHolder(rootView.findViewById(R.id.cl_relation), context);

        rootView.setOnClickListener(v -> adapter.intoDetailPage(newsInfo, tvTitle, position));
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

    public CommonHolder(View itemView) {
        this(itemView, null, null);
    }

    private BaseSearchBean newsInfo;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        if (content == null) {
            return;
        }
        if (content instanceof BaseSearchBean) {
            newsInfo = (BaseSearchBean) content;
        }
        this.position = position;
        adapter.setDivide(position, line, space,layout,this);
        //推荐频道处设置的样式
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
