package com.lcworld.haiwainet.ui.home.holder;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Handler;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.allure.lbanners.utils.ScreenUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.ali.AdAliBean;
import com.lcworld.haiwainet.ali.AdContentBean;
import com.lcworld.haiwainet.ali.BaseAdBean;
import com.lcworld.haiwainet.ali.OkHttpClientAd;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.jzvd.AdAliListVideoStdView;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import cn.jzvd.Jzvd;

public class RecommendAdAliHolder extends BaseViewHolder {

    private View ivShield;
    private ImageView ivVoice;
    private AdAliListVideoStdView jzvdListVideo;
    private RoundAngleImageView ivImg;
    private FrameLayout flAd;
    public ViewGroup rootView;
    public TextView tvTitle;
    public TextView tvAdvert;
    public ConstraintLayout layout;

    private Context context;
    private BaseViewAdapter adapter;
    private boolean isVideo = false;
    private int position;
    private Boolean isVoice = false;
    private AdAliBean adAlBean;

    public RecommendAdAliHolder(View itemView, Context context, BaseViewAdapter adapter) {
        super(itemView);
        this.rootView = (ViewGroup) itemView;
        this.context = context;
        this.adapter = adapter;
        this.jzvdListVideo = rootView.findViewById(R.id.jzvd_list_video);
        this.ivImg = rootView.findViewById(R.id.iv_img);
        this.tvTitle = rootView.findViewById(R.id.tv_title);
        this.tvAdvert = rootView.findViewById(R.id.tv_advert);
        this.flAd = rootView.findViewById(R.id.fl_ad);
        this.ivShield = rootView.findViewById(R.id.iv_shield);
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
//                TransitIntent.intoDetailPage(context, adBean);
                jumpToAd();

            }
        });

        ivShield.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                uninterestDialog();
            }
        });

        ivVoice.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                clickVoice();
            }
        });
    }


    public void jumpToAd() {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        executorService.submit(() -> {
            /**
             * 点击反馈打点curl
             */
            long stm = 0;
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                stm = Instant.now().getEpochSecond();
            }
            List<String> curls = adAlBean.getCurl();
            List<String> turls = adAlBean.getTurl();
            List<String> processedCurls = new ArrayList<>();
            if (turls.size() == 1) {
                // H5 广告
                for (String curl : curls) {
                    String processedcUrl = curl.replace("{TS}", String.valueOf(stm));
                    processedCurls.add(processedcUrl);
                }
            } else if (turls.size() == 2) {
                // 下载广告
                int index = 0;
                for (String curl : curls) {
                    String processedcUrl = curl.replace("{TS}", String.valueOf(stm)) + "&hc_subid=" + index;
                    processedCurls.add(processedcUrl);
                    index++;
                }
            }

            OkHttpClientAd.sendVurls(processedCurls, 10000, 5000);

            /**
             * 和点击打点一起，调端反馈打点curl
             */
            String schemeFeedbackUrl = adAlBean.getScheme_feedback_url();
            if (schemeFeedbackUrl != null) {
                long clickstm = 0;
                if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                    clickstm = Instant.now().getEpochSecond();
                    String newUrl = schemeFeedbackUrl + "&event=scheme&appcode=0&jump_type=2&clickstm=" + clickstm;
                    OkHttpClientAd.sendGet(newUrl, 10000, 5000);
                }
            }

            /**
             * 微信小程序非空，则跳转微信小程序
             * 不非空，则跳转下载市场或者其他H5页面
             */
            String jumpAppUrl = null;
            com.lcworld.haiwainet.ali.AdContentBean adContent = adAlBean.getAd_content();
            if (StringUtil.isNotNull(adContent.getMini_app_id()) && StringUtil.isNotNull(adContent.getMini_app_path())) {
                // 构建微信小程序的跳转链接
                IWXAPI api = WXAPIFactory.createWXAPI(context, Constants.WECHAT_APP_ID, false);
                WXLaunchMiniProgram.Req req = new WXLaunchMiniProgram.Req();
                req.userName = adContent.getMini_app_id(); // 小程序的原始ID
                req.path = adContent.getMini_app_path(); // 页面路径
                // 发送请求
                api.sendReq(req);
            } else {
                if (StringUtil.isNotNull(adContent.getScheme_url_ad())) {
                    jumpAppUrl = adContent.getScheme_url_ad();
                } else if (StringUtil.isNotNull(adContent.getScheme())) {
                    jumpAppUrl = adContent.getScheme();
                } else if (turls != null) {
                    if (turls.size() >= 2) {
                        jumpAppUrl = turls.get(1);
                    } else {
                        jumpAppUrl = turls.get(0);
                    }
                }
                /**
                 * ksnebula://search?keyword=%E7%9F%AD%E5%89%A7&source=EXT_mix&growth_channel_id=280997791&openFrom=ANDROID_UC_ZWKJ_NRXXLZT_CPC_DIY36188
                 */
                if (jumpAppUrl == null) return;
                if (jumpAppUrl.startsWith("https://") || jumpAppUrl.startsWith("http://")) {
                    Intent intent1 = new Intent(Intent.ACTION_VIEW, Uri.parse(jumpAppUrl));
                    context.startActivity(intent1);
                } else {
                    if (isAppInstalled(context, jumpAppUrl)) {
                        try {
                            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(jumpAppUrl));
                            context.startActivity(intent);
                        } catch (Exception e) {
                            jumpToTurs(turls);
                        }
                    } else {
                        jumpToTurs(turls);
                    }
                }
            }
        });
        executorService.shutdown();

    }

    private void jumpToTurs(List<String> turls) {
        if (turls != null) {
            if (turls.size() >= 1) {
                Intent intent1 = new Intent(Intent.ACTION_VIEW, Uri.parse(turls.get(0)));
                context.startActivity(intent1);
            }
        }
    }

    public static boolean isAppInstalled(Context context, String protocol) {
        final PackageManager packageManager = context.getPackageManager();
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(protocol));
        List<ResolveInfo> resolveInfos = packageManager.queryIntentActivities(intent, 0);
        return resolveInfos != null && resolveInfos.size() > 0;
    }

