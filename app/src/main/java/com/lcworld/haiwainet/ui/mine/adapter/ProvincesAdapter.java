package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.mine.bean.ProvincesBean;

/**
 * 个人中心-国家
 */
public class ProvincesAdapter extends MyBaseAdapter<ProvincesBean> {

    private MyCallback callBack;

    public ProvincesAdapter(Context context) {
        super(context);
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_mine_country, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        final ProvincesBean bean = getItem(position);

        if (bean != null) {

//            String name = StringUtil.isNullOrEmpty(bean.getCountryName()) ? getContext().getResources().getString(R.string.no_name) : bean.getCountryName();
            holder.tv_countryname.setText(bean.getName());

        }

        holder.ll_all.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (callBack != null) {
                    callBack.itemClick(StringUtil.setStrText(bean.getName()), StringUtil.setStrText(bean.getCode()), StringUtil.setStrText(bean.getIsHaveChild()));
                }
            }
        });

        return convertView;
    }

    class ViewHolder {
        public View rootView;
        public TextView tv_countryname;
        public LinearLayout ll_all;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.tv_countryname = (TextView) rootView.findViewById(R.id.tv_countryname);
            this.ll_all = (LinearLayout) rootView.findViewById(R.id.ll_all);
        }

    }

    public interface MyCallback {

        void itemClick(String name, String countryId,String isHaveChild);

    }

    public void setMyCallBack(MyCallback callBack) {
        this.callBack = callBack;
    }

}
