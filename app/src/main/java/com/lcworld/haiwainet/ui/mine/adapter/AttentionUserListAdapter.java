package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import mvp.cn.common.MvpView;

/**
 * 个人中心-我的关注列表
 */
public class AttentionUserListAdapter extends MyBaseAdapter<AttentionBean> {

    //关注
    private String attention = "+关注";
    //已关注
    private String have = "已关注";
    //互相关注
    private String eatchOther = "互相关注";
    public final static int SHOW_TYPE_USER = 2;
    public final static int SHOW_TYPE_HAIKE = 3;
    private int showType = SHOW_TYPE_USER;
    private ContentServiceBusiness business;
    private SparseArray<ViewHolder> holders = new SparseArray<>();

    public AttentionUserListAdapter(Context context, int showType, MvpView mvpView) {
        super(context);
        this.showType = showType;
        if (business == null) {
            business = new ContentServiceBusiness(context, mvpView);
        }
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        final ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_mine_attention, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
//        final AttentionUserBean bean = getItem(position);
//        if (bean != null) {
//            if (!TextUtils.isEmpty(bean.getName())) {
//                holder.tvName.setText(bean.getName());
//            } else {
//                holder.tvName.setText("海客用户");
//            }
//            if (showType == SHOW_TYPE_USER) {
//                holder.llAddress.setVisibility(View.VISIBLE);
//                if(!TextUtils.isEmpty(bean.getSign_time())) {
//                    holder.tvTime.setText(DateUtil.getStandardDate2(Long.parseLong(bean.getSign_time())));
//                }else {
//                    holder.tvTime.setText("");
//                }
//
//                if (!TextUtils.isEmpty(bean.getAddress())) {
//                    holder.tvAddress.setVisibility(View.VISIBLE);
//                    holder.tvAddress.setText(bean.getAddress());
//                } else {
//                    holder.tvAddress.setVisibility(View.GONE);
//                }
//
//               if(bean.getPosition_lat()!=0.0&&bean.getPosition_lng()!=0.0) {
//                   float[] result = new float[1];
//                   Location.distanceBetween(SharedPrefHelper.getInstance(mContext).getLatitude(), SharedPrefHelper.getInstance(mContext).getLongitude(), bean.getPosition_lat(), bean.getPosition_lng(), result);
//                   if (result[0] > 1000) {
//                       holder.tvDistance.setText(NumberUtils.keepPre(String.valueOf(result[0] / 1000), 2) + "公里");
//                   } else {
//                       holder.tvDistance.setText(NumberUtils.keepPre(String.valueOf(result[0]), 2) + "米");
//                   }
//                   holder.tvDistance.setVisibility(View.VISIBLE);
//               }else {
//                    holder.tvDistance.setVisibility(View.GONE);
//               }
//
//                if (holder.tvAddress.getVisibility() == View.VISIBLE && holder.tvDistance.getVisibility() == View.VISIBLE) {
//                    holder.tvDot.setVisibility(View.VISIBLE);
//                }else {
//                    holder.tvDot.setVisibility(View.GONE);
//                }
//            } else if (showType == SHOW_TYPE_HAIKE) {
//                holder.llAddress.setVisibility(View.GONE);
//                holder.tvTime.setText(bean.getDescribe());
//            }
//            String path = bean.getIcon();
//            GlideUtil.showHkCircleImage(path, holder.civ);
//            setAttentionState(holder.tvState, bean.getAttention_type());
//            holder.tvState.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    holders.put(position, holder);
//                    int type = "1".equals(bean.getAttention_type()) ? 0 : 1;
//                    business.attention(SharedPrefHelper.getInstance(mContext).getUserid(),
//                            bean.getMedia_id(), type+"", bean.getSource_type()+"", position, new AttentionListener() {
//                                @Override
//                                public void attention(int position, int type) {
//                                    getItem(position).setAttention_type(type + "");
//                                    setAttentionState(holders.get(position).tvState, type + "");
//                                }
//                            });
//                }
//            });
//            holder.civ.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View v) {
//                    business.avatarClickSourceType(bean.getMedia_id(), bean.getSource_type());
//                }
//            });
//        }
        return convertView;
    }

    private void setAttentionState(TextView state, String type) {
        if ("1".equals(type)) {//没有关注
            state.setText(attention);
            state.setBackgroundResource(R.drawable.bg_fans_state);
            state.setTextColor(mContext.getResources().getColor(R.color.blue));
        } else if("2".equals(type)){//互相关注
            state.setBackgroundResource(R.drawable.bg_attention);
            state.setTextColor(getContext().getResources().getColor(R.color.day_font_assist_black));
            state.setText(eatchOther);
        }else if("0".equals(type)) {//已关注
            state.setBackgroundResource(R.drawable.bg_attention);
            state.setTextColor(getContext().getResources().getColor(R.color.day_font_assist_black));
            state.setText(have);
        }
    }

    class ViewHolder {
        public View rootView;
        public View line;
        public TextView tvName;
        public TextView tvAddress;
        public TextView tvDistance;
        public TextView tvDot;
        public TextView tvState;
        public CircleImageView civ;
        public TextView tvTime;
        public LinearLayout llAddress;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.line = (View) rootView.findViewById(R.id.line);
            this.tvName = (TextView) rootView.findViewById(R.id.tv_name);
            this.tvAddress = (TextView) rootView.findViewById(R.id.tv_address);
            this.tvDistance = (TextView) rootView.findViewById(R.id.tv_distance);
            this.tvState = (TextView) rootView.findViewById(R.id.tv_state);
            this.civ = (CircleImageView) rootView.findViewById(R.id.civ);
            this.tvDot = rootView.findViewById(R.id.tv_dot);
            this.tvTime = rootView.findViewById(R.id.tv_time);
            this.llAddress = rootView.findViewById(R.id.ll_address);
        }

    }
}
