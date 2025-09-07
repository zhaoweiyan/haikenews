package com.lcworld.haiwainet.ui.home.manager;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;


public class TimeListManager {
    private List<BaseSearchBean> mList = new ArrayList<>();
    private Lock listLock = new ReentrantLock(); // 用于保证对mList操作的线程安全
    private Timer timer;
    private Handler handler;

    public TimeListManager() {
        handler = new Handler(Looper.getMainLooper());
        startTimer();
    }

    private void startTimer() {
        timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                listLock.lock(); // 获取锁，保证在更新列表中时间数据时的线程安全
                try {
                    for (BaseSearchBean bean : mList) {
                        if (TimeListManager.endDateCanVisible(bean)) {
                            long remaining = getEndDate(bean);
                            setEndDate(bean, remaining - 1000); // 每分钟减少60*1000毫秒，模拟倒计时
                        }
                    }
                } finally {
                    listLock.unlock(); // 释放锁
                }
            }
        }, 0, 1000);// 这里将任务执行间隔改为60 * 1000毫秒，即每分钟执行一次任务
    }

    public void addTimeBeans(List<BaseSearchBean> newTimeBeans) {
        listLock.lock(); // 获取锁，保证添加数据时的线程安全
        try {
            mList.addAll(newTimeBeans);
        } finally {
            listLock.unlock(); // 释放锁
        }
    }

    public List<BaseSearchBean> getTimeList() {
        listLock.lock(); // 获取锁，保证获取列表数据时的线程安全
        try {
            return new ArrayList<>(mList); // 返回列表的副本，避免外部直接修改内部列表
        } finally {
            listLock.unlock(); // 释放锁
        }
    }

    public void clearBean() {
        mList.clear();
    }

    /**
     * 单独统一的方法，再这里是为了横屏VodControlView和竖屏PagerVideo2Adapter统一在这里实现，方便管理
     *
     * @param bean
     * @return
     */
    public static Boolean endDateCanVisible(BaseSearchBean bean) {
        if (bean != null && bean.getVotes() != null && bean.getVotes().size() > 0 && bean.getVotes().get(0) != null && bean.getVotes().get(0).getEndDate() != null && bean.getVotes().get(0).getEndDate() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public static Long getEndDate(BaseSearchBean bean) {
        if (bean != null && bean.getVotes() != null && bean.getVotes().size() > 0 && bean.getVotes().get(0) != null && bean.getVotes().get(0).getEndDate() != null && bean.getVotes().get(0).getEndDate() > 0) {
            return bean.getVotes().get(0).getEndDate();
        } else {
            return 0l;
        }
    }

    /**
     * 原数据是秒，所以*1000了，所以赋值的时候再除以1000
     *
     * @param bean
     * @param endDate
     */
    public static void setEndDate(BaseSearchBean bean, Long endDate) {
        if (bean != null && bean.getVotes() != null && bean.getVotes().size() > 0 && bean.getVotes().get(0) != null) {
            bean.getVotes().get(0).setEndDate(endDate / 1000);
        }
    }

    public static void setVote(BaseSearchBean bean, FrameLayout flVote, ImageView ivVote) {
        if (TimeListManager.endDateCanVisible(bean)) {
            BaseSearchBean.RelatedVoteBean relatedVoteBean = bean.getVotes().get(0);
            flVote.setVisibility(View.VISIBLE);
            if (relatedVoteBean.getIcon() != null) {
                GlideUtil.showHkImage(relatedVoteBean.getIcon(), ivVote);
            } else {
                ivVote.setImageResource(R.mipmap.icon_video_vote);
            }
        } else {
            flVote.setVisibility(View.GONE);
        }

    }

    public static void setCircle(BaseSearchBean item, FrameLayout flCircle, ImageView ivCircle, ImageView ivIconCircle, TextView tvCircle) {
        if (item != null && item.getRelatedCircle() != null && item.getRelatedCircle().size() > 0 && item.getRelatedCircle().get(0) != null) {
            flCircle.setVisibility(View.VISIBLE);
            BaseSearchBean.RelatedCircleBean relatedCircleBean = item.getRelatedCircle().get(0);
            tvCircle.setText(StringUtil.setStrText(relatedCircleBean.getTitle()));
            if (relatedCircleBean.getCover() != null) {
                GlideUtil.showHkImage(relatedCircleBean.getCover(), ivCircle);
            } else {
                ivCircle.setImageResource(R.mipmap.icon_video_circle);
            }
            if (relatedCircleBean.getIcon() != null) {
                GlideUtil.showHkImage(relatedCircleBean.getIcon(), ivIconCircle);
            } else {
                ivIconCircle.setImageResource(R.mipmap.icon_video_circle);
            }
        } else {
            flCircle.setVisibility(View.GONE);
        }
    }

    public static void updateCircleView(BaseSearchBean bean, int circleDownTime, LinearLayout linVideoCircle, ImageView ivCircle, ImageView ivIconCircle, TextView tvCircle) {
        if (bean != null && bean.getRelatedCircle() != null && bean.getRelatedCircle().size() > 0 && bean.getRelatedCircle().get(0) != null) {
            if (circleDownTime == 0) {
                ivIconCircle.setVisibility(View.GONE);
                linVideoCircle.setVisibility(View.VISIBLE);

                final AnimatorSet animatorSet = new AnimatorSet();
                linVideoCircle.setPivotX(0);
                animatorSet.playTogether(
                        ObjectAnimator.ofFloat(linVideoCircle, "scaleX", 0f, 1f)
                                .setDuration(300)
                );

                animatorSet.addListener(new Animator.AnimatorListener() {
                    @Override
                    public void onAnimationStart(Animator animator) {
                        tvCircle.setVisibility(View.GONE);
                        ivCircle.setVisibility(View.GONE);
                    }

                    @Override
                    public void onAnimationEnd(Animator animator) {
                        tvCircle.setVisibility(View.VISIBLE);
                        ivCircle.setVisibility(View.VISIBLE);
                    }

                    @Override
                    public void onAnimationCancel(Animator animator) {

                    }

                    @Override
                    public void onAnimationRepeat(Animator animator) {

                    }
                });
                animatorSet.start();
            }
        }

    }

    /**
     *   小于1分钟的时候，显示一分钟00：00，然后隐藏flVote，因为最后一分钟必然是00:00
     *   为什么小于2000毫秒，因为倒计时有时候最后不是0，而是889毫秒之类的
     * @param millisUntilFinished
     * @param flVote
     * @param tvTime
     */
    public static void updateCountdownText(long millisUntilFinished, FrameLayout flVote, TextView tvTime) {
        if (millisUntilFinished >= 24 * 60 * 60 * 1000) {
            // 如果时间大于等于24小时，计算天数
            int days = (int) (millisUntilFinished / (24 * 60 * 60 * 1000));
            String timeLeft = days + "天";
            tvTime.setText(timeLeft);
        } else {
            // 如果时间小于24小时，按照小时:分钟格式显示
            int hours = (int) (millisUntilFinished / (60 * 60 * 1000));
            int minutes = (int) ((millisUntilFinished / (60 * 1000)) % 60);
            String timeLeft = String.format("%02d:%02d", hours, minutes);
            tvTime.setText(timeLeft);
        }
        if (millisUntilFinished <= 2000) {
            flVote.setVisibility(View.GONE);
        }

//        int minutes = (int) (millisUntilFinished / 1000 / 60);
//        int seconds = (int) ((millisUntilFinished / 1000) % 60);
//        String timeLeft = String.format("%02d:%02d", minutes, seconds);
//        tvTime.setText(timeLeft);
    }

}
