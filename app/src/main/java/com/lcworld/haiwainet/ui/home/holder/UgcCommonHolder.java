package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.view.Gravity;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.ViewLargerImageUtil;
import com.lcworld.haiwainet.framework.widget.MyLinkedMovementMethod;
import com.lcworld.haiwainet.framework.widget.TextViewTouchListener;
import com.lcworld.haiwainet.framework.widget.video.BehavierView;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.circle.adapter.BaseAllCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.BaseCircleAdapter;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.activity.SmallVideoActivtiy;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.luck.picture.lib.tools.ScreenUtils;

import org.xml.sax.XMLReader;

import java.util.List;

public class UgcCommonHolder extends BaseViewHolder implements View.OnClickListener {
    public View rootView;
    public View line;
    public View spacing;
    public ImageView ivBaoliao;
    public ImageView ivSex;
    public TextView tvContent;
    public ImageView ivOne;
    public ImageView ivNewsImag;
    public TextView tvNewsTitle;
    public TextView tvDistance;
    public ImageView ivReply;
    public ImageView ivMore;
    public LinearLayout llMore;
    public LinearLayout llAll;
    public View vFenge;
    public LinearLayout llAdapter;
    public ConstraintLayout clImage;
    public ConstraintLayout layout;
    public ImageView ivPlay;
    public ConstraintLayout clTwo;
    public ConstraintLayout clThree;
    public ImageView ivTwo1, ivTwo2, ivThree1, ivThree2, ivThree3;
    public LinearLayout llNews, videoBottom;
    public BehavierView behaivorLyout;
    public int ivOneRatio;//一张图时的宽高比，0：16:9, 1：1:1，
    public TextView tvImgCount;
    public TextView tvCommentContent;
    public LinearLayout llBottomFunction;
    private LinearLayout llTopFunction;
    private LinearLayout llCircle;
    private ImageView ivCircle;
    private TextView tvCircle;
    private CheckBox cbEdit;

    private Context context;

    /**
     * 是否能进入动态详情
     */
    private boolean intoDetail = true;

    public void setIntoDetail(boolean intoDetail) {
        this.intoDetail = intoDetail;
    }

    /**
     * 是否显示不再关注按钮
     */
    private boolean showNoAttentionBtn;

    public void setShowNoAttentionBtn(boolean showNoAttentionBtn) {
        this.showNoAttentionBtn = showNoAttentionBtn;
    }

    /**
     * 是否是视频
     */
    private boolean isVideo;

    /**
     * 频道id
     */
    private String channelId;

    private ContentServiceBusiness business;
    private TopAndBottomFunctionBusiness topAndBottomFunctionBusiness;
    private BaseViewAdapter adapter;

