package com.lcworld.haiwainet.ui.main.activity;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.ToastUtils;
import com.aliyun.svideo.editor.R;
import com.aliyun.svideo.editor.publish.ALIConstants;
import com.aliyun.svideo.editor.publish.PublishActivity;
import com.aliyun.svideosdk.common.AliyunIThumbnailFetcher;
import com.aliyun.svideosdk.common.impl.AliyunThumbnailFetcherFactory;
import com.aliyun.svideosdk.common.struct.common.VideoDisplayMode;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

/**
 * Created by macpro on 2017/11/7.
 */

public class CoverEditActivity extends Activity implements View.OnClickListener {
    public static final int CROP_IMAGE_REQUEST_CODE = 2112;
    public static final String KEY_PARAM_VIDEO = "vidseo_path";
    public static final String KEY_PARAM_RESULT = "thumbnail";
    private TextView mTvLeft, mTvRight;
    private ImageView mCoverImage;
    private TextView mTitle;
    private View mSlider;
    private LinearLayout mThumbnailList;

    private String mVideoPath;
    private AliyunIThumbnailFetcher mThumbnailFetcher;
    private AliyunIThumbnailFetcher mCoverFetcher;
    private Bitmap bitMap3;
    private File unCropFile;
    private String filePath;
    private Uri imageUri;
    private int mVideoSource;
    private int mVideoWidth, mVideoHeight;
    public static final String[] PERMISSION_IMAGE_CAMERA_33 = {
            Manifest.permission.CAMERA,
            Manifest.permission.READ_MEDIA_IMAGES
    };

