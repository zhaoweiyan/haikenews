package com.lcworld.haiwainet.ui.attention.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;

/**
 * 附近的人  横向滑动的listview
 */

public class HlistviewAdapter extends MyBaseAdapter<SearchHaikeHaoBean> {

    private MyCallback callback;

    public HlistviewAdapter(Context context) {
        super(context);
    }

    @Override
    public int getCount() {
        return getItemList().size() + 1;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.hlistview_adapter, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        if (position == getItemList().size()) {
            holder.llMore.setVisibility(View.VISIBLE);
            holder.tvName.setVisibility(View.GONE);
            holder.tvDistance.setVisibility(View.GONE);
            holder.ivCriIm.setVisibility(View.GONE);

            holder.llQiandao.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (callback!=null){
                        callback.more();
                    }
                }
            });
        } else {
            final SearchHaikeHaoBean bean = getItem(position);

            holder.llMore.setVisibility(View.GONE);
            holder.tvName.setVisibility(View.VISIBLE);
            holder.tvDistance.setVisibility(View.VISIBLE);
            holder.ivCriIm.setVisibility(View.VISIBLE);

//            GlideUtil.showHkCircleImage(bean.getAvatar(),holder.ivCriIm);
//
//            holder.tvName.setText(bean.getNickname());
//            //距离
//            if(TextUtils.isEmpty(bean.getDistance())){
//                holder.tvDistance.setVisibility(View.GONE);
//            } else {
//                holder.tvDistance.setVisibility(View.VISIBLE);
//                try {
//                    holder.tvDistance.setText(NumberUtils.keepPre(String.valueOf(Double.parseDouble(bean.getDistance()) / 1000), 2) + "km");
//                }catch (Exception e){
//                    e.printStackTrace();
//                }
//            }
            holder.llQiandao.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (callback!=null){
                        callback.details(bean.getMediaId());
                    }
                }
            });
        }

        return convertView;

    }

    class ViewHolder {
        public View rootView;
        public CircleImageView ivCriIm;
        public RelativeLayout llMore;
        public TextView tvName;
        public TextView tvDistance;
        public LinearLayout llQiandao;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.ivCriIm = (CircleImageView) rootView.findViewById(R.id.iv_cri_im);
            this.llMore = (RelativeLayout) rootView.findViewById(R.id.ll_more);
            this.tvName = (TextView) rootView.findViewById(R.id.tv_name);
            this.tvDistance = (TextView) rootView.findViewById(R.id.tv_distance);
            this.llQiandao = (LinearLayout) rootView.findViewById(R.id.ll_qiandao);
        }

    }

    public void setMyCallback(MyCallback callback){
        this.callback=callback;
    }


    public interface MyCallback{

        void more();

        void details(String id);

    }

}