    public UgcCommonHolder(View itemView, Context context, BaseViewAdapter adapter, @NonNull ContentServiceBusiness business, String channelId) {
        super(itemView);
        this.rootView = itemView;
        this.context = context;
        this.business = business;
        this.channelId = channelId;
        this.util = ViewLargerImageUtil.getInstance(context);
        this.adapter = adapter;

        this.line = rootView.findViewById(R.id.line);
        this.spacing = rootView.findViewById(R.id.spacing);
        this.ivBaoliao = rootView.findViewById(R.id.iv_baoliao);
        this.ivSex = rootView.findViewById(R.id.iv_sex);
        this.tvContent = rootView.findViewById(R.id.tv_content);
        this.ivOne = rootView.findViewById(R.id.iv_one);
        this.ivNewsImag = rootView.findViewById(R.id.iv_news_imag);
        this.tvNewsTitle = rootView.findViewById(R.id.tv_news_title);
        this.tvDistance = rootView.findViewById(R.id.tv_distance);
        this.ivReply = rootView.findViewById(R.id.iv_reply);
        this.ivMore = rootView.findViewById(R.id.iv_more);
        this.llMore = rootView.findViewById(R.id.ll_more);
        this.llAll = rootView.findViewById(R.id.ll_all);
        this.vFenge = rootView.findViewById(R.id.v_fenge);
        this.llAdapter = rootView.findViewById(R.id.ll_adapter);
        this.clImage = rootView.findViewById(R.id.cl_image);
        this.layout = rootView.findViewById(R.id.layout);
        this.ivPlay = rootView.findViewById(R.id.iv_play);
        this.clTwo = rootView.findViewById(R.id.cl_two_img);
        this.clThree = rootView.findViewById(R.id.cl_three_img);
        this.ivTwo1 = rootView.findViewById(R.id.iv_two_1);
        this.ivTwo2 = rootView.findViewById(R.id.iv_two_2);
        this.ivThree1 = rootView.findViewById(R.id.iv_three_1);
        this.ivThree2 = rootView.findViewById(R.id.iv_three_2);
        this.ivThree3 = rootView.findViewById(R.id.iv_three_3);
        this.llNews = rootView.findViewById(R.id.ll_news);
        this.tvImgCount = rootView.findViewById(R.id.tv_img_count);
        this.tvCommentContent = rootView.findViewById(R.id.tv_comment_content);
        this.llBottomFunction = rootView.findViewById(R.id.ll_bottom_function);
        this.llTopFunction = rootView.findViewById(R.id.ll_top_function);
        this.llCircle = rootView.findViewById(R.id.ll_circle);
        this.ivCircle = rootView.findViewById(R.id.iv_circle);
        this.tvCircle = rootView.findViewById(R.id.tv_circle);
        this.cbEdit = rootView.findViewById(R.id.cb_edit);
        /**
         *  视频独立样式的控件
         */
        this.videoBottom = rootView.findViewById(R.id.video_bottom);
        this.behaivorLyout = rootView.findViewById(R.id.behaivor_lyout);

        cbEdit.setOnClickListener(v -> {
            if (adapter.getOnCheckedListener() != null) {
                topicsBean.setChecked(!topicsBean.isChecked());
                adapter.getOnCheckedListener().onChecked(topicsBean.isChecked(), position);
            }
        });

        llAll.setOnClickListener(this);
        ivOne.setOnClickListener(this);
        ivTwo1.setOnClickListener(this);
        ivTwo2.setOnClickListener(this);
        ivThree1.setOnClickListener(this);
        ivThree2.setOnClickListener(this);
        ivThree3.setOnClickListener(this);
        llNews.setOnClickListener(this);
        llCircle.setOnClickListener(this);

        llTopFunction.setVisibility(View.VISIBLE);

        if (adapter instanceof RecommendVideoAdapter) {
            videoBottom.setVisibility(View.VISIBLE);
            llBottomFunction.setVisibility(View.GONE);
        } else {
            llBottomFunction.setVisibility(View.VISIBLE);
            videoBottom.setVisibility(View.GONE);
        }

        topAndBottomFunctionBusiness = new TopAndBottomFunctionBusiness(context, llTopFunction, llBottomFunction, adapter, business);
        topAndBottomFunctionBusiness.setLikeAnimationListener(() -> {
            adapter.setBigLikeAnimation(rootView);
        });
        behaivorLyout.setBusiness(adapter, business, rootView);
    }

    public TopAndBottomFunctionBusiness getTopAndBottomFunctionBusiness() {
        return topAndBottomFunctionBusiness;
    }

    private BaseSearchBean topicsBean;
    private int position;

