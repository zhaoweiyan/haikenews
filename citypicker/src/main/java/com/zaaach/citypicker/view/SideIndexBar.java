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
public class SideIndexBar extends View {
    private static final String[] DEFAULT_INDEX_ITEMS = {"A", "B", "C", "D", "E", "F", "G", "H",
            "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "#"};

    private List<String> mIndexItems;
    private float mItemHeight; //每个index的高度
    private float mTextSize;      //sp
    private float mBitmapTextPaintSize;      //sp
    private int mTextColor;
    private int mTextTouchedColor;
    private int mCurrentIndex = -1;

    private Paint mPaint;
    private Paint mTouchedPaint;
    private Paint circlePaint;
    private Rect rect;

    private int mWidth;
    private int mHeight;
    private float mTopMargin;   //居中绘制，文字绘制起点和控件顶部的间隔
    private int mRightMargin;   //居中绘制，文字绘制起点和控件顶部的间隔
    private float mDrawablePadding;

    private TextView mOverlayTextView;
    private SideIndexBitmapBar sideIndexBitmapBar;
    private OnIndexTouchedChangedListener mOnIndexChangedListener;
    private Context context;

    public SideIndexBar(Context context) {
        this(context, null);
    }

    public SideIndexBar(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SideIndexBar(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        this.context = context;
        mIndexItems = new ArrayList<>();
        mIndexItems.addAll(Arrays.asList(DEFAULT_INDEX_ITEMS));
        mRightMargin = ScreenUtils.dip2px(context, 7);
        mTextSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 10, context.getResources().getDisplayMetrics());
        mBitmapTextPaintSize = TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, 16, context.getResources().getDisplayMetrics());

        mTextColor = context.getResources().getColor(R.color.cp_color_gray);

        mTextTouchedColor = context.getResources().getColor(R.color.cp_color_gray_dark);

        mPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mPaint.setTypeface(Typeface.DEFAULT);
        mPaint.setTextSize(mTextSize);
        mPaint.setColor(Color.parseColor("#19191B"));

        mTouchedPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mTouchedPaint.setTypeface(Typeface.DEFAULT_BOLD);
        mTouchedPaint.setTextSize(mTextSize);
        mTouchedPaint.setColor(mTextTouchedColor);


        circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        circlePaint.setTypeface(Typeface.DEFAULT);
        circlePaint.setColor(Color.parseColor("#44A8FE"));


        mDrawablePadding = context.getResources().getDisplayMetrics().density * 9.5f + 0.5f;
//        int left, int top, int right, int bottom
        rect = new Rect(0, 0, mRightMargin, 0);
    }

    public SideIndexBar setSideIndexBitmapBar(SideIndexBitmapBar bitmapBar){
        this.sideIndexBitmapBar = bitmapBar;
        return this;
    }
    private Bitmap setImgSize(Context context, Bitmap bm, float newWidth, float newHeight) {
        // 获得图片的宽高.
        int width = bm.getWidth();
        int height = bm.getHeight();
        // 计算缩放比例.
        float scaleWidth = newWidth / width;
        float scaleHeight = newHeight / height;
        // 取得想要缩放的matrix参数.
        Matrix matrix = new Matrix();
        matrix.postScale(scaleWidth, scaleHeight);
        // 得到新的图片.
        Bitmap newbm = Bitmap.createBitmap(bm, 0, 0, width, height, matrix, true);
        return newbm;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        String index;
        for (int i = 0; i < mIndexItems.size(); i++) {
            index = mIndexItems.get(i);
            mPaint.getTextBounds(index, 0, index.length(), rect);
            int textWidth = rect.width();
            int textHeight = rect.height();
            if (i == mCurrentIndex) {
                canvas.drawCircle(mWidth - mItemHeight + mItemHeight / 2 - mRightMargin,
                        mItemHeight / 2 + mItemHeight * i + mTopMargin, mItemHeight / 2, circlePaint);
            }
            canvas.drawText(index,
                    mWidth - mItemHeight + mItemHeight / 2 - textWidth / 2 - mRightMargin,
                    mItemHeight / 2 + mItemHeight * i + mTopMargin + textHeight / 2,
                    i == mCurrentIndex ? mTouchedPaint : mPaint);
        }
    }

    private boolean isCertain;

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        if (!isCertain) {
            super.onSizeChanged(w, h, oldw, oldh);
            mWidth = getWidth();
            mHeight = Math.max(h, oldh);
            float bitmapHeight = context.getResources().getDisplayMetrics().density * 28 + 0.5f;
            float bitmapWidth = context.getResources().getDisplayMetrics().density * 34 + 0.5f;
            mItemHeight = (mHeight - bitmapHeight) / (mIndexItems.size() - 1);
            mTopMargin = (bitmapHeight - mItemHeight) / 2;
            isCertain = true;
//            bitmap = setImgSize(context, bitmap, bitmapWidth, bitmapHeight);
        }
    }

    @Override
    public boolean performClick() {
        return super.performClick();
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        performClick();
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_MOVE:
                float y = event.getY();
                int indexSize = mIndexItems.size();
                int touchedIndex = (int) (y / mItemHeight);
                if (touchedIndex < 0) {
                    touchedIndex = 0;
                } else if (touchedIndex >= indexSize) {
                    touchedIndex = indexSize - 1;
                }
                if (mOnIndexChangedListener != null && touchedIndex >= 0 && touchedIndex < indexSize) {
                    if (touchedIndex != mCurrentIndex) {
                        mCurrentIndex = touchedIndex;
//                        if (mOverlayTextView != null) {
//                            mOverlayTextView.setVisibility(VISIBLE);
//                            mOverlayTextView.setText(mIndexItems.get(touchedIndex));
//                        }
                        mOnIndexChangedListener.onIndexChanged(mIndexItems.get(touchedIndex), touchedIndex);
                        invalidate();
                    }
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                mCurrentIndex = -1;
                if (sideIndexBitmapBar != null) {
                    sideIndexBitmapBar.setVisibility(GONE);
                }
                invalidate();
                break;
        }
        return true;
    }

    public SideIndexBar setOverlayTextView(TextView overlay) {
        this.mOverlayTextView = overlay;
        return this;
    }

    public SideIndexBar setOnIndexChangedListener(OnIndexTouchedChangedListener listener) {
        this.mOnIndexChangedListener = listener;
        return this;
    }

    public interface OnIndexTouchedChangedListener {
        void onIndexChanged(String index, int position);
    }
}
