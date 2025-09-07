package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.ui.home.bean.NewsConstructBean;

import java.util.List;

import mvp.cn.common.MvpView;

public class AbroadAdapter extends RecommendAdapter {
//    private Context context;
//    private List<NewsConstructBean> lists;

    public AbroadAdapter(Context context, List<NewsConstructBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        super(context, null, recyclerView, mvpView, null, false);
//        this.context = context;
//        this.lists = lists;
    }

//    @Override
//    protected int getItemType(int position) {
//        if (lists == null) {
//            return super.getItemType(position);
//        }
//        NewsConstructBean bean = lists.get(position);
//        if (bean.getCategory() == 5) {
//            return ContentType.BANNER_AND_TOPIC;
//        } else {
//            return super.getItemType(position);
//        }
//    }

    //    @Override
//    public int getItemCount() {
//        if (lists == null) {
//            return 0;
//        }
//        return lists.size();
//    }
//
//    @Override
//    public int getItemViewType(int position) {
//        if (lists == null) {
//            return super.getItemViewType(position);
//        }
//        NewsConstructBean bean = lists.get(position);
//        if (bean.getCategory() == 5) {
//            return ContentType.BANNER_AND_TOPIC;
//        } else {
//            return super.getItemViewType(position);
//        }
//    }
//
//    @NonNull
//    @Override
//    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        if (viewType == ContentType.BANNER_AND_TOPIC) {
//            return new AbroadHolder(LayoutInflater.from(context).inflate(R.layout.item_haike_media_abroad, parent, false));
//        } else {
//            return super.onCreateViewHolder(parent, viewType);
//        }
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
//        if (lists == null) {
//            return;
//        }
//        int type = getItemViewType(position);
//        if (type == ContentType.BANNER_AND_TOPIC) {
//            ((AbroadHolder) holder).setData(lists.get(position));
//        } else {
//            super.onBindViewHolder(holder, position);
//        }
//    }
//
//    @Override
//    protected void setLabel(String showType, ImageView ivLabel, NewsInfoBean newsInfoBean) {
//
//    }
//
//    @Override
//    protected void setNearAndJust(NewsInfoBean newsInfoBean, TextView tvNear, TextView tvJust) {
//
//    }
//
//    @Override
//    public void deleteTopics(int position) {
//        lists.remove(position);
//        notifyItemRemoved(position);
//        notifyDataSetChanged();
//    }
//
//    private class AbroadHolder extends RecyclerView.ViewHolder {
//        private ImageView ivBanner;
//        private RecyclerView rvRemen;
//        private SpecialAdapter specialAdapter;
//        private int specialCount;
//
//        public AbroadHolder(View itemView) {
//            super(itemView);
//            ivBanner = itemView.findViewById(R.id.iv_banner);
//            rvRemen = itemView.findViewById(R.id.rv_remen);
//            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ivBanner.getLayoutParams();
//            layoutParams.height = (int) (ScreenUtil.getScreenWidth(context) * 0.32f);
//            ivBanner.setLayoutParams(layoutParams);
//            specialAdapter = new SpecialAdapter();
//            rvRemen.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
//            rvRemen.addItemDecoration(new RecyclerView.ItemDecoration() {
//                @Override
//                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
//                    super.getItemOffsets(outRect, view, parent, state);
//                    LinearLayoutManager layoutManager = (LinearLayoutManager) parent.getLayoutManager();
//                    int position = layoutManager.getPosition(view);
//                    if (position == 0) {
//                        outRect.left = DensityUtils.dip2px(context, 12);
//                    } else if (position == specialCount - 1) {
//                        outRect.left = DensityUtils.dip2px(context, 15);
//                        outRect.right = DensityUtils.dip2px(context, 12);
//                    } else {
//                        outRect.left = DensityUtils.dip2px(context, 15);
//                    }
//                }
//            });
//            rvRemen.setAdapter(specialAdapter);
//        }
//
//        private void setData(NewsConstructBean bean) {
//            BannerAndTopic bannerAndTopic = bean.getBean().getBannerAndTopic();
//            String banner = bannerAndTopic.getBanner();
//            specialCount = bannerAndTopic.getTopics().size();
//            specialAdapter.setTopicsData(bannerAndTopic.getTopics());
//            if (!TextUtils.isEmpty(banner)) {
//                GlideUtil.showHkImage(banner, ivBanner);
//            }
//        }
//    }
}
