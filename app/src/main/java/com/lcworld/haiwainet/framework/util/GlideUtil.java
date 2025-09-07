package com.lcworld.haiwainet.framework.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.ServerConstants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.ui.huodong.widget.GlideRoundTransform;
import com.lcworld.haiwainet.ui.utils.GreyPicTransform;

/**
 * Created by yangxeu on 18/1/9.
 */

public class GlideUtil {

    public static String imgBaseUrl = ServerConstants.API_IMAGE;

    public static int DEFAULT_PHOTHO = 1;
    public static int NO_CACHEINMEMORY_PHOTO = 2;
    public static int CIRCLE_PHOTO = 3;
    public static int NO_LOADING_IMAGE = 4;
    public static int ROUND_CONNER = 5;

    public static int DEFAULT_PHOTHO_VISION = 101;
    public static int DEFAULT_PHOTHO_SMALL = 102;
    public static int DEFAULT_PHOTHO_SPICAL = 103;
    public static int DEFAULT_PHOTHO_ARTICLE = 104;
    private static boolean isGray;

    public static void setGray(boolean gray) {
        isGray = gray;
    }

    public static RequestBuilder<Drawable> glideWith(Context context, Object url) {
        if (isGray) {
            return Glide.with(context).load(url)
                    .apply(RequestOptions.bitmapTransform(new GreyPicTransform()));
        } else {
            return Glide.with(context).load(url);
        }
    }

