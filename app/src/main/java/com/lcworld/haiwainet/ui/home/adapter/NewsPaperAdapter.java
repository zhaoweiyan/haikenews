package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.activity.NewsPaperActivity;
import com.lcworld.haiwainet.ui.home.activity.NewsPaperListActivity;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;

import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class NewsPaperAdapter extends RecyclerView.Adapter<NewsPaperAdapter.NewsPaperHolder> {

    private Context mContext;
    List<LayoutBean> mList = new ArrayList<>();
    private Bitmap mBitmap;

    public NewsPaperAdapter(Context context) {
        this.mContext = context;
    }

    @NonNull
    @NotNull
    @Override
    public NewsPaperHolder onCreateViewHolder(@NonNull @NotNull ViewGroup parent, int viewType) {
        return new NewsPaperHolder(LayoutInflater.from(mContext).inflate(R.layout.item_news_paper, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull @NotNull NewsPaperHolder holder, int position) {
        if (mList != null && mList.size() > 0) {
            int measureHeight = AppUtils.getMeasureHeight(holder.ivPager);
            LayoutBean layoutBean = mList.get(position);
            LogUtils.d("measureHeight=1=="+measureHeight);
            /**
             * 宽高比0.68
             */
//            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) holder.ivPager.getLayoutParams();
//            params.width = ScreenUtil.dip2px(mContext, (float) (measureHeight*0.68));
//            holder.ivPager.setLayoutParams(params);
//            LogUtils.d("width=="+ScreenUtil.dip2px(mContext, (float) (measureHeight*0.68)));

            GlideUtil.showPaperImage(layoutBean.getPagePic(), holder.ivPager);
            StringUtil.setTypeFaceBold(holder.tvName, mContext);

            if (layoutBean.getItems() != null && layoutBean.getItems().size() > 0 && layoutBean.getItems().get(0).getPaperName() != null) {
                String paperName = layoutBean.getItems().get(0).getPaperName();
                if ("rmrbhwb".equals(paperName)) {
                    holder.tvName.setText("人民日报海外版");
                    holder.ivLogo.setImageResource(R.mipmap.rmhwpaper_logo);
                    holder.linPaper.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            startActivity(true);
                        }
                    });
                }
                if ("rmrb".equals(paperName)) {
                    holder.tvName.setText("人民日报");
                    holder.ivLogo.setImageResource(R.mipmap.rmpaper_logo);
                    holder.linPaper.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            startActivity(false);
                        }
                    });
                }
            }

        }
    }

    private void startActivity(boolean isHw) {
        if (mContext instanceof NewsPaperActivity) {
            ActivitiesAdd.addActivity((NewsPaperActivity) mContext);
        }
        Intent intent = new Intent(mContext, NewsPaperListActivity.class);
        intent.putExtra("isHw", isHw);
        mContext.startActivity(intent);
        EventBus.getDefault().postSticky(new MessageEvent(MessageEvent.Bitmap_SUCC, mBitmap));
    }

    @Override
    public int getItemCount() {
        return mList == null ? 0 : mList.size();
    }

    public void setData(List<LayoutBean> mList) {
        this.mList = mList;
        notifyDataSetChanged();
    }

    public void setBitmap(Bitmap bitmap) {
        this.mBitmap = bitmap;
    }

    protected class NewsPaperHolder extends RecyclerView.ViewHolder {
        private View itemview;
        private RoundAngleImageView ivPager;
        private TextView tvName;
        private ImageView ivLogo;
        private LinearLayout linPaper;

        public NewsPaperHolder(View itemView) {
            super(itemView);
            this.itemview = itemView;
            linPaper = itemView.findViewById(R.id.lin_paper);
            ivPager = itemView.findViewById(R.id.iv_pager);
            tvName = itemView.findViewById(R.id.tv_name);
            ivLogo = itemView.findViewById(R.id.iv_logo);
        }
    }


}
