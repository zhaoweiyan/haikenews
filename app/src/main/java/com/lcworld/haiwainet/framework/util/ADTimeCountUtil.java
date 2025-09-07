package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.Html;
import android.widget.TextView;

/**
 * Created by 李振强 on 2018/8/13.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：广告页倒计时
 */
public class ADTimeCountUtil extends CountDownTimer {
    private TextView button;

    public void setCallBack(MyCallBack callBack) {
        this.callBack = callBack;
    }

    ADTimeCountUtil.MyCallBack callBack;
    private Context context;

    /**
     * @param millisInFuture  倒计时时间 ,毫秒为单位
     * @param countDownInterval   倒计时的时间间隔，毫秒为单位
     * @param button  显示的空间
     */
    public ADTimeCountUtil(Context context,long millisInFuture, long countDownInterval, TextView button, ADTimeCountUtil.MyCallBack callBack) {
        super(millisInFuture, countDownInterval);
        this.button = button;
        this.callBack=callBack;
        this.context=context;
    }

    public ADTimeCountUtil(Context context,long millisInFuture, long countDownInterval, TextView button) {
        super(millisInFuture, countDownInterval);
        this.button = button;
        this.context=context;
    }

    @Override
    public void onTick(long millisUntilFinished) {

        button.setClickable(true);//设置不能点击

        button.setText(Html.fromHtml("跳过"+millisUntilFinished / 1000 +"s"));//设置倒计时时间
    }

    @Override
    public void onFinish() {

        if (callBack!=null){
            callBack.cb();
        }

    }

    public interface MyCallBack{
        void cb();
    }
}
