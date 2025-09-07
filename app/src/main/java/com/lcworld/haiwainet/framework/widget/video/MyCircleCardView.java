package com.lcworld.haiwainet.framework.widget.video;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * @author 86156
 */
public class MyCircleCardView extends LinearLayout implements View.OnClickListener {

    private Context mContext;
    @BindView(R.id.cover_image)
    RoundAngleImageView coverImage;

    @BindView(R.id.circle_title)
    TextView circleTitle;

    @BindView(R.id.lin_my)
    LinearLayout linMy;

    @BindView(R.id.lin_all_circle)
    LinearLayout linAllCircle;
    @BindView(R.id.rl_personal)
    RelativeLayout rlPersonal;
    @BindView(R.id.tv_like_count)
    TextView tvLikeCount;
    @BindView(R.id.tv_like_name)
    TextView tvLikeName;
    private CircleBean myCircleBean;

    public MyCircleCardView(Context context) {
        this(context, null);
        this.mContext = context;
    }

    public MyCircleCardView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        this.mContext = context;
    }

    public MyCircleCardView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.mContext = context;
        initView(context, attrs);
    }


    private void initView(Context context, AttributeSet attrs) {
        handleTypedArray(context, attrs);
        View view = LayoutInflater.from(context).inflate(R.layout.my_circle_view, this, true);
        ButterKnife.bind(this, view);
    }


    private void handleTypedArray(Context context, AttributeSet attrs) {
        if (attrs == null) {
            return;
        }
        TypedArray typedArray = context.obtainStyledAttributes(attrs, R.styleable.Behavior);
        typedArray.recycle();
    }


    @OnClick({R.id.lin_my, R.id.lin_all_circle, R.id.rl_personal})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.lin_my:
                if (myCircleBean != null) {
                    TransitIntent.intentCircleDetailActivtiy(myCircleBean.getId());
                }
                break;
            case R.id.lin_all_circle:
                TransitIntent.intentFindCircleActivtiy(null, null, 0, false);
                break;
            case R.id.rl_personal:
                if (myCircleBean != null) {
                    TransitIntent.intentPersonalActivity(false,myCircleBean.getPgcId(), myCircleBean.getMediaId(), myCircleBean.getMediaType());
                }
                break;
        }
    }

    /**
     * 视频列表是随便一个人喜欢就行的数据
     * 海友圈是我喜欢的圈子的数据
     *
     * @param likeCircleCar
     * @param adapter
     */
    public void setData(CircleBean likeCircleCar, BaseViewAdapter adapter) {
        if (circleTitle != null && mContext != null) {
            circleTitle.setTextColor(mContext.getResources().getColor(R.color.a19191B));
        }
        if (likeCircleCar != null) {
            myCircleBean = likeCircleCar;
            GlideUtil.showImage(myCircleBean.getCover(), coverImage);
            circleTitle.setText(StringUtil.setStrText(myCircleBean.getCircleName()));
            if (adapter instanceof RecommendAdapter) {
                linAllCircle.setVisibility(View.GONE);
                rlPersonal.setVisibility(View.VISIBLE);
                tvLikeName.setText(StringUtil.setStrText(likeCircleCar.getMediaName()));
                tvLikeCount.setText("等" + StringUtil.setDiscussionNum(likeCircleCar.getLikeCount()) + "人喜欢");
            } else {
                linAllCircle.setVisibility(View.VISIBLE);
                rlPersonal.setVisibility(View.GONE);
            }
        }
    }


}
