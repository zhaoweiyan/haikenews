package com.luck.picture.lib.widget.bottomsheetbehavior;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.luck.picture.lib.R;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.tools.ScreenUtils;
import com.bumptech.glide.request.RequestOptions;

import java.util.List;

public class GalleryAdp extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements View.OnClickListener {

    private final LayoutInflater inflater;
    private List<LocalMedia> mList;
    private Context mContext;
    private boolean isPictureSelected;
    private int selectPosition = -1;
    private int defaultSize;
    private int selectSize;
    private int leftSpace;
    private int rightSpace;

    public GalleryAdp(Context context, LayoutInflater inflater) {
        this.mContext = context;
        this.inflater = inflater;
        defaultSize = ScreenUtils.dip2px(context, 56);
        selectSize = ScreenUtils.dip2px(context, 50);
        leftSpace = ScreenUtils.dip2px(context, 6);
        rightSpace = ScreenUtils.dip2px(context, 16);
    }

    public void setData(List<LocalMedia> list) {
        this.mList = list;
        notifyDataSetChanged();
    }

    public void setSelectPosition(int position) {
        this.selectPosition = position;
        notifyDataSetChanged();
    }

    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_gallery_layout, parent, false);
        return new GalleryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int position) {
        GalleryViewHolder holder = null;
        if (viewHolder instanceof GalleryViewHolder) {
            holder = (GalleryViewHolder) viewHolder;
        }
        if (holder == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        if (position == 0) {
            layoutParams.setMargins(rightSpace, 0, leftSpace, 0);
            holder.rel_picture.setLayoutParams(layoutParams);
        } else if (position == mList.size() - 1) {
            layoutParams.setMargins(leftSpace, 0, rightSpace, 0);
            holder.rel_picture.setLayoutParams(layoutParams);
        } else {
            layoutParams.setMargins(leftSpace, 0, leftSpace, 0);
            holder.rel_picture.setLayoutParams(layoutParams);
        }
        if (selectPosition == position) {
            holder.tv_picture_selected.setVisibility(View.VISIBLE);
            Glide.with(mContext)
                    .load(mList.get(position).getPath())
                    .apply(new RequestOptions().override(selectSize, selectSize))
                    .into(holder.riv_gallery);
        } else {
            holder.tv_picture_selected.setVisibility(View.GONE);
            Glide.with(mContext)
                    .load(mList.get(position).getPath())
                    .apply(new RequestOptions().override(defaultSize, defaultSize))
                    .into(holder.riv_gallery);
        }
        holder.itemView.setTag(position);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (itemListener != null) {
                    itemListener.onItem(mList.get(position), position);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    @Override
    public void onClick(View v) {
        int position = (int) v.getTag();

    }


    public static class GalleryViewHolder extends RecyclerView.ViewHolder {
        RoundAngleImageView riv_gallery;
        TextView tv_picture_selected;
        RelativeLayout rel_picture;

        GalleryViewHolder(View itemView) {
            super(itemView);
            riv_gallery = itemView.findViewById(R.id.riv_gallery);
            tv_picture_selected = itemView.findViewById(R.id.tv_picture_selected);
            rel_picture = itemView.findViewById(R.id.rel_picture);
        }
    }

    private OnItemListener itemListener;

    public interface OnItemListener {
        void onItem(LocalMedia media, int position);

    }

    public void setOnItemListener(OnItemListener listener) {
        this.itemListener = listener;
    }
}
