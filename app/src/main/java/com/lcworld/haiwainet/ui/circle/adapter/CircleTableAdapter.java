package com.lcworld.haiwainet.ui.circle.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.video.inteface.ICircleLisnter;

import java.util.List;

/**
 * Created by zhao
 * 作用：
 */
public class CircleTableAdapter extends BaseAdapter {
    private Context context;
    private List<CircleBean> circleBeanList;
    private ICircleLisnter iCircleLisnter;
    private int position = -1;

    public CircleTableAdapter(List<CircleBean> list, Context context) {
        this.circleBeanList = list;
        this.context = context;
    }

    @Override
    public int getCount() {
        return circleBeanList == null ? 0 : circleBeanList.size();
    }

    @Override
    public CircleBean getItem(int position) {
        return circleBeanList == null ? null : circleBeanList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_table_circle, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        CircleBean circleBean = getItem(i);

        if (circleBean != null) {
            if (i == position) {
                holder.ivIcon.setVisibility(View.VISIBLE);
                StringUtil.setTypeFaceBold(holder.tvName, context);
                holder.tvName.setTextColor(context.getResources().getColor(R.color.a19191B));
            } else {
                holder.ivIcon.setVisibility(View.GONE);
                StringUtil.setTypeFaceBiao(holder.tvName, context);
                holder.tvName.setTextColor(context.getResources().getColor(R.color.color_A0A3AF));
            }

            holder.tvName.setText(StringUtil.setStrText(circleBean.getCircleName()));
        }


        return convertView;
    }


    class ViewHolder {
        private TextView tvName;
        private ImageView ivIcon;

        public ViewHolder(View rootView) {
            tvName = rootView.findViewById(R.id.tv_name);
            ivIcon = rootView.findViewById(R.id.iv_icon);
        }
    }

    public void setPosition(int position) {
        this.position = position;
        notifyDataSetChanged();
    }
}
