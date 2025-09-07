package com.zaaach.citypicker.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.zaaach.citypicker.R;
import com.zaaach.citypicker.utils.ScreenUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/8 10:56
 */
public class SideIndexBitmapBar extends View {
    private static final String[] DEFAULT_INDEX_ITEMS = {"A", "B", "C", "D", "E", "F", "G", "H",
            "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};

    private List<String> mIndexItems;
    private float mItemHeight; //每个index的高度
    private float mBitmapTextPaintSize;      //sp
    private int mTextTouchedColor;
    private int mCurrentIndex = -1;

    private Paint bitmapPaint;
    private Paint bitmapTextPaint;
    private Bitmap bitmap;
    private Rect rect;
    private TextView textView;
    private int mHeight;
    private float mTopMargin;   //居中绘制，文字绘制起点和控件顶部的间隔
    private int mRightMargin;   //居中绘制，文字绘制起点和控件顶部的间隔

    private Context context;

    public SideIndexBitmapBar(Context context) {
        this(context, null);
    }

    public SideIndexBitmapBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SideIndexBitmapBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    public void setIndexItem(String idx) {
        mCurrentIndex = mIndexItems.indexOf(idx);
        invalidate();
    }

    private void init(Context context) {
        this.context = context;
        textView = new TextView(context);
        mIndexItems = new ArrayList<>();
        mIndexItems.addAll(Arrays.asList(DEFAULT_INDEX_ITEMS));
        mRightMargin = ScreenUtils.dip2px(context, 7);
        mBitmapTextPaintSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 16, context.getResources().getDisplayMetrics());


        mTextTouchedColor = context.getResources().getColor(R.color.cp_color_gray_dark);



        bitmapTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bitmapTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        bitmapTextPaint.setTextSize(mBitmapTextPaintSize);
        bitmapTextPaint.setColor(mTextTouchedColor);


        bitmapPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        bitmapPaint.setTypeface(Typeface.DEFAULT_BOLD);
        bitmap = ((BitmapDrawable) context.getResources().getDrawable(R.mipmap.fu)).getBitmap();

        rect = new Rect(0, 0, mRightMargin, 0);
    }


    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String index;

        for (int i = 0; i < mIndexItems.size(); i++) {
            index = mIndexItems.get(i);
            int textHeight = rect.height();
            if (i == mCurrentIndex) {
                canvas.drawBitmap(bitmap, 0,
                        mItemHeight * i, bitmapPaint);
                float textWidth = textView.getPaint().measureText(index);
                canvas.drawText(index,
                        (bitmap.getWidth() - ScreenUtils.dip2px(context, 6) - textWidth) / 2,
                        mItemHeight * i + mItemHeight / 2 + mTopMargin + textHeight / 2 + ScreenUtils.dip2px(context, 1), bitmapTextPaint);
            }
        }
    }

    private boolean isCertain;

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (!isCertain) {
            super.onSizeChanged(w, h, oldw, oldh);
            mHeight = Math.max(h, oldh);
            float bitmapHeight = context.getResources().getDisplayMetrics().density * 28 + 0.5f;
            mItemHeight = (mHeight - bitmapHeight) / (mIndexItems.size() - 1);
            mTopMargin = (bitmapHeight - mItemHeight);
            isCertain = true;
        }
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }
}
