package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.widget.BoldTextView;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;

import java.util.ArrayList;
import java.util.List;

public class NewsSplashItemAdapter extends RecyclerView.Adapter<NewsSplashItemAdapter.ItemSplashHolder> {

    private final Boolean isCommentDialog;
    private Context mContext;
    List<NewsFlashBean> mList = new ArrayList<>();
    private IAdapterListener iAdapterListener;

    public NewsSplashItemAdapter(Context mContext, List<NewsFlashBean> list, Boolean isCommentDialog) {
        this.mContext = mContext;
        this.mList = list;
        this.isCommentDialog = isCommentDialog;
    }

    @NonNull
    @Override
    public ItemSplashHolder onCreateViewHolder(@NonNull ViewGroup parent, int i) {
        if (isCommentDialog) {
            return new ItemSplashHolder(LayoutInflater.from(mContext).inflate(R.layout.item_flash_comment, parent, false));
        } else {
            return new ItemSplashHolder(LayoutInflater.from(mContext).inflate(R.layout.item_flash, parent, false));
        }

    }


    @Override
    public void onBindViewHolder(@NonNull ItemSplashHolder viewHolder, int position) {
        if (mList == null || mList.isEmpty()) {
            return;
        }
        if (mList.get(position) != null) {
            RecyclerView.LayoutParams layoutParams =(RecyclerView.LayoutParams) viewHolder.linRoot.getLayoutParams();
            if(isCommentDialog&&position==0){
                layoutParams.leftMargin= ScreenUtil.dip2px(mContext,12);
            }else{
                layoutParams.leftMargin=0;
            }
            viewHolder.linRoot.setLayoutParams(layoutParams);
            NewsFlashBean flashBean = mList.get(position);
            viewHolder.tvSplash.setmTextboldwidth(0);
            viewHolder.tvSplash.setText(flashBean.getContent());
            viewHolder.tvSplash.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    iAdapterListener.onClick(flashBean, 0);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return mList != null && mList.size() > 0 ? mList.size() : 0;
    }

    public void setData(List<NewsFlashBean> mData) {
        this.mList = mData;
        notifyDataSetChanged();
    }


    public class ItemSplashHolder extends RecyclerView.ViewHolder {
        BoldTextView tvSplash;
        LinearLayout linRoot;

        public ItemSplashHolder(View view) {
            super(view);
            tvSplash = view.findViewById(R.id.tv_splash);
            linRoot = view.findViewById(R.id.lin_root);
        }
    }

    public void setOnItemClick(IAdapterListener iAdapterListener) {
        this.iAdapterListener = iAdapterListener;
    }
}
