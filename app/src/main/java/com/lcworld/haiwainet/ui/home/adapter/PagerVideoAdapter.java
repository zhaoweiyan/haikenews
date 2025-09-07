package com.lcworld.haiwainet.ui.home.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.ui.home.holder.PagerVideoHolder;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class PagerVideoAdapter extends RecyclerView.Adapter<PagerVideoHolder> {
    private List<BaseSearchBean> homeVideoBeanList;
    private AppCompatActivity mActivty;

    public PagerVideoAdapter(AppCompatActivity mActivty, List<BaseSearchBean> homeVideoBeanList) {
        this.mActivty = mActivty;
        this.homeVideoBeanList = homeVideoBeanList;
    }

    @NonNull
    @Override
    public PagerVideoHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (mActivty != null) {
            return new PagerVideoHolder(LayoutInflater.from(mActivty).inflate(R.layout.item_tik_tok, viewGroup, false),mActivty);
        }
        return null;
    }

    @Override
    public void onBindViewHolder(@NonNull PagerVideoHolder viewHolder, int position, @NonNull List<Object> payloads) {
        super.onBindViewHolder(viewHolder, position, payloads);
        if (payloads.isEmpty()) {
            super.onBindViewHolder(viewHolder, position, payloads);
        } else {
            viewHolder.setData(payloads);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull PagerVideoHolder viewHolder, int position) {
        viewHolder.setData(homeVideoBeanList.get(position), position);
    }

    @Override
    public int getItemCount() {
        return homeVideoBeanList.size();
    }



}
