package com.lcworld.haiwainet.framework.adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.viewpager.widget.PagerAdapter;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.bean.PicDataBean;
import com.lcworld.haiwainet.framework.util.CommonUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.bigpic.SendDongTaiDialog;
import com.lcworld.haiwainet.framework.widget.bigpic.photoview.PhotoView;
import com.lcworld.haiwainet.framework.widget.bigpic.photoview.PhotoViewAttacher;
import com.lcworld.haiwainet.ui.attention.activity.LookBigPicActivity;
import com.nostra13.universalimageloader.core.ImageLoader;

import java.util.List;


/**
 * Created by mabeijianxi on 2015/1/5.
 */
public class ImageScaleAdapter extends PagerAdapter implements PhotoViewAttacher.OnPhotoTapListener {

    private ImageLoader mImageLoader = ImageLoader.getInstance();
    private SendDongTaiDialog sendDongTaiDialog;
    private List<PicDataBean> list;
    private View mCurrentView;
    private Context mContext;
    private OnLongClickSave onClickSave;

    public ImageScaleAdapter(Context mContext, List<PicDataBean> list) {
        super();
        this.list = list;
        this.mContext = mContext;
        if (sendDongTaiDialog == null) {
            sendDongTaiDialog = new SendDongTaiDialog((Activity) mContext);
            sendDongTaiDialog.getBtn1().setText("本地保存");
            sendDongTaiDialog.getBtn2().setVisibility(View.GONE);
        }
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override
    public void setPrimaryItem(ViewGroup container, int position, Object object) {
        super.setPrimaryItem(container, position, object);
        mCurrentView = (View) object;
    }

    public View getPrimaryItem() {
        return mCurrentView;
    }

    @Override
    public Object instantiateItem(ViewGroup container, final int position) {

        View inflate = LayoutInflater.from(mContext).inflate(R.layout.item_photoview, container, false);
        PhotoView imageView = (PhotoView) inflate.findViewById(R.id.pv);
        imageView.setOnPhotoTapListener(this);

        GlideUtil.showHkImage(list.get(position).imageBigUrl, imageView);
        imageView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                if (!TextUtils.isEmpty(list.get(position).imageBigUrl)) {
                    onClickSave.onSaveImage(list.get(position).imageBigUrl);
                }
                return false;
            }
        });
        container.addView(inflate);//将ImageView加入到ViewPager中
        return inflate;
    }

    private void savaPic(final PicDataBean ealuationPicBean, ImageView imageView) {

        imageView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                sendDongTaiDialog.setmDialogClickListener(new SendDongTaiDialog.DialogClickListener() {
                    @Override
                    public void onClick(int id) {
                        if (id == R.id.btn_take_photo) {
                            Bitmap bitmap = ImageUtils.getBitmapFromCache(ealuationPicBean.imageBigUrl, mImageLoader);
                            if (bitmap != null) {
                                CommonUtils.saveImageToGallery(mContext, bitmap);
                                ToastUtil.showShort("保存成功");
                            } else {
                                ToastUtil.showShort("保存失败");
                            }
                        }
                    }
                });
                sendDongTaiDialog.show();
                return true;
            }
        });
    }


    @Override
    public void destroyItem(ViewGroup container, int position, Object object) {
//		super.destroyItem(container, position, object);
        container.removeView((View) object);
    }

    @Override
    public void onPhotoTap(View view, float x, float y) {
        ((LookBigPicActivity) mContext).startActivityAnim();
    }

  public   interface OnLongClickSave {
        void onSaveImage(String imageUrl);
    }

    public void setOnClickSave(OnLongClickSave onClickSave) {
        this.onClickSave = onClickSave;
    }
}
