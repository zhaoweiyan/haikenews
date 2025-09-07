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
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.adapter.SearchNewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;

public class Img1Holder extends BaseViewHolder {

    public int lineCount = 2;
    public ImageView ivMessage;
    public ViewGroup rootView;
    public View line;
    public TextView tvTitle;
    public TextView tvOrigin;
    public ImageView ivIcon;
    public ImageView ivMore;
    public View space;
    public TextView tvspecialname;
    public CheckBox cbEdit;
    public TextView tvNear;
    public TextView tvJust;
    public LinearLayout rlLabel;
    public RelationRefreshHolder relationRefreshHolder;
    public LinearLayout llTopFunction;
    public LinearLayout llBottomFunction;
    private TextView tvImgCount;
    private TextView tvDate;
    private TextView tvOriginShade;
    private TextView tvVideoOrigin;
    private LinearLayout llCommon;
    private ImageView imageShade;
    private RelativeLayout rlVideoLable;
    private LinearLayout linUnvideoLable;
    private LinearLayout linsPlayLenght;
    private TextView tvPlayLenght;

    //底部view
    private RelativeLayout rlVideoLableCopyWidth;
    private RelativeLayout rlVideoLableCopy;
    private LinearLayout linUnvideoLableCopy;
    private LinearLayout rlLabelCopy;
    private ImageView ivMessageCopy;
    private TextView tvNearCopy;
    private TextView tvOriginCopy;
    private TextView tvJustCopy;
    private TextView tvDateCopy;
    private TextView tvVideoOriginCopy;
    private ImageView ivMoreCopy;
    private ImageView imageShadeCopy;
    private TextView tvOriginShadeCopy;
    public ConstraintLayout layout;

    private Context context;
    private BaseViewAdapter adapter;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;

    public Img1Holder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.ivMessage = rootView.findViewById(R.id.iv_Message);
        this.line = rootView.findViewById(R.id.line);
        this.space = rootView.findViewById(R.id.spacing);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.tvOrigin = rootView.findViewById(R.id.tv_origin);
        this.ivIcon = rootView.findViewById(R.id.iv_icon);
        this.ivMore = rootView.findViewById(R.id.iv_more);
        this.tvspecialname = rootView.findViewById(R.id.tv_specialname);
        this.layout = rootView.findViewById(R.id.layout);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        this.tvNear = rootView.findViewById(R.id.tv_near);
        this.tvJust = rootView.findViewById(R.id.tv_just);
        this.tvDate = rootView.findViewById(R.id.tv_date);
        this.rlVideoLable = rootView.findViewById(R.id.rl_video_lable);
        this.linUnvideoLable = rootView.findViewById(R.id.lin_unvideo_lable);
        this.tvVideoOrigin = rootView.findViewById(R.id.tv_video_origin);
        this.tvOriginShade = rootView.findViewById(R.id.tv_origin_shade);
        this.imageShade = rootView.findViewById(R.id.image_shade);
        this.rlLabel = rootView.findViewById(R.id.rl_label);
        this.llTopFunction = rootView.findViewById(R.id.ll_top_function);
        this.llBottomFunction = rootView.findViewById(R.id.ll_bottom_function);
        this.tvImgCount = rootView.findViewById(R.id.tv_img_count);
        this.llCommon = rootView.findViewById(R.id.ll_common);
        //底部来源view
        this.rlVideoLableCopyWidth = rootView.findViewById(R.id.rl_video_lable_copy_width);
        this.rlVideoLableCopy = rootView.findViewById(R.id.rl_video_lable_copy);
        this.linUnvideoLableCopy = rootView.findViewById(R.id.lin_unvideo_lable_copy);
        this.tvDateCopy = rootView.findViewById(R.id.tv_date_copy);
        this.rlLabelCopy = rootView.findViewById(R.id.rl_label_copy);
        this.ivMessageCopy = rootView.findViewById(R.id.iv_Message_copy);
        this.tvNearCopy = rootView.findViewById(R.id.tv_near_copy);
        this.tvJustCopy = rootView.findViewById(R.id.tv_just_copy);
        this.tvVideoOriginCopy = rootView.findViewById(R.id.tv_video_origin_copy);
        this.tvOriginCopy = rootView.findViewById(R.id.tv_origin_copy);
        this.ivMoreCopy = rootView.findViewById(R.id.iv_more_copy);
        this.imageShadeCopy = rootView.findViewById(R.id.image_shade_copy);
        this.tvOriginShadeCopy = rootView.findViewById(R.id.tv_origin_shade_copy);