//    private void uninterestDialog() {
//        int[] location = new int[2];
//        ivShield.getLocationOnScreen(location);
//
//        // 显示 Dialog
//        AdShieldDialog dialog = new AdShieldDialog(context);
//        /**
//         * dialog位置处理
//         */
//        Window window = dialog.getWindow();
//        WindowManager windowManager = ((Activity) context).getWindowManager();
//        Display display = windowManager.getDefaultDisplay();
//        if (window != null) {
//            WindowManager.LayoutParams lp = window.getAttributes();
//            lp.width = (int) (display.getWidth()); //设置宽度
//            if (location[1] <= (display.getHeight()) * 3 / 4) {
//                int dialogY = location[1] - ScreenUtil.dip2px(context, 5);
//                lp.y = dialogY;
//                window.setGravity(Gravity.LEFT | Gravity.TOP);
//                dialog.isArrowTop(true);
//            } else {
//                int dialogY = location[1] - ScreenUtil.dip2px(context, 117) - AppUtils.getMeasureHeight(ivShield);
//                lp.y = dialogY;
//                window.setGravity(Gravity.LEFT | Gravity.TOP);
//                dialog.isArrowTop(false);
//            }
//            window.setAttributes(lp);
//        }
//        /**
//         * 数据处理
//         */
//        if (adAliBean != null && StringUtil.isNotNull(adAliBean.getId())) {
//            dialog.setContentId(adAliBean.getId(), position);
//        }
//        dialog.setShieldListener(adapter::remove);
//        dialog.show(adAliBean);
//    }

    @Override
    public void setData(WrapContent content, int position) {
        this.position = position;
        if (content != null) {
            BaseSearchBean baseSearchBean = (BaseSearchBean) content;
            setAd(baseSearchBean.getAdAliContentBean());
        }

    }

    @Override
    public void setData(List<Object> payloads) {

    }


    public void setAd(AdAliBean adAliBean) {
        if (adAliBean != null) {
            adAlBean = adAliBean;
            AdContentBean adContent = adAliBean.getAd_content();
            if (adContent == null) {
                return;
            }
            if (StringUtil.isNotNull(adContent.getOneVideoAliyun())) {
                String oneVideoAliyun = adContent.getOneVideoAliyun();
                if (oneVideoAliyun == null) {
                    return;
                }
                // 提取内部的 JSON 对象字符串
                int startIndex = oneVideoAliyun.indexOf("{");
                int endIndex = oneVideoAliyun.lastIndexOf("}");
                String innerJson = oneVideoAliyun.substring(startIndex, endIndex + 1);
                Gson gson = new Gson();
                JsonObject jsonObject = gson.fromJson(innerJson, JsonObject.class);
                String ldValue = jsonObject.get("LD").getAsString();
                jzvdListVideo.setUp(ldValue, "", Jzvd.SCREEN_NORMAL);

                jzvdListVideo.setClick(this, adContent);
                ivImg.setVisibility(View.GONE);
                jzvdListVideo.setVisibility(View.VISIBLE);
                ivVoice.setVisibility(View.VISIBLE);
                GlideUtil.showImageNoFit(adContent.getImg_1(), jzvdListVideo.posterImageView);

                isVideo = true;
            } else {
                int videoWidth = Integer.parseInt(StringUtil.setIntText(adContent.getImg_1_w()));
                int videoHeight = Integer.parseInt(StringUtil.setIntText(adContent.getImg_1_h()));
                float ratio = 0;
                if (videoHeight != 0) {
                    ratio = (float) videoWidth / videoHeight;
                }

                if (ratio > 0) {
                    /**
                     * 卡片宽高
                     */
                    int bigImageWidth;
                    int bigImageHeight;
                    bigImageWidth = AppUtils.getScreenWidth(context) - DensityUtils.dip2px(context, 32);
                    bigImageHeight = (int) (bigImageWidth / ratio);
                    LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) flAd.getLayoutParams();
                    params.width = bigImageWidth;
                    params.height = bigImageHeight;
                    params.topMargin = ScreenUtils.dip2px(context, 8);
                    flAd.setLayoutParams(params);
                }
                ivImg.setVisibility(View.VISIBLE);
                jzvdListVideo.setVisibility(View.GONE);
                ivVoice.setVisibility(View.GONE);
                GlideUtil.showImage(adContent.getImg_1(), ivImg);
                isVideo = false;
            }
            tvTitle.setVisibility(View.GONE);
        }

    }


    public void startPlay() {
        if (isVideo && jzvdListVideo != null) {
            jzvdListVideo.startVideo();
            setVoice();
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
