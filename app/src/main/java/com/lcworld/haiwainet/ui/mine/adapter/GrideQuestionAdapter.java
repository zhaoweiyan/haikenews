package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassBean;
import com.luck.picture.lib.entity.LocalMedia;

import java.util.List;

/**
 * 意见反馈——问题分类
 */
public class GrideQuestionAdapter extends BaseAdapter {

    private List<QuestionClassBean> list;
    private Context mContext;
    private int posi = -1;

    public GrideQuestionAdapter(Context mContext, List<QuestionClassBean> list) {
        this.mContext = mContext;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        if (position == list.size()) {
            return null;
        }
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.item_grid_question, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        QuestionClassBean questionClassBean = list.get(position);

        if (posi == position) {
            holder.tvText.setBackground(mContext.getResources().getDrawable(R.drawable.shape_2_44a8fe));
            holder.tvText.setTextColor(mContext.getResources().getColor(R.color.white));
        } else {
            holder.tvText.setBackground(mContext.getResources().getDrawable(R.drawable.shape_5_grey_and_white));
            holder.tvText.setTextColor(mContext.getResources().getColor(R.color.a434448));
        }
        holder.tvText.setText(questionClassBean.getDicKey());

        return convertView;
    }

    public void setPosition(int position) {
        this.posi = position;
        this.notifyDataSetChanged();
    }

    class ViewHolder {
        public View rootView;
        public TextView tvText;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.tvText = rootView.findViewById(R.id.tv_text);
        }
    }

}