        this.linsPlayLenght = rootView.findViewById(R.id.lins_play_lenght);
        this.tvPlayLenght = rootView.findViewById(R.id.tv_play_lenght);
        relationRefreshHolder = new RelationRefreshHolder(rootView.findViewById(R.id.cl_relation), context);

        rootView.setOnClickListener(v -> adapter.intoDetailPage(newsInfo, tvTitle, position));
        ContentServiceBusiness business = adapter.getBusiness();
        ivMore.setOnClickListener(v -> business.shield(newsInfo.getId(), newsInfo.getContentType(), position, adapter::remove));
        ivMoreCopy.setOnClickListener(v -> business.shield(newsInfo.getId(), newsInfo.getContentType(), position, adapter::remove));
        if (adapter.getShowTopAndBottom()) {
            llTopFunction.setVisibility(View.VISIBLE);
            llBottomFunction.setVisibility(View.VISIBLE);
            rlLabel.setVisibility(View.GONE);
            rlLabelCopy.setVisibility(View.GONE);
            topAndBottomFunctionBusiness = new TopAndBottomFunctionBusiness(context, llTopFunction, llBottomFunction, adapter);
            topAndBottomFunctionBusiness.setLikeAnimationListener(() -> {
                adapter.setBigLikeAnimation(rootView);
            });
        }
        cbEdit.setOnClickListener(v -> {
            if (adapter.getOnCheckedListener() != null) {
                newsInfo.setChecked(!newsInfo.isChecked());
                adapter.getOnCheckedListener().onChecked(newsInfo.isChecked(), position);
            }
        });

