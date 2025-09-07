package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.ui.mine.baseEdit.BaseEditAdapter;

import java.util.List;

/**
 * Created by 李振强 on 2018/11/1.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class GuanzhuAdapter extends BaseEditAdapter {
    CircleImageView mIvAvatar;
    TextView mTvName;
    TextView mTvMessage;
    TextView mTvTime;
    TextView mTvAttention;

    public GuanzhuAdapter(Context context, List list) {
        super(context, list);
    }

    @Override
    public BaseViewHolder initHolder(int position) {
        return new BaseViewHolder() {

            @Override
            public View initView() {
                View view = View.inflate(context, R.layout.item_message_guanzhu, null);
                mIvAvatar = view.findViewById(R.id.iv_avatar);
                mTvName = view.findViewById(R.id.tv_name);
                mTvMessage = view.findViewById(R.id.tv_message);
                mTvName = view.findViewById(R.id.tv_name);
                mTvAttention = view.findViewById(R.id.tv_attention);
                return view;
            }

            @Override
            public void setData(int position) {
                if(position<2) {
                    mTvMessage.setText("小明关注了你");
                    mTvAttention.setBackgroundResource(R.drawable.message_attention_shape);
                    mTvAttention.setText("互相关注");
                    mTvAttention.setTextColor(Color.parseColor("#A0A3AF"));
                }else {
                    mTvMessage.setText("小红关注了你");
                }
            }
        };
    }
}
