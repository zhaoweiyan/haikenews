package com.lcworld.haiwainet.ui.home.manager;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;

import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

public class VideoListDiffCallback extends DiffUtil.ItemCallback<BaseSearchBean>{

    @Override
    public boolean areItemsTheSame(@NonNull BaseSearchBean oldItem, @NonNull BaseSearchBean newItem) {
        return oldItem.getId() == newItem.getId();
    }

    @Override
    public boolean areContentsTheSame(@NonNull BaseSearchBean oldItem, @NonNull BaseSearchBean newItem) {
        return oldItem.equals(newItem);
    }
}
