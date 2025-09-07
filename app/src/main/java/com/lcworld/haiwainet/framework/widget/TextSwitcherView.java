package com.lcworld.haiwainet.framework.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;

import com.airbnb.lottie.LottieAnimationView;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.AppointmentBean;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class TextSwitcherView extends ViewSwitcher implements ViewSwitcher.ViewFactory, View.OnClickListener {
    private Context context;
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                updateText();  //更新TextSwitcherd显示内容;
            }
        }
    };

    private ScheduledExecutorService executorService = new ScheduledThreadPoolExecutor(1);
    private List<BaseSearchBean> list;
    private boolean isPause = false;

    public TextSwitcherView(Context context) {
        super(context);
        this.context = context;
        init();
    }

    public TextSwitcherView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
        init();
    }

    /**
     * long initialDelay,  初识延迟时间
     * long delay,  每次延迟时间的间隔
     */
    private void init() {
        this.setOnClickListener(this);
        this.setFactory(this);
        this.setInAnimation(AnimationUtils.loadAnimation(context, R.anim.in_animation));
        this.setOutAnimation(AnimationUtils.loadAnimation(context, R.anim.out_animation));
        executorService.scheduleWithFixedDelay(() -> {
            if (!isPause) {
                mHandler.sendEmptyMessage(1);
            }
        }, 2, 10, TimeUnit.SECONDS);
    }

    public void setResources(List<BaseSearchBean> list) {
        this.list = list;
        setCurrent();
    }

    @Override
    public void onClick(View v) {
        if (list != null && list.size() > 0) {
            int position = index % list.size() - 1;
            if (position < 0) {
                position = list.size() - 1;
            }
            BaseSearchBean dataBean = list.get(position);
            if (v.getId() == R.id.live_state__bg) {
                TransitIntent.intentPersonalActivity(dataBean.isBlack,dataBean.getPgcId(), dataBean.getMediaId(), dataBean.getMediaType());
            } else {
                Bundle bundle = new Bundle();
                bundle.putString("contentCode", dataBean.getId());
                bundle.putString("contentType", dataBean.getContentType());
                TransitIntent.intentLiveDetailsActivity(bundle);
            }

        }
    }

    private int index;


    @Override
    public View makeView() {
        View view = LayoutInflater.from(context).inflate(R.layout.item_live_card, null, false);
        ViewHolder viewHolder = new ViewHolder();
//        viewHolder.liveIng = view.findViewById(R.id.live_ing);
        viewHolder.ivIng = view.findViewById(R.id.iv_ing);
        viewHolder.linStateBg = view.findViewById(R.id.lin_state_bg);
        viewHolder.liveStateBg = view.findViewById(R.id.live_state__bg);
        viewHolder.tvLiveUser = view.findViewById(R.id.tv_live_user);
        viewHolder.tvLiveState = view.findViewById(R.id.tv_live_state);
        viewHolder.tvLiveName = view.findViewById(R.id.tv_live_name);
        view.setTag(viewHolder);
        return view;
    }

    @SuppressLint({"NewApi", "WrongConstant"})
    private void setCurrent() {
        View view = getCurrentView();
        setData(view, false);
    }

    private void updateText() {
        View view = getNextView();
        setData(view, true);
    }

    private void setData(View view, boolean isNextView) {
        if (list != null && list.size() > 0) {
            BaseSearchBean bean = list.get(index++ % list.size());
            if (bean != null) {
                ViewHolder viewHolder = (ViewHolder) view.getTag();
                viewHolder.tvLiveName.setText(StringUtil.setStrText(bean.getTitle()));

                if (StringUtil.isOriginUnInderfy(bean)) {
                    BaseSearchBean.Origin origin = bean.getOrigin();
                    if (origin != null) {
                        viewHolder.tvLiveUser.setText(StringUtil.setStrText(origin.getMediaName()));
                    } else {
                        viewHolder.tvLiveUser.setText("");
                    }
                } else {
                    viewHolder.tvLiveUser.setText(StringUtil.setStrText(bean.getMediaName()));
                }

                viewHolder.tvLiveState.setTextColor(context.getResources().getColor(R.color.a3d4ca0_50));

                if (StringUtil.isNotNull(bean.getLiveStatus())) {
                    switch (bean.getLiveStatus()) {
                        case "3":
                            remindUI(viewHolder, bean);
                            break;
                        case "4":
                        case "5":
                            /**
                             * home_red.json  动画就能显示
                             * live_home.json 就无法显示，不知道为啥，等大宝的新动画吧
                             */
                            // 4:直播中, appointment_bg
                            viewHolder.tvLiveState.setText("直播中");
                            viewHolder.ivIng.setVisibility(View.VISIBLE);
//                            viewHolder.liveIng.setVisibility(View.GONE);
//                            viewHolder.liveIng.setImageAssetsFolder("images");
//                            viewHolder.liveIng.playAnimation();
                            viewHolder.linStateBg.setBackground(null);
                            viewHolder.linStateBg.setPadding(ScreenUtil.dip2px(context, 6), ScreenUtil.dip2px(context, 2), 0, ScreenUtil.dip2px(context, 2));
                            break;
                        case "6":
                            setOtherLiveState(viewHolder, "已结束");
                            break;
                        case "8":
                            setOtherLiveState(viewHolder, "回看");
                            break;
                        default:
                            setOtherLiveState(viewHolder, "");
                            break;
                    }
                } else {
                    setOtherLiveState(viewHolder, "");
                }

                setLisnter(viewHolder, bean);

                if (isNextView) {
                    showNext();
                }
            }
        }

        if (list == null || list.size() < 2) {
            isPause = true;
        } else {
            isPause = false;
        }
    }

    private void setOtherLiveState(ViewHolder viewHolder, String str) {
        int dp6 = ScreenUtil.dip2px(context, 6);
        int dp2 = ScreenUtil.dip2px(context, 2);
        viewHolder.tvLiveState.setText(str);
//      viewHolder.liveIng.setVisibility(View.GONE);
        viewHolder.ivIng.setVisibility(View.GONE);
        viewHolder.linStateBg.setBackground(null);
        viewHolder.linStateBg.setPadding(dp6, dp2, 0, dp2);
    }

    private void remindUI(ViewHolder viewHolder, BaseSearchBean bean) {
        viewHolder.tvLiveState.setTextColor(Color.WHITE);
        viewHolder.linStateBg.setPadding(ScreenUtil.dip2px(context, 6), ScreenUtil.dip2px(context, 1), ScreenUtil.dip2px(context, 6), ScreenUtil.dip2px(context, 1));
        if (bean.getIsRemind()) {
            viewHolder.tvLiveState.setText("已预约");
            viewHolder.linStateBg.setBackground(context.getResources().getDrawable(R.drawable.shape2_3d4ca0_60));
        } else {
            viewHolder.tvLiveState.setText("预约");
            viewHolder.linStateBg.setBackground(context.getResources().getDrawable(R.drawable.shape2_3d4ca0));
        }
//        viewHolder.liveIng.setVisibility(View.GONE);
        viewHolder.ivIng.setVisibility(View.GONE);

    }

    private void setLisnter(ViewHolder viewHolder, BaseSearchBean bean) {
        viewHolder.liveStateBg.setOnClickListener(this);
        viewHolder.tvLiveState.setOnClickListener(v -> {
            if (UserData.getNowToken() == null) {
                TransitIntent.intentLoginActivity(context, Constants.TYPE_LIVE);
            } else {
                if ("3".equals(StringUtil.setStrText(bean.getLiveStatus()))) {
                    String appointmentStatus;
                    appointmentStatus = bean.getIsRemind() ? "2" : "1";
                    RetrofitUtils.getBaseAppInstance().getMessageSubrecords(StringUtil.setStrText(bean.getId()), StringUtil.setStrText(bean.getContentType()), "sysMsg", "R_sub_CT017", appointmentStatus).subscribe(new RxSubscriberCallBack<AppointmentBean>(null) {
                        @Override
                        public void onFailed(String message) {

                        }

                        @Override
                        public void onSuccess(AppointmentBean appointmentBean) {
                            if (appointmentBean != null && appointmentBean.getData() != null) {
                                AppointmentBean.DataBean appointmentBeanData = appointmentBean.getData();
                                if ("1".equals(StringUtil.setStrText(appointmentBeanData.getStatus()))) {
                                    bean.setIsRemind(true);
                                    remindUI(viewHolder, bean);
                                } else {
                                    bean.setIsRemind(false);
                                    remindUI(viewHolder, bean);
                                }

                            }

                        }
                    });
                }
            }
        });

    }


    public static class ViewHolder {
        //        LottieAnimationView liveIng;
        ImageView ivIng;
        LinearLayout liveStateBg, linStateBg;
        TextView tvLiveUser, tvLiveState, tvLiveName;
    }
}
