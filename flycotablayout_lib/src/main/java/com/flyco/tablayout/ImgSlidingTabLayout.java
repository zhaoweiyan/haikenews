package com.flyco.tablayout;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;

public class ImgSlidingTabLayout extends SlidingTabLayout {
    private Bitmap bitmap;
    private Rect dst;
    private Context context;
    private int indicatorTopMargin;

    public ImgSlidingTabLayout(Context context) {
        super(context);
        init(context);
    }

    public ImgSlidingTabLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ImgSlidingTabLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        this.context = context;
        float scale = context.getResources().getDisplayMetrics().density;
        indicatorTopMargin = (int) (2 * scale + 0.5f);
        bitmap = BitmapFactory.decodeResource(context.getResources(), R.mipmap.indicator);
        dst = new Rect();
        setBanDrawIndicator(true);
    }

    public void setImgIndicator(int imgIndicator) {
        bitmap = BitmapFactory.decodeResource(context.getResources(), imgIndicator);
        invalidate();
    }

    public void setMarginTop(int indicatorTopMargin) {
        float scale = context.getResources().getDisplayMetrics().density;
        this.indicatorTopMargin = (int) (indicatorTopMargin * scale + 0.5f);
        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        dst.left = paddingLeft + (int) mIndicatorMarginLeft + mIndicatorRect.left;
        dst.top = height - (int) mIndicatorHeight - (int) mIndicatorMarginBottom - indicatorTopMargin;
        dst.right = paddingLeft + mIndicatorRect.right - (int) mIndicatorMarginRight;
        dst.bottom = height - (int) mIndicatorMarginBottom - indicatorTopMargin;
        canvas.drawBitmap(bitmap, null, dst, null);
    }
}
