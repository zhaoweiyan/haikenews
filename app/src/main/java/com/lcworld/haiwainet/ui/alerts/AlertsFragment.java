package com.lcworld.haiwainet.ui.alerts;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import androidx.annotation.NonNull;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.databinding.FragmentAlertsBinding;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomRefreshHeader;
import com.lcworld.haiwainet.framework.widget.switchbutton.SwitchAlertsView;
import com.lcworld.haiwainet.ui.alerts.calendarview.calendar.BaseCalendar;
import com.lcworld.haiwainet.ui.alerts.calendarview.calendar.WeekCalendar;
import com.lcworld.haiwainet.ui.alerts.calendarview.enumeration.DateChangeBehavior;
import com.lcworld.haiwainet.ui.alerts.calendarview.listener.OnCalendarChangedListener;
import com.lcworld.haiwainet.ui.home.activity.ScrollerCalendarActivity;
import com.lcworld.haiwainet.ui.home.adapter.AlertsAdp;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeFigureBean;
import com.lcworld.haiwainet.ui.home.busines.TipAnimate;
import com.lcworld.haiwainet.ui.home.model.FirstTimeModel;
import com.lcworld.haiwainet.ui.home.modelimpl.FirstTimeImpl;
import com.lcworld.haiwainet.ui.home.presenter.FirstTimePresenter;
import com.lcworld.haiwainet.ui.home.view.FirstTimeView;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.joda.time.LocalDate;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import butterknife.ButterKnife;
import mvp.cn.common.DoClickRefreshMvpView;

public class AlertsFragment extends BaseFragment<FirstTimeModel, FirstTimeView, FirstTimePresenter> implements FirstTimeView, OnRefreshLoadMoreListener, DoClickRefreshMvpView {
    private WeekCalendar weekCalendar;
    private RecyclerView rvAlerts;
    private AlertsAdp alertsAdp;
    private SwitchAlertsView alertsSwitch;
    private FragmentAlertsBinding fragmentAlertsBinding;
    private Drawable[] images = new Drawable[12];
    private long startTime;
    private long endTime;
    private long defaultStartTime;
    private long defaultEndTime;
    private String currentDate;
    //    private long currentTime;
    private String selectDate;
    private List<String> dateList;
    private List<String> dateAlertsList;
    private Map<String, List<FirstTimeBean.DataBean>> alertsMap;
    private int currentDayTimes;
    private int lastTimes;
    private boolean isOpen;
    private boolean isFirst = true;
    private String allAlerts = "all";
    private List<FirstTimeBean.DataBean> allAlertsBeanList;
    private List<FirstTimeBean.DataBean> dataList;
    private AdjustLinearLayoutManager linearLayoutManager;
    private CustomSmartRefreshLayout smartRefreshLayout;
    public static final int CALENDAR_CODE = 0x1024;
    public static final int TOGGLE_ON = 1;
    public static final int TOGGLE_OFF = 2;
    private boolean isJumpDate;
    private boolean isNoScrollAnimate;
    private Calendar calendar;
    private int weekDay;
    private boolean isRefresh = false;
    private boolean isMarkCurrentDayTip = true;
    private boolean isMarkJumpDate;
    private boolean isCurrentDay = true;
    private boolean isFirstEnter = true;
    private boolean isTwoWeek = false;
    private boolean isTwoWeekJump = false;
    private boolean isDoClickRefresh = false;
    private TipAnimate tipAnimation;
    private Handler mHandler;
    private Handler mToggleHandler;
    private CustomRefreshHeader refreshHeader;

