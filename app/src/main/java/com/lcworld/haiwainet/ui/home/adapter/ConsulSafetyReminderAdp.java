package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.databinding.ItemAlertsBinding;
import com.lcworld.haiwainet.databinding.ItemConsulSafetyReminderBinding;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder2;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.List;

import butterknife.ButterKnife;

public class ConsulSafetyReminderAdp extends BaseRecyclerViewAdapter<String> {


    private Context mContext;
    private List<SecurityReminderBean.DataBean> mList;

    public ConsulSafetyReminderAdp(Context context, List<SecurityReminderBean.DataBean> list) {
        super(context);
        this.mContext = context;
        this.mList = list;
    }
    public void setDataList(List<SecurityReminderBean.DataBean> list) {
        this.mList = list;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return mList != null ? (mList.size() > 3 ? 3 : mList.size()) : 0;
    }

    @Override
    public BaseViewHolder2 onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        ViewDataBinding binding = DataBindingUtil.inflate(LayoutInflater.from(mContext), R.layout.item_consul_safety_reminder, viewGroup, false);
        return new HolderContent(binding.getRoot());
    }

    @Override
    public void onBindViewHolder(BaseViewHolder2 holder, int position) {
        ItemConsulSafetyReminderBinding binding = DataBindingUtil.getBinding(holder.itemView);
        SecurityReminderBean.DataBean dataBean = mList.get(position);
        binding.tvTitle.setText(dataBean.getTitle());
        binding.tvTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putString("id", dataBean.getId());
                TransitIntent.intentNewsDetailsActivity(bundle);
            }
        });
    }


    public class HolderContent extends BaseViewHolder2 {

        public HolderContent(View itemView) {
            super(itemView);
        }
    }

}
