package com.lcworld.haiwainet.ui.video.fragment;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Group;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

import com.airbnb.lottie.LottieAnimationView;
import com.blankj.utilcode.util.ToastUtils;
import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.SmallVideoStdView;
import com.lcworld.haiwainet.framework.widget.dialog.SmallVideoCommentPop;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.framework.widget.video.BannerPagerAdapter;
import com.lcworld.haiwainet.framework.widget.video.ShareBanner;
import com.lcworld.haiwainet.framework.widget.video.ShareBannerAdapter;
import com.lcworld.haiwainet.framework.widget.video.SmallJzvdstd;
import com.lcworld.haiwainet.framework.widget.video.SmallVideoDetailsPopWindow;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.attention.bean.CommentBean;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.view.SmallVideoView;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.model.SmallVideoImpl;
import com.lcworld.haiwainet.ui.video.model.SmallVideoModel;
import com.lcworld.haiwainet.ui.video.presenter.SmallVideoPresenter;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.xml.sax.XMLReader;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.jzvd.JZUtils;
import cn.jzvd.Jzvd;
import cn.jzvd.JzvdStd;


/**
 * 获取详情的接口和获取列表的接口是一致的
 * ，为了防止会有其他入口，所以不从列表传bean
 */
public class SmallDetailFragment extends BaseFragment<SmallVideoModel, SmallVideoView, SmallVideoPresenter> implements SmallVideoView, SmallVideoStdView.OnVideoPlayerListener {
    @BindView(R.id.coorLyout)
    CoordinatorLayout coorLyout;
    @BindView(R.id.constraintlayout)
    ConstraintLayout constraintlayout;
    @BindView(R.id.jzvdstd)
    SmallJzvdstd jzvdStd;
    @BindView(R.id.like_lottie)
    LottieAnimationView likeLottie;
    @BindView(R.id.iv_attention)
    ImageView ivAttention;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.attention_lottie)
    LottieAnimationView attentionLottie;
    @BindView(R.id.vp_share)
    ShareBanner vpShare;
    @BindView(R.id.bottom_comment)
    View bottom_comment;
    @BindView(R.id.bottom_comment_group)
    Group bottomWriteComment;
    @BindView(R.id.tv_like_num)
    TextView tvLikeNum;
    @BindView(R.id.tv_comment_num)
    TextView tvCommentNum;
    @BindView(R.id.tv_share_num)
    TextView tvShareNum;
    @BindView(R.id.tv_name)
    TextView tvName;

    @BindView(R.id.clyout_quanzi)
    ConstraintLayout clyoutCircle;
    @BindView(R.id.circle_cover)
    RoundAngleImageView circleCover;
    @BindView(R.id.circle_name)
    TextView circleName;

    @BindView(R.id.iv_attention_avatar)
    ImageView ivAvatar;
    @BindView(R.id.iv_vip)
    ImageView ivVip;
    @BindView(R.id.lottie_double)
    LottieAnimationView lottieDouble;
    @BindView(R.id.container)
    FrameLayout container;

    @BindView(R.id.like_img)
    ImageView likeImg;
    private int playCompletionTimes;

    private AppCompatActivity activity;
    private String mid;
    private ContentServiceBusiness business;
    private SmallVideoDetailsPopWindow smallVideoDetailsPop;
    private BaseSearchBean videoDetailBean;
    private MoreShareDialog moreShareDialog;
    private SmallVideoCommentPop smallVideoCommentPop;

    public static SmallDetailFragment newInstance(AppCompatActivity activity, String mid) {
        SmallDetailFragment fragment = new SmallDetailFragment();
        fragment.activity = activity;
        fragment.mid = mid;
        return fragment;
    }

    @OnClick({R.id.bottom_comment, R.id.iv_comment, R.id.iv_attention, R.id.tv_title, R.id.iv_back, R.id.like_lottie
            , R.id.clyout_quanzi, R.id.iv_attention_avatar, R.id.iv_more, R.id.tv_name})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_attention_avatar:
                if (StringUtil.canJumpPersonal(videoDetailBean)) {
                    TransitIntent.intentPersonalActivity(videoDetailBean.isBlack,videoDetailBean.getPgcId(), videoDetailBean.getMediaId(), videoDetailBean.getMediaType());
                }
                break;
            case R.id.iv_more:
                shareDialog(false);
                break;
            case R.id.like_lottie:
                videoLike(false);
                break;
            case R.id.bottom_comment:
                comment();
                break;
            case R.id.iv_comment:
                if (videoDetailBean != null && StringUtil.setStrText(videoDetailBean.getCommentSwitch()).equals("0")) {
                    ToastUtil.showShort("当前内容不支持评论");
                    return;
                }
                if (videoDetailBean != null && business != null) {
                    smallVideoCommentPop = new SmallVideoCommentPop(activity, business, videoDetailBean);
                    smallVideoCommentPop.show(bottom_comment);

                    smallVideoCommentPop.setOnDismissListener(new PopupWindow.OnDismissListener() {
                        @Override
                        public void onDismiss() {
                            smallVideoCommentPop.setBackgroundAlpha(1.0f);
                            setComment();
                        }
                    });
                }
                break;
            case R.id.iv_attention:
                videoAttention();
                break;
            case R.id.tv_title:
            case R.id.tv_name:
                if (view != null) {
                    showSmallVideoDetails();
                }
                break;
            case R.id.iv_back:
                if (videoDetailBean != null) {
//                    long publishTime;
//                    if (TextUtils.isEmpty(videoDetailBean.getCreateTimeStamp())) {
//                        publishTime = 0;
//                    } else {
//                        publishTime = Long.parseLong(videoDetailBean.getCreateTimeStamp());
//                    }
//                    SensorsShareBean shareBean = SensorsUtils.getShareBean(videoDetailBean.getCreateTime(), publishTime, videoDetailBean.getId(), videoDetailBean.getTitle(), videoDetailBean.getContentType(), videoDetailBean.getChannel(), videoDetailBean.getChannelTitle(), videoDetailBean.getCategory());
//                    if (videoDetailBean.getVideo() != null && videoDetailBean.getVideo().get(0) != null) {
//                        VideoBean videoBean = videoDetailBean.getVideo().get(0);
//                        shareBean.setAuthor_mediaId(videoDetailBean.getMediaId());
//                        shareBean.setAuthor_type(videoDetailBean.getMediaType());
//                        shareBean.setAuthor_pgcId(videoDetailBean.getPgcId());
//                        shareBean.setAuthor_medianame(videoDetailBean.getMediaName());
//                        SensorsUtils.videoEnd(shareBean, videoDetailBean.getChannel(), videoDetailBean.getChannelTitle(), Double.parseDouble(StringUtil.setIntText(videoBean.getLength())), Integer.valueOf(videoDetailBean.getPlayCount()), playCompletionTimes, jzvdStd.getCurrentPositionWhenPlaying());
//                    }
                }
                activity.finish();
                break;
            case R.id.clyout_quanzi:
                if (videoDetailBean != null && videoDetailBean.getRelatedCircle() != null && videoDetailBean.getRelatedCircle().size() > 0 && videoDetailBean.getRelatedCircle().get(0) != null) {
                    TransitIntent.intentCircleDetailActivtiy( StringUtil.setIntText(videoDetailBean.getRelatedCircle().get(0).getId()));
                }
                break;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fragment_small_video, container, false);
        ButterKnife.bind(this, mView);
        /**
         * 这句话对软键盘不顶起不挤压popuwindow至关重要
         */
        mActivity.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        return mView;
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        StringUtil.setTypeFaceBold(tvName, activity);
        initViewpager();
        business = new ContentServiceBusiness(activity, this);
        jzvdStd.backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                activity.finish();
            }
        });
        jzvdStd.setVisibility(View.VISIBLE);
        backListner();
        lottieDouble.setProgress(1);
        likeLottie.setProgress(1);
    }


    @Override
    public void dealLogicAfterInits() {
        getPresenter().queryAllType(mid);
    }


    @Override
    public SmallVideoModel createModel() {
        return new SmallVideoImpl();
    }

    @Override
    public SmallVideoPresenter createPresenter() {
        return new SmallVideoPresenter();
    }

    @Override
    public void setSmallData(List<BaseSearchBean> videoDetail) {
        if (videoDetail != null && videoDetail.size() > 0) {
            jzvdStd.setVisibility(View.VISIBLE);
            this.videoDetailBean = videoDetail.get(0);
            SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(videoDetailBean);
            UserData.putMyHistory(videoDetailBean);
            smallVideoCommentPop = new SmallVideoCommentPop(activity, business, videoDetailBean);

            if (StringUtil.isOriginUnInderfy(videoDetailBean)) {
                BaseSearchBean.Origin origin = videoDetailBean.getOrigin();
                GlideUtil.showHkCircleImage(origin.getMediaIcon(), ivAvatar);
                tvName.setText("@" + origin.getMediaName());
            } else {
                GlideUtil.showHkCircleImage(videoDetailBean.getMediaIcon(), ivAvatar);
                tvName.setText("@" + videoDetailBean.getMediaName());
            }


            String desc = videoDetailBean.getSummary();
            if (!TextUtils.isEmpty(desc)) {
                desc = desc.replaceAll("\\n", "<br>");
                final int[] start = new int[1];
                final Tag[] myTag = new Tag[1];
                final Editable[] op = new Editable[1];
                SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + desc + "</html>", null, new Html.TagHandler() {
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
                });
                tvTitle.setText(spanned);
            }
            String des = tvTitle.getText().toString();
            String title = videoDetailBean.getTitle();
            SpannableString spannableString = new SpannableString(title + des);
            spannableString.setSpan(new UnderlineSpan(), 0, title.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            tvTitle.setText(spannableString);
//            title = tvTitle.getText().toString();
//            tvTitle.setText(title+des);
            tvShareNum.setText(StringUtil.setWString(videoDetailBean.getShareCount()));
            setVideoLike();
            setComment();
            setFollowType();
            setCircle();
            playVideo();
        } else {
            //当data为空的时候，这些个点击事件会导致jzDataSource.urlsMap空指针，需要屏蔽掉
            jzvdStd.setVisibility(View.GONE);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.GUANZHU_SUCC) {
                if (event.getObject() instanceof UserBean) {
                    UserBean userBean = (UserBean) event.getObject();
                    if (StringUtil.isSame(userBean, videoDetailBean)) {
                        videoDetailBean.setFollowType(event.getParam3() + "");
                        setFollowType();
                    }
                }
            }
        }
    }

    @Override
    public void deleteSucc(String videoId) {
        EventBus.getDefault().post(new MessageEvent(MessageEvent.DELETE_SUCC, videoId));
        activity.finish();
    }

    /**
     * 展示详情
     */
    private void showSmallVideoDetails() {
        if (smallVideoDetailsPop == null) {
            smallVideoDetailsPop = new SmallVideoDetailsPopWindow(activity);
        }
        smallVideoDetailsPop.setBussniss(business);
        smallVideoDetailsPop.setData(videoDetailBean,-1);
        smallVideoDetailsPop.show(bottomWriteComment);
        smallVideoDetailsPop.setAttentionListner(new AttentionListener() {
            @Override
            public void attention(int position, String type) {
                setFollowType();
            }
        });
    }


    private void playVideo() {
        if (videoDetailBean.getVideo() == null) {
            return;
        }
        /**
         * 播放视频
         */
        try {
            jzvdStd.setUp(StringUtil.setStrText(videoDetailBean.getVideo().get(0).getUrl()), "", JzvdStd.SCREEN_NORMAL);
            if (!JZUtils.isWifiConnected(mActivity) && !JzvdStd.WIFI_TIP_DIALOG_SHOWED) {
                jzvdStd.showWifiDialog();
            } else {
                jzvdStd.startVideo();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        StringUtil.sensorUtils(videoDetailBean);
        if (videoDetailBean.getCover() != null && videoDetailBean.getCover().size() > 0) {
            jzvdStd.posterImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            Glide.with(this).load(videoDetailBean.getCover().get(videoDetailBean.getCover().size() - 1)).into(jzvdStd.posterImageView);
        }


        /**双击长按监听
         * 双击没有取消点赞
         * */
        jzvdStd.setVideoFragmentHelper(new SmallJzvdstd.VideoFragmentHelper() {
            @Override
            public void onComplete() {
                if (videoDetailBean != null) {
                    StringUtil.sensorUtils(videoDetailBean);
//                    long publishTime;
//                    if (TextUtils.isEmpty(videoDetailBean.getCreateTimeStamp())) {
//                        publishTime = 0;
//                    } else {
//                        publishTime = Long.parseLong(videoDetailBean.getCreateTimeStamp());
//                    }
//                    SensorsShareBean shareBean = SensorsUtils.getShareBean(videoDetailBean.getCreateTime(), publishTime, videoDetailBean.getId(), videoDetailBean.getTitle(), videoDetailBean.getContentType(), videoDetailBean.getChannel(), videoDetailBean.getChannelTitle(), videoDetailBean.getCategory());
//                    if (videoDetailBean.getVideo() != null && videoDetailBean.getVideo().get(0) != null) {
//                        VideoBean videoBean = videoDetailBean.getVideo().get(0);
//                        shareBean.setAuthor_mediaId(videoDetailBean.getMediaId());
//                        shareBean.setAuthor_type(videoDetailBean.getMediaType());
//                        shareBean.setAuthor_pgcId(videoDetailBean.getPgcId());
//                        shareBean.setAuthor_medianame(videoDetailBean.getMediaName());
//                        SensorsUtils.videoEnd(shareBean, videoDetailBean.getChannel(), videoDetailBean.getChannelTitle(), Double.parseDouble(StringUtil.setIntText(videoBean.getLength())), Integer.valueOf(videoDetailBean.getPlayCount()), playCompletionTimes, jzvdStd.getCurrentPositionWhenPlaying());
//                    }
                }
                ++playCompletionTimes;
            }

            @Override
            public void onDoubleClick(int mDownX, int mDownY) {
                if (videoDetailBean != null && !(videoDetailBean.getUpSwitch() != null && videoDetailBean.getUpSwitch().equals("0"))) {
                    FrameLayout.LayoutParams params = (FrameLayout.LayoutParams) lottieDouble.getLayoutParams();
                    params.leftMargin = mDownX - DensityUtils.dip2px(getContext(), 150);
                    params.topMargin = mDownY - DensityUtils.dip2px(getContext(), 150);
                    lottieDouble.setLayoutParams(params);

                    if (!videoDetailBean.isBlack) {
                        if (!videoDetailBean.isUp) {
                            videoLike(true);
                        }
                    }
                    lottieDouble.playAnimation();
                }
            }

            @Override
            public void onLongClick() {

            }

            @Override
            public void onClickPoster() {

            }
        });
        likeLottie.addAnimatorUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
//                if(animation.getAnimatedFraction()==1f){//动画结束
//                    likeImg.setVisibility(View.VISIBLE);
//                }else{
//                    likeImg.setVisibility(View.GONE);
//                }
            }
        });
    }

    /**
     * 去关注
     */
    private void videoAttention() {
        if (videoDetailBean == null) {
            return;
        }
        business.attention(videoDetailBean.getMediaId(), videoDetailBean.getPgcId(), videoDetailBean.getFollowType(), videoDetailBean.getMediaType(), -1,
                new AttentionListener() {
                    @Override
                    public void attention(int position, String type) {
                        videoDetailBean.setFollowType(type);
                        setFollowView();
                    }
                });
    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    private void videoLike(boolean isDouble) {
        likeImg.setVisibility(View.GONE);
        if (videoDetailBean != null) {
            if (!videoDetailBean.isBlack) {
                likeLottie.playAnimation();
                LikeRequestBean likeRequestBean = LikeRequestBean.getInstance();
                likeRequestBean.setType(1);
                likeRequestBean.setContentType(Constants.TYPE_SMALL_VIDEO);
                likeRequestBean.setRelationId(videoDetailBean.getId());
                likeRequestBean.setPosition(-1);
                likeRequestBean.setChannel_id(videoDetailBean.getChannel());
                likeRequestBean.setChannel_name(videoDetailBean.getChannelTitle());
                likeRequestBean.setCategory(videoDetailBean.getCategory());
                likeRequestBean.setSensorType(videoDetailBean.getSensorType());//肯定是小视频，所以这里写死
                likeRequestBean.setRelatedMediaId(videoDetailBean.getMediaId());
                likeRequestBean.setRelatedMediaType(videoDetailBean.getMediaType());
                likeRequestBean.setRelatedPgcId(videoDetailBean.getPgcId());
                likeRequestBean.setContentTitle(videoDetailBean.getTitle());
                if (isDouble) {
                    likeRequestBean.setLikeType("double");
                } else {
                    likeRequestBean.setLikeType("icon");
                }
                likeRequestBean.setPublishTime(Long.parseLong(videoDetailBean.getCreateTimeStamp()));
                likeRequestBean.setMediaId(videoDetailBean.getMediaId());
                likeRequestBean.setMediaType(videoDetailBean.getMediaType());
                likeRequestBean.setPgcId(videoDetailBean.getPgcId());
                likeRequestBean.setMediaNam(videoDetailBean.getMediaName());
                business.like(likeRequestBean, new LikeListener() {
                    @Override
                    public void like(int type, int position) {
                        videoDetailBean.isUp = (type == 1);
                        int count = Integer.parseInt(StringUtil.setIntText(videoDetailBean.getUpCount()));
                        if (videoDetailBean.isUp) {
                            count = count + 1;
                        } else {
                            if (count >= 1) {
                                count = count - 1;
                            }
                        }
                        videoDetailBean.setUpCount(String.valueOf(count));
                        setVideoLike();
                    }
                });
            } else {
                ToastUtils.showShort("黑名单用户无法操作");
            }
        }
    }

    /**
     * 设置圈子展示
     */
    private void setCircle() {
        if (videoDetailBean.getRelatedCircle() != null && videoDetailBean.getRelatedCircle().size() > 0 && videoDetailBean.getRelatedCircle().get(0) != null) {
            BaseSearchBean.RelatedCircleBean relatedCircleBean = videoDetailBean.getRelatedCircle().get(0);
            clyoutCircle.setVisibility(View.VISIBLE);
            GlideUtil.showHkImage(StringUtil.setStrText(relatedCircleBean.getCover()), circleCover);
            circleName.setText(StringUtil.setStrText(relatedCircleBean.getTitle()));

            ConstraintSet set = new ConstraintSet();
            set.clone(constraintlayout);
            set.connect(tvTitle.getId(), ConstraintSet.LEFT, ConstraintSet.PARENT_ID, ConstraintSet.LEFT);
            set.connect(tvTitle.getId(), ConstraintSet.BOTTOM, R.id.clyout_quanzi, ConstraintSet.TOP, ScreenUtil.dip2px(activity, 13));
            set.applyTo(constraintlayout);
        } else {
            clyoutCircle.setVisibility(View.INVISIBLE);
            ConstraintSet set = new ConstraintSet();
            set.clone(constraintlayout);
            set.connect(tvTitle.getId(), ConstraintSet.LEFT, ConstraintSet.PARENT_ID, ConstraintSet.LEFT);
            set.connect(tvTitle.getId(), ConstraintSet.BOTTOM, R.id.bottom_comment, ConstraintSet.TOP, ScreenUtil.dip2px(activity, 36));
            set.applyTo(constraintlayout);
        }
    }

    /**
     * 设置评论数展示
     */
    private void setComment() {
        if (videoDetailBean == null) {
            return;
        }
        tvCommentNum.setText(StringUtil.setWString(videoDetailBean.getCommentCount()));
    }


    /**
     * 设置点赞展示
     */
    private void setVideoLike() {
        if (videoDetailBean == null || videoDetailBean.isUp == null) {
            return;
        }

        tvLikeNum.setText(StringUtil.setWString(videoDetailBean.getUpCount()));

        if (videoDetailBean.isUp) {
            likeImg.setImageResource(R.mipmap.small_like);
        } else {
            likeImg.setImageResource(R.mipmap.small_unlike);
            likeImg.setVisibility(View.VISIBLE);
        }

        if (videoDetailBean.getUpSwitch() != null && videoDetailBean.getUpSwitch().equals("0")) {
            likeLottie.setVisibility(View.INVISIBLE);
            tvLikeNum.setVisibility(View.INVISIBLE);
            likeImg.setVisibility(View.INVISIBLE);
        } else {
            likeLottie.setVisibility(View.VISIBLE);
            tvLikeNum.setVisibility(View.VISIBLE);
            likeImg.setVisibility(View.VISIBLE);
        }

        if (moreShareDialog != null) {
            moreShareDialog.setShareContent(videoDetailBean, business);
        }
    }

    /**
     * 去收藏
     */
    private void videoCollect() {
        if (business != null) {
            business.collect(StringUtil.setStrText(videoDetailBean.getId()), Constants.TYPE_SMALL_VIDEO, videoDetailBean.isCollect ? 0 : 1, new CollectListener() {
                @Override
                public void collectSuccess(int type) {
                    videoDetailBean.isCollect = type != 0;
//                    SensorsShareBean shareBean = SensorsUtils.getFavoriteBean(String.valueOf(type), Long.parseLong(videoDetailBean.getCreateTimeStamp()), videoDetailBean.getId(), videoDetailBean.getTitle(), videoDetailBean.getContentType(), videoDetailBean.getChannel(), videoDetailBean.getChannelTitle(), videoDetailBean.getCategory(), videoDetailBean.getMediaId(), videoDetailBean.getPgcId(), videoDetailBean.getMediaType(), videoDetailBean.getMediaName());
//                    SensorsUtils.favorite(shareBean);
                    setCollect();
                }
            }, videoDetailBean.getMediaId(), videoDetailBean.getMediaType(), videoDetailBean.getPgcId());
        }
    }

    /**
     * 设置收藏展示
     * 关注标签要设置成INVISIBLE，因为vip图片的位置需要他的占位
     */
    void setCollect() {
        if (videoDetailBean != null) {
            if (moreShareDialog != null){
                moreShareDialog.setShareContent(videoDetailBean, business);
            }
        }
    }

    /**
     * 设置关注展示
     * 关注标签要设置成INVISIBLE，因为vip图片的位置需要他的占位
     */
    void setFollowType() {
        if (StringUtil.isOriginUnInderfy(videoDetailBean)) {
            ivAttention.setVisibility(View.GONE);
            ivVip.setVisibility(View.GONE);
        } else {
//            if (StringUtil.isPgcAndUnVip(videoDetailBean)) {
//                ivAttention.setVisibility(View.GONE);
//                ivVip.setVisibility(View.GONE);
//            } else {
            //关注状态 0:未关注，1已关注,2相互关注 3被关注
            if (StringUtil.isUser(videoDetailBean)) {
                ivAttention.setVisibility(View.INVISIBLE);
            } else {
                if (!TextUtils.isEmpty(videoDetailBean.getFollowType())) {
                    ivAttention.setVisibility("0".equals(videoDetailBean.getFollowType()) || "3".equals(videoDetailBean.getFollowType()) ? View.VISIBLE : View.INVISIBLE);
                } else {
                    ivAttention.setVisibility(View.VISIBLE);
                }
            }
            if (StringUtil.isPgcAndVip(videoDetailBean)) {
                ivVip.setVisibility(View.VISIBLE);
            } else {
                ivVip.setVisibility(View.GONE);
            }
//            }
        }

    }

    /**
     * 关注结果展示
     */
    public void setFollowView() {
        if (StringUtil.isUser(videoDetailBean)) {
            return;
        }
        ToastUtil.showShort("关注成功");
        attentionLottie.setVisibility(View.VISIBLE);
        ivAttention.setVisibility(View.INVISIBLE);
        attentionLottie.playAnimation();
        attentionLottie.addAnimatorListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animator) {

            }

            @Override
            public void onAnimationEnd(Animator animator) {
                attentionLottie.setVisibility(View.INVISIBLE);
            }

            @Override
            public void onAnimationCancel(Animator animator) {

            }

            @Override
            public void onAnimationRepeat(Animator animator) {

            }
        });
    }

    /**
     * 弹出评论
     */
    private void comment() {
        if (videoDetailBean != null && StringUtil.setStrText(videoDetailBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }
        if (UserData.getNowToken() != null) {
            EditTextDialog.getEditTextDialogInstance()
                    .initView(activity, activity.findViewById(R.id.coorLyout), null, null)
                    .setMyOnClickListener(new EditTextDialog.MyOnClickListener() {
                        @Override
                        public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                            sendComment(text);
                        }
                    })
                    .showDialog();
        } else {
            TransitIntent.intentLoginActivity(activity, null);
        }
    }

    /**
     * @param text 评论接口
     */
    private void sendComment(String text) {
        if (!TextUtils.isEmpty(text)) {
            CommentRequestBean requestBean = CommentRequestBean.getInstance();
            requestBean.setContent(text);
            requestBean.setContentType(Constants.TYPE_SMALL_VIDEO);
            if (videoDetailBean != null) {
                requestBean.setRelatedId(videoDetailBean.getId());
                requestBean.setRelatedMediaId(videoDetailBean.getMediaId());
                requestBean.setRelatedMediaType(videoDetailBean.getMediaType());
                requestBean.setRelatedPgcId(videoDetailBean.getPgcId());
                requestBean.setRelatedTitle(videoDetailBean.getTitle());
                if (videoDetailBean.getCover() != null && videoDetailBean.getCover().size() > 0) {
                    requestBean.setRelatedCover(videoDetailBean.getCover().get(0));
                }
            }
            business.sendComment(requestBean, -1, new CommentListener() {
                @Override
                public void comment(PublishCommentBean commentBean, int position) {
                    ToastUtil.showShort("评论成功");
                    commentAddOrDelete(null, -1, true);
                }

                @Override
                public void deleteComment(int position) {
                }
            });
        } else {
            ToastUtil.showShort("评论内容不能为空");
        }
    }

    @Override
    public void commentAddOrDelete(CommentBean cBean, int position, boolean addOrDelete) {
        int count = Integer.parseInt(StringUtil.setIntText(videoDetailBean.getCommentCount()));
        count = count + 1;
        videoDetailBean.setCommentCount(String.valueOf(count));
        setComment();
    }

    private void initViewpager() {
        ShareBannerAdapter shareAdapter = new ShareBannerAdapter(getContext());
        shareAdapter.setOnItemClickListener(new BannerPagerAdapter.onItemClickListener() {
            @Override
            public void onClick(int position) {
                if (videoDetailBean == null) {
                    ToastUtils.showShort("无数据");
                } else {
                    shareDialog(true);
                }
            }
        });
        vpShare.setAdapter(shareAdapter);
        vpShare.setTime(1200);
        vpShare.setScrollDuration(1200);
        vpShare.startAutoPlay();
    }

    private void shareDialog(Boolean onlyTop) {
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(activity, R.style.dialog_style);
        }
        List<String> mShareList = new ArrayList<>();
        mShareList.add(MoreShareDialog.COMMENT);
        mShareList.add(MoreShareDialog.COLLECT);

        if (!(videoDetailBean.getUpSwitch() != null && videoDetailBean.getUpSwitch().equals("0"))) {
            mShareList.add(MoreShareDialog.LIKE);
        }
        if (StringUtil.isUser(videoDetailBean)) {
            mShareList.add(MoreShareDialog.DELETE);
        } else {
            mShareList.add(MoreShareDialog.REPORT);
        }
        moreShareDialog.setShareVisible(mShareList);
        moreShareDialog.setOnlyTop(onlyTop);
        moreShareDialog.setShareContent(videoDetailBean, business);
        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.LIKE:
                        videoLike(false);
                        break;
                    case MoreShareDialog.COLLECT:
                        videoCollect();
                        break;
                    case MoreShareDialog.DELETE:
                        deleteSmallVideo();
                        break;
                    case MoreShareDialog.COMMENT:
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                comment();
                            }
                        }, 100);
                        break;
                }
            }
        });
        moreShareDialog.show();
    }

    private void deleteSmallVideo() {
        new CommonDialog.Builder(mActivity)
                .setTitle("是否删除小视频")
                .setLeftBtnText("我再想想")
                .setRightBtnText("确认")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        videoDelete();
                    }
                })
                .builder().show();
    }

    private void videoDelete() {
        getPresenter().deleteVideo(StringUtil.setStrText(videoDetailBean.getAuditStatus()), videoDetailBean.getId(), StringUtil.setStrText(videoDetailBean.getIsMod()));
    }


    @Override
    public void dissmissControlView() {
    }

    @Override
    public void changeUiShow() {
//        if (behavior.getState() == BottomSheetBehavior.STATE_EXPANDED) {
//            behavior.setState(BottomSheetBehavior.STATE_HIDDEN);
//        }
    }

    @Override
    public void changeUiClean() {
    }

    private void backListner() {
        coorLyout.setFocusable(true);//这个和下面的这个命令必须要设置了，才能监听back事件。
        coorLyout.setFocusableInTouchMode(true);
        coorLyout.setOnKeyListener(new View.OnKeyListener() {
            @Override
            public boolean onKey(View v, int keyCode, KeyEvent event) {
                if (event.getAction() == KeyEvent.ACTION_DOWN) {
                    if (keyCode == KeyEvent.KEYCODE_BACK) {  //表示按返回键 时的操作
//                        if (behavior.getState() == BottomSheetBehavior.STATE_EXPANDED) {
//                            behavior.setState(BottomSheetBehavior.STATE_HIDDEN);
//                            return true;
//                        }
                        return false;    //已处理
                    }
                }
                return false;
            }
        });
    }

    //
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        try {
            if (!isVisibleToUser) {
                JzvdStd.goOnPlayOnPause();
            } else {
                JzvdStd.goOnPlayOnResume();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        try {
            EventBus.getDefault().unregister(this);
            Jzvd.releaseAllVideos();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
