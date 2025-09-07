package com.lcworld.haiwainet.framework.widget.mediainfoview;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import org.greenrobot.eventbus.EventBus;

import xyz.doikki.videoplayer.controller.ControlWrapper;
import xyz.doikki.videoplayer.util.PlayerUtils;

public class TikTokMediaInfoView extends RelativeLayout implements View.OnClickListener, AttentionListener {

    protected Context context;
    protected CircleImageView iv_media;
    protected ImageView iv_vip;
    protected TextView tv_media_name, tv_attention;
    protected BaseSearchBean baseSearchBean;
    protected ContentServiceBusiness business;
    private FrameLayout flUserAvatar;
    protected AttentionListener attentionListener;
    private int position = -1;
    private ControlWrapper mControlWrapper;

    public TikTokMediaInfoView(Context context) {
        this(context, null);
    }

    public TikTokMediaInfoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public TikTokMediaInfoView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.context = context;
        initView(context, attrs);
    }


    protected void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = getCreatView();
        iv_media = view.findViewById(R.id.iv_media);
        iv_vip = view.findViewById(R.id.iv_vip);
        tv_media_name = view.findViewById(R.id.tv_media_name);
        tv_attention = view.findViewById(R.id.tv_attention);
        flUserAvatar = view.findViewById(R.id.fl_user_avatar);
        tv_attention.setOnClickListener(this);
        tv_media_name.setOnClickListener(this);
        flUserAvatar.setOnClickListener(this);
    }

    protected View getCreatView() {
        return LayoutInflater.from(context).inflate(R.layout.tiktok_media_info_view, this, true);
    }

    protected void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Behavior);
        typedArray.recycle();
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_media_name:
            case R.id.fl_user_avatar:
                if (baseSearchBean != null) {
                    if (StringUtil.canJumpPersonal(baseSearchBean)) {
                        TransitIntent.intentPersonalActivity(baseSearchBean.isBlack, baseSearchBean.getPgcId(), baseSearchBean.getMediaId(), baseSearchBean.getMediaType());
                        Activity activity = PlayerUtils.scanForActivity(getContext());
                        if (activity != null && mControlWrapper != null && mControlWrapper.isFullScreen()) {
                            activity.setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                            mControlWrapper.stopFullScreen();
                        }
                    }
                }
                break;
            case R.id.tv_attention:
                if (UserData.getNowToken() != null) {
                    if (baseSearchBean != null && business != null) {
                        business.attention(baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getFollowType(), baseSearchBean.getMediaType(), position, this);
                    }
                } else {
                    TransitIntent.intentLoginActivity(context, null);
                }

                break;
        }
    }

    public void setMedia(BaseSearchBean baseSearchBean, ContentServiceBusiness business, int position) {
        this.baseSearchBean = baseSearchBean;
        this.business = business;
        this.position = position;
        if (baseSearchBean != null) {
            setAttentionView(baseSearchBean);
            setAttentionStatus(baseSearchBean.getFollowType());
        }
    }

    @Override
    public void attention(int position, String type) {
        if (baseSearchBean != null) {
            EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, Integer.parseInt(StringUtil.setIntText(type)), baseSearchBean));
            baseSearchBean.setFollowType(type);
        }
        if (baseSearchBean != null) {
            setAttentionStatus(baseSearchBean.getFollowType());
            if (attentionListener != null) {
                attentionListener.attention(position, baseSearchBean.getFollowType());
            }
        }
    }

    /**
     * cmsg和其他  名称展示不同
     *
     * @param baseSearchBean
     */
    protected void setAttentionView(BaseSearchBean baseSearchBean) {
        if (baseSearchBean.getOrigin() != null && baseSearchBean.getPgcId() != null) {
            tv_attention.setVisibility(GONE);
            flUserAvatar.setVisibility(GONE);
            tv_media_name.setText(StringUtil.setStrText(baseSearchBean.getOrigin().getMediaName()));
        } else {
            tv_attention.setVisibility(VISIBLE);
            flUserAvatar.setVisibility(VISIBLE);
            StringUtil.setMediaAndVIP(baseSearchBean, iv_media, tv_media_name, iv_vip, tv_attention);
        }

    }

    private void setAttentionStatus(String followType) {
        if (tv_attention == null) return;
        StringUtil.setAttention(tv_attention, StringUtil.setStrText(followType));
    }


    public void setAttentionListner(AttentionListener attentionListner) {
        this.attentionListener = attentionListner;
    }

    public void setControlWrapper(ControlWrapper mControlWrapper) {
        this.mControlWrapper = mControlWrapper;
    }
}
