package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.widget.BoldTextView;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;

import java.util.ArrayList;
import java.util.List;

public class SplashItemAdapter extends RecyclerView.Adapter<SplashItemAdapter.ItemSplashHolder> {

    private Context mContext;
    List<FlashBean> mList = new ArrayList<>();
    private IAdapterListener iAdapterListener;

    public SplashItemAdapter(Context mContext, List<FlashBean> list) {
        this.mContext = mContext;
        this.mList = list;
    }

    @NonNull
    @Override
    public ItemSplashHolder onCreateViewHolder(@NonNull ViewGroup parent, int i) {
        return new ItemSplashHolder(LayoutInflater.from(mContext).inflate(R.layout.item_flash, parent, false));
    }


    @Override
    public void onBindViewHolder(@NonNull ItemSplashHolder viewHolder, int position) {
        if (mList == null) {
            return;
        }
        if (mList.get(position) != null) {
            int dp16 = DensityUtils.dip2px(mContext, 16);
            if (position == 0) {
                viewHolder.tvSplash.setPadding(0, dp16, 0, 0);
            } else {
                viewHolder.tvSplash.setPadding(0, 0, 0, 0);
            }

            FlashBean flashBean = mList.get(position);
            viewHolder.tvSplash.setmTextboldwidth(0);
            viewHolder.tvSplash.setText(flashBean.getFlashCommentContent());
            viewHolder.tvSplash.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    iAdapterListener.onClick(flashBean,0);
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    public void setData(List<FlashBean> mData) {
        this.mList = mData;
        notifyDataSetChanged();
    }


    public class ItemSplashHolder extends RecyclerView.ViewHolder {
        BoldTextView tvSplash;

        public ItemSplashHolder(View view) {
            super(view);
            tvSplash = view.findViewById(R.id.tv_splash);
        }
    }

    public void setOnItemClick(IAdapterListener iAdapterListener) {
        this.iAdapterListener = iAdapterListener;
    }
}
