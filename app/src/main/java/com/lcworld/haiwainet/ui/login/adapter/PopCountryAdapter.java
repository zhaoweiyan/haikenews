package com.lcworld.haiwainet.ui.login.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;
import java.util.List;

/**
 * Created by Hankkin on 16/1/25.
 */
public class PopCountryAdapter extends BaseAdapter {
    private Context context;
    private List<AddressDictionaryBean> dataList;
    private LayoutInflater inflater;
    private boolean isShowImg = false;

    public PopCountryAdapter(Context context, List<AddressDictionaryBean> dataList, boolean isShowImg) {
        this.context = context;
        this.dataList = dataList;
        this.inflater = LayoutInflater.from(context);
        this.isShowImg = isShowImg;
    }

    @Override
    public int getCount() {
        return dataList.size();
    }

    @Override
    public Object getItem(int i) {
        return dataList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder holder;
        if (view == null) {
            view = inflater.inflate(R.layout.listview_popwindow_item, null);
            holder = new ViewHolder();
            holder.tv_name = (TextView) view.findViewById(R.id.tv_title);
            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }
        holder.tv_name.setText(dataList.get(i).getCountryCnName());
        return view;
    }

    private class ViewHolder {
        TextView tv_name;
    }
}
