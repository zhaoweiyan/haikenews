package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class SpecialImgBigHolder extends BaseViewHolder {
    public ViewGroup rootView;
    public View line;
    public View space;
    public TextView tvspecialname;
    public TextView tvTime;
    public RoundAngleImageView ivImg;
    public CheckBox cbEdit;
    private LinearLayout llCommon;
    private Context context;
    private BaseViewAdapter adapter;

    public SpecialImgBigHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.line = rootView.findViewById(R.id.line);
        this.space = rootView.findViewById(R.id.spacing);
        this.tvspecialname = rootView.findViewById(R.id.tv_specialname);
        this.tvTime = rootView.findViewById(R.id.tv_time);
        this.llCommon = rootView.findViewById(R.id.ll_common);
        this.ivImg = rootView.findViewById(R.id.iv_image);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        int imageWidth = (AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 32));
        int imageHeight = imageWidth / 3;
        LinearLayout.LayoutParams params1 = (LinearLayout.LayoutParams) ivImg.getLayoutParams();
        params1.height = imageHeight;
        ivImg.setLayoutParams(params1);
        rootView.setOnClickListener(v -> adapter.intoDetailPage(newsInfo, null, position));

        cbEdit.setOnClickListener(v -> {
            if (adapter.getOnCheckedListener() != null) {
                newsInfo.setChecked(!newsInfo.isChecked());
                adapter.getOnCheckedListener().onChecked(newsInfo.isChecked(), position);
            }
        });
    }

    private BaseSearchBean newsInfo;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        newsInfo = (BaseSearchBean) content;
        this.position = position;
        adapter.setDivide(position, line, space,llCommon,this);
        adapter.setSpecialStyle(tvspecialname, newsInfo, position,true);

        if (!TextUtils.isEmpty(newsInfo.getReleaseTime())) {
            tvTime.setVisibility(View.VISIBLE);
            tvTime.setText(DateUtil.getStandardDate(newsInfo.getReleaseTime()));
            if(adapter instanceof RecommendAdapter){
                tvTime.setVisibility(View.GONE);
            }
        } else {
            tvTime.setVisibility(View.GONE);
        }


        if(newsInfo!=null&&newsInfo.getCover()!=null){
            GlideUtil.showImage(newsInfo.getCover().get(0), ivImg);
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

    }
}
