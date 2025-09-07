package com.lcworld.haiwainet.framework.widget.video;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

import androidx.annotation.Nullable;

import com.lcworld.haiwainet.R;

import java.util.ArrayList;
import java.util.List;


/**
 * 作用：禁滑 无限播放
 */
public class ShareBannerAdapter extends BannerPagerAdapter{


    private  Context context;
    public List list = new ArrayList();

    public ShareBannerAdapter(Context context) {
        list.add(R.drawable.icon_fenxiang_wb);
        list.add(R.drawable.icon_fenxiang_wx);
        list.add(R.drawable.icon_fenxiang_pyq);
        list.add(R.drawable.icon_fenxiang_qq);
        list.add(R.drawable.icon_fenxiang_kj);
        this.context = context;
    }


    @Override
    public int getCount() {
        return Integer.MAX_VALUE;
    }

    @Override
    public View setView(int position) {
        ShareImageView imageView = new ShareImageView(context);
        imageView.setImageResource((int) list.get(position%5));
        return imageView;
    }
    @SuppressLint("AppCompatCustomView")
    class ShareImageView extends ImageView{

        public ShareImageView(Context context) {
            super(context);
        }

        public ShareImageView(Context context, @Nullable AttributeSet attrs) {
            super(context, attrs);
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {
            if(event.getAction()==MotionEvent.ACTION_MOVE) {
                return true;
            }
            return super.onTouchEvent(event);
        }

        @Override
        public boolean canScrollHorizontally(int direction) {
            return true;
        }
    }
}
