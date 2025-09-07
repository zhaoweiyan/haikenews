package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class SpecialImgMultipleHolder extends BaseViewHolder {
    public ViewGroup rootView;
    public View line;
    public View space;
    private LinearLayout linsRoot;
    public TextView tvspecialname;
    private RecyclerView recyclerView;
    private Context context;
    private BaseViewAdapter adapter;
    private MyAdapter myAdapter;

    public SpecialImgMultipleHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.line = rootView.findViewById(R.id.line);
        this.space = rootView.findViewById(R.id.spacing);
        this.tvspecialname = rootView.findViewById(R.id.tv_specialname);
        this.recyclerView = rootView.findViewById(R.id.recycler_view);
        this.linsRoot = rootView.findViewById(R.id.lins_root);

        rootView.setOnClickListener(v -> adapter.intoDetailPage(newsInfo, tvspecialname, position));
        recyclerView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        myAdapter = new MyAdapter();
        final int dp6 = ScreenUtil.dip2px(context, 10);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                LinearLayoutManager layoutManager = (LinearLayoutManager) parent.getLayoutManager();
                int p = layoutManager.getPosition(view);
                if (p == 0) {
                    outRect.left = dp6;
                } else if (p == specialList.size() - 1) {
                    outRect.right = dp6;
                }
            }
        });
        recyclerView.setAdapter(myAdapter);
    }

    private BaseSearchBean newsInfo;
    private int position;
    private List<BaseSearchBean> specialList;

    @Override
    public void setData(WrapContent content, int position) {
        newsInfo = (BaseSearchBean) content;
        specialList = newsInfo.getSpecialList();
        this.position = position;
        adapter.setDivide(position, line, space,linsRoot,this);
        adapter.setSpecialStyle(tvspecialname, newsInfo, position,false);
        myAdapter.notifyDataSetChanged();
    }

    @Override
    public void setData(List<Object> payloads) {

    }

    private class MyAdapter extends RecyclerView.Adapter<SpecialImgMultipleHolder.MyHolder> {

        @NonNull
        @Override
        public SpecialImgMultipleHolder.MyHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new MyHolder(LayoutInflater.from(context).inflate(R.layout.item_special_image_multiple_item, parent, false));
        }

        @Override
        public void onBindViewHolder(@NonNull SpecialImgMultipleHolder.MyHolder holder, int position) {
            holder.setData(specialList.get(position));
        }

        @Override
        public int getItemCount() {
            if (specialList != null) {
                return specialList.size();
            }
            return 0;
        }
    }

    private class MyHolder extends RecyclerView.ViewHolder {
        private ImageView ivImage;
        private TextView tvTitle;
        private TextView tvOrigin;
        private BaseSearchBean bean;

        public MyHolder(View itemView) {
            super(itemView);
            ivImage = itemView.findViewById(R.id.image_view);
            tvTitle = itemView.findViewById(R.id.tv_title);
            tvOrigin = itemView.findViewById(R.id.tv_origin);
            itemView.setOnClickListener(v -> adapter.intoDetailPage(bean, tvTitle, position));
        }

        private void setData(BaseSearchBean bean) {
            this.bean = bean;
            List<String> cover = bean.getCover();
            if (cover != null && cover.size() > 0) {
                GlideUtil.showImage(cover.get(0), ivImage);
            } else {
                ivImage.setImageResource(R.mipmap.ic_video_rectangle);
            }

            String title = null;
            if (adapter instanceof RecommendAdapter) {
                if (bean != null && bean.getRecommend_title() != null) {
                    title = bean.getRecommend_title();
                }
            } else {
                if (bean != null && bean.getTitle() != null) {
                    title = bean.getTitle();
                }
            }

            tvTitle.setText(StringUtil.setStrText(title));




            if (tvOrigin.getVisibility() != View.VISIBLE) {
                tvOrigin.setVisibility(View.VISIBLE);
            }
            BaseSearchBean.Origin origin = bean.getOrigin();
            String originName = "";
            if (origin != null ) {
                originName = StringUtil.setStrText(StringUtil.setStrText(origin.getMediaName()));
            } else {
                originName = StringUtil.setStrText(bean.getMediaName());
            }
            tvOrigin.setText(originName);
        }
    }
}
