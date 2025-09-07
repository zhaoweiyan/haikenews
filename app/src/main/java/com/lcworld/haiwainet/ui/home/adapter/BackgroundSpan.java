package com.lcworld.haiwainet.ui.home.adapter;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.framework.util.ThemeConfig;


public class BackgroundSpan extends ReplacementSpan {
    private int textWidth;
    private Paint backgroundPaint;

    public BackgroundSpan() {
        backgroundPaint = new Paint();
        backgroundPaint.setAntiAlias(true);
        if ("2".equals(ThemeConfig.getInstance().mainTheme)) {
            backgroundPaint.setColor(Color.parseColor("#A0A3AF"));
        }else{
            backgroundPaint.setColor(Color.parseColor("#F8151E"));
        }
    }

    @Override
    public int getSize(@NonNull Paint paint, CharSequence text, int start, int end, @Nullable Paint.FontMetricsInt fm) {
        textWidth = (int) paint.measureText(text.toString(), start, end);
        return textWidth;
    }

    @Override
    public void draw(@NonNull Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, @NonNull Paint paint) {
        canvas.drawRoundRect(new RectF(0, 8, textWidth + 40, bottom-6), 8, 8, backgroundPaint);
        paint.setColor(Color.WHITE);
        canvas.drawText(text, start, end, x + 15, y - 6, paint);
    }
}
