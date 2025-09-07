package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.Html;
import android.widget.TextView;

import com.lcworld.haiwainet.R;

/**
 * @author WangNengjie
 * 倒计时
 */
public class TimeCountUtil extends CountDownTimer {

    private TextView button;
    MyCallBack callBack;
    private Context context;

    /**
     * @param millisInFuture    倒计时时间 ,毫秒为单位
     * @param countDownInterval 倒计时的时间间隔，毫秒为单位
     * @param button            显示的空间
     */
    public TimeCountUtil(Context context, long millisInFuture, long countDownInterval, TextView button, MyCallBack callBack) {
        super(millisInFuture, countDownInterval);
        this.button = button;
        this.callBack = callBack;
        this.context = context;
    }

    public TimeCountUtil(Context context, long millisInFuture, long countDownInterval, TextView button) {
        super(millisInFuture, countDownInterval);
        this.button = button;
        this.context = context;
    }

    @Override
    public void onTick(long millisUntilFinished) {

        button.setClickable(false);//设置不能点击

//    	button.setText(Html.fromHtml(context.getResources().getText(R.string.resend)+"(<font color='#1296DB'>"+millisUntilFinished / 1000 +"</font>)"));//设置倒计时时间
        //20210426  大宝让全部改成这种样式
        button.setText("重发验证码(" + millisUntilFinished / 1000 + ")");//设置倒计时时间
    }

    @Override
    public void onFinish() {
        button.setClickable(true);//重新获得点击
        button.setText("重发验证码");
        if (callBack != null) {
            callBack.cb();
        }

    }

    public interface MyCallBack {
        void cb();
    }

}  