package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.annotation.NonNull;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;


public class PublishNoticeDialog extends Dialog {
    private TextView info;
    private Context context;
    private ImageView ivPublishNotice;
    private AnimationSet animationSet;

    public PublishNoticeDialog(Context context) {
        super(context, R.style.PublishNoticeDialog);
        this.context = context;
        initView();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL, WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH, WindowManager.LayoutParams.FLAG_WATCH_OUTSIDE_TOUCH);

    }

    private void initView() {
        setCanceledOnTouchOutside(false);
        View view = View.inflate(context, R.layout.dialog_publish_notice, null);
        ivPublishNotice = view.findViewById(R.id.iv_publish_notice);
        Window window = getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        window.setGravity(Gravity.CENTER_HORIZONTAL | Gravity.BOTTOM);
        lp.y = (int) (Resources.getSystem().getDisplayMetrics().density *130);
        lp.x = 0;
        window.setAttributes(lp);

//        window.setWindowAnimations(R.style.TranslateAnimal); // 添加动画
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                (int) (Resources.getSystem().getDisplayMetrics().density * 227),
                (int) (Resources.getSystem().getDisplayMetrics().density * 102));
        this.setContentView(view, params);

        animationSet = new AnimationSet(true);
        //参数1～2：x轴的开始位置
        //参数3～4：y轴的开始位置
        //参数5～6：x轴的结束位置
        //参数7～8：x轴的结束位置
        TranslateAnimation translateAnimation =
                new TranslateAnimation(
                        Animation.RELATIVE_TO_SELF, 0f,
                        Animation.RELATIVE_TO_SELF, 0f,
                        Animation.RELATIVE_TO_SELF, 0f,
                        Animation.RELATIVE_TO_SELF, -0.1f);
        translateAnimation.setDuration(500);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(Animation.REVERSE);
        animationSet.addAnimation(translateAnimation);
        ivPublishNotice.startAnimation(animationSet);
    }

    @Override
    public boolean onTouchEvent(@NonNull MotionEvent event) {
        if (MotionEvent.ACTION_OUTSIDE == event.getAction()) {
//            dismiss();
            return true;
        }
        return super.onTouchEvent(event);
    }

    public void setAnimal() {
        if (ivPublishNotice != null && animationSet != null){
            ivPublishNotice.startAnimation(animationSet);
        }
    }

    public void cancleAnimal(){
        if ( animationSet != null){
            animationSet.cancel();
        }
    }
}
