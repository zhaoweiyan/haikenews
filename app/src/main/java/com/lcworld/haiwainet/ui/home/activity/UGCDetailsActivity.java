package com.lcworld.haiwainet.ui.home.activity;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.ImageViewTarget;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.TextViewTouchListener;
import com.lcworld.haiwainet.framework.widget.mediainfoview.UgcMediaInfoView;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.framework.widget.video.IndicatorManger;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.attention.adapter.VisionCommentExpandAdp;
import com.lcworld.haiwainet.ui.attention.bean.AnswerListBean;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.comment.CExpandableListView;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.model.UGCDetailsModel;
import com.lcworld.haiwainet.ui.home.modelimpl.UGCDetailsImpl;
import com.lcworld.haiwainet.ui.home.presenter.UGCDetailsPresenter;
import com.lcworld.haiwainet.ui.home.view.ObservableScrollView;
import com.lcworld.haiwainet.ui.home.view.UGCDetailsView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.youth.banner.BannerConfig;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.xml.sax.XMLReader;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * UGC正文页
 */
@Route(path = ConstantUtils.ACTIVITY_HOME_UGCDETAILSACTIVITY)
public class UGCDetailsActivity extends BaseActivity<UGCDetailsModel, UGCDetailsView, UGCDetailsPresenter> implements UGCDetailsView {

