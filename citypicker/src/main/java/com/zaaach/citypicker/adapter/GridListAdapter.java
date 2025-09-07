package com.zaaach.citypicker.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.zaaach.citypicker.R;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.view.AutoFitTextView;

import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/8 21:22
 */
public class GridListAdapter extends RecyclerView.Adapter<GridListAdapter.GridViewHolder> {
    public static final int SPAN_COUNT = 4;

    private Context mContext;
    private List<City> mData;
    private InnerListener mInnerListener;

    public GridListAdapter(Context context, List<City> data) {
        this.mContext = context;
        this.mData = data;
    }

    @Override
    public GridViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.cp_hot_item_layout, parent, false);
        return new GridViewHolder(view);
    }

    @Override
    public void onBindViewHolder(GridViewHolder holder, int position) {
        final int pos = holder.getAdapterPosition();
        final City data = mData.get(pos);
        if (data == null) return;
        holder.name.setText(data.getName());
        holder.name.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mInnerListener != null) {
                    mInnerListener.dismiss(pos, data);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return mData == null ? 0 : mData.size();
    }

    public static class GridViewHolder extends RecyclerView.ViewHolder {
        AutoFitTextView name;

        public GridViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.cp_hot_item_name);
        }
    }

    public void setInnerListener(InnerListener listener) {
        this.mInnerListener = listener;
    }
}
