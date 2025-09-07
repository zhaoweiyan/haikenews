package com.lcworld.haiwainet.ui.home.holder;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.allure.lbanners.utils.ScreenUtils;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.TextViewLinesUtil;
import com.lcworld.haiwainet.framework.util.ThemeConfig;
import com.lcworld.haiwainet.framework.widget.AdShieldDialog;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.ShieldDialog;
import com.lcworld.haiwainet.framework.widget.jzvd.AdListVideoStdView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.adapter.RecommendAdapter;
import com.lcworld.haiwainet.ui.home.adapter.SearchNewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.busines.TopAndBottomFunctionBusiness;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.youth.banner.BannerConfig;
import com.youth.banner.view.BannerViewPager;

import java.util.List;

import cn.jzvd.Jzvd;

public class RecommendAdHolder extends BaseViewHolder {

    private TextView tvShield;
    private ImageView ivVoice;
    private AdListVideoStdView jzvdListVideo;
    private RoundAngleImageView ivImg;
    private FrameLayout flAd;
    public ViewGroup rootView;
    public TextView tvTitle;
    public TextView tvAdvert;
    public ConstraintLayout layout;

    private Context context;
    private BaseViewAdapter adapter;
    private boolean isVideo = false;
    private AdBean adBean;
    private int position;
    private Boolean isVoice = false;

    public RecommendAdHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.jzvdListVideo = rootView.findViewById(R.id.jzvd_list_video);
        this.ivImg = rootView.findViewById(R.id.iv_img);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.tvAdvert = rootView.findViewById(R.id.tv_advert);
        this.flAd = rootView.findViewById(R.id.fl_ad);
        this.tvShield = rootView.findViewById(R.id.tv_shield);
        this.ivVoice = rootView.findViewById(R.id.iv_voice);

