package com.lcworld.haiwainet.framework.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.core.content.ContextCompat;

import com.aliyun.svideo.base.utils.FastClickUtil;
import com.lcworld.haiwainet.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;


/**
 * =====作者=====
 * 许英俊
 * =====时间=====
 * 2017/12/25.
 */

//1、继承RelativeLayout
public class ChristmasView extends RelativeLayout implements View.OnClickListener {

    private BezierTimerTask mProgressTimerTask;
    private Timer timer;
    private Context context;
    //2、准备几张点赞图片
    private int[] christmas_drawable = {R.mipmap.bezier_awk, R.mipmap.bezier_xin_green, R.mipmap.bezier_xin_huang
            , R.mipmap.bezier_xin_red, R.mipmap.bezier_xin_zi, R.mipmap.bezier_xiao
            , R.mipmap.bezier_xianqi, R.mipmap.bezier_tiaopi, R.mipmap.bezier_like
            , R.mipmap.bezier_kuxiaobude, R.mipmap.bezier_cool, R.mipmap.bezier_xin_blue};
    //随机数种子
    private Random random = new Random();
    //View的宽高
    private int width, height;
    //图片的宽高
    private int drawableWidth, drawableHeight;
    private Thread thread;
    private int idx;
    private int num;
    private List<Integer> intList = new ArrayList<>();
    int[] x = new int[christmas_drawable.length];
    private PlayEndListener endListener;
    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            if (msg.what == 10) {
                int num = msg.arg1;
                ++idx;
                if (idx <= num) {
                    addChristmas(context);
                    if (!isOnclick && threadShut) {
                        Message message = Message.obtain();
                        message.what = 10;
                        message.arg1 = msg.arg1;
                        mHandler.sendMessageDelayed(message, 300);
                    }
                }
            } else if (msg.what == 2) {
                ++idx;
                if (isOnclick && threadShut) {
                    addChristmas(context);
                    if (idx <= christmas_drawable.length) {
                        Message message = Message.obtain();
                        message.what = 2;
                        message.arg1 = msg.arg1;
                        mHandler.sendMessageDelayed(message, 300);
                    }
                    if (idx == 12 && endListener != null){
                        mHandler.sendEmptyMessageDelayed(3, 1000);
                    }
                }
            } else if (msg.what == 1) {
                if (!threadShut) {
                    threadShut = true;
                }
            }else if (msg.what == 3){
                endListener.playEnd(ChristmasView.this);
            }
        }
    };
    private boolean threadShut = true;
    private boolean isOnclick;

    public ChristmasView(Context context) {
        this(context, null);
    }

    public ChristmasView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ChristmasView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);

        this.context = context;
        //3、设置点击事件
        setOnClickListener(this);
        //4、获取点赞图片的宽高
        Drawable drawable = ContextCompat.getDrawable(context, R.mipmap.bezier_xin_blue);
        drawableWidth = drawable.getIntrinsicWidth();
        drawableHeight = drawable.getIntrinsicHeight();
        setTimer();
    }

    Runnable runnable = new Runnable() {
        @Override
        public void run() {
            while (true) {
                try {
                    Thread.sleep(500);
                    mHandler.sendEmptyMessageDelayed(1, 9500);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }

            }
        }
    };


    private void setTimer() {
        timer = new Timer();
        mProgressTimerTask = new BezierTimerTask();
        timer.schedule(mProgressTimerTask, 0, 10000);
        thread = new Thread(runnable);
        thread.start();
    }
    public void stopTimer(){
        timer.cancel();
        thread.interrupt();
        mHandler.removeMessages(1);
    }

    public void shutdown() {
        threadShut = false;
    }
    public void ondestroy(){
        if (mHandler.hasMessages(2)) {
            mHandler.removeMessages(2);
        }
        if (mHandler.hasMessages(10)) {
            mHandler.removeMessages(10);
        }
        threadShut = false;
        mHandler.removeCallbacks(runnable);
        mHandler.removeCallbacksAndMessages(null);
    }
    @Override
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        width = MeasureSpec.getSize(widthMeasureSpec);
        height = MeasureSpec.getSize(heightMeasureSpec);
    }

    /**
     * 添加圣诞
     *
     * @param context
     */
    private void addChristmas(Context context) {
        /**
         * 1、点击一次增加一张图片在底部
         */
        final ImageView imageView = new ImageView(context);
        if (!isOnclick) {
            int nextInt;
            if (intList.size() == idx) {
                nextInt = intList.get(idx - 1);
            } else {
                nextInt = random.nextInt(christmas_drawable.length);
            }
            imageView.setBackgroundResource(christmas_drawable[nextInt]);
            if (idx == num) {
                if (mHandler.hasMessages(10)) {
                    mHandler.removeMessages(10);
                }
            }
        } else {
            if (idx <= christmas_drawable.length) {
                imageView.setBackgroundResource(christmas_drawable[idx - 1]);
                if (idx == christmas_drawable.length) {
                    isOnclick = false;
                    if (mHandler.hasMessages(2)) {
                        mHandler.removeMessages(2);
                    }
                }
            }
        }
        LayoutParams params = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT);
        params.addRule(ALIGN_PARENT_BOTTOM);
        params.addRule(CENTER_HORIZONTAL, TRUE);
        imageView.setLayoutParams(params);
        addView(imageView);
        //2、开始执行点赞效果
        AnimatorSet animatorSet = getAnimatorSet(imageView);
        animatorSet.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {
                //3、动画执行后移除View
                removeView(imageView);
            }
        });
        animatorSet.start();
    }

    public void setRandom() {
        for (int i = 0; i < christmas_drawable.length; i++) {
            x[i] = i;
        }
        for (int i = 0; i < num; i++) {
            int t = random.nextInt(christmas_drawable.length - i) + i;
            int temp = x[i];
            x[i] = x[t];
            x[t] = temp;
            intList.add(x[i]);
        }
    }

    /**
     * 圣诞动画
     *
     * @param imageView
     * @return
     */
    private AnimatorSet getAnimatorSet(ImageView imageView) {
        AnimatorSet enter = new AnimatorSet();

        //1、缩放动画
        AnimatorSet scaleAnimator = new AnimatorSet();
        ObjectAnimator alpha = ObjectAnimator.ofFloat(imageView, "alpha", 0.3f, 1f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(imageView, "scaleX", 0f, 0.3f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(imageView, "scaleY", 0f, 0.3f);
        scaleAnimator.setDuration(300);
        scaleAnimator.playTogether(alpha, scaleX, scaleY);
        //2、贝塞尔动画
        ValueAnimator bezierAnimator = getBezierAnimator(imageView);

        //3、两个动画按顺序播放
        enter.playSequentially(scaleAnimator, bezierAnimator);
        return enter;
    }

    /**
     * 贝塞尔动画
     *
     * @return
     */
    private ValueAnimator getBezierAnimator(final ImageView imageView) {
        //1、构建贝塞尔曲线的四个点
        PointF point0 = new PointF((width - drawableWidth) / 2, height - drawableHeight);
        PointF point1 = new PointF(random.nextInt(width), random.nextInt(height / 2));
        PointF point2 = new PointF(random.nextInt(width), random.nextInt(height / 2) + height / 2);
        PointF point3 = new PointF(random.nextInt(width - drawableWidth), 0);

        //2、创建贝塞尔属性动画
        BezierEvaluator evaluator = new BezierEvaluator(point1, point2);
        final ValueAnimator valueAnimator = ObjectAnimator.ofObject(evaluator, point0, point3);
        valueAnimator.setInterpolator(new LinearInterpolator());
        valueAnimator.setDuration(2000);
        //3、监听贝塞尔曲线估值器返回值
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public void onAnimationUpdate(ValueAnimator animation) {
                //4、获取BezierEvaluator中evaluate()返回的运行轨迹坐标点，设置点赞图片路线
                PointF pointF = (PointF) animation.getAnimatedValue();
                float t = animation.getAnimatedFraction();

                //6、获取BezierEvaluator中evaluate()返回的参数t，设置消失动画
                if (pointF.y > 0 && (pointF.y / height) >= (2.0f / 3)) {
                    imageView.setScaleX(((height / pointF.y) - 1) * 2);
                    imageView.setScaleY(((height / pointF.y) - 1) * 2);
                }
                imageView.setX(pointF.x);
                imageView.setY(pointF.y);
                if (pointF.y <= (1.0f / 3) * height) {
                    imageView.setAlpha(pointF.y * 3.0f / height);
                } else {
                    imageView.setAlpha(1.0f);
                }
            }
        });
        return valueAnimator;
    }

    @Override
    public void onClick(View v) {
        //5、点击增加点赞图片
    }

    public void setOnClick() {
        if (!FastClickUtil.isCanClick(this)) {
            if (mHandler.hasMessages(2)) {
                mHandler.removeMessages(2);
            }
            if (mHandler.hasMessages(10)) {
                mHandler.removeMessages(10);
            }
            Message message = Message.obtain();
            message.what = 2;
            message.arg1 = christmas_drawable.length;
            isOnclick = true;
            idx = 0;
            mHandler.sendMessage(message);
        }
    }

    /**
     * 贝塞尔曲线估值器：计算动画的执行轨迹
     *
     * @params 传入贝塞尔曲线需要的四个点
     * @return 通过计算返回贝塞尔曲线的坐标
     */
    public class BezierEvaluator implements TypeEvaluator<PointF> {

        private PointF point1;
        private PointF point2;

        public BezierEvaluator(PointF point1, PointF point2) {
            this.point1 = point1;
            this.point2 = point2;
        }

        @Override
        public PointF evaluate(float t, PointF point0, PointF point3) {
            PointF point = new PointF();
            //t 取值为 [0,1]

            /**
             * 三阶贝塞尔公式
             *
             * B(t)=(1 - t)^3 P0
             *     + 3 t (1 - t)^2 P1
             *     + 3 t^2 (1 - t) P2
             *     + t^3 P3
             */
            point.x = point0.x * (1 - t) * (1 - t) * (1 - t)
                    + 3 * point1.x * t * (1 - t) * (1 - t)
                    + 3 * point2.x * t * t * (1 - t)
                    + point3.x * t * t * t;

            /**
             * 三阶贝塞尔公式
             *
             * B(t)=(1 - t)^3 P0
             *     + 3 t (1 - t)^2 P1
             *     + 3 t^2 (1 - t) P2
             *     + t^3 P3
             */
            point.y = point0.y * (1 - t) * (1 - t) * (1 - t)
                    + 3 * point1.y * t * (1 - t) * (1 - t)
                    + 3 * point2.y * t * t * (1 - t)
                    + point3.y * t * t * t;

            return point;
        }
    }


    public class BezierTimerTask extends TimerTask {
        @Override
        public void run() {
            post(new Runnable() {
                @Override
                public void run() {
                    if (threadShut) {
                        idx = 0;
                        num = random.nextInt(5) + 1;
                        intList.clear();
                        setRandom();
                        Message message = new Message();
                        message.what = 10;
                        message.arg1 = num;
                        mHandler.sendMessage(message);
                    }
                }
            });
        }
    }

    public interface PlayEndListener{
        void playEnd(View view);
    }
    public void setOnPlayEndListener(PlayEndListener endListener){
        this.endListener = endListener;
    }
}
