package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.widget.ShowListView;
import com.lcworld.haiwainet.ui.home.adapter.SearchTypeAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchBean;

import java.util.ArrayList;
import java.util.List;


/**
 * 搜索类型
 */
public class SearchTypePopup extends PopupWindow implements View.OnClickListener {

    private View mView;
    private LinearLayout llBottom;

    private SelectCallBack callBack;
    private ShowListView lvContent;
    private SearchTypeAdapter adapter;
    private View view;   //显示在此view的下面

    private Activity activity;

    @Override
    public void dismiss() {
        callBack.dismiss();
        super.dismiss();
    }

    public SearchTypePopup(Activity activity, SelectCallBack cb, View view) {
        super(activity);
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mView = inflater.inflate(R.layout.dialog_search_type, null);
        this.activity=activity;
        this.callBack=cb;
        this.view=view;
        init();
    }


    private void init() {

        this.setContentView(mView);
        this.setWidth(ViewGroup.LayoutParams.MATCH_PARENT);
        int[] location = new int[2];
        view.getLocationOnScreen(location);
        int y = location[1];
        int height= AppUtils.getScreenHeight(activity)-y-view.getHeight();
        this.setHeight(height);
        this.setFocusable(true);
//        this.setAnimationStyle(R.style.search_anim_dialog);
        ColorDrawable dw = new ColorDrawable(0xb0ffffff);
        this.setBackgroundDrawable(dw);

        lvContent= (ShowListView) mView.findViewById(R.id.lv_content);
        llBottom= (LinearLayout) mView.findViewById(R.id.ll_bottom);
        llBottom.setOnClickListener(this);

        final List<SearchBean> strings=new ArrayList<>();
        strings.add(new SearchBean("最新发布",true));
        strings.add(new SearchBean("离我最近",false));
        adapter=new SearchTypeAdapter(activity);
        adapter.setItemList(strings);
        lvContent.setAdapter(adapter);
        lvContent.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                for (int i = 0; i < strings.size(); i++) {
                    if (i==position){
                        strings.get(i).setCheck(true);
                        if (position==0){
                            callBack.onSelected("1");
                        }else if (position==1){
                            callBack.onSelected("2");
                        }
                    }else{
                        strings.get(i).setCheck(false);
                    }
                }
                adapter.notifyDataSetChanged();
            }
        });
    }

    public void show(View view){
        view.getBottom();
        showAtLocation(view, Gravity.BOTTOM, 0, 0);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.ll_bottom:
                dismiss();
                break;
        }
    }


    public interface SelectCallBack {
        /**
         *  过滤条件，1为按时间排序，2为按位置排序
         */
        void onSelected(String type);
        void dismiss();
    }


}
