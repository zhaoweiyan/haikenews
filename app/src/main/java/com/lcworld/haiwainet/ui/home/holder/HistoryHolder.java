package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;

import java.util.List;

public class HistoryHolder extends BaseViewHolder {
    public View rootView;

    public HistoryHolder(View itemView, Context mContext, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = itemView;
       TextView tv_divider = itemView.findViewById(R.id.tv_divider);
        StringUtil.setTypeFaceBold(tv_divider,mContext);
        rootView.setOnClickListener(v -> {
            if (adapter instanceof RecommendAdapter) {
                ((RecommendAdapter) adapter).historyRefresh();
            }
        });
    }

    @Override
    public void setData(WrapContent content, int position) {

    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