    public static final String[] PERMISSION_STORAGE_33 = {
            Manifest.permission.READ_MEDIA_IMAGES,
            Manifest.permission.READ_MEDIA_VIDEO,
            Manifest.permission.READ_MEDIA_AUDIO
    };
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.alivc_editor_activity_cover_edit);
        filePath = Environment.getExternalStorageDirectory() + "/haike/" + getPackageName();
        imageUri = Uri.parse("file://" + filePath + "/temp" + System.currentTimeMillis() + ".jpeg");
        mVideoSource = getIntent().getIntExtra(ALIConstants.VIDEO_RECORD_TYPE, ALIConstants.VIDEO_RECORD_TYPE_EDIT);

        mVideoWidth = getIntent().getIntExtra(com.aliyun.svideo.editor.publish.PublishActivity.KEY_PARAM_VIDEO_WIDTH, 360);
        mVideoHeight = getIntent().getIntExtra(PublishActivity.KEY_PARAM_VIDEO_HEIGHT, 640);


        initView();
        mVideoPath = getIntent().getStringExtra(KEY_PARAM_VIDEO);
        mThumbnailFetcher = AliyunThumbnailFetcherFactory.createThumbnailFetcher();
        mCoverFetcher = AliyunThumbnailFetcherFactory.createThumbnailFetcher();
        mThumbnailFetcher.addVideoSource(mVideoPath, 0, Integer.MAX_VALUE, 0);
        mCoverFetcher.addVideoSource(mVideoPath, 0, Integer.MAX_VALUE, 0);
        mThumbnailList.post(mInitThumbnails);
        mCoverImage.post(new Runnable() {
            @Override
            public void run() {
                initCoverParameters();
                mCoverFetcher.requestThumbnailImage(new long[]{0}, mThumbnailCallback);
            }
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mThumbnailFetcher.release();
        mCoverFetcher.release();
    }

    private void initView() {
        mTvLeft = (TextView) findViewById(R.id.tv_left);
        mTvRight = (TextView) findViewById(R.id.tv_right);
        mTitle = (TextView) findViewById(R.id.tv_center);

        mTvLeft.setVisibility(View.VISIBLE);
        mTvRight.setVisibility(View.VISIBLE);
        mTitle.setVisibility(View.VISIBLE);

        mTitle.setText("选择封面");
        mTvLeft.setText("取消");
        mTvRight.setText("完成");
        mTvLeft.setOnClickListener(this);
        mTvRight.setOnClickListener(this);

        mSlider = findViewById(R.id.indiator);
        mSlider.setOnTouchListener(mSliderListener);
        mCoverImage = (ImageView) findViewById(R.id.cover_image);
        mThumbnailList = (LinearLayout) findViewById(R.id.cover_thumbnail_list);
        mThumbnailList.setOnTouchListener(mClickListener);
    }
    public String[] getPermissions() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.TIRAMISU) {
            return  PermissionUtils.PERMISSION_STORAGE;
        }
        return PermissionUtils.PERMISSION_STORAGE_33;
    }
    @Override
    public void onClick(View v) {
        if (v == mTvLeft) {
            onBackPressed();
        } else if (v == mTvRight) {
            if (PermissionUtils.checkPermissionsGroup(this,getPermissions())) {
                Bitmap sbmp = (Bitmap) mCoverImage.getTag();
                if (sbmp != null) {
                    String path = getExternalFilesDir(null) + "thumbnail.jpeg";
                    try {
                        sbmp.compress(Bitmap.CompressFormat.JPEG, 100,
                                new FileOutputStream(path));
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    createThumbFile(bitMap3 == null ? null : bitMap3, sbmp);
                }
            } else {
                ToastUtils.show(this, "获取拍摄和存储权限被拒绝,请到设置里去开启");
            }
        }
    }

    private final View.OnTouchListener mClickListener = new View.OnTouchListener() {
        @Override
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int offset = mSlider.getLeft() - mSlider.getPaddingLeft();
            int vw = mSlider.getWidth() - mSlider.getPaddingRight() - mSlider.getPaddingLeft();
            int endOffset = mSlider.getLeft() + mThumbnailList.getWidth() - vw - mSlider.getPaddingLeft();
            if (motionEvent.getAction() == MotionEvent.ACTION_UP) {
                float x = motionEvent.getX();
                float px = x + mSlider.getLeft() - mSlider.getPaddingLeft();
                if (px >= endOffset) {
                    px = endOffset;
                }
                if (px <= offset) {
                    px = offset;
                }
                long time = (long) (mCoverFetcher.getTotalDuration() * px / mThumbnailList.getWidth());
                fetcheThumbnail(time);

                mSlider.setX(px);
            }
            return true;
        }
    };

    private final View.OnTouchListener mSliderListener = new View.OnTouchListener() {

        private float lastX;
        private float dx;

        @Override
        public boolean onTouch(View v, MotionEvent event) {
            int action = event.getAction();
            int offset = v.getLeft() - v.getPaddingLeft();
            int vw = v.getWidth() - v.getPaddingRight() - v.getPaddingLeft();
            int endOffset = v.getLeft() + mThumbnailList.getWidth() - vw - v.getPaddingLeft();
            long time = 0;
            switch (action) {
                case MotionEvent.ACTION_DOWN:
                    lastX = event.getRawX();
                    dx = lastX - v.getX();
                    break;
                case MotionEvent.ACTION_MOVE:
                    //                    float distance = event.getX() - lastX;
                    lastX = event.getRawX();
                    float nx = lastX - dx;
                    if (nx >= endOffset) {
                        nx = endOffset;
                    }
                    if (nx <= offset) {
                        nx = offset;
                    }

                    v.setX(nx);
                    time = (long) (mCoverFetcher.getTotalDuration() * (nx - offset) / mThumbnailList.getWidth());
                    fetcheThumbnail(time);
                    break;
                case MotionEvent.ACTION_CANCEL:
                case MotionEvent.ACTION_UP:
                    float x = v.getX() - offset;
                    time = (long) (mCoverFetcher.getTotalDuration() * x / mThumbnailList.getWidth());
                    fetcheThumbnail(time);
                    break;
                default:
                    break;
            }
            return true;
        }
    };

    private volatile int mFetchingThumbnailCount;

    private void fetcheThumbnail(long time) {
        if (time >= mCoverFetcher.getTotalDuration()) {
            time = mCoverFetcher.getTotalDuration() - 500;
        }
        synchronized (CoverEditActivity.this) {
            Log.d("FETCHER", "fetcher time : " + time + "  count : " + mFetchingThumbnailCount
                    + " duration ：" + mCoverFetcher.getTotalDuration());
            if (mFetchingThumbnailCount > 2) {
                return;
            }
            mFetchingThumbnailCount++;
        }
        mCoverFetcher.requestThumbnailImage(new long[]{time}, mThumbnailCallback);
    }

    private final Runnable mInitThumbnails = new Runnable() {
        @Override
        public void run() {
            mSlider.setX(mSlider.getX() - mSlider.getPaddingLeft());
            initThumbnails();
        }
    };

    private void initThumbnails() {
        int width = mThumbnailList.getWidth();
        int itemWidth = width / 8;
        mThumbnailFetcher.setParameters(itemWidth, itemWidth,
                AliyunIThumbnailFetcher.CropMode.Mediate, VideoDisplayMode.FILL, 8);
        long duration = mThumbnailFetcher.getTotalDuration();
        long itemTime = duration / 8;
        //        long[] times = new long[8];
        for (int i = 0; i < 8; i++) {
            //            times[i] = itemTime * i;
            long time = itemTime * i;
            mThumbnailFetcher.requestThumbnailImage(new long[]{time},
                    new AliyunIThumbnailFetcher.OnThumbnailCompletion() {

                        @Override
                        public void onThumbnailReady(Bitmap frameBitmap, long l, int i) {
                            initThumbnails(frameBitmap);
                        }

                        @Override
                        public void onError(int errorCode) {

                        }
                    });
        }

        //        mThumbnailFetcher.requestThumbnailImage(times,
        //                new AliyunIThumbnailFetcher.OnThumbnailCompletion() {
        //                    private int count;
        //                    List<Bitmap> thumbnails = new ArrayList<>();
        //                    @Override
        //                    public void onThumbnailReady(ShareableBitmap frameBitmap, long time) {
        //                        count++;
        //                        thumbnails.add(frameBitmap.getData());
        //                        if(count == 8){
        //                            initThumbnails(thumbnails);
        //                        }
        //                    }
        //
        //                    @Override
        //                    public void onError(int errorCode) {
        //                        count++;
        //                        if(count == 8){
        //                            initThumbnails(thumbnails);
        //                        }
        //                    }
        //                });
    }

    private void initThumbnails(Bitmap thumbnail) {
        ImageView image = new ImageView(this);
        image.setScaleType(ImageView.ScaleType.FIT_XY);
        image.setImageBitmap(thumbnail);
        mThumbnailList.addView(image);
        if (mThumbnailList.getChildCount() == 3) {
            bitMap3 = thumbnail;
        }
    }

    private void initCoverParameters() {
        MediaMetadataRetriever mmr = new MediaMetadataRetriever();
        try {
            //友盟上有个异常，IllegalArgumentException 参数异常，找不到错误来源，先抓一下，防止闪退
            mmr.setDataSource(mVideoPath);
        }catch (Exception e){
            e.printStackTrace();
        }

        String sw = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_WIDTH);
        String sh = mmr.extractMetadata(MediaMetadataRetriever.METADATA_KEY_VIDEO_HEIGHT);
        int w = Integer.parseInt(sw);
        int h = Integer.parseInt(sh);
        int maxWidth = getResources().getDisplayMetrics().widthPixels;
        float scale = (float) h / w;
        h = (int) (maxWidth * scale);
        int maxHeight = mCoverImage.getHeight();
        if (h > maxHeight) {
            h = maxHeight;
            w = (int) (maxHeight / scale);
        } else {
            w = maxWidth;
        }

        mCoverFetcher.setParameters(w, h, AliyunIThumbnailFetcher.CropMode.Mediate, VideoDisplayMode.FILL, 2);
    }

    private final AliyunIThumbnailFetcher.OnThumbnailCompletion mThumbnailCallback = new AliyunIThumbnailFetcher.OnThumbnailCompletion() {

        @Override
        public void onThumbnailReady(Bitmap frameBitmap, long l, int i) {
            synchronized (CoverEditActivity.this) {

                mFetchingThumbnailCount--;
                if (mFetchingThumbnailCount < 0) {
                    mFetchingThumbnailCount = 0;
                }
            }
            if (!frameBitmap.isRecycled()) {
                Log.e("frameBitmap", "isRecycled");

                mCoverImage.setImageBitmap(frameBitmap);
                Bitmap sbmp = (Bitmap) mCoverImage.getTag();
                if (sbmp != null && sbmp != frameBitmap) {
                    sbmp.recycle();
                }
                mCoverImage.setTag(frameBitmap);
            }

        }

        @Override
        public void onError(int errorCode) {
            synchronized (CoverEditActivity.this) {

                mFetchingThumbnailCount--;
                if (mFetchingThumbnailCount < 0) {
                    mFetchingThumbnailCount = 0;
                }
                Log.d("FETCHER", "fetcher onError  count : " + mFetchingThumbnailCount);
            }
        }
    };

    /**
     * 创建缩略图，并跳转至裁剪
     */
    private void createThumbFile(final Bitmap bitmap3, final Bitmap bitmap) {
        AsyncTask<Void, String, Uri> task = new AsyncTask<Void, String, Uri>() {
            @Override
            protected Uri doInBackground(Void... voids) {
                if (bitmap == null)
                    return null;
                String path = mVideoPath;
                if (path.lastIndexOf(".") != -1) {
                    path = path.substring(0, path.lastIndexOf("."));
                }
                //txrtmp  // UGC编辑器输出目录
                String folder =  getExternalFilesDir(null)+ File.separator +
                        "txrtmp" + File.separator + System.currentTimeMillis();
                File appDir = new File(folder);
                if (!appDir.exists()) {
                    appDir.mkdirs();
                }

                String fileName = "thumbnail" + ".jpeg";
                File file = new File(appDir, fileName);
                try {
                    FileOutputStream fos = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                    fos.flush();
                    fos.close();
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                Uri uri = null;
                if (file.exists()) {
                    uri = Uri.fromFile(file);
                }
                if (bitmap3 != null) {
                    /**选取第三帧竖图*/
                    String fileName3 = "thumbnail3" + ".jpeg";
                    File file3 = new File(appDir, fileName3);
                    try {
                        FileOutputStream fos = new FileOutputStream(file3);
                        bitmap3.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                        fos.flush();
                        fos.close();
                    } catch (FileNotFoundException e) {
                        e.printStackTrace();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    if (file3.exists()) {
                        unCropFile = file3;
                    }
                }
                return uri;
            }

            @Override
            protected void onPostExecute(Uri uri) {
                //crop
                if (uri != null) {
                    cropImage(uri);
                }
            }

        };
        task.execute();
    }

    /**
     * 20190716  王勇-这里直接跳过去，在发布页面再裁切
     *
     * @param uri
     */
    private void cropImage(Uri uri) {
//        File destDir = new File(filePath);
//        if (!destDir.exists()) {
//            boolean flag = destDir.mkdirs();
//        }
//        Intent intent = new Intent("com.android.camera.action.CROP");
//        intent.setDataAndType(uri, "image/*");
//        intent.putExtra("crop", "true");
//        intent.putExtra("aspectX", 640);
//        intent.putExtra("aspectY", 360);
//        intent.putExtra("outputX", 640);
//        intent.putExtra("outputY", 360);
//        intent.putExtra("scale", true);
//        intent.putExtra("scaleUpIfNeeded", true);
//        intent.putExtra(MediaStore.EXTRA_OUTPUT, imageUri);
//        intent.putExtra("return-data", false);
//        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
//        startActivityForResult(intent, CROP_IMAGE_REQUEST_CODE);

//        Intent intent = new Intent();
//        intent.setClassName(this, "com.lcworld.haiwainet.ui.main.activity.PublishVideoActivity");
//        intent.putExtra(ALIConstants.VIDEO_RECORD_TYPE, mVideoSource);
//        intent.putExtra(ALIConstants.VIDEO_RECORD_VIDEPATH, mVideoPath);
//        intent.putExtra(ALIConstants.VIDEO_RECORD_DURATION, mThumbnailFetcher.getTotalDuration());
//        intent.putExtra("width", mVideoWidth);
//        intent.putExtra("height", mVideoHeight);
//        intent.putExtra(ALIConstants.VIDEO_COVERPATH_URI, uri);
//        if (unCropFile != null)
//            intent.putExtra(ALIConstants.UNCROP_VIDEO_RECORD_COVERPATH, unCropFile);
//        startActivity(intent);
//        finish();

        Intent intent = new Intent();
        intent.putExtra(ALIConstants.VIDEO_RECORD_COVERPATH, uri.getPath());
        setResult(RESULT_OK, intent);
        finish();
    }

    private void startPreviewActivity(String thumbPath) {
        Intent intent = new Intent();
        intent.setClassName(this, "ai.botbrain.haike.ui.publish.video.PublishActivity");
        intent.putExtra(ALIConstants.VIDEO_RECORD_TYPE, mVideoSource);
        intent.putExtra(ALIConstants.VIDEO_RECORD_VIDEPATH, mVideoPath);
        intent.putExtra(ALIConstants.VIDEO_RECORD_DURATION, mThumbnailFetcher.getTotalDuration());
        intent.putExtra("width", mVideoWidth);
        intent.putExtra("height", mVideoHeight);
        intent.putExtra(ALIConstants.VIDEO_RECORD_COVERPATH, thumbPath);
        if (unCropFile != null){
            intent.putExtra(ALIConstants.UNCROP_VIDEO_RECORD_COVERPATH, unCropFile);
        }
        startActivity(intent);
        finish();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (requestCode == CROP_IMAGE_REQUEST_CODE) {
            if (RESULT_OK == resultCode) {
//                startPreviewActivity(imageUri.getPath());
            }
        }
    }
}
