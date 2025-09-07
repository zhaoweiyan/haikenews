package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.SpecialAdapter;
import com.lcworld.haiwainet.ui.home.bean.BannerAndTopic;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;

import java.util.List;

public class AbroadHolder extends BaseViewHolder {
    private ImageView ivBanner;
    private SpecialAdapter specialAdapter;
    private int specialCount;

    public AbroadHolder(View itemView, Context context) {
        super(itemView);
        ivBanner = itemView.findViewById(R.id.iv_banner);
        RecyclerView rvRemen = itemView.findViewById(R.id.rv_remen);
        TextView tvAct = itemView.findViewById(R.id.tv_act);
        StringUtil.setTypeFaceBold(tvAct,context);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ivBanner.getLayoutParams();
        layoutParams.height = (int) (ScreenUtil.getScreenWidth(context) * 0.32f);
        ivBanner.setLayoutParams(layoutParams);
        specialAdapter = new SpecialAdapter();
        rvRemen.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        rvRemen.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                LinearLayoutManager layoutManager = (LinearLayoutManager) parent.getLayoutManager();
                int position = layoutManager.getPosition(view);
                if (position == 0) {
                    outRect.left = DensityUtils.dip2px(context, 12);
                } else if (position == specialCount - 1) {
                    outRect.left = DensityUtils.dip2px(context, 15);
                    outRect.right = DensityUtils.dip2px(context, 12);
                } else {
                    outRect.left = DensityUtils.dip2px(context, 15);
                }
            }
        });
        rvRemen.setAdapter(specialAdapter);
    }

    @Override
    public void setData(WrapContent content, int position) {
        BannerAndTopic bannerAndTopic = (BannerAndTopic) content;
        String banner = bannerAndTopic.getBanner();
        specialCount = bannerAndTopic.getTopics().size();
        specialAdapter.setTopicsData(bannerAndTopic.getTopics());
        if (!TextUtils.isEmpty(banner)) {
            GlideUtil.showHkImage(banner, ivBanner);
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
