package com.lcworld.haiwainet.framework.widget.video;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class BehavierView extends LinearLayout implements View.OnClickListener {

    private final Context context;
    private BaseSearchBean baseSearchBean;

    @BindView(R.id.iv_avatar)
    CircleImageView iv_avatar;
    @BindView(R.id.iv_attention)
    ImageView iv_attention;
    @BindView(R.id.tv_name)
    TextView tv_name;
    @BindView(R.id.ll_like)
    LinearLayout ll_like;
    @BindView(R.id.ll_comment)
    LinearLayout ll_comment;
    @BindView(R.id.iv_like)
    LottieAnimationView iv_like;
    @BindView(R.id.like_up)
    ImageView likeUp;
    @BindView(R.id.tv_like)
    TextView tv_like;
    @BindView(R.id.tv_comment)
    TextView tv_comment;
    @BindView(R.id.iv_vip)
    ImageView iv_vip;
    @BindView(R.id.tv_listener)
    TextView tvListener;
    private int position;
    private ContentServiceBusiness business;
    private BaseViewAdapter adapter;
    private View rootView;

    public BehavierView(Context context) {
        this(context, null);
    }

    public BehavierView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public BehavierView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.context = context;
        initView(context, attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = LayoutInflater.from(context).inflate(R.layout.behavior_view, this, true);
        ButterKnife.bind(this, view);
        iv_like.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationStart(Animator animation) {
                if (rootView != null && adapter != null) {
                    adapter.setBigLikeAnimation(rootView);
                }
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                updateLikeView();
                try {
                    if (adapter != null)
                        adapter.notifyDataSetChanged();
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        });
    }

    private void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Behavior);
        typedArray.recycle();
    }

    public void setData(Object obj, int position) {
        if (obj instanceof BaseSearchBean) {
            baseSearchBean = (BaseSearchBean) obj;
            this.position = position;
            StringUtil.setTypeFaceBold(tv_name, context);
            setAudioState(baseSearchBean.isPlay);
            StringUtil.setMediaAndVIP(baseSearchBean, iv_avatar, tv_name, iv_vip, iv_attention);

            if ("0".equals(baseSearchBean.getFollowType()) || "3".equals(baseSearchBean.getFollowType())) {
                if (iv_attention.getVisibility() == VISIBLE) {
                    if (StringUtil.isUser(baseSearchBean)) {
                        iv_attention.setVisibility(GONE);
                    } else {
                        iv_attention.setVisibility(VISIBLE);
                    }
                }
            } else {
                iv_attention.setVisibility(GONE);
            }
            updateLikeView();

            int commentCount = Integer.parseInt(StringUtil.setIntText(baseSearchBean.getCommentCount()));
            if (commentCount > 0) {
                tv_comment.setText(StringUtil.setWString(commentCount));
            } else {
                tv_comment.setText("评论");
            }
        }
    }

    public void updateLikeView() {
        if (baseSearchBean == null) {
            return;
        }

        if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
            ll_like.setVisibility(View.INVISIBLE);
        } else {
            ll_like.setVisibility(View.VISIBLE);
        }

        if (Integer.parseInt(StringUtil.setIntText(baseSearchBean.getUpCount())) < 0) {
            baseSearchBean.setUpCount("0");
        }

        if (!TextUtils.isEmpty(baseSearchBean.getUpCount())) {
            if ("0".equals(baseSearchBean.getUpCount())) {
                tv_like.setText("点赞");
            } else {
                tv_like.setText(StringUtil.setWString(baseSearchBean.getUpCount()));
            }
        } else {
            tv_like.setText("点赞");
        }
