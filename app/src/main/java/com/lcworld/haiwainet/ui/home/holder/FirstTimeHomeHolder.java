package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.TextSwitcherView;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class FirstTimeHomeHolder extends BaseViewHolder {

    private Context context;
    private TextSwitcherView switcher;
    private View flRoot;

    public FirstTimeHomeHolder(View itemView, Context context) {
        super(itemView);
        this.flRoot = itemView.findViewById(R.id.fl_root);
        this.switcher = itemView.findViewById(R.id.tv_switcher);
        this.context = context;
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) flRoot.getLayoutParams();
        layoutParams.height = 0;
        flRoot.setLayoutParams(layoutParams);
    }

    private boolean isShow;

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            BaseSearchBean bean = (BaseSearchBean) content;
            List<FirstTimeBean.DataBean> firstTime = bean.getFirstTime();
            if (firstTime != null && firstTime.size() > 0) {
                if (!isShow) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) flRoot.getLayoutParams();
                    layoutParams.height = RecyclerView.LayoutParams.WRAP_CONTENT;
                    flRoot.setLayoutParams(layoutParams);
                    isShow = true;
                }
                /**
                 * 20240511  第一时间不再有用 ，这个自定义控件让给推荐视频列表的直播用
                 */
                //switcher.setResources(firstTime);
            } else {
                if (isShow) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) flRoot.getLayoutParams();
                    layoutParams.height = 0;
                    flRoot.setLayoutParams(layoutParams);
                    isShow = false;
                }
            }
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