        /**
         * 卡片宽高
         */
        int bigImageWidth;
        int bigImageHeight;
        bigImageWidth = AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 32);
        bigImageHeight = bigImageWidth * 9 / 16;
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) flAd.getLayoutParams();
        params.width = bigImageWidth;
        params.height = bigImageHeight;
        params.topMargin = ScreenUtils.dip2px(context, 8);
        /**
         * 充满，清理黑边
         */
        Jzvd.setVideoImageDisplayType(Jzvd.VIDEO_IMAGE_DISPLAY_TYPE_FILL_SCROP);
        flAd.setLayoutParams(params);

        lisnter();

    }

    private void lisnter() {

        rootView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                    RetrofitUtils.getAdStatisticsInstance().advertStatisticsClick(adBean.getId(), adBean.getOrderId(), adBean.getMaterialId()).subscribe();
                }
                TransitIntent.intoDetailPage(context, adBean);
            }
        });

        tvShield.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                uninterestDialog();
            }
        });

        ivVoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickVoice();
            }
        });
    }

    private void uninterestDialog() {
        int[] location = new int[2];
        tvShield.getLocationOnScreen(location);

        // 显示 Dialog
        AdShieldDialog dialog = new AdShieldDialog(context);
        /**
         * dialog位置处理
         */
        Window window = dialog.getWindow();
        WindowManager windowManager = ((Activity) context).getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        if (window != null) {
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.width = (int) (display.getWidth()); //设置宽度
            if (location[1] <= (display.getHeight()) * 3 / 4) {
                int dialogY = location[1] - ScreenUtil.dip2px(context, 5);
                lp.y = dialogY;
                window.setGravity(Gravity.LEFT | Gravity.TOP);
                dialog.isArrowTop(true);
            } else {
                int dialogY = location[1] - ScreenUtil.dip2px(context, 117) - AppUtils.getMeasureHeight(tvShield);
                lp.y = dialogY;
                window.setGravity(Gravity.LEFT | Gravity.TOP);
                dialog.isArrowTop(false);
            }
            window.setAttributes(lp);
        }
        /**
         * 数据处理
         * 举报： 订单 ID，不感兴趣：物料 ID
         */
        if (adBean != null) {
            dialog.setContentId(adBean.getOrderId(), adBean.getMaterialId(), position);
        }
        dialog.setShieldListener(adapter::remove);
        dialog.show(adBean);
    }

    @Override
    public void setData(WrapContent content, int position) {
        this.position = position;
        if (content != null) {
            BaseSearchBean baseSearchBean = (BaseSearchBean) content;
            setAd(baseSearchBean.getAdContentBean());
        }

    }

    @Override
    public void setData(List<Object> payloads) {

    }


    private void setAd(AdContentBean data) {
        if (data == null) {
            return;
        }
        final List<AdBean> materialList = data.getContentMaterialList();
        if (materialList != null && materialList.size() > 0) {
            adBean = materialList.get(0);
            if (adBean == null) {
                return;
            }
            StringUtil.setAdShieldVisible(adBean,tvShield);

            if (StringUtil.isNotNull(adBean.getVideoUrl())) {
                jzvdListVideo.setClick(this, adBean);
                ivImg.setVisibility(View.GONE);
                jzvdListVideo.setVisibility(View.VISIBLE);
                ivVoice.setVisibility(View.VISIBLE);
                GlideUtil.showImageNoFit(adBean.getHorizontal(), jzvdListVideo.posterImageView);
                jzvdListVideo.setUp(adBean.getVideoUrl(), "", Jzvd.SCREEN_NORMAL);
                isVideo = true;
            } else {
                if (adBean.getRatio() > 0) {
                    /**
                     * 卡片宽高
                     */
                    int bigImageWidth;
                    int bigImageHeight;
                    bigImageWidth = AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 32);
                    bigImageHeight = (int) (bigImageWidth / adBean.getRatio());
                    LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) flAd.getLayoutParams();
                    params.width = bigImageWidth;
                    params.height = bigImageHeight;
                    params.topMargin = ScreenUtils.dip2px(context, 8);
                    flAd.setLayoutParams(params);
                }
                ivImg.setVisibility(View.VISIBLE);
                jzvdListVideo.setVisibility(View.GONE);
                ivVoice.setVisibility(View.GONE);
                GlideUtil.showImage(adBean.getHorizontal(), ivImg);
                isVideo = false;
            }
            if (StringUtil.isNotNull(adBean.getTitle())) {
                tvTitle.setText(adBean.getTitle());
                tvTitle.setVisibility(View.VISIBLE);
            } else {
                tvTitle.setVisibility(View.GONE);
            }
            tvAdvert.setText(StringUtil.setStrText(adBean.getAdvertText()));
        }

    }


    public void startPlay() {
        if (isVideo && jzvdListVideo != null) {
            jzvdListVideo.startVideo();
            setVoice();
            if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                RetrofitUtils.getAdStatisticsInstance().advertStatisticsPlay(adBean.getId(), adBean.getOrderId(), adBean.getMaterialId()).subscribe();
            }
        } else {
            if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
                RetrofitUtils.getAdStatisticsInstance().advertStatisticsRead(adBean.getId(), adBean.getOrderId(), adBean.getMaterialId()).subscribe();
            }
        }
    }

    public void validRead() {
        if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
            RetrofitUtils.getAdStatisticsInstance().advertStatisticsValidRead(adBean.getId(), adBean.getOrderId(), adBean.getMaterialId()).subscribe();
        }
    }

    /**
     * 根据声音boolean设置声音状态
     */
    private void setVoice() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (jzvdListVideo == null || jzvdListVideo.mediaInterface == null) {
                    return;
                }
                if (isVoice) {
                    jzvdListVideo.mediaInterface.setVolume(1f, 1f);
                } else {
                    jzvdListVideo.mediaInterface.setVolume(0f, 0f);
                }
            }
        }, 200);

    }

    /**
     * 点击静音
     */
    public void clickVoice() {
        if (jzvdListVideo == null || jzvdListVideo.mediaInterface == null) {
            return;
        }
        if (isVoice) {
            isVoice = false;
            ivVoice.setImageResource(R.mipmap.ad_un_voice);
            jzvdListVideo.mediaInterface.setVolume(0f, 0f);
        } else {
            isVoice = true;
            ivVoice.setImageResource(R.mipmap.ad_voice);
            jzvdListVideo.mediaInterface.setVolume(1f, 1f);
        }
    }


}
