package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.RadioButton;

public class MyRadioButton extends RadioButton {
    private Paint paint;
    private int indicatorWidth = 18;//单位dp
    private int indicatorHeight = 3;//单位dp
    private RectF rectF;
    private boolean isDrawIndicator = true;//是否绘制指示器

    public MyRadioButton(Context context) {
        this(context, null);
    }

    public MyRadioButton(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public MyRadioButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        paint = new Paint();
        paint.setAntiAlias(true);
        float density = context.getResources().getDisplayMetrics().density;
        indicatorWidth *= density;
        indicatorHeight *= density;
        rectF = new RectF();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (isDrawIndicator) {
            paint.setColor(Color.parseColor("#FF1296DB"));
            rectF.left = (getMeasuredWidth() - indicatorWidth) / 2;
            rectF.top = getMeasuredHeight() - indicatorHeight;
            rectF.right = (getMeasuredWidth() - indicatorWidth) / 2 + indicatorWidth;
            rectF.bottom = getMeasuredHeight();
            canvas.drawRoundRect(rectF, 3, 3, paint);
        }
    }

    public void showIndicator(boolean isShowIndicator) {
        this.isDrawIndicator = isShowIndicator;
        invalidate();
    }
}
