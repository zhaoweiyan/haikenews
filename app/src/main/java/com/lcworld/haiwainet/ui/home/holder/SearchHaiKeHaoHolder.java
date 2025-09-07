package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.mediainfoview.AttMediaInfoView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.SearchNewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class SearchHaiKeHaoHolder extends BaseViewHolder {
    public int lineCount = 2;
    public ViewGroup rootView;
    private LinearLayout linMore;
    private TextView tvSearchStr;
    private AttMediaInfoView attMediainfo;

    private Context context;
    private BaseViewAdapter adapter;

    public SearchHaiKeHaoHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.linMore = rootView.findViewById(R.id.lin_more);
        this.tvSearchStr = rootView.findViewById(R.id.tv_search_str);
        this.attMediainfo = rootView.findViewById(R.id.att_mediainfo);


        linMore.setOnClickListener(v -> {
            if (adapter.getOnSearchHaikeListener() != null) {
                adapter.getOnSearchHaikeListener().onSearchHaike();
            }
        });

    }

    @Override
    public void setData(WrapContent content, int position) {
        if (content != null) {
            BaseSearchBean baseSearchBean = (BaseSearchBean) content;
            SearchHaikeHaoBean searchHaikeHaoBean = baseSearchBean.getSearchHaikeHaoBean();
            if (searchHaikeHaoBean != null) {
                attMediainfo.setKeyWord(adapter.getSearchText(), position, "用户");
                attMediainfo.setSearchBusiness(adapter.getBusiness(), (SearchNewsInfoAdapter) adapter);
                attMediainfo.setAtt(searchHaikeHaoBean, adapter.getSearchText());
                tvSearchStr.setText(adapter.getSearchText());
            }
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
