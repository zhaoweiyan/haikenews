package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.adapter.ConsulSafetyReminderAdp;
import com.lcworld.haiwainet.ui.home.bean.SecurityReminderBean;
import com.lcworld.haiwainet.ui.home.bean.TemplateTypeBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

public class ConsulSafetyReminderHolder extends BaseViewHolder {
    private RecyclerView rv_consul_safety_reminder;
    private TextView tv_more;
    private Context mContext;
    private ConsulSafetyReminderAdp adp;
    private List<SecurityReminderBean.DataBean> list = new ArrayList<>();

    public ConsulSafetyReminderHolder(View itemView, Context context) {
        super(itemView);
        this.mContext = context;
        adp = new ConsulSafetyReminderAdp(context, list);
        this.rv_consul_safety_reminder = itemView.findViewById(R.id.rv_consul_safety_reminder);
        this.tv_more = itemView.findViewById(R.id.tv_more);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(mContext);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rv_consul_safety_reminder.setLayoutManager(linearLayoutManager);
    }

    @Override
    public void setData(WrapContent content, int position) {
        BaseSearchBean bean = null;
        if (content instanceof BaseSearchBean) {
            bean = (BaseSearchBean) content;
            List<SecurityReminderBean.DataBean> securityReminderlData = bean.getSecurityReminderlData();
            if (securityReminderlData != null && securityReminderlData.size() > 0) {
                adp.setDataList(securityReminderlData);
            }
        }
        tv_more.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                BaseSearchBean bean = null;
                if (content instanceof BaseSearchBean) {
                    bean = (BaseSearchBean) content;
                }
                Bundle bundle = new Bundle();
                if (bean!=null) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(bean.getTixingUrl()));
                    bundle.putString("title", StringUtil.setStrText(bean.getTitle()));
                    bundle.putString("describe", StringUtil.setStrText(bean.getSummary()));
                    TransitIntent.getInstance().intentConsulWebViewActivity(bundle);
                }
            }
        });
        rv_consul_safety_reminder.setAdapter(adp);
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