//        if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
//            likeUp.setImageResource(R.mipmap.icon_circle_like);
//            tv_like.setTextColor(Color.parseColor("#FF3E35"));
//        } else {
//            likeUp.setImageResource(R.mipmap.icon_circle_unlike);
//            tv_like.setTextColor(Color.parseColor("#696A6D"));
//        }
        if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
            iv_like.setImageResource(R.mipmap.zan_like_red);
            tv_like.setTextColor(Color.parseColor("#FF3E35"));
        } else {
            iv_like.setImageResource(R.mipmap.zan_like_gray);
            tv_like.setTextColor(Color.parseColor("#797E8B"));
        }
    }


    @OnClick({R.id.ll_comment, R.id.ll_like, R.id.ll_share, R.id.iv_attention,
            R.id.iv_avatar, R.id.tv_name, R.id.tv_listener})
    public void onClick(View v) {
        if (business == null || baseSearchBean == null) {
            return;
        }
        if (baseSearchBean.isBlack) {
            ToastUtil.showShort("拉黑用户无法操作");
            return;
        }
        switch (v.getId()) {
            case R.id.ll_comment:
                if (UserData.getNowToken() != null) {
                    EditTextDialog editTextDialog = EditTextDialog.getEditTextDialogInstance().initView(context, ll_comment, business, baseSearchBean);
                    editTextDialog.setCommentSuccessListener((dataBean, isHasChild, text, position) -> {
                        baseSearchBean.setCommentCount((Integer.parseInt(StringUtil.setIntText(baseSearchBean.getCommentCount())) + 1) + "");
                        adapter.notifyDataSetChanged();
                    });
                    editTextDialog.showDialog();
                } else {
                    TransitIntent.intentLoginActivity(context, null);
                }

                break;
            case R.id.iv_attention:
                if (UserData.getNowToken() != null) {
                    business.attention(baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getFollowType(), baseSearchBean.getMediaType(), -1,
                            new AttentionListener() {
                                @Override
                                public void attention(int position, String type) {
                                    baseSearchBean.setFollowType(type);
                                    EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, Integer.parseInt(StringUtil.setIntText(type)), baseSearchBean));
                                    if (adapter != null) {
                                        adapter.notifyDataSetChanged();
                                    }
                                }
                            });
                } else {
                    TransitIntent.intentLoginActivity(context, null);
                }

                break;
            case R.id.ll_like:
                setLikeRequest();
                break;
            case R.id.ll_share:
                setShare();
                break;
            case R.id.iv_avatar:
            case R.id.tv_name:
                if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
                    return;
                } else {
                    TransitIntent.intentPersonalActivity(baseSearchBean.isBlack,baseSearchBean.getPgcId(), baseSearchBean.getMediaId(), baseSearchBean.getMediaType());
                }
                break;
            case R.id.tv_listener:
                if (adapter != null) {
                    adapter.getOnCheckedListener().onChecked(!baseSearchBean.isPlay, position);
                }
                break;
        }
    }

    public void setAudioState(Boolean isPlay) {
        if (isPlay) {
            tvListener.setBackground(context.getResources().getDrawable(R.drawable.shape2_0096e0_90));
        } else {
            tvListener.setBackground(context.getResources().getDrawable(R.drawable.shape2_d8d8d8_70));
        }
    }

    public void setBusiness(BaseViewAdapter adapter, ContentServiceBusiness business, View rootView) {
        this.business = business;
        this.adapter = adapter;
        this.rootView = rootView;
    }


    private void setShare() {
        MoreShareDialog moreShareDialog = new MoreShareDialog(context, R.style.dialog_style);
        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.setOnlyTop(true);
        if (baseSearchBean != null && Constants.TYPE_VIDEO.equals(StringUtil.setStrText(baseSearchBean.getContentType()))) {
            List<String> mShareList = new ArrayList<>();
            if (baseSearchBean.getIsPoster() == null || "1".equals(baseSearchBean.getIsPoster())) {
                mShareList.add(MoreShareDialog.HAIBAO);
            }
            moreShareDialog.setShareVisible(mShareList);
        }

        moreShareDialog.setShareClickListener(new MoreShareDialog.ShareClickListener() {
            @Override
            public void shareClick(String shareWay) {
                switch (shareWay) {
                    case MoreShareDialog.LIKE:
                        /**
                         * 视频这里分享弹框没有点赞和评论
                         */
//                        setLikeRequest();
                        break;
                }
            }
        });
        moreShareDialog.show();
    }

    /**
     * 因为是连续点赞，所以不需要判断点赞状态展示动画
     */
    private void setLikeRequest() {

        if (Integer.parseInt(StringUtil.setIntText(baseSearchBean.getUpCount())) < 1) {
            tv_like.setText("1");
            tv_like.setTextColor(Color.parseColor("#FF3E35"));
        }
        iv_like.setComposition(LottieComposition.Factory.fromFileSync(context, "middle_like.json"));
        iv_like.playAnimation();

        LikeRequestBean likeRequestBean = LikeRequestBean.getInstance();
        likeRequestBean.setType(1);
        likeRequestBean.setContentType(baseSearchBean.getContentType());
        likeRequestBean.setRelationId(baseSearchBean.getId());
        likeRequestBean.setPosition(position);
        likeRequestBean.setChannel_id(baseSearchBean.getChannel());
        likeRequestBean.setChannel_name(baseSearchBean.getChannelTitle());
        likeRequestBean.setCategory(baseSearchBean.getCategory());
        likeRequestBean.setSensorType(baseSearchBean.getSensorType());
        likeRequestBean.setRelatedMediaId(baseSearchBean.getMediaId());
        likeRequestBean.setRelatedMediaType(baseSearchBean.getMediaType());
        likeRequestBean.setRelatedPgcId(baseSearchBean.getPgcId());
        likeRequestBean.setLikeType("icon");
        likeRequestBean.setContentTitle(baseSearchBean.getTitle());

        likeRequestBean.setMediaId(baseSearchBean.getMediaId());
        likeRequestBean.setMediaType(baseSearchBean.getMediaType());
        likeRequestBean.setPgcId(baseSearchBean.getPgcId());
        likeRequestBean.setPublishTime(Long.parseLong(baseSearchBean.getCreateTimeStamp()));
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
                if (!iv_like.isAnimating()) {
                    updateLikeView();
                    if (adapter != null)
                        adapter.notifyDataSetChanged();
                }
            }
        });
    }
}
