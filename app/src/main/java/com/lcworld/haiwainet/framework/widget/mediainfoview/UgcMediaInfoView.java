package com.lcworld.haiwainet.framework.widget.mediainfoview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;

import com.lcworld.haiwainet.R;

public class UgcMediaInfoView extends MediaInfoView {


    public UgcMediaInfoView(Context context) {
        super(context);
    }

    public UgcMediaInfoView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public UgcMediaInfoView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override
    protected View getCreatView() {
        return  LayoutInflater.from(context).inflate(R.layout.ugc_media_info_view, this, true);
    }


}
