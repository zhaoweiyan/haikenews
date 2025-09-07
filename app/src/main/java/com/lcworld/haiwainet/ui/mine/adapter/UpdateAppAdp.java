package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.databinding.ItemConsulSafetyReminderBinding;
import com.lcworld.haiwainet.databinding.ItemUpdateAppBinding;
import com.lcworld.haiwainet.ui.home.adapter.BaseRecyclerViewAdapter;
import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder2;

import java.util.List;

public class UpdateAppAdp extends BaseRecyclerViewAdapter<String> {


    private Context mContext;
    private List<String> mList;

    public UpdateAppAdp(Context context, List<String> list) {
        super(context);
        this.mContext = context;
        this.mList = list;
    }


    @Override
    public int getItemCount() {
        return mList != null ? mList.size() : 0;
    }

    @Override
    public BaseViewHolder2 onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(mContext), R.layout.item_update_app, viewGroup, false);
        return new HolderContent(binding.getRoot());
    }

    @Override
    public void onBindViewHolder(BaseViewHolder2 holder, final int position) {
        ItemUpdateAppBinding binding = DataBindingUtil.getBinding(holder.itemView);
        binding.tvContent.setText(mList.get(position));
    }


    public class HolderContent extends BaseViewHolder2 {

        public HolderContent(View itemView) {
            super(itemView);
        }
    }

}
