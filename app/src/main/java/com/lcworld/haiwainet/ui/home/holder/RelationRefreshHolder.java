package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;

public class RelationRefreshHolder {
    public View relationConstraintLayout;
    public CircleImageView relationAvatar;
    public TextView relationNickName;
    public ImageView relationLike;
    public ImageView relationVip;
    public TextView relationLikeNum;
    public TextView relationContent;
    public LinearLayout linsUp;
    public ConstraintLayout clRelation;

    public RelationRefreshHolder(View rootView, Context context) {
        this.relationConstraintLayout = rootView;
        this.clRelation = rootView.findViewById(R.id.cl_relation);
        this.relationAvatar = rootView.findViewById(R.id.cv_avator);
        this.relationVip = rootView.findViewById(R.id.iv_vip);
        this.relationNickName = rootView.findViewById(R.id.tv_nickname);
        this.relationLike = rootView.findViewById(R.id.iv_zan);
        this.relationLikeNum = rootView.findViewById(R.id.tv_zan_num);
        this.linsUp = rootView.findViewById(R.id.lins_up);
        this.relationContent = rootView.findViewById(R.id.tv_relation_content);
        StringUtil.setTypeFaceBold(relationNickName, context);
    }
}