    public static RequestOptions mNormalOptions = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.ic_video_rectangle)
            .error(R.mipmap.ic_video_rectangle)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mNormalGrayOptions = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.ic_video_rectangle)
            .error(R.mipmap.ic_video_rectangle)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mCircleOptions = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.defalut_avatar)
            .error(R.mipmap.defalut_avatar)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mCircleGrayOptions = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.defalut_avatar)
            .error(R.mipmap.defalut_avatar)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mNoCacheOptions = new RequestOptions()
            .fitCenter()
            .placeholder(R.drawable.ic_photo_normal)
            .error(R.drawable.ic_photo_normal)
            .priority(Priority.HIGH)
            .skipMemoryCache(true)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mNoCacheGrayOptions = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.drawable.ic_photo_normal)
            .error(R.drawable.ic_photo_normal)
            .priority(Priority.HIGH)
            .skipMemoryCache(true)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mDefaultOptions = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.ic_video_rectangle)
            .error(R.mipmap.ic_video_rectangle)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultGrayOptions = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.ic_video_rectangle)
            .error(R.mipmap.ic_video_rectangle)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultArticleOptions = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.catalog)
            .error(R.mipmap.catalog)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultGrayArticleOptions = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.catalog)
            .error(R.mipmap.catalog)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mDefaultplatOptions = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.studyabroad_defalut)
            .error(R.mipmap.studyabroad_defalut)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultplatGrayOptions = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.studyabroad_defalut)
            .error(R.mipmap.studyabroad_defalut)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mDefaultOptionsSmall = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.ic_default_small)
            .error(R.mipmap.ic_default_small)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultGrayOptionsSmall = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.ic_default_small)
            .error(R.mipmap.ic_default_small)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mDefaultOptionsSpical = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.ic_default_spical)
            .error(R.mipmap.ic_default_spical)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultGrayOptionsSpical = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.ic_default_spical)
            .error(R.mipmap.ic_default_spical)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultOptionsVison = new RequestOptions()
            .fitCenter()
            .placeholder(R.mipmap.ic_default_vision)
            .error(R.mipmap.ic_default_vision)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mDefaultGrayOptionsVison = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.ic_default_vision)
            .error(R.mipmap.ic_default_vision)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    public static RequestOptions mNoLoadingImage = new RequestOptions()
            .fitCenter()
            .error(R.drawable.ic_photo_normal)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);
    public static RequestOptions mNoLoadingGrayImage = new RequestOptions()
            .fitCenter()
            .transform(new GreyPicTransform())
            .error(R.drawable.ic_photo_normal)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    //设置读报默认图标
    public static RequestOptions mDefaultPaperOptions = new RequestOptions()
            .centerCrop()
            .placeholder(R.color.transparent)
            .error(R.color.transparent)
            .priority(Priority.HIGH)
            .diskCacheStrategy(DiskCacheStrategy.ALL);

    //设置图片圆角角度
    public static RequestOptions mRoundImage = new RequestOptions()
            .transform(new GlideRoundTransform(6))
            .placeholder(R.mipmap.defalut_avatar)
            .error(R.mipmap.defalut_avatar)
            .diskCacheStrategy(DiskCacheStrategy.NONE)//不做磁盘缓存
            .skipMemoryCache(true);


    public static RequestOptions mRoundGrayImage = new RequestOptions()
            .transform(new GlideRoundTransform(6))
            .transform(new GreyPicTransform())
            .placeholder(R.mipmap.defalut_avatar)
            .error(R.mipmap.defalut_avatar)
            .diskCacheStrategy(DiskCacheStrategy.NONE)//不做磁盘缓存
            .skipMemoryCache(true);

    /**
     * 显示imagePath是全拼的图
     */
    public static void showImage(String imagePath, ImageView imageView) {
        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                showImage(DEFAULT_PHOTHO, imagePath, imageView);
            } else {
                showImage(DEFAULT_PHOTHO, null, imageView);
            }
        } else {
            showImage(DEFAULT_PHOTHO, imagePath, imageView);
        }
    }

    public static void showImageNoFit(String imagePath, ImageView imageView) {
        RequestOptions option = new RequestOptions()
                .placeholder(R.mipmap.ic_video_rectangle)
                .error(R.mipmap.ic_video_rectangle)
                .priority(Priority.HIGH)
                .diskCacheStrategy(DiskCacheStrategy.ALL);
        Glide.with(SoftApplication.softApplication).load(imagePath).apply(option).into(imageView);
    }

    public static void showPaperImage(String imagePath, ImageView imageView) {
        showImage(DEFAULT_PHOTHO, imagePath, imageView);
    }

    public static void showRoundImage(String imagePath, ImageView imageView) {
//        //设置图片圆角角度
        showImage(ROUND_CONNER, imagePath, imageView);
    }


    /**
     * 显示imagePath不是全拼，需要加上前缀的图
     */
    public static void showHkImage(String imagePath, ImageView imageView) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        if (StringUtil.isNotNull(mPath)) {
            //进行业务处理
            if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
                if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                    showImage(DEFAULT_PHOTHO, mPath, imageView);
                } else {
                    showImage(DEFAULT_PHOTHO, null, imageView);
                }
            } else {
                showImage(DEFAULT_PHOTHO, mPath, imageView);
            }
        } else {
            Glide.with(SoftApplication.softApplication).load(R.mipmap.ic_video_rectangle).into(imageView);
        }

    }

    /**
     * mDefaultPaperOptions换成mDefaultplatOptions，因为不再是单独订报的需求
     */
    public static void showPaperIcon(String imagePath, ImageView imageView) {
        Glide.with(SoftApplication.softApplication).load(imagePath).apply(mDefaultPaperOptions).into(imageView);
    }

    public static void showMediaImage(String imagePath, ImageView imageView) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        if (StringUtil.isNotNull(mPath)) {
            //进行业务处理
            if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
                if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                    showImage(DEFAULT_PHOTHO, mPath, imageView);
                } else {
                    showImage(DEFAULT_PHOTHO, null, imageView);
                }
            } else {
                showImage(DEFAULT_PHOTHO, mPath, imageView);
            }
        } else {
            Glide.with(SoftApplication.softApplication).load(R.mipmap.defalut_avatar).into(imageView);
        }

    }

    /**
     * 显示imagePath不是全拼，需要加上前缀的图，根据类型放置默认图
     */
    public static void showHkImage(String imagePath, ImageView imageView, String defalutType) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                if (defalutType.equals(Constants.DEFAULT_SMALL)) {
                    showImage(DEFAULT_PHOTHO_SMALL, mPath, imageView);
                } else if (defalutType.equals(Constants.DEFAULT_SPIACL)) {
                    showImage(DEFAULT_PHOTHO_SPICAL, mPath, imageView);
                } else {
                    showImage(DEFAULT_PHOTHO_VISION, mPath, imageView);
                }
            } else {
                if (defalutType.equals(Constants.DEFAULT_SMALL)) {
                    showImage(DEFAULT_PHOTHO_SMALL, null, imageView);
                } else if (defalutType.equals(Constants.DEFAULT_SPIACL)) {
                    showImage(DEFAULT_PHOTHO_SPICAL, null, imageView);
                } else {
                    showImage(DEFAULT_PHOTHO_VISION, mPath, imageView);
                }
            }
        } else {
            if (defalutType.equals(Constants.DEFAULT_SMALL)) {
                showImage(DEFAULT_PHOTHO_SMALL, mPath, imageView);
            } else if (defalutType.equals(Constants.DEFAULT_SPIACL)) {
                showImage(DEFAULT_PHOTHO_SPICAL, mPath, imageView);
            } else {
                showImage(DEFAULT_PHOTHO_VISION, mPath, imageView);
            }
        }
    }


    /**
     * 显示imagePath不是全拼，需要加上前缀的图
     */
    public static void showHkImageTag(String imagePath, ImageView imageView, int tag) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        RequestOptions option;
        if (isGray) {
            option = mNormalGrayOptions;
            if (DEFAULT_PHOTHO == DEFAULT_PHOTHO) {
                option = mDefaultGrayOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == DEFAULT_PHOTHO) {
                option = mNoCacheGrayOptions;
            } else if (CIRCLE_PHOTO == DEFAULT_PHOTHO) {
                option = mCircleGrayOptions;
            } else if (NO_LOADING_IMAGE == DEFAULT_PHOTHO) {
                option = mNoLoadingGrayImage;
            }
        } else {
            option = mNormalOptions;
            if (DEFAULT_PHOTHO == DEFAULT_PHOTHO) {
                option = mDefaultOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == DEFAULT_PHOTHO) {
                option = mNoCacheOptions;
            } else if (CIRCLE_PHOTO == DEFAULT_PHOTHO) {
                option = mCircleOptions;
            } else if (NO_LOADING_IMAGE == DEFAULT_PHOTHO) {
                option = mNoLoadingImage;
            }
        }
        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                if (!mPath.equals(imageView.getTag(tag))) {
                    Glide.with(SoftApplication.softApplication).load(mPath).apply(option)
                            .into(imageView);
                    imageView.setTag(tag, mPath);
                }
            } else {
                //todo 更改和调整glide
                Glide.with(SoftApplication.softApplication).load("").apply(option).into(imageView);
                imageView.setTag(tag, mPath);
            }
        } else {
            if (!mPath.equals(imageView.getTag(tag))) {
                Glide.with(SoftApplication.softApplication).load(mPath).apply(option)
                        .into(imageView);
                imageView.setTag(tag, mPath);
            }
        }
    }

    public static void showHkImageTag(String imagePath, ImageView imageView, int tag, RequestListener listener) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        RequestOptions option;
        if (isGray) {
            option = mNormalGrayOptions;
            if (DEFAULT_PHOTHO == DEFAULT_PHOTHO) {
                option = mDefaultGrayOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == DEFAULT_PHOTHO) {
                option = mNoCacheGrayOptions;
            } else if (CIRCLE_PHOTO == DEFAULT_PHOTHO) {
                option = mCircleGrayOptions;
            } else if (NO_LOADING_IMAGE == DEFAULT_PHOTHO) {
                option = mNoLoadingGrayImage;
            }
        } else {
            option = mNormalOptions;
            if (DEFAULT_PHOTHO == DEFAULT_PHOTHO) {
                option = mDefaultOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == DEFAULT_PHOTHO) {
                option = mNoCacheOptions;
            } else if (CIRCLE_PHOTO == DEFAULT_PHOTHO) {
                option = mCircleOptions;
            } else if (NO_LOADING_IMAGE == DEFAULT_PHOTHO) {
                option = mNoLoadingImage;
            }
        }
        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                if (!mPath.equals(imageView.getTag(tag))) {
                    Glide.with(SoftApplication.softApplication).load(mPath).listener(listener).apply(option)
                            .into(imageView);
                    imageView.setTag(tag, mPath);
                }
            } else {
                //todo 更改和调整glide
                Glide.with(SoftApplication.softApplication).load("").listener(listener).apply(option).into(imageView);
                imageView.setTag(tag, mPath);
            }
        } else {
            if (!mPath.equals(imageView.getTag(tag))) {
                Glide.with(SoftApplication.softApplication).load(mPath).listener(listener).apply(option)
                        .into(imageView);
                imageView.setTag(tag, mPath);
            }
        }
    }

    /**
     * 显示imagePath不是全拼，需要加上前缀的图，圆形图片
     */
    public static void showHkCircleImage(String imagePath, ImageView imageView, RequestListener listener) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }

        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                showImage(CIRCLE_PHOTO, mPath, imageView, listener);
            } else {
                showImage(CIRCLE_PHOTO, null, imageView, listener);
            }
        } else {
            showImage(CIRCLE_PHOTO, mPath, imageView, listener);
        }
        Log.i("lugq", mPath);
    }


    /**
     * 显示imagePath不是全拼，需要加上前缀的图，圆形图片
     */
    public static void showHkCircleImage(String imagePath, ImageView imageView) {
        String mPath = imagePath;
        if ("null".equals(mPath)) {
            mPath = null;
        }
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }

        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                showImage(CIRCLE_PHOTO, mPath, imageView);
            } else {
                showImage(CIRCLE_PHOTO, null, imageView);
            }
        } else {
            showImage(CIRCLE_PHOTO, mPath, imageView);
        }
    }


    /**
     * 显示imagePath不是全拼，需要加上前缀的图
     */
    public static void showHkImage(String imagePath, ImageView imageView, RequestListener listener) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        //进行业务处理
        if (Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())) {
            if (AppUtils.isNetworkTypeWifi(SoftApplication.softApplication)) {
                showImage(DEFAULT_PHOTHO, mPath, imageView, listener);
            } else {
                showImage(DEFAULT_PHOTHO, null, imageView, listener);
            }
        } else {
            showImage(DEFAULT_PHOTHO, mPath, imageView, listener);
        }
    }

    //显示sd卡图片
    public static void showSdImage(String imagePath, ImageView imageView) {
        Glide.with(SoftApplication.softApplication).load("file:///" + imagePath).apply(mNormalOptions).into(imageView);
    }


    public static void showImage(int photoDefaultType, String imagePath,
                                 ImageView imageView) {
        RequestOptions option;
        if (isGray) {
            option = mNormalGrayOptions;
            if (DEFAULT_PHOTHO == photoDefaultType) {
                option = mDefaultGrayOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == photoDefaultType) {
                option = mNoCacheGrayOptions;
            } else if (CIRCLE_PHOTO == photoDefaultType) {
                option = mCircleGrayOptions;
            } else if (NO_LOADING_IMAGE == photoDefaultType) {
                option = mNoLoadingGrayImage;
            } else if (ROUND_CONNER == photoDefaultType) {
                option = mRoundGrayImage;
            } else if (DEFAULT_PHOTHO_SMALL == photoDefaultType) {
                option = mDefaultGrayOptionsSmall;
            } else if (DEFAULT_PHOTHO_SPICAL == photoDefaultType) {
                option = mDefaultGrayOptionsSpical;
            } else if (DEFAULT_PHOTHO_VISION == photoDefaultType) {
                option = mDefaultGrayOptionsVison;
            } else if (DEFAULT_PHOTHO_ARTICLE == photoDefaultType) {
                option = mDefaultGrayArticleOptions;
            }
        } else {
            option = mNormalOptions;
            if (DEFAULT_PHOTHO == photoDefaultType) {
                option = mDefaultOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == photoDefaultType) {
                option = mNoCacheOptions;
            } else if (CIRCLE_PHOTO == photoDefaultType) {
                option = mCircleOptions;
            } else if (NO_LOADING_IMAGE == photoDefaultType) {
                option = mNoLoadingImage;
            } else if (ROUND_CONNER == photoDefaultType) {
                option = mRoundImage;
            } else if (DEFAULT_PHOTHO_SMALL == photoDefaultType) {
                option = mDefaultOptionsSmall;
            } else if (DEFAULT_PHOTHO_SPICAL == photoDefaultType) {
                option = mDefaultOptionsSpical;
            } else if (DEFAULT_PHOTHO_VISION == photoDefaultType) {
                option = mDefaultOptionsVison;
            } else if (DEFAULT_PHOTHO_ARTICLE == photoDefaultType) {
                option = mDefaultArticleOptions;
            }
        }
        Glide.with(SoftApplication.softApplication).load(imagePath).apply(option).into(imageView);
    }


    private static void showImage(int photoDefaultType, String imagePath,
                                  ImageView imageView, RequestListener listener) {
        RequestOptions option;
        if (isGray) {
            option = mNormalGrayOptions;
            if (DEFAULT_PHOTHO == photoDefaultType) {
                option = mDefaultGrayOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == photoDefaultType) {
                option = mNoCacheGrayOptions;
            } else if (CIRCLE_PHOTO == photoDefaultType) {
                option = mCircleGrayOptions;
            } else if (NO_LOADING_IMAGE == photoDefaultType) {
                option = mNoLoadingGrayImage;
            }
        } else {
            option = mNormalOptions;
            if (DEFAULT_PHOTHO == photoDefaultType) {
                option = mDefaultOptions;
            } else if (NO_CACHEINMEMORY_PHOTO == photoDefaultType) {
                option = mNoCacheOptions;
            } else if (CIRCLE_PHOTO == photoDefaultType) {
                option = mCircleOptions;
            } else if (NO_LOADING_IMAGE == photoDefaultType) {
                option = mNoLoadingImage;
            }
        }
        Glide.with(SoftApplication.softApplication).asBitmap().load(imagePath).listener(listener).apply(option).into(imageView);
    }


    /**
     * 返回分享图的绝对URL(20190902  这里漏掉了!imagePath.contains("https:")  导致https的图片总是呼不起微信的分享
     */
    public static String getShareImgUrl(String imagePath) {
        String mPath = imagePath;
        if (!TextUtils.isEmpty(imagePath) && !imagePath.contains(imgBaseUrl) && !imagePath.contains("http:") && !imagePath.contains("https:")) {
            mPath = imgBaseUrl + imagePath;
        }
        return mPath;
    }

    //根据网络图片定义宽高
    public static void showSimpleTargetImage(final Context mContext, String imageUrl, int video_width, int video_height, final View view, final View jzVideoView, final ImageView imageView) {
        //20190225  王健王勇威岩一起-视频的宽写死，横视频一个数值 竖视频一个数值
        if (video_width != 0 && video_height != 0) {
            FrameLayout.LayoutParams lp;
            if (video_width > video_height) {   //横视频-和单图保持一致
                lp = new FrameLayout.LayoutParams(
                        ScreenUtil.dip2px(mContext, 219), getHeight(mContext, 219, video_width, video_height));//固定图片高度
            } else {
                lp = new FrameLayout.LayoutParams(
                        ScreenUtil.dip2px(mContext, 150), getHeight(mContext, 150, video_width, video_height));//固定图片高度
            }
            view.setLayoutParams(lp);
            jzVideoView.setLayoutParams(lp);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            if (imageUrl != null) {
                Glide.with(mContext).asBitmap().load(imageUrl).into(imageView);
            } else {
                Glide.with(mContext).asBitmap().load(R.mipmap.ic_video_rectangle).into(imageView);
            }
        } else {
            if (imageUrl != null) {
                //获取图片真正的宽高
                Glide.with(mContext).asBitmap().load(imageUrl).into(new SimpleTarget<Bitmap>() {
                    @Override
                    public void onResourceReady(@NonNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        int width = resource.getWidth();
                        int height = resource.getHeight();
                        FrameLayout.LayoutParams lp;
                        if (width > height) {   //横视频-和单图保持一致
                            lp = new FrameLayout.LayoutParams(
                                    ScreenUtil.dip2px(mContext, 219), getHeight(mContext, 219, width, height));//固定图片高度
                        } else {
                            lp = new FrameLayout.LayoutParams(
                                    ScreenUtil.dip2px(mContext, 150), getHeight(mContext, 150, width, height));//固定图片高度
                        }
                        view.setLayoutParams(lp);
                        jzVideoView.setLayoutParams(lp);
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        imageView.setImageBitmap(resource);
                    }
                });
            } else {
                FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                        ScreenUtil.dip2px(mContext, 219), ScreenUtil.dip2px(mContext, 100));//固定图片高度
                view.setLayoutParams(lp);
                jzVideoView.setLayoutParams(lp);
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                Glide.with(mContext).asBitmap().load(R.mipmap.ic_video_rectangle).into(imageView);
            }

        }
    }

    public static int getHeight(Context mContext, int width, int video_width, int video_height) {
        return (int) (ScreenUtil.dip2px(mContext, width) * (NumberUtils.div(video_height, video_width, 2)));
    }


    /**
     * 加载圆形图片
     */
    public static void loadRound(Context context, String url, ImageView iv) {
        RequestOptions options = new RequestOptions();

        if (isGray) {
            options = options
                    .placeholder(R.mipmap.defalut_avatar)
                    .error(R.mipmap.defalut_avatar)
                    .centerCrop()
                    .circleCrop()
                    .transform(new GreyPicTransform());
        } else {
            options = options
                    .placeholder(R.mipmap.defalut_avatar)
                    .error(R.mipmap.defalut_avatar)
                    .centerCrop()
                    .circleCrop();
        }
        if (!TextUtils.isEmpty(url)) {
            Glide.with(context)//
                    .load(url)//
                    .apply(options)//
                    .into(iv);
        } else {
            Glide.with(context)//
                    .load(R.mipmap.defalut_avatar)
                    .apply(options)//
                    .into(iv);
        }


    }

}