    @BindView(R.id.img_back)
    ImageView imgBack;
    @BindView(R.id.media_view)
    UgcMediaInfoView mediaView;
    @BindView(R.id.img_more)
    ImageView imgMore;
    @BindView(R.id.ll_title)
    LinearLayout llTitle;
    @BindView(R.id.viewpager)
    ViewPager viewpager;
    @BindView(R.id.tv_pic_num)
    TextView tvPicNum;
    @BindView(R.id.rel_pager)
    RelativeLayout relPager;
    @BindView(R.id.indiator)
    IndicatorManger indiator;
    @BindView(R.id.tv_content)
    TextView tvContent;
    @BindView(R.id.iv_news_imag)
    RoundAngleImageView ivNewsImag;
    @BindView(R.id.tv_news_title)
    TextView tvNewsTitle;
    @BindView(R.id.ll_news)
    LinearLayout llNews;
    @BindView(R.id.img_circle)
    RoundAngleImageView imgCircle;
    @BindView(R.id.tv_circle)
    TextView tvCircle;
    @BindView(R.id.ll_circle)
    LinearLayout llCircle;
    @BindView(R.id.img_praise)
    LottieAnimationView imgPraise;
    @BindView(R.id.tv_praise_num)
    TextView tvPraiseNum;
    @BindView(R.id.ll_like)
    LinearLayout llLike;
    @BindView(R.id.img_comment)
    ImageView imgComment;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.ll_comment)
    LinearLayout llComment;
    @BindView(R.id.tv_share)
    TextView tvShare;
    @BindView(R.id.ll_share)
    LinearLayout llShare;
    @BindView(R.id.ll_all)
    LinearLayout llAll;
    @BindView(R.id.iv_baoliao)
    ImageView ivBaoliao;
    @BindView(R.id.ll_adapter)
    LinearLayout llAdapter;
    @BindView(R.id.tv_comment_count)
    TextView tvCommentCount;
    @BindView(R.id.ll_comment_title)
    LinearLayout llCommentTitle;
    @BindView(R.id.cel_comment)
    CExpandableListView celComment;
    @BindView(R.id.tv_publish_comment)
    TextView tvPublishComment;
    @BindView(R.id.ll_no_comment)
    LinearLayout llNoComment;
    @BindView(R.id.sv_ugc_details)
    ObservableScrollView svUgcDetails;
    @BindView(R.id.ll_back)
    LinearLayout llBack;
    @BindView(R.id.ll_input)
    LinearLayout llInput;
    @BindView(R.id.iv_favorite)
    LottieAnimationView ivFavorite;
    @BindView(R.id.favorite_like)
    ImageView favoriteLike;
    @BindView(R.id.ll_favorite)
    LinearLayout llFavorite;
    @BindView(R.id.ll_bottom_comment)
    LinearLayout llBottomComment;
    @BindView(R.id.ll_bottom)
    LinearLayout llBottom;
    @BindView(R.id.view_alpha)
    View viewAlpha;

    @BindView(R.id.tv_comment_title)
    TextView tvCommentTitle;
    @BindView(R.id.act_home_ugc_details)
    RelativeLayout actHomeUgcDetails;
    private int[] imgheights;
    private int screenWidth;
    RelativeLayout.LayoutParams layoutParams;
    private int mSpacing;// 小圆点之间的距离
    private int viewWidth;
    private int viewHeight;
    private List<AnswerListBean.DataBean> answerList;
    private VisionCommentExpandAdp visionCommentExpandAdp;
    public EditTextDialog mEditTextDialog;
    private int clickNum = 0;
    private Handler handler = new Handler();
    private Handler mHandler = new Handler();
    private int x;
    private int y;
    private List<CommentListBean.DataBean> dataList;
    private List<CommentListBean.DataBean> dataMoreList;
    protected String newsId;
    private BaseSearchBean baseSearchBean;
    protected ContentServiceBusiness business;
    private int start;
    private Tag myTag;
    private Editable op;
    private int pageNum = 1;
    private BaseSwitch baseSwitch;
    private MoreShareDialog moreShareDialog;
    private List<BaseSearchBean.RelatedCircleBean> circleBeanList;
    private int indicatorSize;
    private boolean isRefresh;

    private String mediaId, pgcId, mediaType;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_home_ugc_details);
        ButterKnife.bind(this);
        StringUtil.setTypeFaceBold(tvPublishComment, this);
        StringUtil.setTypeFaceBold(tvCommentTitle, this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            celComment.setNestedScrollingEnabled(true);
            svUgcDetails.setNestedScrollingEnabled(false);
        }
        dataMoreList = new ArrayList<>();
        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {
            newsId = bundle.getString("id");

            mediaId = bundle.getString("mediaId");
            pgcId = bundle.getString("pgcId");
            mediaType = bundle.getString("mediaType");
        }

        baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.breakingSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        getPresenter().requstQueryAllType(1, mediaType, mediaId, pgcId, Constants.TYPE_FREASH, "", newsId, baseSwitch);
        requstCommentPageSearch(pageNum);
        showMusicControl();
    }

    public void requstCommentPageSearch(int pageNum) {
        getPresenter().requstCommentSearch(baseSwitch, Constants.TYPE_COMMENT, "", "", String.valueOf(pageNum), "10", newsId, "", Constants.TYPE_FREASH);
    }


    @Override
    public UGCDetailsPresenter createPresenter() {
        return new UGCDetailsPresenter();
    }

    @Override
    public UGCDetailsModel createModel() {
        return new UGCDetailsImpl();
    }

    @Override
    public void initView() {

        initPup();
        business = new ContentServiceBusiness(this, this);
        initExpandableListView();

    }


    @Override
    public void dealLogicAfterInits() {

    }


    @Override
    public void commentAddOrDelete(CommentBean cBean, int position, boolean addOrDelete) {

    }


    //获取第一张图片高度后，给viewpager设置adapter
    private void initViewPager(final int defaultheight, List<BaseSearchBean.ImageListBean> imgList) {

        ArrayList<String> imgArrayList = new ArrayList();
        int size = imgList.size();
        imgArrayList.clear();
        for (int i = 0; i < size; i++) {
            imgArrayList.add(imgList.get(i).getUrl());
        }
        viewpager.setAdapter(new PagerAdapter() {
            @Override
            public int getCount() {
                if (imgheights == null || imgheights.length != imgArrayList.size()) {
                    imgheights = null;
                    imgheights = new int[imgArrayList.size()];
                }
                return imgArrayList.size();
            }


            @Override
            public Object instantiateItem(ViewGroup container, final int position) {

                final ImageView imageView = new ImageView(UGCDetailsActivity.this);
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Glide.with(getApplicationContext()).asBitmap().load(imgArrayList.get(position)).into(new ImageViewTarget<Bitmap>(imageView) {
                    @Override
                    protected void setResource(Bitmap loadedImage) {
                        if (loadedImage != null) {
                            if (position == 0) {
                                imgheights[position] = defaultheight;
                            } else {
                                imgheights[position] = defaultheight;
                            }
                            imageView.setImageBitmap(loadedImage);
                        }
                    }
                });
                Glide.with(UGCDetailsActivity.this).load(imgArrayList.get(position)).into(imageView);
                imageView.setOnTouchListener(new View.OnTouchListener() {
                    @Override
                    public boolean onTouch(View v, MotionEvent event) {
                        if (event.getAction() == MotionEvent.ACTION_DOWN) {
                            x = (int) event.getX();
                            y = (int) event.getY();
                        }
                        return false;
                    }
                });
                imageView.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        clickNum++;
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (clickNum >= 2) {
//                                    RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) lottieDouble.getLayoutParams();
//                                    params.leftMargin = x - DensityUtils.dip2px(UGCDetailsActivity.this, 100);
//                                    params.topMargin = y - DensityUtils.dip2px(UGCDetailsActivity.this, 100);
//                                    lottieDouble.setLayoutParams(params);
//                                    lottieDouble.playAnimation();
                                    clickNum = 0;
                                }
                                //防止handler引起的内存泄漏
                                handler.removeCallbacksAndMessages(null);
                            }
                        }, 300);
                        if (clickNum == 1) {
                            mHandler.postDelayed(new Runnable() {
                                @Override
                                public void run() {
                                    if (clickNum == 1) {
                                        clickNum = 0;

                                        TransitIntent.intentScaleImageDetailAty(UGCDetailsActivity.this, imgArrayList, position);
                                        overridePendingTransition(0, 0);
                                        //防止handler引起的内存泄漏
                                        mHandler.removeCallbacksAndMessages(null);
                                    }
                                }
                            }, 300);
                        }
                    }
                });
                container.addView(imageView);
                return imageView;
            }

            @Override
            public void destroyItem(ViewGroup container, int position, Object object) {
                container.removeView((View) object);
            }

            @Override
            public boolean isViewFromObject(View view, Object object) {
                return view == object;
            }
        });
        //为ViewPager设置高度
        ViewGroup.LayoutParams params = viewpager.getLayoutParams();
        params.height = defaultheight;
        viewpager.setLayoutParams(params);
        viewpager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                if (position == imgheights.length - 1) {
                    return;
                }
            }

            @Override
            public void onPageSelected(int position) {
                indiator.setCurrentPosition(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    /**
     * 初始化评论和回复列表
     */
    private void initExpandableListView() {
        celComment.setGroupIndicator(null);
        celComment.setPullRefreshEnabled(false);
        celComment.setNoMoreText("已加载全部");
        //默认展开所有回复
        visionCommentExpandAdp = new VisionCommentExpandAdp(this, celComment, llCommentTitle, llNoComment, tvCommentNum, null, business, actHomeUgcDetails, mEditTextDialog, Constants.TYPE_FREASH);
        celComment.setAdapter(visionCommentExpandAdp);
        celComment.setmLoadingListener(new CExpandableListView.LoadingListener() {
            @Override
            public void onLoadMore() {
                if (dataList.size() == 10) {
                    pageNum++;
                    requstCommentPageSearch(pageNum);
                }
            }

            @Override
            public void onRefresh() {

            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        //此处可以根据两个Code进行判断，本页面和结果页面跳过来的值
        if (requestCode == 100 && resultCode == 1000) {
            Integer result = data.getIntExtra("result", 0);
            if (result != null && result > 0) {
                indiator.setCurrentPosition(result);
                initDot(indicatorSize, result);
                viewpager.setCurrentItem(result, false);
            }

        }
    }

    @OnClick({R.id.img_back, R.id.ll_news, R.id.ll_like, R.id.ll_circle, R.id.ll_input, R.id.tv_publish_comment, R.id.ll_comment, R.id.img_more, R.id.ll_share, R.id.ll_favorite})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.ll_news:
                /**
                 * 这里跳转关联的新闻，不会跳专题和外链
                 */
                TransitIntent.intentDetailsActivity(baseSearchBean.getRelatedType(), baseSearchBean.getRelatedId(), null);
                break;
            case R.id.ll_like:
            case R.id.ll_favorite:
                if (AppUtils.isFastClickNoToast()) {
                    getLike(Constants.TYPE_FREASH);
                }
                break;
            case R.id.ll_circle:
                if (circleBeanList == null || circleBeanList.size() == 0) {
                    return;
                }
                TransitIntent.intentCircleDetailActivtiy(circleBeanList.get(0).getId());
                break;
            case R.id.ll_input:
            case R.id.ll_comment:
            case R.id.tv_publish_comment:
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(this, Constants.TYPE_FREASH);
                } else {
                    sendCommend();
                }
                break;
            case R.id.img_more:
                showMoreDialog(false);
                break;
            case R.id.ll_share:
                showMoreDialog(true);
                break;
        }
    }

    @Override
    public void setDetailsDataFail() {

    }

    @Override
    public void setDetailsData(BaseSearchResponse baseSearchResponse) {
        if (baseSearchResponse.getData() != null) {
            List<BaseSearchBean> data = baseSearchResponse.getData();
            if (data == null) {
                return;
            }

            baseSearchBean = data.get(0);
            SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(baseSearchBean);
            visionCommentExpandAdp.setBaseSearchBean(baseSearchBean);
            mediaView.setMedia(baseSearchBean);
            mediaView.setBusiness(business, null);
            mediaView.setAddressVisibility(View.GONE);
            if (StringUtil.isUser(baseSearchBean)) {
                mediaView.setAttentionVisibility(View.GONE);
            } else {
                mediaView.setAttentionVisibility(View.VISIBLE);
            }

            initImgList(baseSearchBean.getImgList());
            updateLikeView();
            String strCommentCount = StringUtil.setIntText(baseSearchBean.getCommentCount());
            Integer commentCount = Integer.valueOf(strCommentCount);
            if (commentCount == 0) {
                tvCommentNum.setText("评论");
            } else {
                tvCommentNum.setText(strCommentCount);
                tvCommentCount.setText("(" + strCommentCount + ")");
                tvCommentNum.setVisibility(View.VISIBLE);
            }
            String content = baseSearchBean.getContent();
            circleBeanList = baseSearchBean.getRelatedCircle();
            if (circleBeanList == null || circleBeanList.size() == 0) {
                llCircle.setVisibility(View.GONE);
            } else {
                llCircle.setVisibility(View.VISIBLE);
                GlideUtil.showImage(StringUtil.setStrText(circleBeanList.get(0).getCover()), imgCircle);
                tvCircle.setText(StringUtil.setStrText(circleBeanList.get(0).getTitle()));
            }

            if (!TextUtils.isEmpty(baseSearchBean.getRelatedId())) {
                if (llNews.getVisibility() != View.VISIBLE) {
                    llNews.setVisibility(View.VISIBLE);
                }
                String urls = baseSearchBean.getRelatedCover();
                if (!TextUtils.isEmpty(urls)) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ivNewsImag.getLayoutParams();
                    layoutParams.height = getResources().getDimensionPixelSize(R.dimen.dp48);
                    layoutParams.width = getResources().getDimensionPixelSize(R.dimen.dp48);
                    ivNewsImag.setLayoutParams(layoutParams);
                    llNews.setPadding(getResources().getDimensionPixelSize(R.dimen.dp5)
                            , getResources().getDimensionPixelSize(R.dimen.dp5)
                            , getResources().getDimensionPixelSize(R.dimen.dp12)
                            , getResources().getDimensionPixelSize(R.dimen.dp5));

                    String[] strings = urls.split(",");
                    if (strings.length >= 1) {
                        GlideUtil.showHkImageTag(strings[0], ivNewsImag, R.id.iv_news_imag);
                    } else {
                        GlideUtil.showHkImageTag(urls, ivNewsImag, R.id.iv_news_imag);
                    }
                } else {
                    LinearLayout.LayoutParams tipViewLP = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                    ivNewsImag.setLayoutParams(tipViewLP);
                    llNews.setGravity(Gravity.CENTER_VERTICAL);
                    llNews.setPadding(getResources().getDimensionPixelSize(R.dimen.dp12)
                            , getResources().getDimensionPixelSize(R.dimen.dp12)
                            , getResources().getDimensionPixelSize(R.dimen.dp12)
                            , getResources().getDimensionPixelSize(R.dimen.dp12));
                    Glide.with(this).load(R.mipmap.catalog).into(ivNewsImag);
                }
                tvNewsTitle.setText(baseSearchBean.getRelatedTitle());
            } else {
                //没有关联新闻，则隐藏
                if (llNews.getVisibility() != View.GONE) {
                    llNews.setVisibility(View.GONE);
                }
            }
            final int[] start = new int[1];
            final Tag[] myTag = new Tag[1];
            final Editable[] op = new Editable[1];
            if (TextUtils.isEmpty(content)) {
                tvContent.setVisibility(View.GONE);
            } else {
                if (content.contains("\n")) {
                    content = content.replaceAll("\\n", "<br>");
                }
            }
            tvContent.setText(Html.fromHtml("<html>" + StringUtil.setStrText(content) + "</html>", null, new Html.TagHandler() {
                @Override
                public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
                    op[0] = output;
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
                                        TransitIntent.intentPersonalActivity(false,t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
                                    } else if ("topic".equals(t.getData_type())) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("topicId", t.getData_id());
                                        TransitIntent.intentHuatiDetailActivity(bundle);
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
            }));
//            tvContent.setMovementMethod(LinkMovementMethod.getInstance());
            tvContent.setOnTouchListener(new TextViewTouchListener(op[0]));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.FRESH_REFRESH) {
                isRefresh = true;
                getPresenter().requstQueryAllType(1, mediaType, mediaId, pgcId, Constants.TYPE_FREASH, "", newsId, baseSwitch);
                requstCommentPageSearch(1);
            } else if (event.getCode() == MessageEvent.FRESH_REPLY_COMMENT) {
                if(UserData.getUserInfo()==null){
                    return;
                }
                ReplyCommentBean replyCommentBean = (ReplyCommentBean) event.getData();
                ReplyCommentBean.DataBean data = replyCommentBean.getData();
                int commentCount = Integer.valueOf(baseSearchBean.getCommentCount());
                ++commentCount;
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                setCommentNum(commentCount);
                long createTimeStamp = data.getCreateTime();
                int position = data.getPosition();
                int childCommentCount = dataMoreList.get(position).getCommentCount();
                ++childCommentCount;
                dataMoreList.get(position).setCommentCount(childCommentCount);
                long createTime = data.getCreateTime();
                String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
                String name = UserData.getUserInfo().getName();
                String mediaType = UserData.getUserInfo().getMediaType();
                String mediaId = UserData.getUserInfo().getMediaId();
                String mediaIcon = UserData.getUserInfo().getIcon();
                String isIdentification = UserData.getUserInfo().getIsIdentification();
                int fromIsIdentification = 0;
                if (!TextUtils.isEmpty(isIdentification)) {
                    fromIsIdentification = Integer.valueOf(isIdentification);
                }
                if (replyCommentBean != null) {
                    CommentListBean.DataBean.ReplyListBean replyListBean = new CommentListBean.DataBean.ReplyListBean(StringUtil.setStrText(data.getAddress()), createTimeStamp, data.getContent(), isAuthor, name, mediaIcon, mediaId, mediaType, data.getToMediaName(), data.getToMediaIcon(), data.getToMediaId(), data.getToMediaIsAuthor(), data.getToMediaType(), data.getId(), fromIsIdentification, false, data.getParentId());
                    visionCommentExpandAdp.addTheReplyData(replyListBean, position);
                }
            } else if (event.getCode() == MessageEvent.FRESH_DELETE_COMMENT) {
                int position = (int) event.getData();
                dataMoreList.remove(position);
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.FRESH_DELETE_REPLY) {
                int groupPosition = event.getParam3();
                String childId = event.getParam2();

                List<CommentListBean.DataBean.ReplyListBean> replyList = dataMoreList.get(groupPosition).getReplyList();
                int replySize = replyList.size();
                for (int i = 0; i < replySize; i++) {
                    if (replyList.get(i).getId().equals(childId)) {
                        dataMoreList.get(groupPosition).getReplyList().remove(i);
                        break;
                    }
                }
                int childCommentCount1 = dataMoreList.get(groupPosition).getCommentCount();
                --childCommentCount1;
                dataMoreList.get(groupPosition).setCommentCount(childCommentCount1);
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.FRESH_PRAISED_COMMENT) {
                int groupPosition = event.getParam3();
                int type = event.getParam4();
                int upCount = dataMoreList.get(groupPosition).getUpCount();
                if (type == 1) {
                    dataMoreList.get(groupPosition).setUpCount(upCount + 1);
                    dataMoreList.get(groupPosition).setUp(true);
                } else {
                    dataMoreList.get(groupPosition).setUpCount(upCount - 1);
                    dataMoreList.get(groupPosition).setUp(false);
                }
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.FRESH_PRAISED_REPLY) {
                int groupPosition = event.getParam3();
                int type = event.getParam4();
                String childId = event.getParam2();
                List<CommentListBean.DataBean.ReplyListBean> replyList = dataMoreList.get(groupPosition).getReplyList();
                int replySize = replyList.size();
                int upCount = dataMoreList.get(groupPosition).getUpCount();
                for (int i = 0; i < replySize; i++) {
                    if (replyList.get(i).getId().equals(childId)) {
                        if (type == 1) {
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUpCount(upCount + 1);
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUp(true);
                        } else {
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUpCount(upCount - 1);
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUp(false);
                        }
                        break;
                    }
                }
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
            }
        }
    }


    @Override
    public void setCommentListData(CommentListBean commentListBean) {
        if (isRefresh) {

            isRefresh = false;
            dataMoreList.clear();
        }
        if (commentListBean.getCode() != null) {

            dataList = commentListBean.getData();
            if (dataList == null || dataList.size() == 0) {
                if (pageNum == 1) {
                    celComment.setNoreGone();
                    llNoComment.setVisibility(View.VISIBLE);
                    llCommentTitle.setVisibility(View.GONE);
                } else {
                    celComment.loadNoMore();
                }
            } else {
                if (dataList.size() < 10) {
                    celComment.loadNoMore();
                } else {
                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                        celComment.loadMoreAction();
                    }
                }
                dataMoreList.addAll(dataList);
            }
            visionCommentExpandAdp.setDataList(dataMoreList);
            int size = dataMoreList.size();
            for (int i = 0; i < size; i++) {
                celComment.expandGroup(i);
            }
        }
    }

    @Override
    public void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild, int position) {
        ReplyCommentBean.DataBean data = replyCommentBean.getData();
        long createTime = data.getCreateTime();
        int commentCount = Integer.valueOf(baseSearchBean.getCommentCount());
        ++commentCount;
        baseSearchBean.setCommentCount(String.valueOf(commentCount));
        int childCommentCount = dataMoreList.get(position).getCommentCount();
        ++childCommentCount;
        dataMoreList.get(position).setCommentCount(childCommentCount);
        setCommentNum(commentCount);
        String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
        String name = UserData.getUserInfo().getName();
        String mediaType = UserData.getUserInfo().getMediaType();
        String mediaId = UserData.getUserInfo().getMediaId();
        String mediaIcon = UserData.getUserInfo().getIcon();
        String isIdentification = UserData.getUserInfo().getIsIdentification();
        int fromIsIdentification = 0;
        if (!TextUtils.isEmpty(isIdentification)) {
            fromIsIdentification = Integer.valueOf(isIdentification);
        }
        if (replyCommentBean != null) {
            CommentListBean.DataBean.ReplyListBean replyListBean = new CommentListBean.DataBean.ReplyListBean(StringUtil.setStrText(data.getAddress()), createTime, data.getContent(), isAuthor, name, mediaIcon, mediaId, mediaType, data.getToMediaName(), data.getToMediaIcon(), data.getToMediaId(), data.getToMediaIsAuthor(), data.getToMediaType(), data.getId(), fromIsIdentification, false, data.getParentId());
            visionCommentExpandAdp.addTheReplyData(replyListBean, position);
        }
    }


    @Override
    public void deleteUgcSucc() {
        if (baseSearchBean != null)
            EventBus.getDefault().post(new MessageEvent(MessageEvent.DELETE_SUCC_ALL, baseSearchBean.getId()));
        finish();
    }

    @Override
    public void setRecommendVideo(BaseSearchResponse baseSearchResponse) {

    }

    @Override
    public void setRelateVideo(BaseSearchResponse baseSearchResponse) {

    }

    public void initPup() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
                .initView(UGCDetailsActivity.this, actHomeUgcDetails, null, null)
                .setMyOnClickListener(new EditTextDialog.MyOnClickListener() {

                    @Override
                    public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                        if (replyObject != null && (replyObject instanceof CommentListBean.DataBean.ReplyListBean)) {
                            CommentListBean.DataBean.ReplyListBean replyListBean = (CommentListBean.DataBean.ReplyListBean) replyObject;
                            String commentId = dataMoreList.get(position).getId();
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setContent(text);
                            requestBean.setContentType(Constants.TYPE_FREASH);
                            if (baseSearchBean == null) {
                                return;
                            }
                            requestBean.setCommentId(commentId);
                            int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
                            requestBean.setIsAuthor(isAuthor);
                            Location locations = UNBDLocationUtil.getInstance().getLocations(UGCDetailsActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(UGCDetailsActivity.this, locations.getLatitude(), locations.getLongitude()));

                            }
                            requestBean.setRelatedId(baseSearchBean.getId());
                            requestBean.setRelatedTitle(baseSearchBean.getTitle());
                            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
                            }
                            requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
                            requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
                            requestBean.setRelatedPgcId(baseSearchBean.getPgcId());
                            requestBean.setParentId(replyListBean.getId());
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setToMediaName(replyListBean.getMediaName());
                            requestBean.setToMediaId(replyListBean.getMediaId());
                            requestBean.setToPgcId(replyListBean.getPgcId());
                            requestBean.setToMediaType(replyListBean.getMediaType());
                            requestBean.setToMediaIsAuthor(replyListBean.getIsAuthor());
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        } else if (isHasChild && replyObject == null) {
                            String commentId = dataMoreList.get(position).getId();
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setContent(text);
                            requestBean.setContentType(Constants.TYPE_FREASH);
                            if (baseSearchBean == null) {
                                return;
                            }
                            requestBean.setCommentId(commentId);
                            int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setParentId("");
                            requestBean.setRelatedId(baseSearchBean.getId());
                            requestBean.setRelatedTitle(baseSearchBean.getTitle());
                            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
                            }
                            Location locations = UNBDLocationUtil.getInstance().getLocations(UGCDetailsActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(UGCDetailsActivity.this, locations.getLatitude(), locations.getLongitude()));
                            }
                            requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
                            requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
                            requestBean.setRelatedPgcId(baseSearchBean.getPgcId());

                            if (replyCommentObject != null && (replyCommentObject instanceof CommentListBean.DataBean)) {
                                CommentListBean.DataBean dataBean = (CommentListBean.DataBean) replyCommentObject;
                                requestBean.setToMediaName(dataBean.getMediaName());
                                requestBean.setToMediaId(dataBean.getMediaId());
                                requestBean.setToPgcId(dataBean.getPgcId());
                                requestBean.setToMediaType(dataBean.getMediaType());
                                requestBean.setToContent(dataBean.getContent());
                            }

                            requestBean.setToMediaIsAuthor(null);
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        } else {
                            addComment(text);
                        }
                    }
                });
    }

    /**
     * 初始化点
     */
    private void initDot(int size, int position) {
        if (size <= 1) {
            indiator.setVisibility(View.GONE);
        } else {
            indiator.setIndicatorGravity(BannerConfig.CENTER);
            indiator.setIndicatorSize(size);
            indiator.start2();
            indiator.setCurrentPosition(position);
        }
    }

    public void initImgList(List<BaseSearchBean.ImageListBean> imgList) {
        if (imgList == null || imgList.size() == 0) {
            relPager.setVisibility(View.GONE);
            indiator.setVisibility(View.GONE);
        } else {
            indicatorSize = imgList.size();
            initDot(indicatorSize, 0);
            relPager.setVisibility(View.VISIBLE);
            if (imgList.size() == 1) {
                indiator.setVisibility(View.GONE);
            }
            tvPicNum.setText("共" + indicatorSize + "张");
            screenWidth = AppUtils.getScreenWidth(this);
            svUgcDetails.scrollTo(0, 0);
            Glide.with(getApplicationContext()).asBitmap().load(imgList.get(0).getUrl()).into(new SimpleTarget<Bitmap>() {
                @Override
                public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                    int defaultheight = screenWidth;
//                if (resource.getWidth() > screenWidth) {
//                    defaultheight = (int) (resource.getHeight() / (resource.getWidth() / (float) screenWidth));
//                } else {
//                    defaultheight = resource.getHeight();
//
//                }
//                if (defaultheight > maxHeight) {
//                    defaultheight = maxHeight;
//                }
//                defaultheight
                    initViewPager(defaultheight, imgList);
                }
            });
        }
    }

    public void setTopic(List<BaseSearchBean.RelatedTopicBean> relatedTopic) {
        BaseSearchBean.RelatedTopicBean relatedTopicBean = relatedTopic.get(0);
        if (StringUtil.isNotNull(relatedTopicBean.getCover())) {
            GlideUtil.showImage(relatedTopicBean.getCover(), ivNewsImag);
        }
        if (!TextUtils.isEmpty(relatedTopicBean.getTitle())) {
            tvNewsTitle.setText(relatedTopicBean.getTitle());
        }
    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    public void getLike(String contentType) {
        if (baseSearchBean == null || baseSearchBean.getUp() == null) {
            return;
        }
        int up = 1;
        favoriteLike.setVisibility(View.GONE);
        ivFavorite.setVisibility(View.VISIBLE);
        ivFavorite.setComposition(LottieComposition.Factory.fromFileSync(this, "middle_like.json"));
        ivFavorite.playAnimation();
        imgPraise.setComposition(LottieComposition.Factory.fromFileSync(this, "middle_like.json"));
        imgPraise.playAnimation();

        LikeRequestBean likeOrCommentBean = LikeRequestBean.getInstance();
        likeOrCommentBean.setChannel_id(baseSearchBean.getChannel());//新鲜事没有频道id
        likeOrCommentBean.setChannel_name(baseSearchBean.getChannelTitle());

        likeOrCommentBean.setContent(baseSearchBean.getContent());
        likeOrCommentBean.setCategory(baseSearchBean.getCategory()); //新鲜事没有关键词
        likeOrCommentBean.setRelationId(baseSearchBean.getId());//文章id
        likeOrCommentBean.setContentType(contentType);
        likeOrCommentBean.setPosition(-1);
        likeOrCommentBean.setType(up);
        likeOrCommentBean.setLikeType("icon");
        likeOrCommentBean.setRelatedMediaId(baseSearchBean.getMediaId());
        likeOrCommentBean.setRelatedMediaType(baseSearchBean.getMediaType());
        likeOrCommentBean.setRelatedPgcId(baseSearchBean.getPgcId());
        likeOrCommentBean.setContentTitle(baseSearchBean.getTitle());
        likeOrCommentBean.setPublishTime(Long.parseLong(baseSearchBean.getCreateTimeStamp()));
        likeOrCommentBean.setMediaId(baseSearchBean.getMediaId());
        likeOrCommentBean.setMediaType(baseSearchBean.getMediaType());
        likeOrCommentBean.setPgcId(baseSearchBean.getPgcId());
        likeOrCommentBean.setMediaNam(baseSearchBean.getMediaName());
        business.like(likeOrCommentBean,
                new LikeListener() {
                    @Override
                    public void like(int type, int position) {
                        baseSearchBean.isUp = type != 0;
                        if (type == 1) {
                            baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) + 1 + "");
                        } else {
                            baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) - 1 + "");
                        }

                        if (!ivFavorite.isAnimating()) {
                            updateLikeView();
                        }

                    }
                });
        ivFavorite.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView();
            }
        });
    }

    private void addComment(String text) {
        CommentRequestBean requestBean = CommentRequestBean.getInstance();
        requestBean.setContent(text);
        requestBean.setContentType(Constants.TYPE_FREASH);
        requestBean.setRelatedId(baseSearchBean.getId());
        if (baseSearchBean != null) {
            requestBean.setRelatedTitle(baseSearchBean.getTitle());
            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
            }
        }
        requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
        requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
        requestBean.setRelatedPgcId(baseSearchBean.getPgcId());
        int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
        requestBean.setIsAuthor(isAuthor);
        Location locations = UNBDLocationUtil.getInstance().getLocations(this);
        if (locations != null) {
            requestBean.setLongitude(locations.getLongitude());
            requestBean.setLatitude(locations.getLatitude());
            requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(this, locations.getLatitude(), locations.getLongitude()));
        }
        business.sendComment(requestBean, -1, new CommentListener() {
            @Override
            public void comment(PublishCommentBean commentBean, int position) {
                int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
                ++commentCount;
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                setCommentNum(commentCount);
                String country = commentBean.getAddress();
                int upCount = Integer.valueOf(StringUtil.setIntText(commentBean.getUpNum()));
                String mediaId = commentBean.getMediaId();
                String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
                String mediaName = UserData.getUserInfo().getName();
                String mediaType = commentBean.getMediaType();
                String content = commentBean.getContent();
                String mediaIcon = UserData.getUserInfo().getIcon();
                long createTime = commentBean.getCreateTime();
                String id = commentBean.getId();
                String isIdentification = UserData.getUserInfo().getIsIdentification();
                int fromIsIdentification = 0;
                if (!TextUtils.isEmpty(isIdentification)) {
                    fromIsIdentification = Integer.valueOf(isIdentification);
                }
                CommentListBean.DataBean dataBean = new CommentListBean.DataBean(StringUtil.setStrText(country), upCount, createTime,
                        content, isAuthor, mediaName, mediaType, mediaId, mediaIcon, fromIsIdentification, id, Constants.COMMENT_TYPE_NORMAL);
                dataMoreList.add(0, dataBean);
                visionCommentExpandAdp.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    celComment.expandGroup(i);
                }
                llNoComment.setVisibility(View.GONE);
                llCommentTitle.setVisibility(View.VISIBLE);
                celComment.loadNoMore();
            }

            @Override
            public void deleteComment(int position) {
            }
        });
    }

    public void setCommentNum(int commentCount) {
        tvCommentNum.setText(String.valueOf(commentCount));
        tvCommentCount.setText("(" + commentCount + ")");
        tvCommentNum.setVisibility(View.VISIBLE);
    }

    /**
     * 设置点赞样式
     */

    public void updateLikeView() {

        if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
            llFavorite.setVisibility(View.INVISIBLE);
            llLike.setVisibility(View.INVISIBLE);
        }

        if (!StringUtil.isNotNull(baseSearchBean.getUpCount()) || (StringUtil.isNotNull(baseSearchBean.getUpCount()) && Integer.parseInt(baseSearchBean.getUpCount()) < 1)) {
            baseSearchBean.setUpCount("0");
        }


        if (!TextUtils.isEmpty(baseSearchBean.getUpCount())) {
            if ("0".equals(baseSearchBean.getUpCount())) {
                tvPraiseNum.setText("点赞");
            } else {
                tvPraiseNum.setText(baseSearchBean.getUpCount());
            }
        } else {
            tvPraiseNum.setText("点赞");
        }

        favoriteLike.setVisibility(View.VISIBLE);
        ivFavorite.setVisibility(View.INVISIBLE);

        if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
            imgPraise.setImageResource(R.mipmap.zan_like_red);
            favoriteLike.setImageResource(R.mipmap.icon_like);
            tvPraiseNum.setTextColor(Color.parseColor("#FF3E35"));
        } else {
            imgPraise.setImageResource(R.mipmap.zan_like_gray);
            favoriteLike.setImageResource(R.mipmap.icon_unlike);
            tvPraiseNum.setTextColor(Color.parseColor("#797E8B"));
        }
    }

    protected void showMoreDialog(boolean onlyTop) {
        if (baseSearchBean == null) {
            return;
        }
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(this);
        }
        List<String> mShareList = new ArrayList<>();
        mShareList.add(MoreShareDialog.COLLECT);
        mShareList.add(MoreShareDialog.COMMENT);
        if (!(baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0"))) {
            mShareList.add(MoreShareDialog.LIKE);
        }

        if (StringUtil.isUser(baseSearchBean)) {
            mShareList.add(MoreShareDialog.DELETE);
        } else {
            mShareList.add(MoreShareDialog.REPORT);
        }
        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(onlyTop);
        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.COLLECT:
                        collect();
                        break;
                    case MoreShareDialog.COMMENT:
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                sendCommend();
                            }
                        }, 100);
                        break;
                    case MoreShareDialog.LIKE:
                        if (AppUtils.isFastClickNoToast()) {
                            getLike(Constants.TYPE_FREASH);
                        }
                        break;
                    case MoreShareDialog.DELETE:
                        new CommonDialog.Builder(UGCDetailsActivity.this)
                                .setTitle("是否删除新鲜事")
                                .setLeftBtnText("我再想想")
                                .setRightBtnText("确认")
                                .setPositiveClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {
                                        if (baseSearchBean != null && baseSearchBean.getId() != null)
                                            getPresenter().deleteUgc(baseSearchBean.getId());
                                    }
                                })
                                .builder().show();
                        break;
                }
            }
        });
        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.show();

