package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TextViewLinesUtil;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.HorBaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.adapter.SearchNewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class HorImg1Holder extends BaseViewHolder {

    public int lineCount = 2;
    public ImageView horImage;
    public ViewGroup rootView;
    public TextView horTitle;
    public ImageView horImageStart;
    public TextView horSpecialTag;
    public LinearLayout linBottom;


    private Context context;
    private HorBaseViewAdapter adapter;

    public HorImg1Holder(View itemView, Context context, HorBaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.horImage = rootView.findViewById(R.id.hor_image);
        this.horTitle = rootView.findViewById(R.id.hor_title);
        this.horImageStart = rootView.findViewById(R.id.hor_image_start);
        this.horSpecialTag = rootView.findViewById(R.id.hor_special_tag);
        this.linBottom = rootView.findViewById(R.id.lin_bottom);
        rootView.setOnClickListener(v -> intoDetailPage(context, newsInfo,null));
    }


    private AdBean newsInfo;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof AdBean) {
            newsInfo = (AdBean) content;
        }
        if (newsInfo == null) {
            return;
        }
        this.position = position;
        if (newsInfo != null) {
            String title = StringUtil.setStrText(newsInfo.getTitle());
            adapter.setSearchTextLight(horTitle, title);
            GlideUtil.showImage(newsInfo.getHorizontal(), horImage);
            if(StringUtil.isNotNull(newsInfo.getTitle())){
                linBottom.setBackground(context.getResources().getDrawable(R.drawable.bg_hor_title));
            }else {
                linBottom.setBackground(context.getResources().getDrawable(R.color.transparent));
            }
        }


    }

    @Override
    public void setData(List<Object> payloads) {

    }
}
