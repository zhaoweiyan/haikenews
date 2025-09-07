package com.zaaach.citypicker.adapter.decoration;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zaaach.citypicker.R;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.utils.ScreenUtils;
import com.zaaach.citypicker.utils.Utils;

import java.util.List;

public class SectionItemDecoration extends RecyclerView.ItemDecoration {
    private List<City> mData;
    private Paint mBgPaint;
    private TextPaint mTextPaint;
    private Rect mBounds;
    private boolean isFirst;
    private int mSectionHeight;
    private int mBgColor;
    private int mTextColor;
    private int mTextSize;
    private int marginBottom;
    public SectionItemDecoration(Context context, List<City> data) {
        this.mData = data;
        marginBottom = ScreenUtils.dip2px(context, 12);
        mBgColor = context.getResources().getColor(R.color.cp_color_section_bg);

        mSectionHeight = context.getResources().getDimensionPixelSize(R.dimen.cp_section_height);

        mTextSize = context.getResources().getDimensionPixelSize(R.dimen.cp_section_text_size);

        mTextColor = context.getResources().getColor(R.color.cp_color_gray);

        mBgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        mBgPaint.setColor(Color.parseColor("#FFFFFF"));
        mTextPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);
        mTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
        mTextPaint.setTextSize(mTextSize);
        mTextPaint.setColor(mTextColor);

        mBounds = new Rect();
    }

    public void setData(List<City> data) {
        this.mData = data;
    }

    @Override
    public void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        super.onDraw(c, parent, state);
        final int left = parent.getPaddingLeft();
        final int right = parent.getWidth() - parent.getPaddingRight();
        final int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            final View child = parent.getChildAt(i);
            final RecyclerView.LayoutParams params = (RecyclerView.LayoutParams) child
                    .getLayoutParams();
            int position = params.getViewLayoutPosition();
            if (mData != null && !mData.isEmpty() && position <= mData.size() - 1 && position > -1) {
                if (Utils.getIsSearch()) {
                    if (position < 0) {
                        return;
                    } else {
                        if (position == 0) {
                            drawSection(c, left, right, child, params, 0);
                        } else {
                            if (null != mData.get(position).getSection()
                                    && !mData.get(position).getSection().equals(mData.get(position - 1).getSection())) {
                                drawSection(c, left, right, child, params, position);
                            }
                        }
                    }
                } else {
                    if (position < 4 && mData.get(position).getSection().equals("A")) {
                        isFirst = true;
                    } else {
                        if (position == 0 && !isFirst) {
                            isFirst = true;
                            drawSection(c, left, right, child, params, 0);
                        } else if (position == 4 && isFirst) {
                            drawSection(c, left, right, child, params, 0);
                            isFirst = false;
                        } else {
                            isFirst = false;
                            if (null != mData.get(position).getSection()
                                    && !mData.get(position).getSection().equals(mData.get(position - 1).getSection())) {
                                drawSection(c, left, right, child, params, position);
                            }
                        }
                    }
                }
            }
        }
    }

    private void drawSection(Canvas c, int left, int right, View child,
                             RecyclerView.LayoutParams params, int position) {
        c.drawRect(left,
                child.getTop() - params.topMargin - mSectionHeight,
                right,
                child.getTop() - params.topMargin, mBgPaint);
        mTextPaint.getTextBounds(mData.get(position).getSection(),
                0,
                mData.get(position).getSection().length(),
                mBounds);
//        c.drawText(mData.get(position).getSection(),
//                child.getPaddingLeft(),
//                child.getTop() - params.topMargin - (mSectionHeight / 2 - mBounds.height() / 2),
//                mTextPaint);
        c.drawText(mData.get(position).getSection(),
                child.getPaddingLeft(),
                child.getTop() - params.topMargin - marginBottom,
                mTextPaint);
    }

    @Override
    public void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        int pos = ((LinearLayoutManager) (parent.getLayoutManager())).findFirstVisibleItemPosition();
        if (Utils.getIsSearch()) {
            if (pos < 0) {
                return;
            }
        } else {
            if (pos < 4) {
                return;
            }
        }
        if (mData == null || mData.isEmpty()) {
            return;
        }
        String section = mData.get(pos).getSection();
        View child = parent.findViewHolderForLayoutPosition(pos).itemView;

        boolean flag = false;
        if ((pos + 1) < mData.size()) {
            if (null != section && !section.equals(mData.get(pos + 1).getSection())) {
                if (child.getHeight() + child.getTop() < mSectionHeight) {
                    c.save();
                    flag = true;
                    c.translate(0, child.getHeight() + child.getTop() - mSectionHeight);
                }
            }
        }
        c.drawRect(parent.getPaddingLeft(),
                parent.getPaddingTop(),
                parent.getRight() - parent.getPaddingRight(),
                parent.getPaddingTop() + mSectionHeight, mBgPaint);
        mTextPaint.getTextBounds(section, 0, section.length(), mBounds);
        c.drawText(section,
                child.getPaddingLeft(),
                parent.getPaddingTop() + mSectionHeight - (mSectionHeight / 2 - mBounds.height() / 2),
                mTextPaint);
        if (flag) {
            c.restore();
        }
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        super.getItemOffsets(outRect, view, parent, state);
        int position = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
        if (mData != null && !mData.isEmpty() && position <= mData.size() - 1 && position > -1) {
            if (Utils.getIsSearch()) {
                if (position < 0) {
                    return;
                }
                if (position == 0) {
                    outRect.set(0, mSectionHeight, 0, 0);
                } else {
                    if (null != mData.get(position).getSection()
                            && !mData.get(position).getSection().equals(mData.get(position - 1).getSection())) {
                        outRect.set(0, mSectionHeight, 0, 0);
                    }
                }
            } else {
                if (position < 4 && mData.get(position).getSection().equals("A")) {
                    return;
                }
                if (position == 4) {
                    outRect.set(0, mSectionHeight, 0, 0);
                } else {
                    if (null != mData.get(position).getSection()
                            && !mData.get(position).getSection().equals(mData.get(position - 1).getSection())) {
                        outRect.set(0, mSectionHeight, 0, 0);
                    }
                }
            }
        }
    }
}