    @SuppressLint("NewApi")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mHandler = new Handler();
        alertsMap = new HashMap<>();
        allAlertsBeanList = new ArrayList<>();
        dateList = new ArrayList<>();
        dateAlertsList = new ArrayList<>();
        fragmentAlertsBinding = DataBindingUtil.inflate(inflater, R.layout.fragment_alerts, container, false);
        View viewBar = fragmentAlertsBinding.viewBar;
        rvAlerts = fragmentAlertsBinding.rvAlerts;
        refreshHeader = fragmentAlertsBinding.refreshHeader;
        alertsSwitch = fragmentAlertsBinding.alertsSwitch;
        smartRefreshLayout = fragmentAlertsBinding.smartRefreshLayout;
        StringUtil.setTypeFaceBold(fragmentAlertsBinding.tvAlerts, getActivity());
        refreshHeader.setBackGround(getActivity().getResources().getColor(R.color.f7f7f7));
        startEndTime();
        mToggleHandler = new Handler() {
            @Override
            public void handleMessage(@NonNull Message msg) {
                switch (msg.what) {
                    case TOGGLE_ON:
                        alertsAdp.setData(alertsMap.get(allAlerts));
                        if (!selectDate.equals(currentDate)) {
                            long formatLong = DateUtil.getFormatLong(selectDate);
                            scrollToPositionOpen(formatLong);
                        }
                        break;
                    case TOGGLE_OFF:
                        alertsAdp.setData(dataList);
                        if (!selectDate.equals(currentDate)) {
                            long formatLong = DateUtil.getFormatLong(selectDate);
                            scrollToPositionNoOpen(formatLong);
                        }
                        break;
                }
            }
        };
        tipAnimation = new TipAnimate();
        tipAnimation.setOnTipAnimationEndListener(new TipAnimate.TipAnimationEndListener() {
            @Override
            public void onTipAnimationEnd() {
                if (isJumpDate) {
                    weekCalendar.setStartEndDate(DateUtil.getOnlyDateFromMilliseconds(startTime), DateUtil.getOnlyDateFromMilliseconds(endTime));
                    weekCalendar.jumpDate(selectDate);
                    long formatLong = DateUtil.getFormatLong(selectDate);
                    if (isOpen) {
                        scrollToPositionOpen(formatLong);
                    } else {
                        scrollToPositionNoOpen(formatLong);
                    }
                    isJumpDate = false;
                    isNoScrollAnimate = false;
                }
            }
        });
        initImages();
        if (Build.VERSION.SDK_INT >= 19) {
            viewBar.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(mActivity)));
        }
        linearLayoutManager = new AdjustLinearLayoutManager(getActivity());
        linearLayoutManager.setRecyclerView(rvAlerts);
        linearLayoutManager.setMillisecondsPerInch(10);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        rvAlerts.setLayoutManager(linearLayoutManager);
        smartRefreshLayout.setEnableLoadMore(false);
        alertsAdp = new AlertsAdp(getActivity(), this);
        rvAlerts.setAdapter(alertsAdp);
        weekCalendar = fragmentAlertsBinding.weekCalendar;
        ButterKnife.bind(this, mView);
        weekCalendar.setStartEndDate(DateUtil.getOnlyDateFromMilliseconds(startTime), DateUtil.getOnlyDateFromMilliseconds(endTime));
        weekCalendar.setOnCalendarChangedListener(new OnCalendarChangedListener() {
            @Override
            public void onCalendarChange(BaseCalendar baseCalendar, int year, int month, LocalDate localDate, DateChangeBehavior dateChangeBehavior) {
                if (localDate != null) {
                    if (!fragmentAlertsBinding.imgMonth.getDrawable().equals(images[month - 1])) {
                        fragmentAlertsBinding.imgMonth.setImageDrawable(images[month - 1]);
                    }
                    if (isFirst) {
                        return;
                    }
                    String strM;
                    String strD;
                    long formatLong;
                    if (month < 10) {
                        strM = "0" + month;
                    } else {
                        strM = String.valueOf(month);
                    }
                    if (localDate.getDayOfMonth() < 10) {
                        strD = "0" + localDate.getDayOfMonth();
                    } else {
                        strD = String.valueOf(localDate.getDayOfMonth());
                    }
                    selectDate = year + "-" + strM + "-" + strD;
                    formatLong = DateUtil.getFormatLong(selectDate);
                    if (!isOpen) {
                        scrollToPositionNoOpen(formatLong);
                    } else {
                        scrollToPositionOpen(formatLong);
                    }
                }
            }
        });
        alertsSwitch.setOnStateChangedListener(new SwitchAlertsView.OnStateChangedListener() {
            @Override
            public void toggleToOn(SwitchAlertsView view) {
                view.toggleSwitch(true);
                mToggleHandler.sendEmptyMessage(TOGGLE_ON);
                isOpen = true;
            }

            @Override
            public void toggleToOff(SwitchAlertsView view) {
                view.toggleSwitch(false);
                isOpen = false;
                mToggleHandler.sendEmptyMessage(TOGGLE_OFF);
            }
        });
        fragmentAlertsBinding.imgMonth.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(), ScrollerCalendarActivity.class);
                intent.putExtra("currDate", selectDate);
                getActivity().startActivityForResult(intent, CALENDAR_CODE);
                getActivity().overridePendingTransition(R.anim.top_open, 0);
            }
        });
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        return fragmentAlertsBinding.getRoot();
    }

    @SuppressLint("NewApi")
    private void initImages() {
        images[0] = getActivity().getDrawable(R.drawable.icon_m1);
        images[1] = getActivity().getDrawable(R.drawable.icon_m2);
        images[2] = getActivity().getDrawable(R.drawable.icon_m3);
        images[3] = getActivity().getDrawable(R.drawable.icon_m4);
        images[4] = getActivity().getDrawable(R.drawable.icon_m5);
        images[5] = getActivity().getDrawable(R.drawable.icon_m6);
        images[6] = getActivity().getDrawable(R.drawable.icon_m7);
        images[7] = getActivity().getDrawable(R.drawable.icon_m8);
        images[8] = getActivity().getDrawable(R.drawable.icon_m9);
        images[9] = getActivity().getDrawable(R.drawable.icon_m10);
        images[10] = getActivity().getDrawable(R.drawable.icon_m11);
        images[11] = getActivity().getDrawable(R.drawable.icon_m12);
    }

    @Override
    public FirstTimePresenter createPresenter() {
        return new FirstTimePresenter();
    }

    @Override
    public FirstTimeModel createModel() {
        return new FirstTimeImpl();
    }

    @Override
    public void initView(View view) {
    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    @Override
    public void setFirstTimeListData(FirstTimeBean firstTimeBean) {

        alertsMap.clear();
        allAlertsBeanList.clear();
        dateList.clear();
        dateAlertsList.clear();
        dataList = firstTimeBean.getData();
        stopRefresh();
        int size = dataList.size();
        if (isMarkCurrentDayTip) {
            isMarkCurrentDayTip = false;
            currentDayTimes = size;
        }
        if (isMarkJumpDate) {
            lastTimes = size;
        }
        if ((isMarkJumpDate || isFirstEnter) && size > 0) {
            if (isFirstEnter) {
                isFirstEnter = false;
            }
            if (isTwoWeekJump) {
                if (size - currentDayTimes > 0) {
                    fragmentAlertsBinding.tvRefreshTip.setText("已加载" + (size - currentDayTimes) + "条快讯");
                    currentDayTimes = size;
                }
                isTwoWeekJump = false;
            } else {
                fragmentAlertsBinding.tvRefreshTip.setText("已加载" + size + "条快讯");
            }
            tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
            isMarkJumpDate = false;
        }
        if (isRefresh && size - lastTimes > 0 && !isCurrentDay) {
            if (isTwoWeekJump) {
                if (size - currentDayTimes > 0) {
                    fragmentAlertsBinding.tvRefreshTip.setText("更新了" + (size - currentDayTimes) + "条快讯");
                    tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
                }
                isTwoWeekJump = false;
            } else if (isJumpDate) {
                fragmentAlertsBinding.tvRefreshTip.setText("更新了" + size + "条快讯");
                tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
            } else if (!isTwoWeekJump && size - lastTimes > 0) {
                fragmentAlertsBinding.tvRefreshTip.setText("更新了" + (size - currentDayTimes) + "条快讯");
                tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
            }
            lastTimes = size;
            isRefresh = false;
        } else if (isRefresh && size - lastTimes <= 0 && !isCurrentDay) {
            if (isJumpDate && size > 0 && !isTwoWeekJump) {
                fragmentAlertsBinding.tvRefreshTip.setText("更新了" + size + "条快讯");
                tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
            }
            lastTimes = size;
            isRefresh = false;
        } else if (isCurrentDay && size - currentDayTimes > 0) {
            fragmentAlertsBinding.tvRefreshTip.setText("更新了" + (size - currentDayTimes) + "条快讯");
            tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
            currentDayTimes = size;
            lastTimes = size;
            isCurrentDay = false;
        } else if (isCurrentDay && size - currentDayTimes < 0) {
            currentDayTimes = size;
            lastTimes = size;
        } else if (isTwoWeekJump && size - currentDayTimes > 0 && isJumpDate) {
            fragmentAlertsBinding.tvRefreshTip.setText("更新了" + (size - currentDayTimes) + "条快讯");
            tipAnimation.animateTip(getActivity(), fragmentAlertsBinding.tvRefreshTip, 140, 180);
            currentDayTimes = size;
            lastTimes = size;
            isTwoWeekJump = false;
        }
        for (int i = 0; i < size; i++) {
            long sendTime = dataList.get(i).getSendTime();
            String date = DateUtil.getOnlyDateFromMilliseconds(sendTime);
            dateList.add(date);
            if (dataList.get(i).getIsPrimary() == 1) {
                dateAlertsList.add(date);
                allAlertsBeanList.add(dataList.get(i));
                alertsMap.put(allAlerts, allAlertsBeanList);
            }
        }
        if (dataList != null && size > 0 && isJumpDate) {
            long time = dateToStamp(selectDate);
            long dataTime = dataList.get(0).getSendTime();
            if (((startTime <= time && time <= endTime) && !(startTime <= dataTime && dataTime <= endTime))
                    || (!(defaultStartTime <= dataTime && dataTime <= defaultEndTime) && (defaultStartTime <= time && time <= defaultEndTime))) {
                return;
            } else {
                if (isOpen) {
                    alertsAdp.setData(allAlertsBeanList);
                } else {
                    alertsAdp.setData(dataList);
                }
            }
        } else {
            if (isOpen) {
                alertsAdp.setData(allAlertsBeanList);
            } else {
                alertsAdp.setData(dataList);
            }
        }
        linearLayoutManager.scrollToPositionWithOffset(0, 0);
        if (isDoClickRefresh) {
            isDoClickRefresh = false;
        } else {
            if (isJumpDate) {
                long formatLong = DateUtil.getFormatLong(selectDate);
                if (defaultStartTime <= formatLong && formatLong <= defaultEndTime) {
                    if (isOpen) {
                        scrollToPositionOpen(formatLong);
                    } else {
                        scrollToPositionNoOpen(formatLong);
                    }
                    isJumpDate = false;
                    mHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (isOpen) {
                                scrollToPositionOpen(formatLong);
                            } else {
                                scrollToPositionNoOpen(formatLong);
                            }
                            isNoScrollAnimate = false;
                        }
                    }, 1800);
                }
            }
        }

    }

    @Override
    public void setFirstTimeFailed() {
        stopRefresh();
    }


    @Override
    public void setFirstTimeFigureData(FirstTimeFigureBean firstTimeFigureData) {

    }

    public void setJumpDate(String date) {
        long time = dateToStamp(date);
        int week = getWeek(time);
        isNoScrollAnimate = true;
        selectDate = date;
        isCurrentDay = false;
        isTwoWeekJump = false;
        if (startTime <= time && time <= endTime) {
            weekCalendar.jumpDate(date);
            isMarkJumpDate = false;
//            isNoSkipLast = false;
        } else {
            if (defaultStartTime <= time && time <= defaultEndTime) {
//                if (!isTwoWeek) {
//                    isNoSkipLast = false;
//                } else {
//                    isNoSkipLast = true;
                isMarkJumpDate = false;
                if (isTwoWeek) {
//                    isCurrentDay = true;
                    startEndTime();
                    isJumpDate = true;
                    weekCalendar.setStartEndDate(DateUtil.getOnlyDateFromMilliseconds(startTime), DateUtil.getOnlyDateFromMilliseconds(endTime));
                    getPresenter().requstAlertsList("T_content_push_001", startTime / 1000, endTime / 1000);
                    isRefresh = false;
                    isTwoWeek = false;
                    isTwoWeekJump = true;
                }
                weekCalendar.jumpDate(date);
                selectDate = date;
            } else {
                isMarkJumpDate = true;
//                isNoSkipLast = true;
                isTwoWeek = true;
                if (week == 1) {
                    startTime = time;
                    endTime = time + 6 * 24 * 3600 * 1000;
                } else {
                    startTime = time - (week - 1) * 24 * 3600 * 1000;
                    endTime = time + (8 - week) * 24 * 3600 * 1000 - 1000;
                }
                isJumpDate = true;
                weekCalendar.setStartEndDate(DateUtil.getOnlyDateFromMilliseconds(startTime), DateUtil.getOnlyDateFromMilliseconds(endTime));
                weekCalendar.jumpDate(date);
                getPresenter().requstAlertsList("T_content_push_001", startTime / 1000, endTime / 1000);
                isRefresh = false;
            }
        }
    }

    public static int getWeek(long time) {
        Calendar cd = Calendar.getInstance();
        cd.setTime(new Date(time));
        int week = cd.get(Calendar.DAY_OF_WEEK); //获取星期
        return week;
    }

    public static long dateToStamp(String s) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = simpleDateFormat.parse(s);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        long ts = date.getTime();
        return ts;
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {

    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        if (isFirst) {
            startEndTime();
            weekCalendar.setStartEndDate(DateUtil.getOnlyDateFromMilliseconds(startTime), DateUtil.getOnlyDateFromMilliseconds(endTime));
        }
        if (!TextUtils.isEmpty(selectDate)) {
            long time = dateToStamp(selectDate);
            if (defaultStartTime <= time && time <= defaultEndTime && !isJumpDate) {
                isCurrentDay = true;
                startEndTime();
            }
        }
        getPresenter().requstAlertsList("T_content_push_001", startTime / 1000, endTime / 1000);

        //        if (!isNoSkipLast) {
//            if (endTime > currentTime) {
//                weekCalendar.jumpDate(currentDate);
//            } else {
//                weekCalendar.jumpDate(DateUtil.getOnlyDateFromMilliseconds(endTime));
//            }
//        } else {
//            isNoSkipLast = false;
//        }
        if (isFirst) {
            isFirst = false;
        } else {
            isRefresh = true;
        }
    }

    @Override
    public void doClickRefresh() {
        isCurrentDay = true;
        isDoClickRefresh = true;
        startEndTime();
        weekCalendar.setStartEndDate(DateUtil.getOnlyDateFromMilliseconds(startTime), DateUtil.getOnlyDateFromMilliseconds(endTime));
        smartRefreshLayout.autoRefresh();
        weekCalendar.jumpDate(currentDate);
    }

    private void stopRefresh() {
        if (smartRefreshLayout.isLoading()) {
            smartRefreshLayout.finishLoadMore(10);
        }
        if (smartRefreshLayout.isRefreshing()) {
            smartRefreshLayout.finishRefresh();
        }
    }

    private void startEndTime() {
        calendar = Calendar.getInstance();
        weekDay = calendar.get(Calendar.DAY_OF_WEEK);
        currentDate = DateUtil.getOnlyDateFromMilliseconds(System.currentTimeMillis());
        if (isDoClickRefresh) {
            selectDate = currentDate;
        }
        if (weekDay == 1) {
            startTime = DateUtil.getFormatLong(currentDate) - 7 * 24 * 3600 * 1000;
            endTime = System.currentTimeMillis() + 6 * 24 * 3600 * 1000 - 1000;
        } else {
            int i = Integer.valueOf(weekDay);
            startTime = DateUtil.getFormatLong(currentDate) - (6 + i) * 24 * 3600 * 1000;
            endTime = System.currentTimeMillis() + (7 - i) * 24 * 3600 * 1000;
        }
        defaultStartTime = startTime;
        defaultEndTime = endTime;
    }

    private void scrollToPositionNoOpen(long formatLong) {
        if (dateList != null) {
            int index = dateList.indexOf(selectDate);
            while (index == -1 && formatLong >= startTime) {
                formatLong = formatLong - 24 * 3600 * 1000;
                String dateTime = DateUtil.getOnlyDateFromMilliseconds(formatLong);
                index = dateList.indexOf(dateTime);
            }
            if (index != -1) {
                if (isNoScrollAnimate) {
                    linearLayoutManager.scrollToPositionWithOffset(index, 0);
                } else {
                    linearLayoutManager.scrollToPosition(index);
                }
            } else {
                if (dateList.size() - 1 >= 0) {
                    if (isNoScrollAnimate) {
                        linearLayoutManager.scrollToPositionWithOffset(dateList.size() - 1, 0);
                    } else {
                        linearLayoutManager.scrollToPosition(dateList.size() - 1);
                    }
                }
            }
        }
    }

    private void scrollToPositionOpen(long formatLong) {
        if (dateAlertsList != null) {
            int index = dateAlertsList.indexOf(selectDate);
            while (index == -1 && formatLong >= startTime) {
                formatLong = formatLong - 24 * 3600 * 1000;
                String dateTime = DateUtil.getOnlyDateFromMilliseconds(formatLong);
                index = dateAlertsList.indexOf(dateTime);
            }
            if (index != -1) {
                if (isNoScrollAnimate) {
                    linearLayoutManager.scrollToPositionWithOffset(index, 0);
                } else {
                    linearLayoutManager.scrollToPosition(index);
                }
            } else {
                if (dateAlertsList.size() - 1 > 0) {
                    if (isNoScrollAnimate) {
                        linearLayoutManager.scrollToPositionWithOffset(dateAlertsList.size() - 1, 0);
                    } else {
                        linearLayoutManager.scrollToPosition(dateAlertsList.size() - 1);
                    }
                }
            }
        }
    }

    public void refresh() {
        if (rvAlerts != null) {
            isMarkJumpDate = false;
            doClickRefresh();
        }
    }

    @Override
    public void onDetach() {
        super.onDetach();
        if (linearLayoutManager != null)
            linearLayoutManager.removeHandler();
        if (mHandler != null)
            mHandler.removeCallbacksAndMessages(null);
    }
}
