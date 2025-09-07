package com.lcworld.haiwainet.framework.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.util.Log;

import com.lcworld.haiwainet.framework.application.SoftApplication;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;

public class ZipUtils {


    public static final int IMAGE_MAX_HEIGHT = 854;
    public static final int IMAGE_MAX_WIDTH = 480;


    public static final String file_path_zip = "/haike/zipfile";// 图片压缩目录

    public static String zipImage(String path) {
        File file = new File(path);
        /*if (file.length() / 1024 <= 20) {// 小于150kb不压缩
            Log.e("aa", "图片小于50kb，不压缩");
			return path;
		}*/
        Log.e("aa", "图片大于50kb，压缩");
        String zipPath;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            zipPath = SoftApplication.softApplication.getExternalFilesDir("") + file_path_zip;
        } else {
            zipPath = Environment.getExternalStorageDirectory().getPath() + file_path_zip;
        }

        File zipFile = new File(zipPath);
        if (!zipFile.exists()) {// 创建压缩文件存储目录
            zipFile.mkdirs();
        }
        String[] urls = new File(path).getName().split("\\.");// 原文件
        zipPath += "/" + Md5Util.getMD5(path) + "." + urls[urls.length - 1];// 压缩文件
        zipFile = new File(zipPath);
        if (!zipFile.exists()) {
            compressImage(getBitmap(path, 480, 800), zipPath);
        }
        return zipPath;
    }


    public static File zipSmallImage(File file) {
        Log.e("aa", "file.length()=" + file.length() / 1024);
        if (file.length() / 1024 <= 10) {// 小于150kb不压缩
            Log.e("aa", "图片小于50kb，不压缩");
            return file;
        }
        Log.e("aa", "图片大于50kb，压缩");
        String zipPath = Environment.getExternalStorageDirectory().getPath() + file_path_zip;
        File zipFile = new File(zipPath);
        if (!zipFile.exists()) {// 创建压缩文件存储目录
            zipFile.mkdirs();
        }
        String[] urls = file.getName().split("\\.");// 原文件
        zipPath += "/" + Md5Util.getMD5(file.getAbsolutePath()) + "." + urls[urls.length - 1];// 压缩文件
        zipFile = new File(zipPath);
        if (!zipFile.exists()) {
            compressImage(getBitmap(file.getAbsolutePath(), 480, 800), zipPath);
        }
        return zipFile;
    }

    public static ArrayList<String> zipImage(ArrayList<String> paths) {
        ArrayList<String> zipPaths = new ArrayList<String>();
        for (String path : paths) {
            zipPaths.add(zipImage(path));
        }
        return zipPaths;
    }

    public static Bitmap getBitmap(String path, int width, int height) {
        try {
            File file = new File(path);
            if (file.exists()) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(path, options);
                options.inJustDecodeBounds = false;
                int w = options.outWidth;
                int h = options.outHeight;
                int inSampleSize = 1;
                if (w > h && w > width) {
                    inSampleSize = (int) (options.outWidth / width);
                } else if (h > w && h > height) {
                    inSampleSize = (int) (options.outHeight / height);
                }
                if (inSampleSize <= 0) {
                    inSampleSize = 1;
                }
                options.inSampleSize = inSampleSize;
                return BitmapFactory.decodeFile(path, options);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 把图片压缩到150kb以下
     */
    public static void compressImage(Bitmap bitmap, String outPath) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, baos);
            int options = 100;
            while (baos.toByteArray().length / 1024 > 500) {
                baos.reset();
                bitmap.compress(Bitmap.CompressFormat.JPEG, options, baos);
                options -= 5;
            }
            File file = new File(outPath);
            if (!file.exists()) {
                file.createNewFile();
            }
            Log.e("aa", "file:" + file.length());
            bitmap.compress(Bitmap.CompressFormat.JPEG, options, new FileOutputStream(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 根据图片字节数组，对图片可能进行二次采样，不致于加载过大图片出现内存溢出
     *
     * @param bytes
     * @return
     */
    public static Bitmap getBitmapByBytes(byte[] bytes) {

        //对于图片的二次采样,主要得到图片的宽与高
        int width = 0;
        int height = 0;
        int sampleSize = 1;//默认缩放为1
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;//仅仅解码边缘区域
        //如果指定了inJustDecodeBounds，decodeByteArray将返回为空
        BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
        //得到宽与高
        height = options.outHeight;
        width = options.outWidth;
        //图片实际的宽与高，根据默认最大大小值，得到图片实际的缩放比例
        while ((height / sampleSize > IMAGE_MAX_HEIGHT)
                || (width / sampleSize > IMAGE_MAX_WIDTH)) {
            sampleSize *= 2;
        }

        //不再只加载图片实际边缘
        options.inJustDecodeBounds = false;
        //并且制定缩放比例
        options.inSampleSize = sampleSize;

        return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);

    }


    /**
     * @param image
     * @return 图像质量压缩
     */
    private static Bitmap compressImage(Bitmap image) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.JPEG, 100, baos);//质量压缩方法，这里100表示不压缩，把压缩后的数据存放到baos中
        int options = 100;
        while (baos.toByteArray().length / 1024 > 100) {//循环判断如果压缩后图片是否大于100kb,大于继续压缩
            baos.reset();//重置baos即清空baos
            image.compress(Bitmap.CompressFormat.JPEG, options, baos);//这里压缩options%，把压缩后的数据存放到baos中
            options -= 10;//每次都减少10
        }
        ByteArrayInputStream isBm = new ByteArrayInputStream(baos.toByteArray());//把压缩后的数据baos存放到ByteArrayInputStream中
        Bitmap bitmap = BitmapFactory.decodeStream(isBm, null, null);//把ByteArrayInputStream数据生成图片

        return bitmap;

    }


    /**
     * 图片按比例大小压缩（根据路径获取图片并压缩）
     *
     * @param srcPath
     * @return
     */
    public static Bitmap getimage(String srcPath) {

        BitmapFactory.Options newOpts = new BitmapFactory.Options();
        //开始读入图片，此时把options.inJustDecodeBounds 设回true了
        newOpts.inJustDecodeBounds = true;
        Bitmap bitmap = BitmapFactory.decodeFile(srcPath, newOpts);//此时返回bm为空
        newOpts.inJustDecodeBounds = false;
        int w = newOpts.outWidth;
        int h = newOpts.outHeight;
        //现在主流手机比较多是800*480分辨率，所以高和宽我们设置为
        float hh = 800f;//这里设置高度为800f
        float ww = 480f;//这里设置宽度为480f
        //缩放比。由于是固定比例缩放，只用高或者宽其中一个数据进行计算即可
        int be = 1;//be=1表示不缩放
        if (w > h && w > ww) {//如果宽度大的话根据宽度固定大小缩放
            be = (int) (newOpts.outWidth / ww);
        } else if (w < h && h > hh) {//如果高度高的话根据宽度固定大小缩放
            be = (int) (newOpts.outHeight / hh);
        }
        if (be <= 0) {
            be = 1;
        }
        newOpts.inSampleSize = be;//设置缩放比例
        //重新读入图片，注意此时已经把options.inJustDecodeBounds 设回false了
        bitmap = BitmapFactory.decodeFile(srcPath, newOpts);
        return compressImage(bitmap);//压缩好比例大小后再进行质量压缩

    }


    /**
     * 图片按比例大小压缩方法（根据Bitmap图片压缩）：
     *
     * @param image
     * @return
     */
    private Bitmap comp(Bitmap image) {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        image.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        if (baos.toByteArray().length / 1024 > 1024) {//判断如果图片大于1M,进行压缩避免在生成图片（BitmapFactory.decodeStream）时溢出
            baos.reset();//重置baos即清空baos
            image.compress(Bitmap.CompressFormat.JPEG, 50, baos);//这里压缩50%，把压缩后的数据存放到baos中
        }

        ByteArrayInputStream isBm = new ByteArrayInputStream(baos.toByteArray());
        BitmapFactory.Options newOpts = new BitmapFactory.Options();
        //开始读入图片，此时把options.inJustDecodeBounds 设回true了
        newOpts.inJustDecodeBounds = true;
        Bitmap bitmap = BitmapFactory.decodeStream(isBm, null, newOpts);
        newOpts.inJustDecodeBounds = false;
        int w = newOpts.outWidth;
        int h = newOpts.outHeight;
        //现在主流手机比较多是800*480分辨率，所以高和宽我们设置为
        float hh = 800f;//这里设置高度为800f
        float ww = 480f;//这里设置宽度为480f
        //缩放比。由于是固定比例缩放，只用高或者宽其中一个数据进行计算即可
        int be = 1;//be=1表示不缩放
        if (w > h && w > ww) {//如果宽度大的话根据宽度固定大小缩放
            be = (int) (newOpts.outWidth / ww);
        } else if (w < h && h > hh) {//如果高度高的话根据宽度固定大小缩放
            be = (int) (newOpts.outHeight / hh);
        }

        if (be <= 0) {
            be = 1;
        }
        newOpts.inSampleSize = be;//设置缩放比例
        //重新读入图片，注意此时已经把options.inJustDecodeBounds 设回false了
        isBm = new ByteArrayInputStream(baos.toByteArray());
        bitmap = BitmapFactory.decodeStream(isBm, null, newOpts);
        return compressImage(bitmap);//压缩好比例大小后再进行质量压缩

    }

}