//        SensorsShareBean shareBean = SensorsUtils.getShareBean(StringUtil.setStrText(baseSearchBean.getId()), StringUtil.setStrText(baseSearchBean.getTitle()), "13", baseSearchBean.getChannelTitle(), baseSearchBean.getTags());
//        SensorsUtils.shareClick(shareBean);
    }

    /**
     * 去收藏
     */
    private void collect() {
        if (baseSearchBean == null) {
            return;
        }
        if (business != null) {
            business.collect(StringUtil.setStrText(baseSearchBean.getId()), Constants.TYPE_FREASH, baseSearchBean.isCollect ? 0 : 1, new CollectListener() {
                @Override
                public void collectSuccess(int type) {
//                    SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(baseSearchBean.getCreateTimeStamp()), newsId, baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory(), baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getMediaType(), baseSearchBean.getMediaName());
//                    SensorsUtils.favorite(shareBean);
                    baseSearchBean.isCollect = type != 0;
                    setCollect();
                }
            }, baseSearchBean.getMediaId(), baseSearchBean.getMediaType(), baseSearchBean.getPgcId());
        }
    }

    /**
     * 设置收藏展示
     */
    void setCollect() {
        if (baseSearchBean != null && moreShareDialog != null) {
            moreShareDialog.setShareContent(baseSearchBean, business);
        }
    }

    private void sendCommend() {
        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        //通过全局的一个变量的设置，这个就是判断控件里面的内容是不是能被看到
        if (mEditTextDialog == null) {
            mEditTextDialog = EditTextDialog.getEditTextDialogInstance();
        }
        EditTextDialog.setIsHasChild(false);
        mEditTextDialog.initView(UGCDetailsActivity.this, findViewById(R.id.act_home_ugc_details), null, null);
        mEditTextDialog.showDialog();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
}
