package com.lcworld.haiwainet.framework.util;

import android.os.Environment;

import java.io.File;

public class CacheConfig {
	static final String APP_CACHE_DIR = "com.kaike.newclient/images";
	static final String SD_CACHE_DIR = "hk/images";
	static final String TH_CACHE_DIR = "海客";
	/**
	 * 缓存目录
	 */
	static final String APP_IMAGE_CACHE_DIR = "/data"
			+ Environment.getDataDirectory().getAbsolutePath() + "/"
			+ APP_CACHE_DIR + "/cache";
	/**
	 * 发帖相关的图片目录
	 */
	static final String APP_IMAGE_RELEASE_CACHE_DIR = "/data"
			+ Environment.getDataDirectory().getAbsolutePath() + "/"
			+ APP_CACHE_DIR + "/release";
	public static final String SDCARD_IMAGE_PATH = SD_CACHE_DIR + "/cache";
	public static final String SDCARD_RELEASE_IMAGE_PATH = SD_CACHE_DIR
			+ "/release";
	//读报下载图片路径
	public static final String SDCARD_CATAGORY_IMG_PATH=SD_CACHE_DIR+"/catagory";

	public static boolean isSDCardAvailable() {
		return Environment.getExternalStorageState().equals(
				Environment.MEDIA_MOUNTED);
	}

	public static String getMzjCachePath() {
		File appCacheDir = null;
		if (isSDCardAvailable()) {
			appCacheDir = new File(Environment.getExternalStorageDirectory(),
					TH_CACHE_DIR);
		}
		if (appCacheDir == null) {
			appCacheDir = new File(APP_IMAGE_CACHE_DIR);
		}
		if (!appCacheDir.exists()) {
            appCacheDir.mkdirs();
        }
		return appCacheDir.getAbsolutePath();
	}
	public static String getImageCachePath() {
		File appCacheDir = null;
		if (isSDCardAvailable()) {
			appCacheDir = new File(Environment.getExternalStorageDirectory(),
					SDCARD_IMAGE_PATH);
		}
		if (appCacheDir == null) {
			appCacheDir = new File(APP_IMAGE_CACHE_DIR);
		}
		if (!appCacheDir.exists()) {
            appCacheDir.mkdirs();
        }
		return appCacheDir.getAbsolutePath();
	}

	public static String getCachePath() {
		File appCacheDir = null;
		if (isSDCardAvailable()) {
			appCacheDir = new File(Environment.getExternalStorageDirectory(),
					SD_CACHE_DIR);
		}
		if (appCacheDir == null) {
			appCacheDir = new File(APP_CACHE_DIR);
		}
		if (!appCacheDir.exists()) {
            appCacheDir.mkdirs();
        }
		return appCacheDir.getAbsolutePath();
	}

	/**
	 * 发帖时候的图片缓存
	 * 
	 * @return
	 */
	public static String getReleaseImageCachePath() {
		File appCacheDir = null;
		if (isSDCardAvailable()) {
			appCacheDir = new File(Environment.getExternalStorageDirectory(),
					SDCARD_RELEASE_IMAGE_PATH);
		}
		if (appCacheDir == null) {
			appCacheDir = new File(APP_IMAGE_RELEASE_CACHE_DIR);
		}
		if (!appCacheDir.exists()) {
            appCacheDir.mkdirs();
        }
		return appCacheDir.getAbsolutePath();
	}
	/**
	 * 读报图片缓存目录
	 * @return
	 * @author David
	 * 2016-11-8
	 */
	public static String getCatagoryImagePath(){
		File appCacheDir = null;
		if (isSDCardAvailable()) {
			appCacheDir = new File(Environment.getExternalStorageDirectory(),
					SDCARD_CATAGORY_IMG_PATH);
		}
	
		if (!appCacheDir.exists()) {
            appCacheDir.mkdirs();
        }
		return appCacheDir.getAbsolutePath();
	}



}
