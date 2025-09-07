package com.lcworld.haiwainet.framework.widget.mediainfoview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

import com.lcworld.haiwainet.R;

public class AttMediaInfoView extends MediaInfoView {


    public AttMediaInfoView(Context context) {
        super(context);
    }

    public AttMediaInfoView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public AttMediaInfoView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override
    protected View getCreatView() {
        return  LayoutInflater.from(context).inflate(R.layout.att_media_info_view, this, true);
    }


}
