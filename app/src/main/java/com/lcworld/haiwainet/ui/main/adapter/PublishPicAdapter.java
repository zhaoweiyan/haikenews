package com.lcworld.haiwainet.ui.main.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.main.activity.PublishActivity;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.tools.DoubleUtils;
import com.luck.picture.lib.widget.bottomsheetbehavior.PictureGalleryPreviewActivity;
import com.luck.picture.lib.widget.bottomsheetbehavior.PictureSelectPreviewActivity;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropMulti;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * 首页-发表图片
 */
public class PublishPicAdapter extends BaseAdapter {

    private MyCallback callback;
    private List<LocalMedia> list;
    private Activity mActivity;
    private int maxNum;
    private int size;

    public PublishPicAdapter(Activity mActivity, List<LocalMedia> list, int numColume, int maxNum) {
        this.mActivity = mActivity;
        this.list = list;
        this.maxNum = maxNum;
        this.size = (AppUtils.getScreenWidth(mActivity) - DensityUtils.dip2px(mActivity, 42)) / numColume;
    }

    public void setData(List<LocalMedia> picList) {
        this.list.clear();
        this.list.addAll(picList);
        notifyDataSetChanged();
    }
    public void setDataList(List<LocalMedia> picList) {
        this.list = picList;
        notifyDataSetChanged();
    }
    @Override
    public int getCount() {
        return list != null ? (list.size() == maxNum ? maxNum : list.size() + 1) : 0;
    }

    @Override
    public Object getItem(int position) {
        if (list == null) {
            return null;
        }
        if (position == list.size()) {
            return null;
        }
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(mActivity).inflate(R.layout.item_publish_pic, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(size, size);
        params.setMargins(0, DensityUtils.dip2px(mActivity, 5), 0, 0);
        if (position == list.size()) {
            holder.llImg.setVisibility(View.GONE);
            if (mActivity instanceof PublishActivity) {
                if (list.size() > 0) {
                    holder.ivAdd.setVisibility(View.VISIBLE);
                } else {
                    holder.ivAdd.setVisibility(View.GONE);
                }
            } else {
                holder.ivAdd.setVisibility(View.VISIBLE);
            }

            holder.ivAdd.setLayoutParams(params);
            holder.ivDel.setOnClickListener(null);
            holder.ivIcon.setOnClickListener(null);
            holder.ivAdd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (callback != null) {
                        callback.add();
                    }
                }
            });
        } else {
            holder.llImg.setVisibility(View.VISIBLE);
            holder.ivAdd.setVisibility(View.GONE);
            holder.ivIcon.setLayoutParams(params);
            GlideUtil.showSdImage(list.get(position).getPath(), holder.ivIcon);

            holder.ivDel.setVisibility(View.VISIBLE);
            holder.ivIcon.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //意见反馈使用预览会崩溃，不再预览
                    if (mActivity instanceof PublishActivity) {
                        ImagesObservable.getInstance().saveLocalMedia(list);
                        Bundle bundle = new Bundle();
                        bundle.putSerializable(PictureConfig.EXTRA_PREVIEW_SELECT_LIST, (Serializable) list);
                        bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST, (Serializable) list);
                        bundle.putBoolean(PictureConfig.EXTRA_BOTTOM_PREVIEW, true);
                        bundle.putInt(PictureConfig.EXTRA_POSITION_PREVIEW, position);
                        startActivity(PictureGalleryPreviewActivity.class, bundle);
                        ((Activity) mActivity).overridePendingTransition(com.luck.picture.lib.R.anim.a5, 0);
                    }
                }
            });
            holder.ivDel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (callback != null) {
                        callback.del(position, list.get(position).getPath());
                    }
                }
            });
        }
        return convertView;
    }

    protected void startActivity(Class clz, Bundle bundle) {
        if (!DoubleUtils.isFastDoubleClick()) {
            Intent intent = new Intent();
            intent.setClass(mActivity, clz);
            intent.putExtras(bundle);
            mActivity.startActivity(intent);
        }
    }

    class ViewHolder {
        public View rootView;
        public RoundAngleImageView ivIcon;
        public ImageView ivDel;
        public RelativeLayout llImg;
        public RoundAngleImageView ivAdd;

        public ViewHolder(View rootView) {
            this.rootView = rootView;
            this.ivIcon = (RoundAngleImageView) rootView.findViewById(R.id.iv_icon);
            this.ivDel = (ImageView) rootView.findViewById(R.id.iv_del);
            this.llImg = (RelativeLayout) rootView.findViewById(R.id.ll_img);
            this.ivAdd = (RoundAngleImageView) rootView.findViewById(R.id.iv_add);
        }
    }

    public void setMyCallback(MyCallback callback) {
        this.callback = callback;
    }

    public interface MyCallback {
        void del(int pos, String path);

        void add();
    }

}
