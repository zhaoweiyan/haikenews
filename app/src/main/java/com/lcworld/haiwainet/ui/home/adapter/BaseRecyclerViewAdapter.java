package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder2;

import java.util.ArrayList;
import java.util.List;

public abstract class BaseRecyclerViewAdapter<T> extends RecyclerView.Adapter<BaseViewHolder2> {
  
    protected Context mContext;
    protected List<T> mList;
    protected RecyclerView mRecyclerView;
    public OnItemClickListener mOnItemClickListener;

    public BaseRecyclerViewAdapter(Context context) {
        mContext = context;  
    }  
  
    @Override
    abstract public BaseViewHolder2 onCreateViewHolder(ViewGroup viewGroup, int viewType);
  
    @Override
    public void onBindViewHolder(BaseViewHolder2 baseViewHolder, int position) {
        baseViewHolder.setOnItemClickListener(new BaseViewHolder2.OnItemClickListener() {
            @Override
            public void onItemClick(View view, int position) {
                if (mOnItemClickListener != null) {  
                    mOnItemClickListener.onItemClick(view, position);  
                }  
            }  
        });  
    }
  
    @Override
    public int getItemCount() {  
        return mList == null ? 0 : mList.size();  
    }  
  
    public void setList(List<T> list) {
        this.mList = list;
        notifyDataSetChanged();
    }  
  
    public List<T> getList() {
        return mList;  
    }  
  
    public void setList(T[] list) {  
        ArrayList<T> arrayList = new ArrayList<T>(list.length);
        for (T t : list) {  
            arrayList.add(t);  
        }  
        setList(arrayList);  
    }  
  
    public RecyclerView getRecyclerView() {
        return mRecyclerView;  
    }  
  
    public void setRecyclerView(RecyclerView recyclerView) {
        mRecyclerView = recyclerView;  
    }  
  
    public void setOnItemClickListener(OnItemClickListener l) {  
        mOnItemClickListener = l;  
    }  
  
    public interface OnItemClickListener {
        void onItemClick(View view, int position);
    }  
}