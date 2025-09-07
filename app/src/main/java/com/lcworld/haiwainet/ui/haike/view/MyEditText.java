package com.lcworld.haiwainet.ui.haike.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;

import androidx.appcompat.widget.AppCompatEditText;

public class MyEditText extends AppCompatEditText {
  
    public static int i = 0;  
  
    public MyEditText(Context context) {
        super(context);  
    }  
  
    public MyEditText(Context context, AttributeSet attrs) {
        super(context, attrs);  
    }  
  
    @Override  
    public boolean onKeyPreIme(int keyCode, KeyEvent event) {
        if(keyCode == KeyEvent.KEYCODE_BACK){
            if (backListener!=null){
                backListener.onBack();
            }
        }
        return super.onKeyPreIme(keyCode, event);  
    }
    OnKeyBackListener backListener;
    public void setOnKeyBackListener(OnKeyBackListener keyBackListener){
        this.backListener = keyBackListener;
    }
    public interface OnKeyBackListener{
        void onBack();
    }
}  