        int imageWidth = (AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 42)) / 3;
        int imageHeight = imageWidth * 3 / 4;
        FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) ivIcon.getLayoutParams();
        params.width = imageWidth;
        params.height = imageHeight;
        ivIcon.setLayoutParams(params);
    }

    public Img1Holder(View itemView) {
        this(itemView, null, null);
    }

    private BaseSearchBean newsInfo;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            newsInfo = (BaseSearchBean) content;
        }
        if (newsInfo == null) {
            return;
        }
        this.position = position;
        adapter.setImgCount(tvImgCount, newsInfo);
        adapter.setVideoLenght(linsPlayLenght, tvPlayLenght, newsInfo);
        adapter.setDivide(position, line, space, layout, this);
        if (adapter instanceof SearchNewsInfoAdapter && Constants.TYPE_VIDEO.equals(StringUtil.setStrText(newsInfo.getContentType()))) {
            SearchNewsInfoAdapter searchNewsInfoAdapter = (SearchNewsInfoAdapter) adapter;
            searchNewsInfoAdapter.setOriginAndDate(newsInfo, tvDate, tvVideoOrigin, tvOriginShade, tvDateCopy, tvVideoOriginCopy, tvOriginShadeCopy);
            int lableWidth = (AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 42)) * 2 / 3 - DensityUtils.dip2px(context, 12 + 8);
            int dateWidth = AppUtils.getMeasureWidth(tvDate);
            int justWidth = AppUtils.getMeasureWidth(tvVideoOrigin);

            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) rlVideoLableCopyWidth.getLayoutParams();
            params.width = lableWidth + DensityUtils.dip2px(context, 12);
            rlVideoLableCopyWidth.setLayoutParams(params);
            if ((dateWidth + justWidth) > lableWidth) {
                imageShade.setVisibility(View.VISIBLE);
                imageShadeCopy.setVisibility(View.VISIBLE);
            } else {
                imageShade.setVisibility(View.GONE);
                imageShadeCopy.setVisibility(View.GONE);
            }
            rlVideoLable.setVisibility(View.VISIBLE);
            linUnvideoLable.setVisibility(View.GONE);
            rlVideoLableCopy.setVisibility(View.VISIBLE);
            linUnvideoLableCopy.setVisibility(View.GONE);
        } else {
            //推荐频道处设置的样式
            if (adapter instanceof RecommendAdapter) {
                RecommendAdapter recommendAdapter = (RecommendAdapter) adapter;
                recommendAdapter.setNearAndJust(newsInfo, tvNear, tvJust);
                recommendAdapter.setNearAndJust(newsInfo, tvNearCopy, tvJustCopy);
                recommendAdapter.setLabel(newsInfo.getShowType(), ivMessage, newsInfo);
                recommendAdapter.setLabel(newsInfo.getShowType(), ivMessageCopy, newsInfo);
                recommendAdapter.setRelationRefresh(relationRefreshHolder, newsInfo);
            }
            imageShade.setVisibility(View.GONE);
            imageShadeCopy.setVisibility(View.GONE);
            rlVideoLable.setVisibility(View.GONE);
            linUnvideoLable.setVisibility(View.VISIBLE);
            rlVideoLableCopy.setVisibility(View.GONE);
            linUnvideoLableCopy.setVisibility(View.VISIBLE);
        }


        if (newsInfo != null) {
            if (newsInfo.isWatch()) {
                tvTitle.setTextColor(context.getResources().getColor(R.color.text_color_v1));
            } else {
                tvTitle.setTextColor(context.getResources().getColor(R.color.font_norm_black));
            }
            StringUtil.setTitleSizeAndMargin(context, tvTitle, adapter, false);

            String title = newsInfo.getTitle();
            if (title.lastIndexOf("\n") == title.length() - 1) {
                title = title.substring(0, title.length() - 1);
            }
            adapter.setSearchTextLight(tvTitle, title);

            int titleWidth = ScreenUtil.getScreenWidth(context) - ScreenUtil.dip2px(context, 16 * 2 + 12) - ivIcon.getLayoutParams().width;
            if (TextViewLinesUtil.getTextViewLines(tvTitle, titleWidth) > 2) {
                if (lineCount != 3) {
                    if (adapter.getShowTopAndBottom()) {
                        rlLabelCopy.setVisibility(View.GONE);
                    } else {
                        rlLabelCopy.setVisibility(View.VISIBLE);
                    }
                    rlLabel.setVisibility(View.GONE);
                    lineCount = 3;
                }
            } else {
                if (lineCount != 2) {
                    rlLabelCopy.setVisibility(View.GONE);
                    if (adapter.getShowTopAndBottom()) {
                        rlLabel.setVisibility(View.GONE);
                    } else {
                        rlLabel.setVisibility(View.VISIBLE);
                    }
                    lineCount = 2;
                }
            }

            if (rlLabel.getVisibility() == View.GONE && rlLabelCopy.getVisibility() == View.GONE) {
                llCommon.setPadding(llCommon.getPaddingLeft(), llCommon.getPaddingTop(), llCommon.getPaddingRight(), 0);
            } else if (rlLabel.getVisibility() == View.VISIBLE) {
                llCommon.setPadding(llCommon.getPaddingLeft(), llCommon.getPaddingTop(), llCommon.getPaddingRight(), ScreenUtil.dip2px(context, 12));
            } else if (rlLabelCopy.getVisibility() == View.VISIBLE) {
                llCommon.setPadding(llCommon.getPaddingLeft(), llCommon.getPaddingTop(), llCommon.getPaddingRight(), ScreenUtil.dip2px(context, 12));
            }
            if (newsInfo.getCover() != null && newsInfo.getCover().size() > 0) {
                GlideUtil.showImage(newsInfo.getCover().get(0), ivIcon);
            }
            if (topAndBottomFunctionBusiness != null) {
                topAndBottomFunctionBusiness.setData(newsInfo, position);
            }
            adapter.setSpecialStyle(tvspecialname, newsInfo, position, false);
            adapter.setMedia(newsInfo, position);
            if (!Constants.TYPE_VIDEO.equals(StringUtil.setStrText(newsInfo.getContentType()))) {
                adapter.setOrigin(tvNear, tvJust, tvOrigin, newsInfo);
                adapter.setOrigin(tvNearCopy, tvJustCopy, tvOriginCopy, newsInfo);
            }
        }
        if (adapter.isShowCheckBox()) {
            cbEdit.setVisibility(View.VISIBLE);
            cbEdit.setChecked(newsInfo.isChecked());
        } else {
            cbEdit.setVisibility(View.GONE);
        }

    }

    @Override
    public void setData(List<Object> payloads) {
        if (topAndBottomFunctionBusiness != null) {
            topAndBottomFunctionBusiness.setData(payloads);
        }
    }
}
