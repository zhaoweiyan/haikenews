package com.lcworld.haiwainet.framework.util;

import android.graphics.Bitmap;

import com.lcworld.haiwainet.R;
import com.nostra13.universalimageloader.core.DisplayImageOptions;
import com.nostra13.universalimageloader.core.assist.ImageScaleType;

public class ImageLoadUtils {

	//图片的前缀
	//public static String imgBaseUrl="http://47.94.167.149/";
	public static String imgBaseUrl="http://api.haiwainet.cn/api-file/";

	public static int DEFAULT_PHOTHO = 1;
	public static int NO_CACHEINMEMORY_PHOTO = 2;
	public static int CIRCLE_PHOTO = 3;
	public static int NO_LOADING_IMAGE= 4;

	private static DisplayImageOptions mNormalOptions = new DisplayImageOptions.Builder()
			.showImageOnLoading(R.mipmap.ic_video_rectangle)
			.showImageForEmptyUri(R.mipmap.ic_video_rectangle)
			.showImageOnFail(R.mipmap.ic_video_rectangle)
			.imageScaleType(ImageScaleType.EXACTLY)
			.cacheInMemory(true)//让图片进行内存缓存
			.cacheOnDisk(true)//让图片进行sdcard缓存
			.bitmapConfig(Bitmap.Config.RGB_565).build();

	private static DisplayImageOptions mCircleOptions = new DisplayImageOptions.Builder()
			.showImageOnLoading(R.mipmap.defalut_avatar)
			.showImageForEmptyUri(R.mipmap.defalut_avatar)
			.showImageOnFail(R.mipmap.defalut_avatar)
			/*.displayer(new RoundedBitmapDisplayer(20))*/
			.cacheInMemory(true)//让图片进行内存缓存
			.cacheOnDisk(true)//让图片进行sdcard缓存
			.imageScaleType(ImageScaleType.EXACTLY).cacheInMemory(true)
			.bitmapConfig(Bitmap.Config.RGB_565).build();

	private static DisplayImageOptions mNoCacheOptions = new DisplayImageOptions.Builder()
			.showImageOnLoading(R.drawable.ic_photo_normal)
			.showImageForEmptyUri(R.drawable.ic_photo_normal)
			.showImageOnFail(R.drawable.ic_photo_normal)
			.imageScaleType(ImageScaleType.EXACTLY).cacheInMemory(false)
			.cacheInMemory(true)//让图片进行内存缓存
			.cacheOnDisk(true)//让图片进行sdcard缓存
			.bitmapConfig(Bitmap.Config.RGB_565).build();

	private static DisplayImageOptions mDefaultOptions = new DisplayImageOptions.Builder()
			.showImageOnLoading(R.mipmap.ic_video_rectangle)
			.showImageForEmptyUri(R.mipmap.ic_video_rectangle)
			.showImageOnFail(R.mipmap.ic_video_rectangle)
			.imageScaleType(ImageScaleType.EXACTLY).cacheInMemory(true)
			.cacheInMemory(true)//让图片进行内存缓存
			.cacheOnDisk(true)//让图片进行sdcard缓存
			.bitmapConfig(Bitmap.Config.RGB_565).build();

