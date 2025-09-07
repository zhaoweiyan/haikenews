package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

import com.allure.lbanners.utils.ScreenUtils;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.video.IndicatorManger;
import com.lcworld.haiwainet.ui.circle.adapter.BaseAllCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.BaseCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.LikeCircleAdapter;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.youth.banner.BannerConfig;

import java.util.List;

public class RecommendVideoTopHolder extends BaseViewHolder {
    private IndicatorManger indiator;
    public ViewGroup rootView;
    public FrameLayout rlLayout;
    private RecyclerView recyclerView;

    private Context context;
    private MyAdapter myAdapter;

    public RecommendVideoTopHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.rlLayout = rootView.findViewById(R.id.rl_layout);
        this.recyclerView = rootView.findViewById(R.id.recycler_view);
        this.indiator = rootView.findViewById(R.id.indiator);
        initAdapter();
    }

    private void initAdapter() {
        recyclerView.setLayoutManager(new WrapContentLinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));

        myAdapter = new MyAdapter();
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                LinearLayoutManager layoutManager = (LinearLayoutManager) parent.getLayoutManager();
                int position = layoutManager.getPosition(view);
                if (position == 0) {
                    outRect.left = DensityUtils.dip2px(context, 16);
                } else if (position == adBeans.size() - 1) {
                    outRect.left = DensityUtils.dip2px(context, 8);
                    outRect.right = DensityUtils.dip2px(context, 16);
                } else {
                    outRect.left = DensityUtils.dip2px(context, 8);
                }
            }
        });
        recyclerView.setAdapter(myAdapter);
    }

    private List<AdBean> adBeans;

    @Override
    public void setData(WrapContent content, int position) {
        if (content != null) {
            BaseSearchBean baseSearchBean = (BaseSearchBean) content;
            AdContentBean adContentBean = baseSearchBean.getAdContentBean();
            if (adContentBean != null && adContentBean.getContentMaterialList() != null && adContentBean.getContentMaterialList().size() > 0) {
                rlLayout.setVisibility(View.VISIBLE);
                setInDiatorMargin(36);
                adBeans = adContentBean.getContentMaterialList();
                ViewGroup.LayoutParams tipViewLP = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                rootView.setLayoutParams(tipViewLP);
                indiator.setIndicatorGravity(BannerConfig.CENTER);
                indiator.setIndicatorSize(adBeans.size());
                indiator.start();
                indiator.setScrollListener(recyclerView, context);
                myAdapter.notifyDataSetChanged();
                recyclerView.scrollToPosition(0);
            } else {
                rlLayout.setVisibility(View.GONE);
                setInDiatorMargin(0);
            }
        } else {
            rlLayout.setVisibility(View.GONE);
            setInDiatorMargin(0);
        }
    }

    public void setInDiatorMargin(float dipValue) {
        if (indiator != null) {
            FrameLayout.MarginLayoutParams params = (FrameLayout.MarginLayoutParams) indiator.getLayoutParams();
            params.bottomMargin = ScreenUtils.dip2px(context, dipValue);
            indiator.setLayoutParams(params);
        }

    }

    @Override
    public void setData(List<Object> payloads) {

    }

    private class MyAdapter extends RecyclerView.Adapter<RecommendVideoTopHolder.MyHolder> {

        @NonNull
        @Override
        public RecommendVideoTopHolder.MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new MyHolder(LayoutInflater.from(context).inflate(R.layout.item_recomend_top, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull RecommendVideoTopHolder.MyHolder holder, int position) {
            holder.setData(adBeans.get(position));
        }

        @Override
        public int getItemCount() {
            if (adBeans != null) {
                return adBeans.size();
            }
            return 0;
        }
    }

    private class MyHolder extends RecyclerView.ViewHolder {
        private View itemview, linsRoot;
        private ImageView ivImage;
        private CircleImageView ivAvatar;
        private TextView tvName, tvTitle;
        private ImageView ivAttention;

        public MyHolder(View itemView) {
            super(itemView);
            this.itemview = itemView;
            linsRoot = itemView.findViewById(R.id.lins_root);
            ivImage = itemView.findViewById(R.id.image_view);
            ivAvatar = itemView.findViewById(R.id.iv_avatar);
            tvName = itemView.findViewById(R.id.tv_name);
            ivAttention = itemView.findViewById(R.id.iv_attention);
            tvTitle = itemView.findViewById(R.id.tv_title);

            RecyclerView.LayoutParams params = (RecyclerView.LayoutParams) linsRoot.getLayoutParams();
            params.width = ScreenUtil.getScreenWidth(context) - ScreenUtil.dip2px(context, 16 + 26);
            linsRoot.setLayoutParams(params);
        }

        private void setData(AdBean adBean) {
            GlideUtil.showImage(adBean.getHorizontal(), ivImage);
            StringUtil.setTypeFaceBold(tvName, context);
            StringUtil.setTypeFaceBold(tvTitle, context);
            tvTitle.setText(StringUtil.setStrText(adBean.getTitle()));
            itemview.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    intoDetailPage(context, adBean, null);
                }
            });
        }
    }
}
