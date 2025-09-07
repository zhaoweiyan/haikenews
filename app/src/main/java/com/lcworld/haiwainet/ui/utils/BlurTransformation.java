package com.lcworld.haiwainet.ui.utils;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

import androidx.annotation.NonNull;

import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;

import java.security.MessageDigest;

public class BlurTransformation extends BitmapTransformation {
    private static final int VERSION = 1;
    private static final String ID = "BlurTransformation." + VERSION;

    private static int MAX_RADIUS = 25;
    private static int DEFAULT_DOWN_DEVIATION = 1;

    private int radius;
    private int deviation;

    public BlurTransformation() {
        this(MAX_RADIUS, DEFAULT_DOWN_DEVIATION);
    }
    public BlurTransformation(int radius) {
        this(radius, DEFAULT_DOWN_DEVIATION);
    }

    public BlurTransformation(int radius, int deviation) {
        this.radius = radius;
        this.deviation = deviation;
    }

    @Override
    protected Bitmap transform(@NonNull BitmapPool pool, @NonNull Bitmap toTransform, int outWidth, int outHeight) {
        int width = toTransform.getWidth();
        int height = toTransform.getHeight();
        int scaledWidth = width / deviation;
        int scaledHeight = height / deviation;

        Bitmap bitmap = pool.get(scaledWidth, scaledHeight, Bitmap.Config.ARGB_8888);

        Canvas canvas = new Canvas(bitmap);
        canvas.scale(1 / (float) deviation, 1 / (float) deviation);
        Paint paint = new Paint();
        paint.setFlags(Paint.FILTER_BITMAP_FLAG);
        canvas.drawBitmap(toTransform, 0, 0, paint);
        bitmap = FastBlur.doBlur(bitmap, radius, true);
        return bitmap;
    }
    @Override public String toString() {
        return "BlurTransformation(radius=" + radius + ", deviation=" + deviation + ")";
    }

    @Override public boolean equals(Object o) {
        return o instanceof BlurTransformation &&
                ((BlurTransformation) o).radius == radius &&
                ((BlurTransformation) o).deviation == deviation;
    }

    @Override public int hashCode() {
        return ID.hashCode() + radius * 1000 + deviation * 10;
    }

    @Override public void updateDiskCacheKey(@NonNull MessageDigest messageDigest) {
        messageDigest.update((ID + radius + deviation).getBytes(CHARSET));
    }
}