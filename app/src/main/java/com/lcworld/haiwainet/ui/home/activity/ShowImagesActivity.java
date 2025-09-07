package com.lcworld.haiwainet.ui.home.activity;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.fragment.AtlasRecommendFragment;
import com.lcworld.haiwainet.ui.home.fragment.EnlargeFragment;
import com.lcworld.haiwainet.ui.home.model.ShowImageModel;
import com.lcworld.haiwainet.ui.home.modelimpl.ShowImageImpl;
import com.lcworld.haiwainet.ui.home.presenter.ShowImagePresenter;
import com.lcworld.haiwainet.ui.home.view.ShowImageView;
import com.lcworld.haiwainet.ui.home.view.nested.MyListAdapter;
import com.lcworld.haiwainet.ui.home.view.nested.NestListView;
import com.lcworld.haiwainet.ui.home.view.nested.NestViewPager;
import com.lcworld.haiwainet.ui.home.view.nested.NestedParent;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 图片展示页
 */

@Route(path = ConstantUtils.ACTIVITY_ATLAS)
public class ShowImagesActivity extends BaseActivity<ShowImageModel, ShowImageView, ShowImagePresenter> implements ShowImageView {

    @BindView(R.id.viewpage)
    NestViewPager mViewPager;
    @BindView(R.id.rl_comment_top)
    RelativeLayout rlCommentTop;
    @BindView(R.id.tv_top_text)
    TextView tvTopText;
    /**
     * 顶部
     */
    @BindView(R.id.rl_user_top)
    RelativeLayout rlUserTop;
    @BindView(R.id.lin_user_top)
    LinearLayout linUserTop;
    @BindView(R.id.rl_avator)
    RelativeLayout rlAvator;
    @BindView(R.id.cv_avator)
    CircleImageView ivAvator;
    @BindView(R.id.iv_vip)
    ImageView ivVip;
    @BindView(R.id.tv_nickname)
    TextView tvNickname;
    @BindView(R.id.iv_guanzhu)
    ImageView ivGuanzhu;
    /**
     * 内容和评论总数
     */
    @BindView(R.id.tv_comment_num_top)
    TextView tvCommentNumTop;
    @BindView(R.id.tv_total_num)
    TextView tvTotalNum;
    @BindView(R.id.tv_now_num)
    TextView tvNowNum;
    @BindView(R.id.tv_comment)
    TextView tvComment;
    @BindView(R.id.tv_content)
    TextView tvcontent;
    /**
     * 底部分享等控件
     */
    @BindView(R.id.lins_bottom)
    LinearLayout linsBottom;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.iv_favorite)
    ImageView ivFavorite;
    @BindView(R.id.iv_up)
    LottieAnimationView ivUp;
    @BindView(R.id.lins_bottom_comment)
    LinearLayout linsBottomComment;
    @BindView(R.id.tv_input)
    TextView tvInput;
    /**
     * 滑动相关控件
     */
    @BindView(R.id.view_top)
    View viewTop;
    @BindView(R.id.lin_content_child)
    LinearLayout linContentChild;
    @BindView(R.id.comment_listview)
    NestListView commentListview;
    @BindView(R.id.nested_parent)
    NestedParent mScrollView;
    @BindView(R.id.ll_container)
    RelativeLayout llContainer;
    @BindView(R.id.rl_recyclerview_container)
    RelativeLayout llRecyclerviewContainer;
    @BindView(R.id.lins_content)
    LinearLayout linsContent;
    @BindView(R.id.ll_no_comment)
    LinearLayout llNoComment;
    @BindView(R.id.tv_publish_comment)
    TextView tvPublishComment;
    @BindView(R.id.tv_shafa)
    TextView tvShafa;
    @BindView(R.id.view_top_bar)
    View viewTopBar;

    private String newsId;
    private String newsTitle;  //新闻标题
    private List<BaseSearchBean.ImageListBean> imgList;
    private ContentServiceBusiness business;
    private BaseSearchBean baseSearchBean;
    private MoreShareDialog moreShareDialog;
    private int heightForScroll = 0;
    private Handler mHandler;
    private MyListAdapter myListAdapter;
    private BaseSwitch baseSwitch;


    private List<CommentListBean.DataBean> dataList;
    private List<CommentListBean.DataBean> dataMoreList;
    private int pageNum = 1;
    private EditTextDialog mEditTextDialog;

    private String mediaId, pgcId, mediaType;

    @Override
    public ShowImagePresenter createPresenter() {
        return new ShowImagePresenter();
    }

    @Override
    public ShowImageModel createModel() {
        return new ShowImageImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_home_showimgs);
    }

    @Override
    public void initView() {
        business = new ContentServiceBusiness(this, this);
        mHandler = new Handler();
        EventBus.getDefault().register(this);
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            newsId = bundle.getString("id");
            mediaId = bundle.getString("mediaId");
            pgcId = bundle.getString("pgcId");
            mediaType = bundle.getString("mediaType");
        }
        dataMoreList = new ArrayList<>();
        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.transparent).statusBarDarkFont(false).init();
        if (Build.VERSION.SDK_INT >= 19) {
            viewTopBar.setLayoutParams(new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(this)));
        }
        initFont();
        initComment();
        showMusicControl();
    }

    /**
     * 图集这里不知为什么打包apk无法使用反射的自定义字体，只能单独设置了
     */
    private void initFont() {
        StringUtil.setTypeFaceBiao(tvTopText, this);
        StringUtil.setTypeFaceBiao(tvcontent, this);
        StringUtil.setTypeFaceBiao(tvNowNum, this);
        StringUtil.setTypeFaceBiao(tvNickname, this);
        StringUtil.setTypeFaceBiao(tvTotalNum, this);
        StringUtil.setTypeFaceBiao(tvNowNum, this);
        StringUtil.setTypeFaceBiao(tvComment, this);
        StringUtil.setTypeFaceBiao(tvCommentNum, this);
        StringUtil.setTypeFaceBiao(tvCommentNumTop, this);
        StringUtil.setTypeFaceBiao(tvInput, this);
        StringUtil.setTypeFaceBiao(tvShafa, this);
        StringUtil.setTypeFaceBold(tvPublishComment, this);
    }

    @Override
    public void dealLogicAfterInits() {
        getData();
    }

    public void getData() {
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.setAllTrue();
        getPresenter().atlasDetail(Constants.TYPE_ALTAS, mediaType, mediaId, pgcId, newsId, baseSwitch);
    }

    private void initComment() {
        initScrollView();
        initViewPager();
        /**
         * 评论初始化和接口请求
         */
        initPup();
        initExpandableListView();
    }

    private void initViewPager() {
        mViewPager.setBrotherScrollView(mScrollView);
        mViewPager.setTransteView(llRecyclerviewContainer, linsContent, rlUserTop, linUserTop, linsBottom);
        mViewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {

            @Override
            public void onPageSelected(int index) {
                if (tvcontent == null) {
                    return;
                }
                if (imgList == null || imgList.size() <= 0) {
                    return;
                }
                if (index == imgList.size()) {
                    tvTopText.setText("");
                    tvcontent.setText("");
                    linsBottom.setVisibility(View.GONE);
                    rlUserTop.setVisibility(View.GONE);
                    mScrollView.setVisibility(View.GONE);
                    rlCommentTop.setVisibility(View.GONE);
                    mViewPager.isLastIndex(true);
                } else {
                    mViewPager.isLastIndex(false);
                    int showpos = index + 1;
                    if (tvNowNum != null) {
                        tvNowNum.setText(showpos + "");
                    }
                    if (TextUtils.isEmpty(imgList.get(index).getDesc())) {
                        tvTopText.setText(StringUtil.setStrText(newsTitle));
                        tvcontent.setText(StringUtil.setStrText(newsTitle));
                    } else {
                        tvTopText.setText(imgList.get(index).getDesc());
                        tvcontent.setText(imgList.get(index).getDesc());
                    }
                    if (linsBottom.getVisibility() != View.VISIBLE) {
                        linsBottom.setVisibility(View.VISIBLE);
                        rlUserTop.setVisibility(View.VISIBLE);
                        mScrollView.setVisibility(View.VISIBLE);
                        rlCommentTop.setVisibility(View.GONE);
                    }
                    setTvContentHeight();
                }
                mScrollView.smoothScrollTo(0, 0);
            }

            @Override
            public void onPageScrolled(int arg0, float arg1, int arg2) {
            }

            @Override
            public void onPageScrollStateChanged(int arg0) {
            }
        });
    }

    private void initScrollView() {
        //banner高度+20
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            mScrollView.setNestedScrollingEnabled(true);
        }
        mScrollView.setOnScrollListener(myScrollListener);
        commentListview.setmLoadingListener(new NestListView.LoadingListener() {
            @Override
            public void onLoadMore() {
                if (dataList != null && dataList.size() == 10) {
                    pageNum++;
                    requstCommentPageSearch(pageNum);
                }
            }
        });

    }
    /**
     * 评论回复
     */
    /**
     * 初始化评论和回复列表
     */
    private void initExpandableListView() {
        commentListview.setGroupIndicator(null);
        commentListview.setNestedParent(mScrollView);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            commentListview.setNestedScrollingEnabled(true);
        }
        commentListview.scrollTo(0, 0);
        //默认展开所有回复
        myListAdapter = new MyListAdapter(this, commentListview, tvCommentNumTop, llNoComment, tvComment, tvCommentNum, business, llContainer, mEditTextDialog, Constants.TYPE_ALTAS);
        commentListview.setAdapter(myListAdapter);
        /**
         * 滑动的最大高度，是整体的高度-头部bar的高度+评论数那行的高度+内容超出部分隐藏在底部的高度
         */
        llContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
            @Override
            public void onGlobalLayout() {
                int containerHeight = llContainer.getMeasuredHeight() - AppUtils.getStatusBarHeight(ShowImagesActivity.this);
                int titleHeight = (int) getResources().getDimension(R.dimen.dp44);
                int commentNumHeight = (int) getResources().getDimension(R.dimen.dp34);
                int bottomHeight = (int) getResources().getDimension(R.dimen.dp50);
                int heightScroll = containerHeight - titleHeight;

                ViewGroup.LayoutParams layoutParamsPager = llRecyclerviewContainer.getLayoutParams();
                layoutParamsPager.height = heightScroll;
                llRecyclerviewContainer.setLayoutParams(layoutParamsPager);//reclerview的高度

                heightForScroll = heightScroll + commentNumHeight - bottomHeight;
                mScrollView.setMaxScrollHeight(heightForScroll);
                mViewPager.setMaxScrollHeight(heightForScroll, 0);
                setViewTopHeight(llContainer.getMeasuredHeight());
                llContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });

        baseSwitch = new BaseSwitch();
        baseSwitch.replySwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.breakingSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.countSwitch = true;
        requstCommentPageSearch(pageNum);

    }


    public void requstCommentPageSearch(int pageNum) {
        getPresenter().requstCommentSearch(baseSwitch, Constants.TYPE_COMMENT, "", "", String.valueOf(pageNum), "10", newsId, "", Constants.TYPE_ALTAS);
    }

    private NestedParent.OnScrollListener myScrollListener = new NestedParent.OnScrollListener() {

        @Override
        public void onScroll(int scrollY) {
            if (heightForScroll - scrollY < 200) {
                float rate = (float) (heightForScroll - scrollY) / 200;
                if (rlCommentTop.getAlpha() != rate) {
                    rlCommentTop.setAlpha(1 - rate);
                }
                if (rlUserTop.getAlpha() != rate) {
                    rlUserTop.setAlpha(rate);
                }
                if (rate != 0 && rate != 1) {
                    rlCommentTop.setVisibility(View.VISIBLE);
                    rlUserTop.setVisibility(View.VISIBLE);
                }
            } else {
                rlCommentTop.setAlpha(0);
                rlUserTop.setAlpha(1);
                rlCommentTop.setVisibility(View.GONE);
                rlUserTop.setVisibility(View.VISIBLE);
            }
            if (scrollY > 200) {
                viewTopBar.setBackgroundColor(getResources().getColor(R.color.a19191B));
                rlUserTop.setBackgroundColor(getResources().getColor(R.color.a19191B));
            } else {
                viewTopBar.setBackgroundColor(getResources().getColor(R.color.a19191B_40));
                rlUserTop.setBackgroundColor(getResources().getColor(R.color.a19191B_40));
            }

            if (rlCommentTop.getAlpha() == 1) {
                rlCommentTop.setVisibility(View.VISIBLE);
                rlUserTop.setVisibility(View.GONE);
            }


            if (rlUserTop.getAlpha() == 1) {
                rlCommentTop.setVisibility(View.GONE);
                rlUserTop.setVisibility(View.VISIBLE);
            }

            LogUtils.d("scroll=" + scrollY + " maxheight==" + heightForScroll);
            int dp50 = ScreenUtil.dip2px(ShowImagesActivity.this, 50);
            if (scrollY > 500) {
                linsBottom.setVisibility(View.GONE);
                viewTop.setBackgroundColor(getResources().getColor(R.color.a991D1D1F));
                linContentChild.setBackgroundColor(getResources().getColor(R.color.a991D1D1F));
                if (scrollY >= heightForScroll - dp50) {
                    if (linsBottomComment.getVisibility() == View.GONE) {
                        linsBottomComment.setVisibility(View.VISIBLE);
                    }
                } else {
                    if (linsBottomComment.getVisibility() == View.VISIBLE && scrollY < heightForScroll - dp50) {
                        linsBottomComment.setVisibility(View.GONE);
                    }
                }
            } else {
                if (linsBottomComment.getVisibility() == View.VISIBLE) {
                    linsBottomComment.setVisibility(View.GONE);
                }
                if (linsBottom.getVisibility() == View.GONE) {
                    linsBottom.setVisibility(View.VISIBLE);
                }
                viewTop.setBackgroundColor(getResources().getColor(R.color.transparent));
                linContentChild.setBackgroundColor(getResources().getColor(R.color.transparent));
            }
        }
    };

    @OnClick({R.id.iv_back, R.id.iv_up, R.id.ll_input, R.id.fl_comment, R.id.ll_favorite,
            R.id.ll_share, R.id.more_share, R.id.iv_comment_close, R.id.iv_guanzhu,
            R.id.rl_avator, R.id.tv_nickname, R.id.tv_publish_comment, R.id.lins_bottom_comment})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_back:
                finish();
                break;
            case R.id.rl_avator:
            case R.id.tv_nickname:
                boolean isCanJump = StringUtil.canJumpPersonal(baseSearchBean);
                if (isCanJump) {
                    TransitIntent.intentPersonalActivity(baseSearchBean.isBlack,baseSearchBean.getPgcId(), baseSearchBean.getMediaId(), baseSearchBean.getMediaType());
                }
                break;
            case R.id.iv_guanzhu:
                attention();
                break;
            case R.id.iv_up:
                if (AppUtils.isFastClickNoToast()) {
                    getLike();
                }
                break;
            case R.id.tv_publish_comment:
            case R.id.lins_bottom_comment:
            case R.id.ll_input:
                comment();
                break;
            case R.id.iv_comment_close:
                if (mHandler != null) {
                    mHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            mScrollView.smoothScrollTo(0, 0);
                        }
                    });
                }

                break;
            case R.id.fl_comment:
                if (mHandler != null) {
                    mHandler.post(new Runnable() {
                        @Override
                        public void run() {
                            mScrollView.smoothScrollTo(0, heightForScroll);
                        }
                    });
                }
                break;
            case R.id.ll_favorite:
                collect();
                break;
            case R.id.ll_share:
            case R.id.more_share:
                if (baseSearchBean != null) {
                    showShareDialog();
                }
                break;
        }
    }


    @Override
    public void setData(BaseSearchBean bean) {
        this.baseSearchBean = bean;
        UserData.putMyHistory(baseSearchBean);
        myListAdapter.setBaseSearchBean(baseSearchBean);
        if (bean != null) {
            newsTitle = bean.getTitle();
            tvTopText.setText(newsTitle);
            tvcontent.setText(newsTitle);
            setUserTop(bean);
            setComment();
            setCollect();
            updateLikeView();
            if (bean.getImgList() != null && bean.getImgList().size() > 0) {
                showImages(bean.getImgList());
            }
            SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(bean);
        }
    }

    private void setUserTop(BaseSearchBean bean) {
        StringUtil.setMediaAndVIP(bean, ivAvator, tvNickname, null, ivVip, ivGuanzhu, rlAvator);
        if (ivGuanzhu.getVisibility() == View.VISIBLE) {
            if (baseSearchBean.getFollowType() == null || "0".equals(baseSearchBean.getFollowType()) || "3".equals(baseSearchBean.getFollowType())) {
                ivGuanzhu.setImageResource(R.mipmap.guanzhu_video);
            } else {
                ivGuanzhu.setImageResource(R.mipmap.icon_news_followed);
            }
        }
    }

    @Override
    public void showImages(List<BaseSearchBean.ImageListBean> imgList) {
        tvTotalNum.setText("/" + imgList.size());
        tvNowNum.setText("1");
        if (imgList != null && imgList.size() > 0) {
            this.imgList = imgList;
            mViewPager.setAdapter(fragmentPagerAdp);
            if (TextUtils.isEmpty(imgList.get(0).getDesc())) {
                tvTopText.setText(StringUtil.setStrText(newsTitle));
                tvcontent.setText(StringUtil.setStrText(newsTitle));
            } else {
                tvTopText.setText(imgList.get(0).getDesc());
                tvcontent.setText(imgList.get(0).getDesc());
            }
            setTvContentHeight();
        }
    }

    public void turnToFirstPage() {
        mViewPager.setCurrentItem(0);
    }

    /**
     * 动态设置 viewTop高度和内容高度和上滑最大高度
     */
    private void setTvContentHeight() {
        ViewTreeObserver observer = tvTopText.getViewTreeObserver();
        observer.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // TODO Auto-generated method stub
//                setViewTopHeight();
                setLinContentChildpHeight();
                tvTopText.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
    }

    private void setViewTopHeight(int measuredHeight) {
        ViewGroup.LayoutParams layoutParamsPager = viewTop.getLayoutParams();
        int maxContentVisibleHeight = DensityUtils.dip2px(ShowImagesActivity.this, 182);
        int viewTopheight;
        viewTopheight = measuredHeight -
                maxContentVisibleHeight
                - DensityUtils.dip2px(ShowImagesActivity.this, 50);
        layoutParamsPager.height = viewTopheight;
        viewTop.setLayoutParams(layoutParamsPager);
    }

    private void setLinContentChildpHeight() {
        ViewGroup.LayoutParams layoutParamsPager = linContentChild.getLayoutParams();
        int maxContentVisibleHeight = DensityUtils.dip2px(ShowImagesActivity.this, 182);
        int maxContentVisibleHeight38 = DensityUtils.dip2px(ShowImagesActivity.this, 38);

        int invisibleheight;
        if (tvTopText.getMeasuredHeight() + maxContentVisibleHeight38 >= maxContentVisibleHeight) {
            layoutParamsPager.height = tvTopText.getMeasuredHeight() + maxContentVisibleHeight38;
            invisibleheight = tvTopText.getMeasuredHeight() + maxContentVisibleHeight38 - maxContentVisibleHeight;
            linContentChild.setLayoutParams(layoutParamsPager);
        } else {
            layoutParamsPager.height = maxContentVisibleHeight;
            invisibleheight = 0;
            linContentChild.setLayoutParams(layoutParamsPager);
        }
        LogUtils.d("tvcontent==" + tvTopText.getMeasuredHeight() + " maxContentVisibleHeight38=" + maxContentVisibleHeight38 + " maxContentVisibleHeight=" + maxContentVisibleHeight + " linContentChild=" + linContentChild.getMeasuredHeight());
        mScrollView.setMaxScrollHeight(heightForScroll + invisibleheight);
        mViewPager.setMaxScrollHeight(heightForScroll + invisibleheight, invisibleheight);

    }

    /**
     * 设置评论数展示
     */
    private void setComment() {
        if (baseSearchBean == null) {
            return;
        }
        tvComment.setText(StringUtil.setWString(baseSearchBean.getCommentCount()) + "条评论");
        tvCommentNumTop.setText(StringUtil.setWString(baseSearchBean.getCommentCount()) + "条评论");
        int intNumber = Integer.parseInt(StringUtil.setIntText(baseSearchBean.getCommentCount()));
        if (intNumber <= 0) {
            tvCommentNum.setVisibility(View.GONE);
        } else {
            tvCommentNum.setVisibility(View.VISIBLE);
            tvCommentNum.setText(StringUtil.setWString(baseSearchBean.getCommentCount()));
        }
    }

    /**
     * 关注操作
     */
    private void attention() {
        if (baseSearchBean == null) {
            return;
        }
        if (UserData.getNowToken() != null) {
            String followType = baseSearchBean.getFollowType();
            business.attention(baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), followType, baseSearchBean.getMediaType(), 0,
                    new AttentionListener() {
                        @Override
                        public void attention(int position, String type) {
                            baseSearchBean.setFollowType(type);
                            EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, Integer.parseInt(StringUtil.setIntText(type)), baseSearchBean));
                            setUserTop(baseSearchBean);
                        }
                    });
        } else {
            TransitIntent.intentLoginActivity(this, Constants.TYPE_ALTAS);
        }

    }

    /**
     * 设置收藏
     */
    void setCollect() {
        if (baseSearchBean != null) {
            if (baseSearchBean.isCollect) {
                ivFavorite.setImageResource(R.mipmap.icon_collected);
            } else {
                ivFavorite.setImageResource(R.mipmap.shoucang_tuji);
            }
            if (moreShareDialog != null)
                moreShareDialog.setShareContent(baseSearchBean, business);
        }

    }

    /**
     * 设置点赞
     */
    public void updateLikeView() {
        if (baseSearchBean == null) {
            return;
        }
        if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
            ivUp.setVisibility(View.INVISIBLE);
        }

        if (Integer.parseInt(StringUtil.setIntText(baseSearchBean.getUpCount())) < 0) {
            baseSearchBean.setUpCount("0");
        }

        if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
            ivUp.setImageResource(R.mipmap.up_tuji);
        } else {
            ivUp.setImageResource(R.mipmap.unup_tuiji);
        }

    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    public void getLike() {
        if (baseSearchBean == null) {
            return;
        }

        ivUp.setComposition(LottieComposition.Factory.fromFileSync(this, "middle_like.json"));
        ivUp.playAnimation();

        LikeRequestBean likeRequestBean = LikeRequestBean.getInstance();
        likeRequestBean.setType(1);
        likeRequestBean.setContentType(baseSearchBean.getContentType());
        likeRequestBean.setRelationId(baseSearchBean.getId());
        likeRequestBean.setPosition(-1);
        likeRequestBean.setChannel_id(baseSearchBean.getChannel());
        likeRequestBean.setChannel_name(baseSearchBean.getChannelTitle());
        likeRequestBean.setCategory(baseSearchBean.getCategory());
        likeRequestBean.setSensorType(baseSearchBean.getSensorType());
        likeRequestBean.setRelatedMediaId(baseSearchBean.getMediaId());
        likeRequestBean.setRelatedMediaType(baseSearchBean.getMediaType());
        likeRequestBean.setRelatedPgcId(baseSearchBean.getPgcId());
        likeRequestBean.setContentTitle(baseSearchBean.getTitle());
        likeRequestBean.setLikeType("icon");
        likeRequestBean.setPublishTime(Long.parseLong(baseSearchBean.getCreateTimeStamp()));
        likeRequestBean.setRelatedMediaName(baseSearchBean.getMediaName());
        likeRequestBean.setMediaId(baseSearchBean.getMediaId());
        likeRequestBean.setMediaType(baseSearchBean.getMediaType());
        likeRequestBean.setPgcId(baseSearchBean.getPgcId());
        likeRequestBean.setMediaNam(baseSearchBean.getMediaName());
        business.like(likeRequestBean, new LikeListener() {
            @Override
            public void like(int type, int position) {
                baseSearchBean.isUp = type == 0 ? false : true;
                if (type == 1) {
                    baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) + 1 + "");
                } else {
                    baseSearchBean.setUpCount(Integer.parseInt(baseSearchBean.getUpCount()) - 1 + "");
                }
                if (!ivUp.isAnimating()) {
                    updateLikeView();
                }
            }
        });
    }

    /**
     * 弹出评论操作
     */
    public void initPup() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
                .initView(ShowImagesActivity.this, findViewById(R.id.ll_container), null, null)
                .setMyOnClickListener(new EditTextDialog.MyOnClickListener() {
                    @Override
                    public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                        if (replyObject != null && (replyObject instanceof CommentListBean.DataBean.ReplyListBean)) {
                            CommentListBean.DataBean.ReplyListBean replyListBean = (CommentListBean.DataBean.ReplyListBean) replyObject;
                            String commentId = dataMoreList.get(position).getId();
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setContent(text);
                            requestBean.setContentType(Constants.TYPE_ALTAS);
                            if (baseSearchBean == null) {
                                return;
                            }
                            requestBean.setCommentId(commentId);

                            int isAuthor = StringUtil.isUser(baseSearchBean) ? 1 : 0;
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setRelatedId(baseSearchBean.getId());
                            requestBean.setRelatedTitle(baseSearchBean.getTitle());
                            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
                            }
                            Location locations = UNBDLocationUtil.getInstance().getLocations(ShowImagesActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(ShowImagesActivity.this, locations.getLatitude(), locations.getLongitude()));
                            }
                            requestBean.setRelatedMediaId(baseSearchBean.getMediaId());
                            requestBean.setRelatedMediaType(baseSearchBean.getMediaType());
                            requestBean.setRelatedPgcId(baseSearchBean.getPgcId());
                            requestBean.setParentId(replyListBean.getId());
                            requestBean.setIsAuthor(isAuthor);
                            requestBean.setToMediaId(replyListBean.getMediaId());
                            requestBean.setToMediaIcon(replyListBean.getMediaIcon());
                            requestBean.setToMediaName(replyListBean.getMediaName());
                            requestBean.setToPgcId(replyListBean.getPgcId());
                            requestBean.setToMediaType(replyListBean.getMediaType());
                            requestBean.setToMediaIsAuthor(replyListBean.getIsAuthor());
                            getPresenter().requstCommentReplies(requestBean, isHasChild, position);
                        } else if (isHasChild && replyObject == null) {
                            String commentId = dataMoreList.get(position).getId();
                            CommentRequestBean requestBean = CommentRequestBean.getInstance();
                            requestBean.setContent(text);
                            requestBean.setContentType(Constants.TYPE_ALTAS);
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

                            Location locations = UNBDLocationUtil.getInstance().getLocations(ShowImagesActivity.this);
                            if (locations != null) {
                                requestBean.setLongitude(locations.getLongitude());
                                requestBean.setLatitude(locations.getLatitude());
                                requestBean.setAddress(UNBDLocationUtil.getInstance().convertAddress(ShowImagesActivity.this, locations.getLatitude(), locations.getLongitude()));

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
                            sendComment(text);
                        }
                    }
                });
    }

    /**
     * 弹出评论
     */
    private void comment() {
        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        if (UserData.getNowToken() != null) {
            if (mEditTextDialog == null) {
                mEditTextDialog = EditTextDialog.getEditTextDialogInstance();
            }
            EditTextDialog.setIsHasChild(false);
            mEditTextDialog.initView(ShowImagesActivity.this, findViewById(R.id.ll_container), null, null);
            mEditTextDialog.showDialog();
        } else {
            TransitIntent.getInstance().intentLoginActivity(this, Constants.TYPE_ALTAS);
        }
    }

    /**
     * @param text 评论接口
     */
    private void sendComment(String text) {
        if (baseSearchBean != null && StringUtil.setStrText(baseSearchBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        if (!TextUtils.isEmpty(text)) {
            CommentRequestBean requestBean = CommentRequestBean.getInstance();
            requestBean.setContent(text);
            requestBean.setContentType(Constants.TYPE_ALTAS);
            if (baseSearchBean == null) {
                return;
            }
            requestBean.setRelatedId(baseSearchBean.getId());
            requestBean.setRelatedType(baseSearchBean.getContentType());
            requestBean.setRelatedTitle(baseSearchBean.getTitle());
            if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0) {
                requestBean.setRelatedCover(baseSearchBean.getCover().get(0));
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
                    ToastUtil.showShort("评论成功");
                    String country = commentBean.getAddress();
                    int upCount = Integer.valueOf(commentBean.getUpNum());
                    String mediaId = commentBean.getMediaId();
                    String isAuthor = StringUtil.isUser(baseSearchBean) ? "1" : "0";
                    String mediaName = UserData.getUserInfo().getName();
                    String mediaType = commentBean.getMediaType();
                    String content = commentBean.getContent();
                    String mediaIcon = UserData.getUserInfo().getIcon();
                    long createTime = commentBean.getCreateTime();
                    String isIdentification = UserData.getUserInfo().getIsIdentification();
                    int fromIsIdentification = 0;
                    if (!TextUtils.isEmpty(isIdentification)) {
                        fromIsIdentification = Integer.valueOf(isIdentification);
                    }
                    String id = commentBean.getId();
                    CommentListBean.DataBean dataBean = new CommentListBean.DataBean(StringUtil.setStrText(country), upCount, createTime,
                            content, isAuthor, mediaName, mediaType, mediaId, mediaIcon, fromIsIdentification, id, Constants.COMMENT_TYPE_NORMAL);
                    dataMoreList.add(0, dataBean);
                    myListAdapter.setDataList(dataMoreList);
                    int size = dataMoreList.size();
                    for (int i = 0; i < size; i++) {
                        commentListview.expandGroup(i);
                    }
                    setHasComment();
                    int commentCount = Integer.valueOf(baseSearchBean.getCommentCount());
                    ++commentCount;
                    baseSearchBean.setCommentCount(String.valueOf(commentCount));
                    setComment();
                    commentListview.loadNoMore();
                }

                @Override
                public void deleteComment(int position) {
                }
            });
        } else {
            ToastUtil.showShort("评论内容不能为空");
        }
    }

    /**
     * 收藏操作
     */


    private void collect() {
        if (baseSearchBean == null) return;
        business.collect(StringUtil.setStrText(baseSearchBean.getId()), Constants.TYPE_ALTAS, baseSearchBean.isCollect ? 0 : 1, new CollectListener() {
            @Override
            public void collectSuccess(int type) {
//                SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(baseSearchBean.getCreateTimeStamp()), newsId, baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory(), baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getMediaType(), baseSearchBean.getMediaName());
//                SensorsUtils.favorite(shareBean);
                baseSearchBean.isCollect = type == 0 ? false : true;
                setCollect();
            }
        }, baseSearchBean.getMediaId(), baseSearchBean.getMediaType(), baseSearchBean.getPgcId());
    }

    private void showShareDialog() {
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
                                comment();
                            }
                        }, 100);
                        break;
                    case MoreShareDialog.LIKE:
                        if (AppUtils.isFastClickNoToast()) {
                            getLike();
                        }
                        break;
                    case MoreShareDialog.DELETE:
                        deleteImages();
                        break;
                }
            }
        });
        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.show();
    }

    private void deleteImages() {
        new CommonDialog.Builder(ShowImagesActivity.this)
                .setTitle("是否删除文章")
                .setLeftBtnText("我再想想")
                .setRightBtnText("确认")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        if (baseSearchBean != null && baseSearchBean.getId() != null)
                            getPresenter().deleteVideo(StringUtil.setStrText(baseSearchBean.getAuditStatus()), baseSearchBean.getId(), StringUtil.setStrText(baseSearchBean.getIsMod()));
                    }
                })
                .builder().show();

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.ALTAS_REFRESH) {
                BaseSwitch baseSwitch = new BaseSwitch();
                baseSwitch.setAllTrue();
                getPresenter().atlasDetail(Constants.TYPE_ALTAS, mediaType, mediaId, pgcId, newsId, baseSwitch);
            } else if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                if (event.getObject() instanceof UserBean) {
                    UserBean userBean = (UserBean) event.getObject();
                    if (StringUtil.isSame(userBean, baseSearchBean)) {
                        baseSearchBean.setFollowType(event.getParam3() + "");
                        setUserTop(baseSearchBean);
                    }
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_REPLY_COMMENT) {
                if (UserData.getUserInfo() == null) {
                    return;
                }
                ReplyCommentBean replyCommentBean = (ReplyCommentBean) event.getData();
                ReplyCommentBean.DataBean data = replyCommentBean.getData();
                int commentCount = Integer.valueOf(baseSearchBean.getCommentCount());
                ++commentCount;
                baseSearchBean.setCommentCount(String.valueOf(commentCount));
                setComment();
                long createTimeStamp = data.getCreateTime();
                int position = data.getPosition();
                int childCommentCount1 = dataMoreList.get(position).getCommentCount();
                ++childCommentCount1;
                dataMoreList.get(position).setCommentCount(childCommentCount1);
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
                    myListAdapter.addTheReplyData(replyListBean, position);
                }
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    commentListview.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_DELETE_COMMENT) {
                int position = (int) event.getData();
                dataMoreList.remove(position);
                myListAdapter.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    commentListview.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_DELETE_REPLY) {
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
                myListAdapter.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    commentListview.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_PRAISED_COMMENT) {
                int groupPosition = event.getParam3();
                int type = event.getParam4();
                int upCount = dataMoreList.get(groupPosition).getUpCount();
                if (type == 1) {
                    dataMoreList.get(groupPosition).setUpCount(++upCount);
                    dataMoreList.get(groupPosition).setUp(true);
                } else {
                    dataMoreList.get(groupPosition).setUpCount(--upCount);
                    dataMoreList.get(groupPosition).setUp(false);
                }
                myListAdapter.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    commentListview.expandGroup(i);
                }
            } else if (event.getCode() == MessageEvent.ARTICLE_PRAISED_REPLY) {
                int groupPosition = event.getParam3();
                int type = event.getParam4();
                String childId = event.getParam2();
                List<CommentListBean.DataBean.ReplyListBean> replyList = dataMoreList.get(groupPosition).getReplyList();
                int replySize = replyList.size();
                for (int i = 0; i < replySize; i++) {
                    if (replyList.get(i).getId().equals(childId)) {
                        if (type == 1) {
                            int upCount = dataMoreList.get(groupPosition).getReplyList().get(i).getUpCount();
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUpCount(upCount + 1);
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUp(true);
                        } else {
                            int upCount = dataMoreList.get(groupPosition).getReplyList().get(i).getUpCount();
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUpCount(upCount - 1);
                            dataMoreList.get(groupPosition).getReplyList().get(i).setUp(false);
                        }
                        break;
                    }
                }
                myListAdapter.setDataList(dataMoreList);
                int size = dataMoreList.size();
                for (int i = 0; i < size; i++) {
                    commentListview.expandGroup(i);
                }
            }
        }
    }

    private FragmentStatePagerAdapter fragmentPagerAdp = new FragmentStatePagerAdapter(
            getSupportFragmentManager()) {

        @Override
        public int getCount() {
            return imgList.size() + 1;
        }

        @Override
        public Fragment getItem(int arg0) {
            if (arg0 == imgList.size()) {
                AtlasRecommendFragment atlasRecommendFragment = new AtlasRecommendFragment();
                Bundle bundle = new Bundle();
                bundle.putString("contentCode", baseSearchBean.getId());
                atlasRecommendFragment.setArguments(bundle);
                return atlasRecommendFragment;
            } else {
                return EnlargeFragment.newInstance(imgList.get(arg0).getUrl());
            }
        }
    };


    @Override
    public void setCommentListData(CommentListBean commentListBean) {
        if (commentListBean.getCode() != null) {
            dataList = commentListBean.getData();
            if (dataList == null || dataList.size() == 0) {
                if (pageNum == 1) {
                    commentListview.setNoreGone();
                } else {
                    commentListview.loadNoMore();
                }
            } else {
                if (dataList.size() < 10) {
                    commentListview.loadNoMore();
                } else {
                    commentListview.setLoading();
                    if (Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
                        commentListview.loadMoreAction();
                    }
                }
            }
            dataMoreList.addAll(dataList);
            myListAdapter.setDataList(dataMoreList);
            int size = dataMoreList.size();
            for (int i = 0; i < size; i++) {
                commentListview.expandGroup(i);
            }
            setHasComment();
        }


    }

    public void setHasComment() {
        if (dataMoreList == null || dataMoreList.size() <= 0) {
            llNoComment.setVisibility(View.VISIBLE);
            commentListview.setVisibility(View.GONE);
        } else {
            llNoComment.setVisibility(View.GONE);
            commentListview.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild,
                                      int position) {
        ToastUtil.showShort("评论成功");
        ReplyCommentBean.DataBean data = replyCommentBean.getData();
        int commentCount = Integer.valueOf(baseSearchBean.getCommentCount());
        ++commentCount;
        baseSearchBean.setCommentCount(String.valueOf(commentCount));
        setComment();
        int childCommentCount1 = dataMoreList.get(position).getCommentCount();
        ++childCommentCount1;
        dataMoreList.get(position).setCommentCount(childCommentCount1);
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
            CommentListBean.DataBean.ReplyListBean replyListBean = new CommentListBean.DataBean.ReplyListBean(StringUtil.setStrText(data.getAddress()), createTime, data.getContent(), isAuthor, name, mediaIcon, mediaId, mediaType, data.getToMediaName(), data.getToMediaIcon(), data.getToMediaId(), data.getToMediaIsAuthor(), data.getToMediaType(), data.getId(), fromIsIdentification, false, data.getParentId());
            myListAdapter.addTheReplyData(replyListBean, position);
        }
    }

    @Override
    public void deleteSucc(String newsId) {
        if (baseSearchBean != null)
            EventBus.getDefault().post(new MessageEvent(MessageEvent.DELETE_SUCC_ALL, baseSearchBean.getId()));
        finish();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        if (mEditTextDialog != null) {
            mEditTextDialog.dissmissmAlertDialog();
        }
        if (moreShareDialog != null) {
            moreShareDialog.dismiss();
            moreShareDialog = null;
        }
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }
}