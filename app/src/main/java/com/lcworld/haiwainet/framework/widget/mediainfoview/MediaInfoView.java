package com.lcworld.haiwainet.framework.widget.mediainfoview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.adapter.SearchNewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.mine.adapter.MyAttAdapter;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import org.greenrobot.eventbus.EventBus;

public class MediaInfoView extends LinearLayout implements View.OnClickListener, AttentionListener {

    protected Context context;
    public LinearLayout lins_info;
    protected CircleImageView iv_media;
    protected ImageView iv_vip;
    protected TextView tv_media_name, tv_address, tv_lins, tv_time, tv_attention;
    protected BaseSearchBean baseSearchBean;
    protected AttentionBean attentionBean;
    protected SearchHaikeHaoBean searchHaikeHaoBean;
    protected ContentServiceBusiness business;
    protected MyAttAdapter myAttAdapter;
    protected AttentionListener attentionListener;
    protected boolean isFormatDate;
    protected String keyWord;
    protected int position;
    protected String type;
    protected SearchNewsInfoAdapter searchNewsInfoAdapter;

    public MediaInfoView(Context context) {
        this(context, null);
    }

    public MediaInfoView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MediaInfoView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.context = context;
        initView(context, attrs);
    }

    public void setKeyWord(String keyWord, int position, String type) {
        this.keyWord = keyWord;
        this.position = position;
        this.type = type;
    }

    protected void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = getCreatView();
        lins_info = view.findViewById(R.id.lins_info);
        iv_media = view.findViewById(R.id.iv_media);
        iv_vip = view.findViewById(R.id.iv_vip);
        tv_media_name = view.findViewById(R.id.tv_media_name);
        tv_address = view.findViewById(R.id.tv_address);
        tv_lins = view.findViewById(R.id.tv_lins);
        tv_time = view.findViewById(R.id.tv_time);
        setFont();
        tv_attention = view.findViewById(R.id.tv_attention);
        lins_info.setOnClickListener(this);
        tv_attention.setOnClickListener(this);
    }

    protected View getCreatView() {
        return LayoutInflater.from(context).inflate(R.layout.media_info_view, this, true);
    }

    public void setFont() {
        StringUtil.setTypeFaceBold(tv_media_name, context);
    }


    public void setAddressVisibility(int visibility) {
        tv_address.setVisibility(visibility);
        tv_lins.setVisibility(visibility);
    }

    public void setAttentionVisibility(int visibility) {
        tv_attention.setVisibility(visibility);
    }

    public void setIsFormatDate(boolean isFormatDate) {
        this.isFormatDate = isFormatDate;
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
            case R.id.lins_info:
                if (baseSearchBean != null) {
                    if (StringUtil.canJumpPersonal(baseSearchBean)) {
//                        if (!TextUtils.isEmpty(keyWord)) {
//                            SensorsUtils.searchResultClick(keyWord, position, searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getName(), type);
//                        }
                        TransitIntent.intentPersonalActivity(baseSearchBean.isBlack,baseSearchBean.getPgcId(), baseSearchBean.getMediaId(), baseSearchBean.getMediaType());
                    }
                }
                if (attentionBean != null) {
                    if (StringUtil.canJumpPersonal(attentionBean)) {
//                        if (!TextUtils.isEmpty(keyWord)) {
//                            SensorsUtils.searchResultClick(keyWord, position, searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getName(), type);
//                        }
                        TransitIntent.intentPersonalActivity(false,attentionBean.getPgcId(), attentionBean.getMediaId(), attentionBean.getMediaType());
                    }
                }
                if (searchHaikeHaoBean != null) {
                    if (StringUtil.canJumpPersonal(searchHaikeHaoBean)) {
//                        if (!TextUtils.isEmpty(keyWord)) {
//                            SensorsUtils.searchResultClick(keyWord, position, searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getName(), type);
//                        }
                        TransitIntent.intentPersonalActivity(searchHaikeHaoBean.getBlack(),searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getMediaType());
                    }
                }
                break;
            case R.id.tv_attention:
                if (UserData.getNowToken() != null) {
                    if (searchHaikeHaoBean != null && business != null) {
                        business.attention(searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getMediaId(), searchHaikeHaoBean.getFollowType(), searchHaikeHaoBean.getMediaType(), -1, this);
                    }
                    if (attentionBean != null && business != null) {
                        business.attention(attentionBean.getMediaId(), attentionBean.getPgcId(), attentionBean.getAttentionType(), attentionBean.getMediaType(), -1, this);
                    }
                    if (baseSearchBean != null && business != null) {
                        business.attention(baseSearchBean.getMediaId(), baseSearchBean.getPgcId(), baseSearchBean.getFollowType(), baseSearchBean.getMediaType(), position, this);
                    }
                } else {
                    TransitIntent.intentLoginActivity(context, null);
                }

                break;
        }
    }

    public void setMedia(BaseSearchBean baseSearchBean) {
        this.baseSearchBean = baseSearchBean;
        if (baseSearchBean != null) {
            setAttentionView(baseSearchBean);
            tv_time.setText(DateUtil.getStandardDetailDate(baseSearchBean.getReleaseTime()));
            String countryCode = baseSearchBean.getCountryCode();
            if ("CHN".equals(countryCode)) {
                if (StringUtil.isNotNull(baseSearchBean.getCity())) {
                    tv_address.setText(baseSearchBean.getCity());
                    tv_address.setVisibility(VISIBLE);
                    tv_lins.setVisibility(VISIBLE);
                } else if (StringUtil.isNotNull(baseSearchBean.getCountry())) {
                    tv_address.setText(baseSearchBean.getCountry());
                    tv_address.setVisibility(VISIBLE);
                    tv_lins.setVisibility(VISIBLE);
                } else {
                    tv_address.setVisibility(GONE);
                    tv_lins.setVisibility(GONE);
                }
            } else {
                if (StringUtil.isNotNull(baseSearchBean.getCountry())) {
                    tv_address.setText(baseSearchBean.getCountry());
                    tv_address.setVisibility(VISIBLE);
                    tv_lins.setVisibility(VISIBLE);
                } else {
                    tv_address.setVisibility(GONE);
                    tv_lins.setVisibility(GONE);
                }
            }
            setAttentionStatus(baseSearchBean.getFollowType());
        }
    }


    public void setAtt(Object object, String searchText) {
        if (object instanceof AttentionBean) {
            this.attentionBean = (AttentionBean) object;
            if (attentionBean != null) {
                if (StringUtil.isNotNull(attentionBean.getIcon())) {
                    GlideUtil.showHkCircleImage(attentionBean.getIcon(), iv_media);
                } else {
                    Glide.with(context).load(attentionBean.getIcon()).apply(GlideUtil.mCircleOptions).into(iv_media);
                }

                if ("pgc".equals(StringUtil.setStrText(attentionBean.getMediaType())) && "1".equals(StringUtil.setStrText(attentionBean.getIsIdentification()))) {
                    iv_vip.setVisibility(VISIBLE);
                    tv_attention.setVisibility(VISIBLE);
                } else {//20201028  勇哥银铃-不再做pgc未认证判断
//                    if ("pgc".equals(StringUtil.setStrText(attentionBean.getMediaType())) && !"1".equals(StringUtil.setStrText(attentionBean.getIsIdentification()))) {
//                        tv_attention.setVisibility(GONE);
//                    } else {
                    tv_attention.setVisibility(VISIBLE);
//                    }
                    iv_vip.setVisibility(GONE);
                }

                tv_media_name.setText(StringUtil.setStrText(attentionBean.getName()));
                StringUtil.setTypeFaceBold(tv_media_name, context);
                if (attentionBean.getSignature() == null) {
                    tv_address.setText("暂无简介");
                } else {
                    tv_address.setText(attentionBean.getSignature());
                }
                setAttentionStatus(attentionBean.getAttentionType());
            }
        } else if (object instanceof SearchHaikeHaoBean) {
            this.searchHaikeHaoBean = (SearchHaikeHaoBean) object;
            if (searchHaikeHaoBean != null) {
                if (StringUtil.isNotNull(searchHaikeHaoBean.getIcon())) {
                    GlideUtil.showHkCircleImage(searchHaikeHaoBean.getIcon(), iv_media);
                } else {
                    Glide.with(context).load(searchHaikeHaoBean.getIcon()).apply(GlideUtil.mCircleOptions).into(iv_media);
                }
                if ("pgc".equals(StringUtil.setStrText(searchHaikeHaoBean.getMediaType())) && "1".equals(StringUtil.setStrText(searchHaikeHaoBean.getIsIdentification()))) {
                    iv_vip.setVisibility(VISIBLE);
                    tv_attention.setVisibility(VISIBLE);
                } else {//20201028  勇哥银铃-不再做pgc未认证判断
                    if ("pgc".equals(StringUtil.setStrText(searchHaikeHaoBean.getMediaType())) && !"1".equals(StringUtil.setStrText(searchHaikeHaoBean.getIsIdentification()))) {
                        tv_attention.setVisibility(VISIBLE);
                    } else {
                        tv_attention.setVisibility(VISIBLE);
                    }
                    iv_vip.setVisibility(GONE);
                }

                //需要搜索的时候才有有搜索字样换颜色
                if (TextUtils.isEmpty(searchText)) {
                    tv_media_name.setText(StringUtil.setStrText(searchHaikeHaoBean.getName()));
                } else {
                    tv_media_name.setText(StringUtil.setTextColor(StringUtil.setStrText(searchHaikeHaoBean.getName()), "#44ADFF", searchText));
                }

                StringUtil.setTypeFaceBold(tv_media_name, context);
                if (searchHaikeHaoBean.getSignature() == null) {
                    tv_address.setText("暂无简介");
                } else {
                    tv_address.setText(searchHaikeHaoBean.getSignature());
                }
                setAttentionStatus(searchHaikeHaoBean.getFollowType());
            }
        }
    }

    public void setBusiness(ContentServiceBusiness business, MyAttAdapter myAttAdapter) {
        this.business = business;
        this.myAttAdapter = myAttAdapter;
    }

    public void setSearchBusiness(ContentServiceBusiness business, SearchNewsInfoAdapter searchNewsInfoAdapter) {
        this.business = business;
        this.searchNewsInfoAdapter = searchNewsInfoAdapter;
    }

    @Override
    public void attention(int position, String type) {
        if (searchHaikeHaoBean != null)
            searchHaikeHaoBean.setFollowType(type);
        if (attentionBean != null) {
            attentionBean.setAttentionType(type);
        }
        if (baseSearchBean != null) {
            EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, Integer.parseInt(StringUtil.setIntText(type)), baseSearchBean));
            baseSearchBean.setFollowType(type);
        }

        if (myAttAdapter != null) {
            myAttAdapter.notifyDataSetChanged();
        } else if (searchNewsInfoAdapter != null) {
            searchNewsInfoAdapter.notifyDataSetChanged();
        } else {
            if (baseSearchBean != null) {
                setAttentionStatus(baseSearchBean.getFollowType());
                if (attentionListener != null) {
                    attentionListener.attention(position, baseSearchBean.getFollowType());
                }
            }
        }
    }

    private void setAttentionStatus(String followType) {
        if (tv_attention == null) return;
        StringUtil.setAttention(context, tv_attention, StringUtil.setStrText(followType));
    }

    protected void setAttentionView(BaseSearchBean baseSearchBean) {
        StringUtil.setMediaAndVIP(baseSearchBean, iv_media, tv_media_name, iv_vip, tv_attention);
    }

    public void setAttentionListner(AttentionListener attentionListner) {
        this.attentionListener = attentionListner;
    }

}
