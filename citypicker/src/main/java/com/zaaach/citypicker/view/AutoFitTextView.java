package com.zaaach.citypicker.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.TypedValue;

import androidx.appcompat.widget.AppCompatTextView;

import com.zaaach.citypicker.utils.ScreenUtils;

/**
 * Created by Xuan on 2017/4/18.
 */

public class AutoFitTextView extends AppCompatTextView {
    private float mDefaultTextSize;
    private Paint mTextPaint;
    private Context mContext;

    public AutoFitTextView(Context context) {
        this(context, null);
    }

    private void initAttr() {
        mTextPaint = new Paint();
        mTextPaint.set(getPaint());
        mDefaultTextSize = getTextSize();
    }

    public AutoFitTextView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public AutoFitTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mContext = context;
        initAttr();
    }

    @Override
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        refitText(text.toString(), getWidth());
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        refitText(getText().toString(), getWidth());
    }

    public void refitText(String text, int textWidth) {
        if (textWidth > 0) {
            int tsTextSize = ScreenUtils.px2dip(mContext, mDefaultTextSize);
            mTextPaint.setTextSize(tsTextSize);
            setTextSize(TypedValue.COMPLEX_UNIT_DIP, tsTextSize);
            int textViewLines = TextViewLinesUtil.getTextViewLines(this, textWidth);
            if (textViewLines > 1) {
                while (textViewLines > 1&&mTextPaint.getTextSize()>12) {
                    mTextPaint.setTextSize(mTextPaint.getTextSize()-2);
                    setTextSize(TypedValue.COMPLEX_UNIT_DIP, mTextPaint.getTextSize());
                    textViewLines = TextViewLinesUtil.getTextViewLines(this, textWidth);
                }
            } else {
                setTextSize(TypedValue.COMPLEX_UNIT_DIP, tsTextSize);
            }
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }
}