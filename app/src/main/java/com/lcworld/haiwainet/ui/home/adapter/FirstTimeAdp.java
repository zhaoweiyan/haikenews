package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.StickyExampleBean;
import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder2;
import com.lcworld.haiwainet.ui.home.view.FirstTimeDashLineView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

public class FirstTimeAdp extends BaseRecyclerViewAdapter<StickyExampleBean> {

    public static final int HAS_STICKY_VIEW = 2;
    public static final int NONE_STICKY_VIEW = 3;

    private Context mContext;
    private List<StickyExampleBean> stickyExampleModels;
    private List<String> studyRecordList;
    private TextView tvStickyHeader;
    private List<FirstTimeBean.DataBean> contentMaterialList;
    private MoreShareDialog moreShareDialog;

    public FirstTimeAdp(Context context, TextView tvStickyHeader) {
        super(context);
        this.mContext = context;
        this.tvStickyHeader = tvStickyHeader;
    }

    public void setData(List<StickyExampleBean> recyclerViewModels, List<String> studyRecordList, List<FirstTimeBean.DataBean> contentMaterialList) {
        this.stickyExampleModels = recyclerViewModels;
        this.studyRecordList = studyRecordList;
        this.contentMaterialList = contentMaterialList;
        notifyDataSetChanged();
    }

    @Override
    public int getItemCount() {
        return stickyExampleModels != null ? stickyExampleModels.size() : 0;
    }

    @Override
    public BaseViewHolder2 onCreateViewHolder(ViewGroup viewGroup, int viewType) {
        View view = LayoutInflater.from(mContext).inflate(R.layout.item_first_time,
                viewGroup, false);
        return new HolderContent(view);
    }

    @Override
    public void onBindViewHolder(BaseViewHolder2 holder, final int position) {
        final HolderContent viewHolder = (HolderContent) holder;
        StickyExampleBean stickyExampleModel = stickyExampleModels.get(position);
        FirstTimeBean.DataBean contentMaterialListBean = contentMaterialList.get(position);
        String date = DateUtil.getDate(System.currentTimeMillis());
        String year = DateUtil.getYear(System.currentTimeMillis());
        String monthAndDay = DateUtil.getMonthAndDay(System.currentTimeMillis());
        if (position == 0) {
            viewHolder.tvStickyHeader.setVisibility(View.VISIBLE);
            viewHolder.viewTop.setVisibility(View.INVISIBLE);
//            if (stickyExampleModel.sticky.equals(monthAndDay) && stickyExampleModel.month.equals(monthAndDay)) {
//                viewHolder.tvStickyHeader.setText("今天");
//                tvStickyHeader.setText("今天");
//            } else {
            viewHolder.tvTime.setText(studyRecordList.get(position));
            viewHolder.tvStickyHeader.setText(stickyExampleModel.sticky + stickyExampleModel.weekDay);
            tvStickyHeader.setText(stickyExampleModel.sticky + stickyExampleModel.weekDay);
//            }
            viewHolder.itemView.setTag(HAS_STICKY_VIEW);
        } else {
            viewHolder.viewTop.setVisibility(View.VISIBLE);
            if (stickyExampleModel.sticky.equals(monthAndDay) && stickyExampleModel.month.equals(monthAndDay)) {
                viewHolder.tvStickyHeader.setVisibility(View.GONE);
            } else if (!TextUtils.equals(stickyExampleModel.sticky, stickyExampleModels.get(position - 1).sticky)) {
                viewHolder.tvStickyHeader.setVisibility(View.GONE);
                viewHolder.tvStickyHeader.setText(stickyExampleModel.sticky + stickyExampleModel.weekDay);
                viewHolder.itemView.setTag(HAS_STICKY_VIEW);
                viewHolder.tvTime.setText(stickyExampleModel.sticky + studyRecordList.get(position));
            } else {
//                if (!TextUtils.equals(stickyExampleModel.month, stickyExampleModels.get(position - 1).month)) {
//                } else {
//                }
                viewHolder.tvStickyHeader.setVisibility(View.GONE);
                viewHolder.itemView.setTag(NONE_STICKY_VIEW);
                viewHolder.tvTime.setText(studyRecordList.get(position));
            }
        }

//        if (stickyExampleModel.sticky.equals(monthAndDay) && stickyExampleModel.month.equals(monthAndDay)) {
//            viewHolder.itemView.setContentDescription("今天");
//        } else {
        viewHolder.itemView.setContentDescription(stickyExampleModel.sticky + stickyExampleModel.weekDay);
//        }
        viewHolder.tvFirstTimeTitle.setText(contentMaterialListBean.getTitle());
        viewHolder.tvFirstTimeContent.setText(contentMaterialListBean.getContent());
        setLisnter(viewHolder, contentMaterialListBean);

    }

    private void setLisnter(HolderContent viewHolder, FirstTimeBean.DataBean contentMaterialListBean) {
        viewHolder.tvLookDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jumpDetail(contentMaterialListBean);

            }
        });
        viewHolder.tvFirstTimeTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jumpDetail(contentMaterialListBean);

            }
        });
        viewHolder.tvFirstTimeContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                jumpDetail(contentMaterialListBean);

            }
        });
        viewHolder.imgShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showMoreDialog(contentMaterialListBean, true);
            }
        });
    }

    private void jumpDetail(FirstTimeBean.DataBean contentMaterialListBean) {
        if (contentMaterialListBean == null || contentMaterialListBean.getContentType() == null) {
            return;
        }
        TransitIntent.intentDetailsActivity(contentMaterialListBean.getContentType(), contentMaterialListBean.getContentCode(), contentMaterialListBean);
    }


    public class HolderContent extends BaseViewHolder2 {
        @BindView(R.id.tv_sticky_header)
        TextView tvStickyHeader;
        @BindView(R.id.ll_sticky_header)
        LinearLayout llStickyHeader;
        @BindView(R.id.view_top)
        FirstTimeDashLineView viewTop;
        @BindView(R.id.img)
        ImageView img;
        @BindView(R.id.tv_time)
        TextView tvTime;
        @BindView(R.id.tv_first_time_title)
        TextView tvFirstTimeTitle;
        @BindView(R.id.tv_first_time_content)
        TextView tvFirstTimeContent;
        @BindView(R.id.tv_look_details)
        TextView tvLookDetails;
        @BindView(R.id.img_share)
        ImageView imgShare;

        public HolderContent(View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }
    }

    protected void showMoreDialog(FirstTimeBean.DataBean dataBean, boolean onlyTop) {
        if (dataBean == null) {
            return;
        }
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(mContext);
        }
        List<String> mShareList = new ArrayList<>();
        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(onlyTop);
        BaseSearchBean baseSearchBean = new BaseSearchBean();
        baseSearchBean.setId(dataBean.getContentCode());
        baseSearchBean.setTitle(dataBean.getTitle());
        List<String> cover = new ArrayList<>();
        cover.add(dataBean.getMaterial_Url());
        baseSearchBean.setCover(cover);
        baseSearchBean.setSummary(dataBean.getContent());
        baseSearchBean.setContentType(dataBean.getContentType());
        baseSearchBean.setShareUrl(dataBean.getLinkUrl());
        baseSearchBean.isShareContent(true);
        moreShareDialog.setShareContent(baseSearchBean, null);
        moreShareDialog.show();
    }
}
