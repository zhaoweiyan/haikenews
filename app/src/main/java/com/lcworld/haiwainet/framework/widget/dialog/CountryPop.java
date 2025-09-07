package com.lcworld.haiwainet.framework.widget.dialog;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.PopupWindow;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.ui.login.adapter.PopCountryAdapter;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;

import java.util.List;

/**
 * Created by WangQian on 2018/2/1.
 */

public class CountryPop extends PopupWindow {
    private Context context;        //上下文
    private View parentView;        //父视图
    private List<AddressDictionaryBean> dataList; //item数据源
    private OnPopItemClickListener listener;    //item点击接口
    private ListView lv;    //item列表视图
    private PopCountryAdapter adapter;   //适配器

    public interface OnPopItemClickListener {
        void onPopItemClick(View view, int position);
    }

    public CountryPop(Context context, OnPopItemClickListener listener, View parentView, List<AddressDictionaryBean> dataList) {
        this.context = context;
        this.listener = listener;
        this.parentView = parentView;
        this.dataList = dataList;
        initViews();
    }


    private void initViews() {
        parentView = LayoutInflater.from(context).inflate(R.layout.list_countrypop, null);
        setContentView(parentView);
        lv = (ListView) parentView.findViewById(R.id.lv_popwindow);
        this.setWidth(ViewGroup.LayoutParams.MATCH_PARENT);
        this.setHeight(ViewGroup.LayoutParams.WRAP_CONTENT);
        this.setFocusable(true);
        this.setBackgroundDrawable(new BitmapDrawable());
        this.setOutsideTouchable(true);
        this.setTouchInterceptor(new View.OnTouchListener() {

            @Override
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == MotionEvent.ACTION_OUTSIDE) {
                    dismiss();
                    return true;
                }
                return false;
            }
        });

        update();
        if (dataList != null && dataList.size() > 0) {
            adapter = new PopCountryAdapter(context, dataList, false);
            lv.setAdapter(adapter);
            lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                    listener.onPopItemClick(view, i);
                }
            });

        }

    }

}