	private static DisplayImageOptions mNoLoadingImage= new DisplayImageOptions.Builder()
			.showImageOnFail(R.drawable.ic_photo_normal)
			.imageScaleType(ImageScaleType.EXACTLY).cacheInMemory(false)
			.cacheInMemory(true)//让图片进行内存缓存
			.cacheOnDisk(true)//让图片进行sdcard缓存
			.bitmapConfig(Bitmap.Config.RGB_565).build();

//	private static void showImage(String imagePath, ImageView imageView) {
//		showImage(DEFAULT_PHOTHO, imagePath, imageView);
//	}
//
//	private static void showNoCacheImage(String imagePath, ImageView imageView) {
//        ImageLoader.getInstance().clearDiskCache();
//        ImageLoader.getInstance().clearMemoryCache();
//		showImage(NO_CACHEINMEMORY_PHOTO, imagePath, imageView);
//	}
//
//	public static void showCircleImage(Context context, String imagePath, ImageView imageView) {
//		String mPath=imgBaseUrl+imagePath;
//		//进行业务处理
//		if(Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())){
//			if(AppUtils.isNetworkTypeWifi(context)){
//				showImage(CIRCLE_PHOTO, mPath, imageView);
//			}else{
//				showImage(CIRCLE_PHOTO, null, imageView);
//			}
//		}else{
//			showImage(CIRCLE_PHOTO, mPath, imageView);
//		}
//	}
//
//	private static void showReleaseImage(String imagePath, ImageView imageView){
//		showImage(NO_LOADING_IMAGE, imagePath, imageView);
//	}
//
//	/**
//	 * 显示imagePath是全拼的图
//	 */
//	public static void showImage(Context context, String imagePath, ImageView imageView) {
//		//进行业务处理
//		if(Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())){
//			if(AppUtils.isNetworkTypeWifi(context)){
//				showImage(DEFAULT_PHOTHO, imagePath, imageView);
//			}else{
//				showImage(DEFAULT_PHOTHO, null, imageView);
//			}
//		}else{
//			showImage(DEFAULT_PHOTHO, imagePath, imageView);
//		}
//	}
//
//	/**
//	 * 显示imagePath不是全拼，需要加上前缀的图
//	 */
//	public static void showHkImage(Context context, String imagePath, ImageView imageView) {
//		String mPath=imgBaseUrl+imagePath;
//		//进行业务处理
//		if(Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())){
//			if(AppUtils.isNetworkTypeWifi(context)){
//				showImage(DEFAULT_PHOTHO, mPath, imageView);
//			}else{
//				showImage(DEFAULT_PHOTHO, null, imageView);
//			}
//		}else{
//			showImage(DEFAULT_PHOTHO, mPath, imageView);
//		}
//	}
//
//	/**
//	 * 显示imagePath不是全拼，需要加上前缀的图，圆形图片
//	 */
//	public static void showHkCircleImage(Context context, String imagePath, ImageView imageView,ImageLoadingListener listener) {
//		String mPath=imgBaseUrl+imagePath;
//		//进行业务处理
//		if(Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())){
//			if(AppUtils.isNetworkTypeWifi(context)){
//				showImage(CIRCLE_PHOTO, mPath, imageView,listener);
//			}else{
//				showImage(CIRCLE_PHOTO, null, imageView,listener);
//			}
//		}else{
//			showImage(CIRCLE_PHOTO, mPath, imageView,listener);
//		}
//	}
//
//	/**
//	 * 显示imagePath不是全拼，需要加上前缀的图，圆形图片
//	 */
//	public static void showHkCircleImage(Context context, String imagePath, ImageView imageView) {
//		String mPath=imgBaseUrl+imagePath;
//		//进行业务处理
//		if(Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())){
//			if(AppUtils.isNetworkTypeWifi(context)){
//				showImage(CIRCLE_PHOTO, mPath, imageView);
//			}else{
//				showImage(CIRCLE_PHOTO, null, imageView);
//			}
//		}else{
//			showImage(CIRCLE_PHOTO, mPath, imageView);
//		}
//	}
//
//
//	/**
//	 * 显示imagePath不是全拼，需要加上前缀的图
//	 */
//	public static void showHkImage(Context context, String imagePath, ImageView imageView,ImageLoadingListener listener) {
//		String mPath=imgBaseUrl+imagePath;
//		//进行业务处理
//		if(Constants.MODE_WIFI_ON.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getWifiMode())){
//			if(AppUtils.isNetworkTypeWifi(context)){
//				showImage(DEFAULT_PHOTHO, mPath, imageView,listener);
//			}else{
//				showImage(DEFAULT_PHOTHO, null, imageView,listener);
//			}
//		}else{
//			showImage(DEFAULT_PHOTHO, mPath, imageView,listener);
//		}
//	}
//
//	//显示sd卡图片
//	public static void showSdImage(String imagePath, ImageView imageView) {
//		ImageLoader.getInstance().displayImage("file:///"+imagePath, imageView, mNormalOptions);
//	}
//
//	private static void showImage(int photoDefaultType, String imagePath,
//			ImageView imageView) {
//		DisplayImageOptions option = mNormalOptions;
//		if (DEFAULT_PHOTHO == photoDefaultType) {
//			option = mDefaultOptions;
//		} else if (NO_CACHEINMEMORY_PHOTO == photoDefaultType) {
//			option = mNoCacheOptions;
//		} else if (CIRCLE_PHOTO == photoDefaultType) {
//			option = mCircleOptions;
//		}
//		else if(NO_LOADING_IMAGE==photoDefaultType){
//			option = mNoLoadingImage;
//		}
//		ImageLoader.getInstance().displayImage(imagePath, imageView, option,
//				new ImageLoadingListener() {
//
//					@Override
//					public void onLoadingStarted(String imageUri, View view) {
//					}
//
//					@Override
//					public void onLoadingFailed(String imageUri, View view,
//							FailReason failReason) {
//					}
//
//					@Override
//					public void onLoadingComplete(String imageUri, View view,
//							Bitmap loadedImage) {
//					}
//
//					@Override
//					public void onLoadingCancelled(String imageUri, View view) {
//					}
//				});
//	}
//
//	private static void showImage(int photoDefaultType, String imagePath,
//								  ImageView imageView,ImageLoadingListener listener) {
//		DisplayImageOptions option = mNormalOptions;
//		if (DEFAULT_PHOTHO == photoDefaultType) {
//			option = mDefaultOptions;
//		} else if (NO_CACHEINMEMORY_PHOTO == photoDefaultType) {
//			option = mNoCacheOptions;
//		} else if (CIRCLE_PHOTO == photoDefaultType) {
//			option = mCircleOptions;
//		}
//		else if(NO_LOADING_IMAGE==photoDefaultType){
//			option = mNoLoadingImage;
//		}
//		ImageLoader.getInstance().displayImage(imagePath, imageView, option,
//				listener);
//	}
}
