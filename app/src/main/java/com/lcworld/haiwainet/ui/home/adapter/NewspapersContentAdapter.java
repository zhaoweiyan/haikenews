package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutItemBean;

import java.util.List;


public class NewspapersContentAdapter extends BaseAdapter {

    private Context mContext;
    private List<LayoutItemBean> list;
    private static final int TYPE1 = 0;//有图的模式
    private static final int TYPE2 = 1;//没图的模式

    private OnItemClickListener itemClickListener;

    public NewspapersContentAdapter(Context mContext, List<LayoutItemBean> list) {
        this.mContext = mContext;
        this.list = list;
    }

    @Override
    public int getViewTypeCount() {
        return 2;
    }

    @Override
    public int getItemViewType(int position) {
        if (list.get(position).getImage() != null &&
                list.get(position).getImage().size() != 0) {
            return TYPE2;
        } else {
            return TYPE1;
        }
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }


    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {

        int type = getItemViewType(position);

        ViewHolder1 holder1 = null;
        ViewHolder2 holder2 = null;

        if (convertView == null) {
            if (TYPE1 == type) {
                convertView = LayoutInflater.from(mContext).inflate(R.layout.item_newspaper_directory_content1, null);
                holder1 = new ViewHolder1(convertView);
                convertView.setTag(holder1);
            } else {
                convertView = LayoutInflater.from(mContext).inflate(R.layout.item_newspaper_directory_content2, null);
                holder2 = new ViewHolder2(convertView);
                convertView.setTag(holder2);
            }
        } else {
            if (TYPE1 == type) {
                holder1 = (ViewHolder1) convertView.getTag();
            } else {
                holder2 = (ViewHolder2) convertView.getTag();
            }
        }
        final LayoutItemBean bean = list.get(position);
        if (TYPE1 == type) {
            if (position==0){
                holder1.line.setVisibility(View.GONE);
            }else {
                holder1.line.setVisibility(View.VISIBLE);
            }
            //填充数据
            holder1.tvTitle.setText(bean.getTitle());
            holder1.llAll.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (itemClickListener!=null){
                        itemClickListener.onItemClick(bean);
                    }
                }
            });
        } else {
            if (position==0){
                holder2.line.setVisibility(View.GONE);
            }else {
                holder2.line.setVisibility(View.VISIBLE);
            }
            //填充数据
            holder2.tvTitle.setText(bean.getTitle());
            if (bean.getImage() != null && bean.getImage().size() != 0) {
                GlideUtil.showHkImage(bean.getImage().get(0), holder2.ivImg);
            }
            holder2.llAll.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (itemClickListener!=null){
                        itemClickListener.onItemClick(bean);
                    }
                }
            });
        }

        return convertView;
    }

    public static class ViewHolder1 {
        public View rootView;
        public View line;
        public TextView tvTitle;
        public LinearLayout llAll;

        public ViewHolder1(View rootView) {
            this.rootView = rootView;
            this.line = (View) rootView.findViewById(R.id.line);
            this.llAll = (LinearLayout) rootView.findViewById(R.id.ll_all);
            this.tvTitle = (TextView) rootView.findViewById(R.id.tv_title);
        }

    }

    public static class ViewHolder2 {
        public View rootView;
        public View line;
        public RoundAngleImageView ivImg;
        public TextView tvTitle;
        public LinearLayout llAll;

        public ViewHolder2(View rootView) {
            this.rootView = rootView;
            this.line = (View) rootView.findViewById(R.id.line);
            this.llAll = (LinearLayout) rootView.findViewById(R.id.ll_all);
            this.ivImg = (RoundAngleImageView) rootView.findViewById(R.id.iv_img);
            this.tvTitle = (TextView) rootView.findViewById(R.id.tv_title);
        }

    }

    public interface OnItemClickListener{
        void onItemClick(LayoutItemBean bean);
    }

    public void setOnItemClickListener(OnItemClickListener itemClickListener){
        this.itemClickListener=itemClickListener;
    }


}
