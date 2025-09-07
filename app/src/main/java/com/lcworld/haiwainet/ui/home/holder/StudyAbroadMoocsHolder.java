package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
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
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import java.util.ArrayList;
import java.util.List;

public class StudyAbroadMoocsHolder extends BaseViewHolder implements View.OnClickListener {
    private LinearLayout llMoocs;
    private View itemView;
    private RecyclerView recyclerView;
    private Context context;
    private MoocsAdapter adapter;
    private List<BaseSearchBean> list = new ArrayList<>();
    private ContentServiceBusiness business;

    public StudyAbroadMoocsHolder(View itemView, Context context, ContentServiceBusiness business) {
        super(itemView);
        this.context = context;
        this.business = business;
        this.itemView = itemView;
        this.llMoocs = itemView.findViewById(R.id.ll_moocs);
        TextView tvBold = itemView.findViewById(R.id.tv_bold);
        this.recyclerView = itemView.findViewById(R.id.recycler_view);
        StringUtil.setTypeFaceBold(tvBold,context);
        llMoocs.setOnClickListener(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        adapter = new MoocsAdapter();
        recyclerView.setAdapter(adapter);
        final int dp6 = ScreenUtil.dip2px(context, 10);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() {
            @Override
            public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, @NonNull RecyclerView parent, @NonNull RecyclerView.State state) {
                super.getItemOffsets(outRect, view, parent, state);
                LinearLayoutManager layoutManager = (LinearLayoutManager) parent.getLayoutManager();
                int p = layoutManager.getPosition(view);
                if (p == 0) {
                    outRect.left = dp6;
                } else if (p == list.size() - 1) {
                    outRect.right = dp6;
                }
            }
        });
    }

    @Override
    public void setData(WrapContent content, int position) {
        BaseSearchBean bean;
        if (content instanceof BaseSearchBean) {
            RecyclerView.LayoutParams lp1 = (RecyclerView.LayoutParams) itemView.getLayoutParams();
            if (lp1.height == 0) {
                lp1.height = RecyclerView.LayoutParams.WRAP_CONTENT;
                itemView.setLayoutParams(lp1);
            }
            bean = (BaseSearchBean) content;
            List<BaseSearchBean> moocs = bean.getMoocs();
            if (moocs != null && moocs.size() > 0) {
                list = moocs;
                int size = list.size();
                if (size > 5) {
                    for (int i = 0; i < size - 5; i++) {
                        list.remove(list.size() - 1);
                    }
                }
                adapter.notifyDataSetChanged();
            } else {
                RecyclerView.LayoutParams lp2 = (RecyclerView.LayoutParams) itemView.getLayoutParams();
                if (lp2.height != 0) {
                    lp2.height = 0;
                    itemView.setLayoutParams(lp2);
                }
            }
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.ll_moocs) {
            TransitIntent.getInstance().intentMainActivity(Constants.JUMP_ROOT_VIDEO, Constants.JUMP_MOOCS, null);
        }
    }

    private class MoocsAdapter extends RecyclerView.Adapter<MoocsAdapter.MoocsHolder> {

        @NonNull
        @Override
        public MoocsHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int position) {
            return new MoocsHolder(LayoutInflater.from(context).inflate(R.layout.item_moocs_card, viewGroup, false));
        }

        @Override
        public void onBindViewHolder(@NonNull MoocsHolder moocsHolder, int position) {
            moocsHolder.setData(list.get(position));
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        private class MoocsHolder extends RecyclerView.ViewHolder implements View.OnClickListener, AttentionListener {
            private ImageView ivPhoto;
            private TextView tvName;
            private TextView tvIntroduce;
            private TextView tvAdd;
            private ImageView ivIcon, ivVip;
            private TextView tvTitle;
            private BaseSearchBean bean;

            public MoocsHolder(@NonNull View itemView) {
                super(itemView);
                this.ivVip = itemView.findViewById(R.id.iv_vip);
                this.ivPhoto = itemView.findViewById(R.id.iv_photo);
                this.tvName = itemView.findViewById(R.id.tv_name);
                this.tvIntroduce = itemView.findViewById(R.id.tv_introduce);
                this.tvAdd = itemView.findViewById(R.id.tv_add);
                this.ivIcon = itemView.findViewById(R.id.iv_icon);
                this.tvTitle = itemView.findViewById(R.id.tv_title);
                ivPhoto.setOnClickListener(this);
                tvAdd.setOnClickListener(this);
                itemView.setOnClickListener(this);
                StringUtil.setTypeFaceBold(tvName,context);
            }

            public void setData(BaseSearchBean bean) {
                this.bean = bean;

                StringUtil.setMediaAndVIP(bean, ivPhoto, tvName, tvIntroduce, ivVip, tvAdd,null);

                List<String> imgList = bean.getCover();
                if (imgList != null && imgList.size() > 0) {
                    GlideUtil.showHkImage(imgList.get(0), ivIcon);
                }
                tvTitle.setText(bean.getTitle());
                StringUtil.setAttention(context, tvAdd, bean.followType);
            }

            @Override
            public void onClick(View v) {
                switch (v.getId()) {
                    case R.id.iv_photo:
                        if (bean.getAnonymous() != null && "1".equals(bean.getAnonymous())) {
                            return;
                        } else {
                            if (StringUtil.canJumpPersonal(bean)) {
                                TransitIntent.intentPersonalActivity(bean.isBlack,bean.getPgcId(), bean.getMediaId(), bean.getMediaType());
                            }
                        }
                        break;
                    case R.id.tv_add:
                        if (UserData.getUserInfo() != null) {
                            business.attention(bean.getMediaId(), bean.getPgcId(), bean.followType, bean.getMediaType(), -1,
                                    this);
                        } else {
                            TransitIntent.intentLoginActivity(context,null);
                        }
                        break;
                    case R.id.ll_card:
                        TransitIntent.intentVideoDetailActivity(bean.getId(),bean.getContentType());
                        break;
                }
            }

            @Override
            public void attention(int position, String type) {
                bean.followType = type;
                StringUtil.setAttention(context, tvAdd, bean.followType);
            }
        }
    }
}
