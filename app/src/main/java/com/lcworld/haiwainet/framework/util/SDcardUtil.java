package com.lcworld.haiwainet.framework.util;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;

import androidx.core.content.FileProvider;

import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.luck.picture.lib.tools.PictureFileUtils;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class SDcardUtil {
    public static String SDCardRoot = Environment.getExternalStorageDirectory() + File.separator + "DCIM"
            + File.separator + "Camera" + File.separator;
    public static String APP_NAME = "haiwaiwang";

    /**
     * 判断是否插入SD卡，SD卡是否可用
     *
     * @return
     */
    public static boolean isHasSdcard() {
        String status = Environment.getExternalStorageState();
        return status.equals(Environment.MEDIA_MOUNTED) && Environment.getExternalStorageDirectory().canWrite();
    }

    /**
     * 文件目录：如sensecp/pic
     *
     * @param fileDir
     * @return
     */
    public static String getSDPath(String fileDir) {
        File sdcardDir = Environment.getExternalStorageDirectory();
        String path = sdcardDir.getParent() + "/" + sdcardDir.getName();
        final String fileDirectory = path + "/" + fileDir;
        return fileDirectory;
    }

    /**
     * 保存图片到SD卡�?
     *
     * @param bitmap
     * @param fileDir  如：sensecp/pic
     * @param fileName 如：123.png
     */
    public static void saveBitmapToSDCard(final Bitmap bitmap, final String fileDir, final String fileName, final CompressFormat format) {
        /**
         * �?���?��异步线程去保存图�?
         */
        new Thread() {

            @Override
            public void run() {
                super.run();

                //如果没有SD卡就不去保存图片
                if (!isHasSdcard()) {
                    return;
                }
                //如果有SD卡就将图片保存在SD卡里�?
                String fileDirectory = getSDPath(fileDir);
                FileOutputStream fos = null;
                try {
                    //创建图片的目�?
                    File dir = new File(fileDirectory);
                    if (!dir.exists()) {
                        dir.mkdirs();
                    }
                    //创建图片的文�?
                    File file = new File(fileDirectory, fileName);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.createNewFile();
                    fos = new FileOutputStream(file);
                    bitmap.compress(format, 100, fos);
                } catch (Exception e) {
                    e.printStackTrace();
                } finally {
                    if (fos != null) {
                        try {
                            fos.flush();
                            fos.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }.start();
    }

    /**
     * 判断SD卡上的文件是否存�?
     *
     * @param fileDir  文件目录 如：sensecp/pic
     * @param fileName 文件�?如：123.png
     * @return
     */
    public static boolean isFileOnSDCard(String fileDir, String fileName) {
        /**
         * 如果连SD卡都没有就别提还存文件了
         */
        if (!isHasSdcard()) {
            return false;
        }

        String fileDirectory = getSDPath(fileDir);
        //创建图片的文�?
        File file = new File(fileDirectory, fileName);
        return file.exists();
    }

    /**
     * 根据Uri获取真实的文件路径
     *
     * @param context
     * @param uri
     * @return
     */
    public static String getFilePathFromUri(Context context, Uri uri) {
        if (uri == null) {
            return null;
        }

        ContentResolver resolver = context.getContentResolver();
        FileInputStream input = null;
        FileOutputStream output = null;
        try {
            ParcelFileDescriptor pfd = resolver.openFileDescriptor(uri, "r");
            if (pfd == null) {
                return null;
            }
            FileDescriptor fd = pfd.getFileDescriptor();
            input = new FileInputStream(fd);


            File outputDir = context.getCacheDir();
            File outputFile = File.createTempFile("image", "tmp", outputDir);
            String tempFilename = outputFile.getAbsolutePath();
            output = new FileOutputStream(tempFilename);

            int read;
            byte[] bytes = new byte[4096];
            while ((read = input.read(bytes)) != -1) {
                output.write(bytes, 0, read);
            }

            return new File(tempFilename).getAbsolutePath();
        } catch (Exception ignored) {

            ignored.getStackTrace();
        } finally {
            try {
                if (input != null) {
                    input.close();
                }
                if (output != null) {
                    output.close();
                }
            } catch (Throwable t) {
                // Do nothing
            }
        }
        return null;
    }

    /**
     * 获得文章图片保存路径
     */
    public static String getPictureDir() {
        String imageCacheUrl = SDCardRoot + APP_NAME + File.separator;
        File file = new File(imageCacheUrl);
        if (!file.exists()) {
            file.mkdirs();  //如果不存在则创建
        }
        return imageCacheUrl;
    }
    /**
     * 保存路径
     */
    public static String getPictureDir(Context mContext) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            SDCardRoot = mContext.getExternalFilesDir("") + File.separator + "HaikeNewsLog" + File.separator;
        } else {
            SDCardRoot = Environment.getExternalStorageDirectory() + File.separator + "HaikeNewsLog"
                    + File.separator;
        }
        String imageCacheUrl = SDCardRoot + APP_NAME + File.separator;
        File file = new File(imageCacheUrl);
        if (!file.exists()) {
            file.mkdirs();  //如果不存在则创建
        }
        return imageCacheUrl;
    }
    /**
     * 图片保存到SD卡
     *
     * @param bitmap
     * @return
     */
    public static String saveToSdCard(Bitmap bitmap) {
        String imageUrl = getPictureDir() + System.currentTimeMillis() + ".jpg";
        File file = new File(imageUrl);
        try {
            FileOutputStream out = new FileOutputStream(file);
            if (bitmap.compress(Bitmap.CompressFormat.JPEG, 90, out)) {
                out.flush();
                out.close();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file.getAbsolutePath();
    }

    /**
     * 删除文件
     **/
    public static boolean deleteFile(String filePath) {
        File file = new File(filePath);
        boolean isOk = false;
        if (file.isFile() && file.exists()) {
            isOk = file.delete(); // 删除文件
        }
        return isOk;
    }

    /**
     *增加android10以上手机的存储方式
     * @param mContext
     * @param imageUrl
     */

    public static void url2bitmap(final Activity mContext, final String imageUrl, String type) {
        if (mContext == null) {
            return;
        }

        if (TextUtils.isEmpty(imageUrl)) {
            return;
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            SDCardRoot = mContext.getExternalFilesDir("") + File.separator + "Media" + File.separator;
        } else {
            SDCardRoot = Environment.getExternalStorageDirectory() + File.separator + "DCIM"
                    + File.separator + "Camera" + File.separator;
        }
        String savePath = getPictureDir();
        new Thread(new Runnable() {
            @Override
            public void run() {
                // TODO Auto-generated method stub
                File file = new File(savePath);
                if (!file.exists()) {
                    file.mkdir();
                }
                String saveFileName;
                String imgeType="jpg";
                if (!TextUtils.isEmpty(type) && type.contains(".gif")) {
                    saveFileName = System.currentTimeMillis() + ".gif"; // 完整路径名
                    imgeType="gif";
                } else {
                    saveFileName = System.currentTimeMillis() + ".jpg"; // 完整路径名
                    imgeType="jpg";
                }
                final File imageFile = new File(file, saveFileName);
                try {
                    URL url = new URL(imageUrl);
                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.connect();
                    int length = conn.getContentLength();
                    InputStream is = conn.getInputStream();
                    FileOutputStream fos = new FileOutputStream(imageFile);
                    int count = 0;
                    byte[] buf = new byte[1024];
                    do {
                        int numread = is.read(buf);
                        count += numread;
                        if (numread <= 0) {
                            // 下载完成
                            String finalImgeType = imgeType;
                            mContext.runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    ToastUtil.showShort("图片已保存至相册");
                                    //保存图片后发送广播通知更新数据库
                                    Uri uriForFile = FileProvider.getUriForFile(mContext, "com.lcworld.haiwainet.fileProvider", imageFile);
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                                        PictureFileUtils.saveImgToMediaStore(mContext, imageFile.getAbsolutePath(), finalImgeType);
                                    }else {
                                        if ("gif".equals(finalImgeType)) {
                                            MediaScannerConnection.scanFile(mContext,
                                                    new String[]{imageFile.getAbsolutePath()}, new String[]{"image/gif"}, null);
                                        } else {
                                            MediaScannerConnection.scanFile(mContext,
                                                    new String[]{imageFile.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
                                        }

                                    }

                                    mContext.sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, uriForFile));
                                }
                            });
                            break;
                        }
                        fos.write(buf, 0, numread);
                    } while (true);
                    fos.close();
                    is.close();
                } catch (Exception e) {
                    mContext.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            ToastUtil.showShort("保存失败");
                        }
                    });
                    e.printStackTrace();
                }
            }
        }).start();
    }

}
