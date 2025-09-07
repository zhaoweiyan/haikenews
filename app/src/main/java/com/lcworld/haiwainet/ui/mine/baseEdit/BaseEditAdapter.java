package com.lcworld.haiwainet.ui.mine.baseEdit;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.LinearLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;

import java.util.List;

/**
 * Created by 李振强 on 2018/10/30.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public abstract  class BaseEditAdapter extends BaseAdapter {
    public Context context;
    public List<MessageCountBean> list;
    public EditSelectCallBack editSelectCallBack;

    public BaseEditAdapter(Context context, List<MessageCountBean> list) {
        this.context = context;
        this.list = list;
    }

    @Override
    public int getCount() {
        return list==null?0:list.size();
    }

    @Override
    public Object getItem(int position) {
        return list==null?null:list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {

        BaseViewHolder holder = null;
            //如果需要分类型加载数据，需要通过position判断类型
            holder = initHolder(position);

        holder.setData(position);


        if (isShowEdit) {
            final BaseViewHolder finalHolder = holder;
            holder.cbEdit.setVisibility(View.VISIBLE);
            holder.cbEdit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (editSelectCallBack != null) {
                        boolean isChecked = finalHolder.cbEdit.isChecked();
                        editSelectCallBack.setSelected(list.get(position), isChecked, position);
                        isChecks.put(position,isChecked);
                    }
                }
            });
            holder.cbEdit.setChecked(isChecks.get(position));
        } else {
            holder.cbEdit.setVisibility(View.GONE);
        }

        // 返回 ViewHolder 保存的布局
        return holder.getContentView();
    }

    public abstract BaseViewHolder initHolder(int position);


    /**
     * 添加编辑view
     */
    public View addEditView(View fromLayoutView) {
        CheckBox checkBox = new CheckBox(context);
        checkBox.setId(R.id.cb_edit);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DensityUtils.dip2px(context, 20), DensityUtils.dip2px(context, 20));
        layoutParams.leftMargin = DensityUtils.dip2px(context, 8);
//        layoutParams.rightMargin = DensityUtils.dip2px(context, 8);
        layoutParams.topMargin = DensityUtils.dip2px(context, 26);
        checkBox.setLayoutParams(layoutParams);
        checkBox.setButtonDrawable(new ColorDrawable(Color.TRANSPARENT));
        checkBox.setBackgroundResource(R.drawable.checkbox_favorite_selector);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new AbsListView.LayoutParams(AbsListView.LayoutParams.MATCH_PARENT,AbsListView.LayoutParams.WRAP_CONTENT));
        linearLayout.setOrientation(LinearLayout.HORIZONTAL);
//        linearLayout.setGravity(Gravity.CENTER_VERTICAL);
        linearLayout.addView(checkBox);
        linearLayout.addView(fromLayoutView);
        linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        return linearLayout;
    }

    /**
     * 是否显示编辑框
     */
    public boolean isShowEdit;


    public SparseBooleanArray isChecks = new SparseBooleanArray();
    /**
     * 设置是否显示编辑框
     */
    public void isShowEditView(boolean isShowEdit) {
        this.isShowEdit = isShowEdit;
    }

    public void setCancelCheck(){
        isChecks.clear();
    }
    public void setAllCheck(){
        isChecks.clear();
        for (int i=0;i<list.size();i++){
            isChecks.put(i,true);
        }
    }
    public void setDataList(List list) {
        this.list = list;
        notifyDataSetChanged();
    }


    public interface EditSelectCallBack{
        void setSelected(MessageCountBean bean, boolean isSelected, int position);
    }


    public void setEditSelectCallBack(EditSelectCallBack editSelectCallBack){
        this.editSelectCallBack = editSelectCallBack;
    }


    public abstract class BaseViewHolder{
        private View contentView;
        private CheckBox cbEdit;
        public BaseViewHolder(){
         View inflatView  = initView();
            contentView = addEditView(inflatView);
            cbEdit = contentView.findViewById(R.id.cb_edit);
            contentView.setTag(this);
        }

        public View getContentView() {
            return contentView;
        }
        public abstract View initView();

        public abstract void setData(int position);
    }

}