    @Override
    public void setData(WrapContent content, int position) {
        if (content instanceof BaseSearchBean) {
            topicsBean = (BaseSearchBean) content;
        } else {
            return;
        }
        this.position = position;
        adapter.setDivide(position, line, spacing, layout, this);
        setPublicData();
        topAndBottomFunctionBusiness.setData(topicsBean, position);
        if (adapter.isShowCheckBox()) {
            cbEdit.setVisibility(View.VISIBLE);
            cbEdit.setChecked(topicsBean.isChecked());
        } else {
            cbEdit.setVisibility(View.GONE);
        }
        behaivorLyout.setData(topicsBean, position);
//        是否是爆料
        if (StringUtil.setStrText(topicsBean.getFreshType()).equals("1")) {
            ivBaoliao.setVisibility(View.VISIBLE);
            if (topAndBottomFunctionBusiness != null) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) ivBaoliao.getLayoutParams();
                if (topAndBottomFunctionBusiness.getllAttentionVisible()) {
                    layoutParams.rightMargin = ScreenUtils.dip2px(context, 62);
                } else if (topAndBottomFunctionBusiness.getllMoreVisible()) {
                    layoutParams.rightMargin = ScreenUtils.dip2px(context, 34);
                } else {
                    layoutParams.rightMargin = ScreenUtils.dip2px(context, 0);
                }
                ivBaoliao.setLayoutParams(layoutParams);
            }

        } else {
            ivBaoliao.setVisibility(View.GONE);
        }

    }

    @Override
    public void setData(List<Object> payloads) {
        if (topAndBottomFunctionBusiness != null) {
            topAndBottomFunctionBusiness.setData(payloads);
        }
    }

    private void setPublicData() {
        isVideo = topicsBean.isSmallVideo();
        setContent();

        if (isVideo) {   //2新鲜事4短视频，为防止后台返回null，特地设置else
            setUgcVideo();
        } else {
            setUgcCommon();
        }
//        tvCommentContent.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Bundle bundle = new Bundle();
//                bundle.putString("id", topicsBean.getId());
//                TransitIntent.intentUGCDetailsActivity(bundle);
//            }
//        });

        //底部评论
        List<CommentListBean.DataBean> commentList = topicsBean.getCommentList();
        if (commentList != null && commentList.size() > 0) {
            tvCommentContent.setVisibility(View.VISIBLE);
            CommentListBean.DataBean bean = commentList.get(0);
            String mediaName = "";
            if (!TextUtils.isEmpty(bean.getMediaName())) {
                mediaName = bean.getMediaName();
            }
            ClickableSpan clickSpan = new ClickableSpan() {
                @Override
                public void onClick(View widget) {
                    TransitIntent.intentPersonalActivity(false,bean.getPgcId(), bean.getMediaId(), bean.getMediaType());
                }

                @Override
                public void updateDrawState(TextPaint ds) {
                    ds.setColor(Color.parseColor("#4A7EB0"));   //设置字体颜色
                    ds.setUnderlineText(false);
                    ds.setAntiAlias(true);
                }
            };

            if ("1".equals(bean.getIsAuthor())) {
                SpannableString spannableString = new SpannableString("a " + mediaName + "：" + bean.getContent());
                Drawable drawable = context.getResources().getDrawable(R.mipmap.zuozhe);
                drawable.setBounds(0, 0, ScreenUtil.dip2px(context, 32), ScreenUtil.dip2px(context, 16));
                ImageSpan imageSpan = new ImageSpan(drawable);

                spannableString.setSpan(imageSpan, 0, 1, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                spannableString.setSpan(clickSpan, 2, mediaName.length() + 2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                //为了点击事件，使用clickSpan代替ForegroundColorSpan
//                ForegroundColorSpan backgroundColorSpan = new ForegroundColorSpan(Color.parseColor("#4A7EB0"));
//                spannableString.setSpan(backgroundColorSpan, 2, mediaName.length() + 2, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                tvCommentContent.setText(spannableString);
            } else {
                SpannableString spannableString = new SpannableString(mediaName + "：" + bean.getContent());
//                ForegroundColorSpan backgroundColorSpan = new ForegroundColorSpan(Color.parseColor("#4A7EB0"));
//                spannableString.setSpan(backgroundColorSpan, 0, mediaName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                spannableString.setSpan(clickSpan, 0, mediaName.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                tvCommentContent.setText(spannableString);
            }
            tvCommentContent.setMovementMethod(MyLinkedMovementMethod.getInstance());
        } else {
            tvCommentContent.setVisibility(View.GONE);
        }
        /**
         * 只有我喜欢的圈子的关联内容才会返回likeCircle这个字段，所以这里大胆的用likeCircle去判断是否隐藏底部圈子
         */
        //圈子
        if (adapter instanceof BaseCircleAdapter || adapter instanceof BaseAllCircleAdapter) {
            llCircle.setVisibility(View.GONE);
        } else {
            List<BaseSearchBean.RelatedCircleBean> relatedCircle = topicsBean.getRelatedCircle();
            if (relatedCircle != null && relatedCircle.size() > 0 && relatedCircle.get(0) != null && !TextUtils.isEmpty(relatedCircle.get(0).getId())) {
                if (topicsBean.getLikeCircle() != null && topicsBean.getLikeCircle().getId() != null) {
                    llCircle.setVisibility(View.GONE);
                } else {
                    llCircle.setVisibility(View.VISIBLE);
                    BaseSearchBean.RelatedCircleBean relatedCircleBean = relatedCircle.get(0);
                    GlideUtil.showImage(relatedCircleBean.getCover(), ivCircle);
                    tvCircle.setText(StringUtil.setStrText(relatedCircleBean.getTitle()));
                }

            } else {
                llCircle.setVisibility(View.GONE);
            }
        }

//        tvHuati.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                business.huatiDetail(topicsBean.getTopicId() + "", topicsBean.isMap());
//            }
//        });
    }

    /**
     * 设置内容
     */
    private void setContent() {
        StringUtil.setTitleSizeAndMargin(context, tvContent, adapter, true);
        String content;
        if (isVideo) {
            content = topicsBean.getTitle();
        } else {
            content = topicsBean.getContent();
        }
        if (TextUtils.isEmpty(content)) {
            tvContent.setVisibility(View.GONE);
        } else {
            content = content.replaceAll("\\n", "<br>");
            tvContent.setVisibility(View.VISIBLE);
            final int[] start = new int[1];
            final Tag[] myTag = new Tag[1];
            SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + content + "</html>", null, new Html.TagHandler() {
                @Override
                public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
                    if (tag.toLowerCase().startsWith("tag")) {
                        if (opening) {
                            myTag[0] = XmlParseUtil.parseStart(xmlReader);
                            start[0] = output.length();
                        } else {
                            final Tag t = myTag[0];
                            output.setSpan(new ClickableSpan() {
                                @Override
                                public void onClick(@NonNull View widget) {
                                    if ("media".equals(t.getData_type())) {
                                        TransitIntent.getInstance().intentPersonalActivity(false,t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
                                    } else if ("topic".equals(t.getData_type())) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("topicId", t.getData_id());
                                        TransitIntent.getInstance().intentHuatiDetailActivity(bundle);
                                    }
                                }

                                @Override
                                public void updateDrawState(@NonNull TextPaint ds) {
                                    super.updateDrawState(ds);
                                    ds.setUnderlineText(false);
                                    ds.setColor(Color.parseColor("#4A7EB0"));
                                }
                            }, start[0], output.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        }
                    }
                }
            });
            if (!topicsBean.isExpand()) {
                StaticLayout staticLayout = new StaticLayout(spanned.toString(), tvContent.getPaint(), ScreenUtil.getScreenWidth(context) - ScreenUtil.dip2px(context, 16) * 2, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0f, true);
                int maxLine = 5;
                if (staticLayout.getLineCount() > maxLine) {
                    int endPosition = staticLayout.getLineEnd(maxLine - 1);
                    SpannableStringBuilder builder = (SpannableStringBuilder) spanned.subSequence(0, endPosition - 5);
                    builder.append("...全文");
                    builder.setSpan(new ClickableSpan() {
                        @Override
                        public void onClick(@NonNull View widget) {
                            topicsBean.setExpand(true);
                            setContent();
                        }

                        @Override
                        public void updateDrawState(@NonNull TextPaint ds) {
                            super.updateDrawState(ds);
                            ds.setUnderlineText(false);
                            ds.setColor(Color.parseColor("#4A7EB0"));
                        }
                    }, builder.length() - 2, builder.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                    spanned = builder;
                }
            }
            String searchText = adapter.getSearchText();
            if (!TextUtils.isEmpty(searchText)) {
                int idx = spanned.toString().indexOf(searchText);
                if (idx > 0) {
                    ForegroundColorSpan colorSpan = new ForegroundColorSpan(Color.parseColor("#1E87FF"));
                    spanned.setSpan(colorSpan, idx, idx + searchText.length(), Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
                }
            }
            tvContent.setText(spanned);
//            tvContent.setMovementMethod(LinkMovementMethod.getInstance());
            tvContent.setOnTouchListener(new TextViewTouchListener(spanned));
//            if (topicsBean.getTitle() != null) {
//                adapter.setSearchTextLight(tvContent, topicsBean.getTitle());
//            } else {
//                adapter.setSearchTextLight(tvContent, "");
//            }
        }
    }

    private String getMaterialUrl() {
        String imageUrl = "";
        if (topicsBean.getCover() != null && topicsBean.getCover().size() > 0) {
            imageUrl = topicsBean.getCover().get(0);
        }
        return imageUrl;
    }

    private String mediaId;
    private String contentId;

    /**
     * 设置普通ugc内容，新鲜事、爆料
     */
    private void setUgcCommon() {
        if (ivPlay.getVisibility() != View.GONE) {
            ivPlay.setVisibility(View.GONE);
        }
        fileList = topicsBean.getCover();
        if (fileList != null && fileList.size() > 0) {
            if (clImage.getVisibility() != View.VISIBLE) {
                clImage.setVisibility(View.VISIBLE);
            }
            if (fileList.size() == 1) {
                if (clTwo.getVisibility() != View.GONE) {
                    clTwo.setVisibility(View.GONE);
                }
                if (clThree.getVisibility() != View.GONE) {
                    clThree.setVisibility(View.GONE);
                }
                if (ivOne.getVisibility() != View.VISIBLE) {
                    ivOne.setVisibility(View.VISIBLE);
                }
                if (tvImgCount.getVisibility() != View.GONE) {
                    tvImgCount.setVisibility(View.GONE);
                }
                if (ivOneRatio != 0) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ivOne.getLayoutParams();
                    layoutParams.dimensionRatio = "16:9";
                    ivOne.setLayoutParams(layoutParams);
                    ivOneRatio = 0;
                }
                GlideUtil.showHkImage(fileList.get(0), ivOne);
            } else if (fileList.size() == 2) {
                if (ivOne.getVisibility() != View.GONE) {
                    ivOne.setVisibility(View.GONE);
                }
                if (clThree.getVisibility() != View.GONE) {
                    clThree.setVisibility(View.GONE);
                }
                if (clTwo.getVisibility() != View.VISIBLE) {
                    clTwo.setVisibility(View.VISIBLE);
                }
                if (tvImgCount.getVisibility() != View.GONE) {
                    tvImgCount.setVisibility(View.GONE);
                }
                GlideUtil.showHkImage(fileList.get(0), ivTwo1);
                GlideUtil.showHkImage(fileList.get(1), ivTwo2);
            } else {
                if (ivOne.getVisibility() != View.GONE) {
                    ivOne.setVisibility(View.GONE);
                }
                if (clTwo.getVisibility() != View.GONE) {
                    clTwo.setVisibility(View.GONE);
                }
                if (clThree.getVisibility() != View.VISIBLE) {
                    clThree.setVisibility(View.VISIBLE);
                }
                if (tvImgCount.getVisibility() != View.VISIBLE) {
                    tvImgCount.setVisibility(View.VISIBLE);
                }
                tvImgCount.setText("共" + fileList.size() + "张");
                GlideUtil.showHkImage(fileList.get(0), ivThree1);
                GlideUtil.showHkImage(fileList.get(1), ivThree2);
                GlideUtil.showHkImage(fileList.get(2), ivThree3);
            }
        } else {
            if (clImage.getVisibility() != View.GONE) {
                clImage.setVisibility(View.GONE);
            }
        }
        if (!TextUtils.isEmpty(topicsBean.getRelatedId())) {
            if (llNews.getVisibility() != View.VISIBLE) {
                llNews.setVisibility(View.VISIBLE);
            }
            String urls = topicsBean.getRelatedCover();
            if (!TextUtils.isEmpty(urls)) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ivNewsImag.getLayoutParams();
                layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.dp48);
                layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.dp48);
                ivNewsImag.setLayoutParams(layoutParams);
                llNews.setPadding(context.getResources().getDimensionPixelSize(R.dimen.dp5)
                        , context.getResources().getDimensionPixelSize(R.dimen.dp5)
                        , context.getResources().getDimensionPixelSize(R.dimen.dp12)
                        , context.getResources().getDimensionPixelSize(R.dimen.dp5));

                String[] strings = urls.split(",");
                if (strings.length >= 1) {
//                    GlideUtil.showHkImageTag(strings[0], ivNewsImag, R.id.iv_pic);
                    GlideUtil.showImage(GlideUtil.DEFAULT_PHOTHO_ARTICLE, urls, ivNewsImag);
//                    Glide.with(context).load(strings[0]).apply(GlideUtil.mDefaultArticleOptions).into(ivNewsImag);
                } else {
//                    GlideUtil.showHkImageTag(urls, ivNewsImag, R.id.iv_pic);
                    GlideUtil.showImage(GlideUtil.DEFAULT_PHOTHO_ARTICLE, urls, ivNewsImag);
//                    Glide.with(context).load(urls).apply(GlideUtil.mDefaultArticleOptions).into(ivNewsImag);
                }
            } else {
                LinearLayout.LayoutParams tipViewLP = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                ivNewsImag.setLayoutParams(tipViewLP);
                llNews.setGravity(Gravity.CENTER_VERTICAL);
                llNews.setPadding(context.getResources().getDimensionPixelSize(R.dimen.dp12)
                        , context.getResources().getDimensionPixelSize(R.dimen.dp12)
                        , context.getResources().getDimensionPixelSize(R.dimen.dp12)
                        , context.getResources().getDimensionPixelSize(R.dimen.dp12));
                GlideUtil.showImage(GlideUtil.DEFAULT_PHOTHO_ARTICLE, urls, ivNewsImag);
//                Glide.with(context).load(urls).apply(GlideUtil.mDefaultArticleOptions).into(ivNewsImag);
            }

            tvNewsTitle.setText(topicsBean.getRelatedTitle());
        } else {
            String urls = topicsBean.getRelatedCover();
            //没有关联新闻，则隐藏
            if (llNews.getVisibility() != View.GONE) {
                llNews.setVisibility(View.GONE);
            }
            LinearLayout.LayoutParams tipViewLP = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            ivNewsImag.setLayoutParams(tipViewLP);
            llNews.setGravity(Gravity.CENTER_VERTICAL);
            llNews.setPadding(context.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , context.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , context.getResources().getDimensionPixelSize(R.dimen.dp12)
                    , context.getResources().getDimensionPixelSize(R.dimen.dp12));
            GlideUtil.showImage(GlideUtil.DEFAULT_PHOTHO_ARTICLE, urls, ivNewsImag);
//            Glide.with(context).load(urls).apply(GlideUtil.mDefaultArticleOptions).into(ivNewsImag);
        }
    }

    /**
     * 设置小视频ugc内容
     */
    private void setUgcVideo() {
        if (ivPlay.getVisibility() != View.VISIBLE) {
            ivPlay.setVisibility(View.VISIBLE);
        }
        if (llNews.getVisibility() != View.GONE) {
            llNews.setVisibility(View.GONE);
        }
        if (clTwo.getVisibility() != View.GONE) {
            clTwo.setVisibility(View.GONE);
        }
        if (clThree.getVisibility() != View.GONE) {
            clThree.setVisibility(View.GONE);
        }
        if (ivOne.getVisibility() != View.VISIBLE) {
            ivOne.setVisibility(View.VISIBLE);
        }
        if (tvImgCount.getVisibility() != View.GONE) {
            tvImgCount.setVisibility(View.GONE);
        }
        if (clImage.getVisibility() != View.VISIBLE) {
            clImage.setVisibility(View.VISIBLE);
        }
        if (topicsBean.getCover() != null && topicsBean.getCover().size() > 0) {
            GlideUtil.showHkImage(topicsBean.getCover().get(0), ivOne);
            int ratio = 0;
            if (topicsBean.getVideo() == null) {
                return;
            }
            /**
             * 播放视频
             */
            if (topicsBean.getVideo().get(0).getUrl() != null) {
                int video_width = Integer.parseInt(StringUtil.setIntText(topicsBean.getVideo().get(0).getWidth()));
                int video_height = Integer.parseInt(StringUtil.setIntText(topicsBean.getVideo().get(0).getHeight()));
                if (video_width < video_height) {
                    ratio = 1;
                }
            }
            if (ratio == 0) {
                if (ivOneRatio != 0) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ivOne.getLayoutParams();
                    layoutParams.dimensionRatio = "16:9";
                    ivOne.setLayoutParams(layoutParams);
                    ivOneRatio = 0;
                }
            } else {
                if (ivOneRatio != 1) {
                    ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ivOne.getLayoutParams();
                    layoutParams.dimensionRatio = "1:1";
                    ivOne.setLayoutParams(layoutParams);
                    ivOneRatio = 1;
                }
            }
        } else {
            Glide.with(context).load(R.mipmap.ic_video_rectangle).into(ivOne);
        }
    }

    private void contentClickEvent() {
//        SensorContentClickEvent.getInstance().refreshEvent(topicsBean);
    }

    private ViewLargerImageUtil util;
    private List<String> fileList;

    @Override
    public void onClick(View v) {
        if (topicsBean == null) {
            return;
        }
        /**
         *   是作者但是每个返回状也会return，属于后端错误
         */
        if (StringUtil.isUser(topicsBean)) {
            String auditStatus = StringUtil.setStrText(topicsBean.getAuditStatus());
            String isMod = topicsBean.getIsMod() == null ? "0" : topicsBean.getIsMod();
            if (StringUtil.isNotNull(auditStatus) && auditStatus.equals(Constants.AuditStatus_NOPASS) && "0".equals(isMod)) {
                ToastUtil.showShort("该内容未审核通过，不支持浏览");
                return;
            } else if (StringUtil.isNotNull(auditStatus) && auditStatus.equals(Constants.AuditStatus_WAIT) && "0".equals(isMod)) {
                ToastUtil.showShort("该内容待审核，不支持浏览");
                return;
            }
        }

        Bundle bundle = new Bundle();
        switch (v.getId()) {
            case R.id.ll_all:
            case R.id.iv_one:
            case R.id.iv_two_1:
            case R.id.iv_two_2:
            case R.id.iv_three_1:
            case R.id.iv_three_2:
            case R.id.iv_three_3:
                jumpVideoOrUgc();
                break;
//            case R.id.iv_one:
//                if (isVideo) {
//                    if (topicsBean.getVideo() != null && topicsBean.getVideo().size() > 0 && topicsBean.getVideo().get(0).getUrl() != null) {
//                        Bundle bundle = new Bundle();
//                        bundle.putSerializable("mid", topicsBean.getId());
//                        UIManager.turnToAct(context, SmallVideoActivtiy.class, bundle);
//                        contentClickEvent();
//                    } else {
//                        ToastUtil.showShort("待转码视频，请等待转码成功...");
//                    }
//                } else {
//                    util.setLocation(ivOne, 0);
//                    util.start(fileList.get(0));
//                }
//                break;
//            case R.id.iv_two_1:
//                util.setLocation(ivTwo1, 0);
//                util.startList(fileList);
//                break;
//            case R.id.iv_two_2:
//                util.setLocation(ivTwo2, 1);
//                util.startList(fileList);
//                break;
//            case R.id.iv_three_1:
//                util.setLocation(ivThree1, 0);
//                util.startList(fileList);
//                break;
//            case R.id.iv_three_2:
//                util.setLocation(ivThree2, 1);
//                util.startList(fileList);
//                break;
            case R.id.ll_circle:
                if (topicsBean.getRelatedCircle() != null && topicsBean.getRelatedCircle().size() > 0 && topicsBean.getRelatedCircle().get(0) != null) {
                    if (topicsBean.getRelatedCircle() != null && topicsBean.getRelatedCircle().get(0) != null) {
                        TransitIntent.intentCircleDetailActivtiy(StringUtil.setIntText(topicsBean.getRelatedCircle().get(0).getId()));
                    }
                }
                break;
            case R.id.ll_news:
                /**
                 * 这里跳转关联的新闻，不会跳专题和外链
                 */
                TransitIntent.intentDetailsActivity(topicsBean.getRelatedType(), topicsBean.getRelatedId(), null);
                break;
            default:
                break;
        }
    }

    private void jumpVideoOrUgc() {
        if (isVideo) {
            //                    if(topicsBean.video!=null&&!StringUtil.isNullOrEmpty(topicsBean.video.getUrl())){
            Bundle bundle = new Bundle();
            bundle.putSerializable("mid", topicsBean.getId());
            UIManager.turnToAct(context, SmallVideoActivtiy.class, bundle);
            contentClickEvent();
//            if (!StringUtil.isNullOrEmpty(adapter.getSearchText())) {
//                SensorsUtils.searchResultClick(adapter.getSearchText(), position, topicsBean.getId(), topicsBean.getTitle(), "新鲜事");
//            }
//                    }else{
//                        ToastUtil.showShort("待转码视频，请等待转码成功...");
//                    }
        } else {
            if (intoDetail) {
//                if (!StringUtil.isNullOrEmpty(adapter.getSearchText())) {
//                    SensorsUtils.searchResultClick(adapter.getSearchText(), position, topicsBean.getId(), topicsBean.getContent(), "新鲜事");
//                }
                business.dynamicDetail(topicsBean);
            } else {
//                        tvContent.setText(contentFinal);
            }
        }
    }
}
