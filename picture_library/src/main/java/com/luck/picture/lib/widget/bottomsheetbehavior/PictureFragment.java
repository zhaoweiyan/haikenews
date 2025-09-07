package com.luck.picture.lib.widget.bottomsheetbehavior;

import static android.app.Activity.RESULT_CANCELED;
import static android.app.Activity.RESULT_OK;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.common.utils.SharedPreferenceUtils;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.luck.picture.lib.PictureSelectionModel;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.PictureAlbumDirectoryAdapter;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.entity.EventEntity;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.permissions.RxPermissions;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.tools.DoubleUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.ScreenUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastManage;
import com.luck.picture.lib.widget.FolderPopWindow;
import com.luck.picture.lib.widget.PhotoPopupWindow;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropMulti;
import com.yalantis.ucrop.model.CutInfo;

import org.greenrobot.eventbus.EventBus;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

/**
 * 展示商品的fragment
 *
 * @author admin on 2018/9/10.
 */
public class PictureFragment extends PictureBaseFragment implements View.OnClickListener,
        PictureAlbumDirectoryAdapter.OnItemClickListener,
        PictureImageGridAdapter.OnPhotoSelectChangedListener, PhotoPopupWindow.OnItemClickListener {
    public PictureImageGridAdapter gridAdapter;
    public List<LocalMedia> mList;
    public LocalMediaLoader mediaLoader;
    protected String cameraPath, outputCameraPath;
    public FolderPopWindow folderWindow;
    public List<String> imageList;
    public List<LocalMediaFolder> foldersList = new ArrayList<>();
    public List<LocalMedia> images = new ArrayList<>();
    public List<LocalMedia> mSelectMedias = new ArrayList<>();
    private Animation animation = null;
    private boolean anim = false;
    private PhotoPopupWindow popupWindow;
    private int audioH;
    public PictureBehaviorFragment behavior;
    private PictureSelectionModel pictureSelectionModel;
    private boolean isFinishFlag;
    private boolean isUpdateFlag;
    private Uri imageUri;
    private RxPermissions rxPermissions;

    private boolean isFirst = true;
    private boolean isChange = false;
    private boolean selected;

    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    public void onMessage(EventEntity obj) {
        switch (obj.what) {
            case PictureConfig.UPDATE_FLAG:
                // 预览时勾选图片更新回调
//                List<LocalMedia> selectImages = obj.medias;
//                anim = selectImages.size() > 0 ? true : false;
//                int position = obj.position;
//                Log.i("刷新下标:", String.valueOf(position));
                isUpdateFlag = true;
//                gridAdapter.bindSelectImages(selectImages);
//                setSelectStatus(selectImages);
//                gridAdapter.notifyItemChanged(position);
                break;
            case PictureConfig.PREVIEW_DATA_FLAG:
                List<LocalMedia> medias = obj.medias;
                if (medias.size() > 0) {
                    // 取出第1个判断是否是图片，视频和图片只能二选一，不必考虑图片和视频混合
                    String pictureType = medias.get(0).getPictureType();
                    if (!isOrigin && pictureType.startsWith(PictureConfig.IMAGE)) {
                        compressImage(medias);
                    } else {
                        onResult(medias);
                    }
                }
                behavior.close();
                break;
            case PictureConfig.SELECT_FINISH_DATA_FLAG:
                isFinishFlag = true;
                List<LocalMedia> selectMedias = obj.medias;
                if (imageSelectListener != null) {
                    imageSelectListener.onPhotoSelect(selectMedias);
                }
                behavior.close();
                break;
            case PictureConfig.FINISH_DATA_FLAG:
                if (behavior != null) {
                    behavior.close();
                }
                break;
        }
    }

    public static PictureFragment newInstance() {
        PictureFragment fragment = new PictureFragment();

        Bundle bundle = new Bundle();
        fragment.setArguments(bundle);
        return fragment;
    }

    public void setBehavior(PictureBehaviorFragment behaviorFragment) {
        this.behavior = behaviorFragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EventBus.getDefault().register(this);
        Bundle bundle = getArguments();
        rxPermissions = new RxPermissions(getActivity());
        mList = new ArrayList<>();
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        selectImage(savedInstanceState);
        picture_title.setOnClickListener(this);
    }

    public void setVisibility(int visible) {
        if (visible == View.VISIBLE) {
            rl_bottom.setVisibility(View.VISIBLE);
        } else {
            rl_bottom.setVisibility(View.GONE);
        }
    }

    public void setRecyclerVisibility(int visible) {
        picture_recycler.setVisibility(visible);
    }

//    public void setSelectImageAllSize() {
//        gridAdapter.setSelectImageAllSize(0);
//    }

    public void setSelectImages(List<LocalMedia> selectImages) {
        selectionMedias = selectImages;
        isOrigin = Utils.getIsOrigin();
        Utils.setSelectMedias(selectionMedias);
        List<LocalMedia> images = gridAdapter.getImages();
        int size = images.size();
        int selectSize = selectionMedias.size();
        int selectImageSize = 0;
        if (selectSize > 0) {
            picture_id_preview.setClickable(true);
            behavior_picture_id_preview.setClickable(true);
            picture_id_preview.setTextColor(Color.parseColor("#19191B"));
            behavior_picture_id_preview.setTextColor(Color.parseColor("#19191B"));
        }
        gridAdapter.getSelectImageMap().clear();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < selectSize; j++)
                if (selectionMedias.get(j).getPath().equals(images.get(i).getPath())) {
                    gridAdapter.getSelectImageMap().put(images.get(i).getPath(), i);
//                    selectImageSize += gridAdapter.getImageSize(images.get(i).getPath());
                }
        }
        if (selectImages.size() > 0) {
//            if (isOrigin) {
//                picture_tv_ok.setText("原图(" + strOnePointOfFloat(gridAdapter.getFormatSize(selectImageSize)) + "M)");
//                behavior_picture_tv_ok.setText("原图(" + strOnePointOfFloat(gridAdapter.getFormatSize(selectImageSize)) + "M)");
//            }
            picture_right.setBackgroundResource(R.drawable.bg_save_gr);
            picture_right.setClickable(true);
            picture_right.setText("完成(" + selectImages.size() + ")");
        } else {
//            picture_tv_ok.setText("原图");
//            behavior_picture_tv_ok.setText("原图");
            picture_right.setClickable(false);
            picture_right.setText("完成");
            picture_right.setBackgroundResource(R.drawable.bg_save_back);
        }
        gridAdapter.notifySelectImages(selectImages);
//        gridAdapter.setSelectImageAllSize(selectImageSize);
    }


    public void setView(LinearLayout ll_origin, TextView picture_tv_ok, TextView picture_id_preview, TextView picture_tv_img_num) {
        this.behavior_ll_origin = ll_origin;
        this.behavior_picture_tv_ok = picture_tv_ok;
        this.behavior_picture_id_preview = picture_id_preview;
        this.behavior_picture_tv_img_num = picture_tv_img_num;
        if (Utils.getIsOrigin()) {
            behavior_picture_tv_img_num.setSelected(true);
        }
        if (behavior_ll_origin != null) {
            behavior_ll_origin.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selected = behavior_picture_tv_img_num.isSelected();
                    setOrigin();
                }
            });
        }
        if (behavior_picture_id_preview != null) {
            behavior_picture_id_preview.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    selectPreview();
                }
            });
        }
    }

    private void selectImage(Bundle savedInstanceState) {

        isNumComplete(numComplete);
        if (config.mimeType == PictureMimeType.ofAll()) {
            popupWindow = new PhotoPopupWindow(getActivity());
            popupWindow.setOnItemClickListener(this);
        }
        picture_id_preview.setOnClickListener(this);
        if (config.mimeType == PictureMimeType.ofAudio()) {
            picture_id_preview.setVisibility(View.GONE);
            audioH = ScreenUtils.getScreenHeight(getActivity())
                    + ScreenUtils.getStatusBarHeight(getActivity());
        } else {
            picture_id_preview.setVisibility(config.mimeType == PictureConfig.TYPE_VIDEO
                    ? View.GONE : View.VISIBLE);
        }
        picture_left_back.setOnClickListener(this);
        ll_origin.setOnClickListener(this);
        picture_right.setOnClickListener(this);
        picture_title.setOnClickListener(this);
        String title = config.mimeType == PictureMimeType.ofAudio() ?
                getString(R.string.picture_all_audio)
                : getString(R.string.picture_camera_roll);
        picture_title.setText(title);
        StringUtil.setTypeFaceBold(picture_title, getActivity());
        folderWindow = new FolderPopWindow(getActivity(), config.mimeType);
        folderWindow.setPictureTitleView(picture_title);
        folderWindow.setOnItemClickListener(this);
        picture_recycler.setHasFixedSize(true);
        picture_recycler.addItemDecoration(new GridSpacingItemDecoration(4,
                ScreenUtils.dip2px(getActivity(), 1), false));
        picture_recycler.setLayoutManager(new GridLayoutManager(getActivity(), 4));
        //解决调用 notifyItemChanged 闪烁问题,取消默认动画
        ((SimpleItemAnimator) picture_recycler.getItemAnimator())
                .setSupportsChangeAnimations(false);
        mediaLoader = new LocalMediaLoader(getActivity(), PictureMimeType.ofImage(), false, 0, 0);

        pictureSelectionModel = PictureSelector.create(getActivity()).openGallery(PictureMimeType.ofImage());
        pictureSelectionModel
                .maxSelectNum(9 - mList.size())   //最大图片选择数量 int
                .imageSpanCount(4) // 每行显示个数 int)
                .selectionMode(PictureConfig.MULTIPLE)  //多选 or 单选 PictureConfig.MULTIPLE or PictureConfig.SINGLE
                .theme(R.style.picture_white_style);

        gridAdapter = new PictureImageGridAdapter(getActivity(), config);
        gridAdapter.setOnPhotoSelectChangedListener(this);
        selectionMedias = Utils.getSelectMedias();
        if (savedInstanceState != null) {
            // 防止拍照内存不足时activity被回收，导致拍照后的图片未选中
            selectionMedias = PictureSelector.obtainSelectorList(savedInstanceState);
        }

        gridAdapter.bindSelectImages(selectionMedias);
        picture_recycler.setAdapter(gridAdapter);
        readLocalMedia();
    }

    /**
     * get LocalMedia s
     */
    protected void readLocalMedia() {
        mediaLoader.loadAllMedia(true, new LocalMediaLoader.LocalMediaLoadListener() {
            @Override
            public void loadComplete(List<LocalMediaFolder> folders) {
                if (isFirst) {
                    if (folders.size() > 0) {
                        foldersList = folders;
                        LocalMediaFolder folder = folders.get(0);
                        folder.setChecked(true);
                        List<LocalMedia> localImg = folder.getImages();
                        // 这里解决有些机型会出现拍照完，相册列表不及时刷新问题
                        // 因为onActivityResult里手动添加拍照后的照片，
                        // 如果查询出来的图片大于或等于当前adapter集合的图片则取更新后的，否则就取本地的
                        if (localImg.size() >= images.size()) {
                            images = localImg;
                            folderWindow.bindFolder(folders);
                        }
                    }
                    if (gridAdapter != null) {
                        if (images == null) {
                            images = new ArrayList<>();
                        }
                        gridAdapter.bindImagesData(images);
                    }
                    isFirst = false;
                }
            }
        });
    }


    @Override
    public void onTakePhoto() {
        if (SharedPreferenceUtils.isFirstPermission(getActivity(), PermissonDialog.CAMERA_PERMISSION)) {
            PermissonDialog permissonDialog = PermissonDialog.getInstance(getActivity(), PermissonDialog.CAMERA_PERMISSION);
            permissonDialog.show();
            SharedPreferenceUtils.setFirstPermission(getActivity(), PermissonDialog.CAMERA_PERMISSION, false);
        }
        // 启动相机拍照,先判断手机是否有拍照权限
        rxPermissions.request(Manifest.permission.CAMERA).subscribe(new Observer<Boolean>() {
            @Override
            public void onSubscribe(Disposable d) {

            }

            @Override
            public void onNext(Boolean aBoolean) {
                PermissonDialog.releaseInstance();
                if (aBoolean) {
                    startCamera();
                } else {
                    ToastManage.s(getActivity(), getString(R.string.picture_camera));
                }
            }

            @Override
            public void onError(Throwable e) {
                PermissonDialog.releaseInstance();
            }

            @Override
            public void onComplete() {
                PermissonDialog.releaseInstance();
            }
        });

    }

    @Override
    public void onChange(List<LocalMedia> selectImages) {
        mList.clear();
        mSelectMedias = selectImages;
        setSelectStatus(selectImages);
        int state = behavior.getState();
        if (state == BottomSheetBehavior.STATE_COLLAPSED || isFinishFlag) {
            if (selectImages.size() > 0) {
                // 取出第1个判断是否是图片，视频和图片只能二选一，不必考虑图片和视频混合
                String pictureType = selectImages.get(0).getPictureType();
                if (!isOrigin && pictureType.startsWith(PictureConfig.IMAGE)) {
                    compressImage(selectImages);
                } else {
                    onResult(selectImages);
                }
            } else {
                if (imageSelectListener != null) {
                    imageSelectListener.onPhotoSelect(selectImages);
                }
            }
            isFinishFlag = false;
        }
    }

    public void setSelectStatus(List<LocalMedia> selectImages) {
        if (selectImages.size() > 0) {
            picture_id_preview.setClickable(true);
            behavior_picture_id_preview.setClickable(true);
            picture_id_preview.setTextColor(Color.parseColor("#19191B"));
            behavior_picture_id_preview.setTextColor(Color.parseColor("#19191B"));
            picture_right.setBackgroundResource(R.drawable.bg_save_gr);
            picture_right.setClickable(true);
            picture_right.setText("完成(" + selectImages.size() + ")");
            picture_id_preview.setClickable(true);
            behavior_picture_id_preview.setClickable(true);
        } else {
            picture_right.setBackgroundResource(R.drawable.bg_save_back);
            picture_id_preview.setClickable(false);
            behavior_picture_id_preview.setClickable(false);
            picture_right.setClickable(false);
            picture_right.setText("完成");
            picture_id_preview.setClickable(false);
            behavior_picture_id_preview.setClickable(false);
            picture_id_preview.setTextColor(Color.parseColor("#4D19191B"));
            behavior_picture_id_preview.setTextColor(Color.parseColor("#4D19191B"));
        }
    }

    public static String strOnePointOfFloat(float f) {
        return String.format("%.2f", Double.valueOf(String.valueOf(f)));
    }

    @Override
    public void onPictureClick(LocalMedia media, int position) {
        List<LocalMedia> images = gridAdapter.getImages();
        startPreview(images, position);
        behavior.setExpanded();
    }

    /**
     * preview image and video
     *
     * @param previewImages
     * @param position
     */
    public void startPreview(List<LocalMedia> previewImages, int position) {
        LocalMedia media = previewImages.get(position);
        String pictureType = media.getPictureType();
        Bundle bundle = new Bundle();
        List<LocalMedia> result = new ArrayList<>();
        int mediaType = PictureMimeType.isPictureType(pictureType);
        switch (mediaType) {
            case PictureConfig.TYPE_IMAGE:
                // image
                List<LocalMedia> selectedImages = gridAdapter.getSelectedImages();
                ImagesObservable.getInstance().saveLocalMedia(previewImages);
                bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST, (Serializable) selectedImages);
                bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST_INFO, (Serializable) gridAdapter.getSelectImageMap());
                bundle.putInt(PictureConfig.EXTRA_POSITION, position);
                startActivity(PictureSelectPreviewActivity.class, bundle,
                        config.selectionMode == PictureConfig.SINGLE ? UCrop.REQUEST_CROP : UCropMulti.REQUEST_MULTI_CROP);
                getActivity().overridePendingTransition(R.anim.a5, 0);
                break;
            case PictureConfig.TYPE_VIDEO:
                // video
                if (config.selectionMode == PictureConfig.SINGLE) {
                    result.add(media);
//                    onResult(result);
                } else {
                    bundle.putString("video_path", media.getPath());
                    startActivity(PictureFragment.class, bundle);
                }
                break;
            case PictureConfig.TYPE_AUDIO:
                // audio
                if (config.selectionMode == PictureConfig.SINGLE) {
                    result.add(media);
                    onResult(result);
                } else {
//                    audioDialog(media.getPath());
                }
                break;
        }
    }

    /**
     * open camera
     */
    public void startCamera() {

        if (!DoubleUtils.isFastDoubleClick()) {
            if (PermissionUtils.checkPermissionCamera(getActivity(), 0x1111)) {
                startOpenCamera();
            }

        }
    }

    /**
     * start to camera、preview、crop
     */
    public void startOpenCamera() {
        Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // 官方注释，确保有一个活动来打开相机意图
        if (cameraIntent.resolveActivity(getActivity().getPackageManager()) == null) {
            return;
        }
        File photoFile = null;
        try {
            File storageDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES); // 保存到公共共享空间内，可以在资源管理器中找到，其他应用也可以直接访问
            String imageFileName = "fileName";
            photoFile = File.createTempFile(imageFileName, ".jpg", storageDir);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (photoFile != null) {
            cameraIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            String imageFormat = "image/png";
            if (SdkVersionUtils.checkedAndroid_Q()) {
                imageUri = MediaUtils.createImageUri(getActivity(), "", imageFormat);
                if (imageUri != null) {
                    cameraPath = imageUri.toString();
                }
            } else {
                File cameraFile = PictureFileUtils.createOutFile(getActivity());
                cameraPath = cameraFile.getAbsolutePath();
                imageUri = PictureFileUtils.parUri(getActivity(), cameraFile);
            }
            if (imageUri == null) {
                ToastManage.s(getActivity(), "open is camera error，the uri is empty");
                return;
            }
            cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT,
                    imageUri);
            startActivityForResult(cameraIntent, PictureConfig.REQUEST_CAMERA);
        }
    }

    /**
     * 生成uri
     *
     * @param cameraFile
     * @return
     */
    private Uri parUri(File cameraFile) {
        Uri imageUri;
        String authority = getActivity().getPackageName() + ".provider";
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.M) {
            //通过FileProvider创建一个content类型的Uri
            imageUri = FileProvider.getUriForFile(getActivity(), authority, cameraFile);
        } else {
            imageUri = Uri.fromFile(cameraFile);
        }
        return imageUri;
    }


    /**
     * 判断拍照 图片是否旋转
     *
     * @param degree
     * @param file
     */
    protected void rotateImage(int degree, File file) {
        if (degree > 0) {
            // 针对相片有旋转问题的处理方式
            try {
                BitmapFactory.Options opts = new BitmapFactory.Options();//获取缩略图显示到屏幕上
                opts.inSampleSize = 2;
                Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath(), opts);
                Bitmap bmp = PictureFileUtils.rotaingImageView(degree, bitmap);
                PictureFileUtils.saveBitmapFile(bmp, file);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 处理图片旋转的问题
     *
     * @param selectList
     */
    private void resolveRotate(final List<LocalMedia> selectList) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (selectList != null && selectList.size() > 0) {
                    for (LocalMedia media : selectList) {
                        int degree = ImageUtils.readPictureDegree(media.getPath());
                        if (degree != 0) {
                            String path = Environment.getExternalStorageDirectory() + "/haike";
                            File file = new File(path);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String outPath = ImageUtils.rotaingImageView(degree, media.getPath(), path);
                            media.setPath(outPath);
                        }
                    }
                }
                mList.addAll(selectList);
                getActivity().runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
//                        isImageOrEditNotNUll(String.valueOf(mMentionedittext.getFormatCharSequence()));
                        gridAdapter.notifyDataSetChanged();
                    }
                });
            }
        }).start();
    }

    private void isImageOrEditNotNUll(String editText) {
        if (!TextUtils.isEmpty(editText) || (mList != null && mList.size() > 0)) {
//            tvNext.setClickable(true);
//            tvNext.setBackground(PublishActivity.this.getResources().getDrawable(R.drawable.first_time_tag_bg));
        } else {
//            tvNext.setClickable(false);
//            tvNext.setBackground(PublishActivity.this.getResources().getDrawable(R.drawable.shape2_33_d8d8d8));
        }
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.picture_left_back) {
            setFinish();
        }
        if (id == R.id.ll_origin) {
            selected = picture_tv_img_num.isSelected();
            setOrigin();
        }
        if (id == R.id.picture_right) {
            isFinishFlag = true;
            if (mSelectMedias.size() > 0) {
                // 取出第1个判断是否是图片，视频和图片只能二选一，不必考虑图片和视频混合
                String pictureType = mSelectMedias.get(0).getPictureType();
                if (!isOrigin && pictureType.startsWith(PictureConfig.IMAGE)) {
                    compressImage(mSelectMedias);
                } else {
                    onResult(mSelectMedias);
                }
            }
            setFinish();
        }
        if (id == R.id.picture_title) {
            if (folderWindow.isShowing()) {
                folderWindow.dismiss();
            } else {
                if (images != null && images.size() > 0) {
                    folderWindow.showAsDropDown(rl_picture_title);
                    List<LocalMedia> selectedImages = gridAdapter.getSelectedImages();
                    folderWindow.notifyDataCheckedStatus(selectedImages);
                }
            }
        }

        if (id == R.id.picture_id_preview) {
            selectPreview();
        }

        if (id == R.id.id_ll_ok) {
            List<LocalMedia> images = gridAdapter.getSelectedImages();
            LocalMedia image = images.size() > 0 ? images.get(0) : null;
            String pictureType = image != null ? image.getPictureType() : "";
            // 如果设置了图片最小选择数量，则判断是否满足条件
            int size = images.size();
            boolean eqImg = pictureType.startsWith(PictureConfig.IMAGE);
            if (config.minSelectNum > 0 && config.selectionMode == PictureConfig.MULTIPLE) {
                if (size < config.minSelectNum) {
                    @SuppressLint("StringFormatMatches") String str = eqImg ? getString(R.string.picture_min_img_num, config.minSelectNum)
                            : getString(R.string.picture_min_video_num, config.minSelectNum);
                    ToastManage.s(getActivity(), str);
                    return;
                }
            }
            if (config.enableCrop && eqImg) {
                if (config.selectionMode == PictureConfig.SINGLE) {
                    originalPath = image.getPath();
                    startCrop(originalPath);
                } else {
                    // 是图片和选择压缩并且是多张，调用批量压缩
                    ArrayList<String> medias = new ArrayList<>();
                    for (LocalMedia media : images) {
                        medias.add(media.getPath());
                    }
                    startCrop(medias);
                }

            } else if (!isOrigin && eqImg) {
                // 图片才压缩，视频不管
                compressImage(images);
            } else {
                onResult(images);
            }
        }
    }

    private void setFinish() {
        if (folderWindow.isShowing()) {
            folderWindow.dismiss();
        } else {
            if (behavior != null) {
                behavior.close();
            }
        }
    }

    private void setOrigin() {
        picture_tv_img_num.setSelected(!selected);
        behavior_picture_tv_img_num.setSelected(!selected);
        isOrigin = !selected;
        Utils.setIsOrigin(isOrigin);
        imageSelectListener.isOrigin(isOrigin);
        if (!isOrigin) {
            pictureSelectionModel.compress(false);
//            picture_tv_ok.setText("原图");
//            behavior_picture_tv_ok.setText("原图");
        } else {
            pictureSelectionModel.compress(true);
//            float selectImageAllSize = gridAdapter.getSelectImageAllSize();
//            if (selectImageAllSize > 0) {
//                picture_tv_ok.setText("原图(" + strOnePointOfFloat(selectImageAllSize) + "M)");
//                behavior_picture_tv_ok.setText("原图(" + strOnePointOfFloat(selectImageAllSize) + "M)");
//            }
        }
    }

    public Boolean getPictureTvImgNum() {
        return !isOrigin;
    }


    public void selectPreview() {
        List<LocalMedia> selectedImages = gridAdapter.getSelectedImages();
        ImagesObservable.getInstance().saveLocalMedia(gridAdapter.getImages());
        List<LocalMedia> medias = new ArrayList<>();
        for (LocalMedia media : selectedImages) {
            medias.add(media);
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(PictureConfig.EXTRA_PREVIEW_SELECT_LIST, (Serializable) medias);
        bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST, (Serializable) selectedImages);
        bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST_INFO, (Serializable) gridAdapter.getSelectImageMap());
        bundle.putBoolean(PictureConfig.EXTRA_BOTTOM_PREVIEW, true);
        startActivity(PictureSelectPreviewActivity.class, bundle,
                config.selectionMode == PictureConfig.SINGLE ? UCrop.REQUEST_CROP : UCropMulti.REQUEST_MULTI_CROP);
        getActivity().overridePendingTransition(R.anim.a5, 0);
//        behavior.close();
    }

    /**
     * none number style
     */
    private void isNumComplete(boolean numComplete) {
        picture_tv_ok.setText("原图");
        if (!numComplete) {
            animation = AnimationUtils.loadAnimation(getActivity(), R.anim.modal_in);
        }
        animation = numComplete ? null : AnimationUtils.loadAnimation(getActivity(), R.anim.modal_in);
    }

    /**
     * change image selector state
     *
     * @param selectImages
     */
    public void changeImageNumber(List<LocalMedia> selectImages) {
        // 如果选择的视频没有预览功能
        String pictureType = selectImages.size() > 0
                ? selectImages.get(0).getPictureType() : "";
        if (config.mimeType == PictureMimeType.ofAudio()) {
            picture_id_preview.setVisibility(View.GONE);
        } else {
            boolean isVideo = PictureMimeType.isVideo(pictureType);
            boolean eqVideo = config.mimeType == PictureConfig.TYPE_VIDEO;
            picture_id_preview.setVisibility(isVideo || eqVideo ? View.GONE : View.VISIBLE);
        }
        boolean enable = selectImages.size() != 0;
        if (enable) {
//            id_ll_ok.setEnabled(true);
            picture_id_preview.setSelected(true);
            behavior_picture_id_preview.setSelected(true);
            picture_tv_ok.setSelected(true);
            if (numComplete) {
                picture_tv_ok.setText(getString
                        (R.string.picture_done_front_num, selectImages.size(),
                                config.selectionMode == PictureConfig.SINGLE ? 1 : config.maxSelectNum));
            } else {
                if (!anim) {
                    picture_tv_img_num.startAnimation(animation);
                }
                picture_tv_img_num.setVisibility(View.VISIBLE);
                picture_tv_img_num.setText(String.valueOf(selectImages.size()));
                picture_tv_ok.setText(getString(R.string.picture_completed));
                anim = false;
            }
        } else {
//            id_ll_ok.setEnabled(false);
            picture_id_preview.setSelected(false);
            behavior_picture_id_preview.setSelected(false);
            picture_tv_ok.setSelected(false);
            if (numComplete) {
                picture_tv_ok.setText(getString(R.string.picture_done_front_num, 0,
                        config.selectionMode == PictureConfig.SINGLE ? 1 : config.maxSelectNum));
            } else {
                picture_tv_img_num.setVisibility(View.INVISIBLE);
                picture_tv_ok.setText(getString(R.string.picture_please_select));
            }
        }
    }

    /**
     * 去裁剪
     *
     * @param originalPath
     */
    protected void startCrop(String originalPath) {
        UCrop.Options options = new UCrop.Options();
        int toolbarColor = AttrsUtils.getTypeValueColor(getActivity(), R.attr.picture_crop_toolbar_bg);
        int statusColor = AttrsUtils.getTypeValueColor(getActivity(), R.attr.picture_crop_status_color);
        int titleColor = AttrsUtils.getTypeValueColor(getActivity(), R.attr.picture_crop_title_color);
        options.setToolbarColor(toolbarColor);
        options.setStatusBarColor(statusColor);
        options.setToolbarWidgetColor(titleColor);
        options.setCircleDimmedLayer(config.circleDimmedLayer);
        options.setShowCropFrame(config.showCropFrame);
        options.setShowCropGrid(config.showCropGrid);
        options.setDragFrameEnabled(config.isDragFrame);
        options.setScaleEnabled(config.scaleEnabled);
        options.setRotateEnabled(config.rotateEnabled);
        options.setCompressionQuality(config.cropCompressQuality);
        options.setHideBottomControls(config.hideBottomControls);
        options.setFreeStyleCropEnabled(config.freeStyleCropEnabled);
        boolean isHttp = PictureMimeType.isHttp(originalPath);
        String imgType = PictureMimeType.getLastImgType(originalPath);
        Uri uri = isHttp ? Uri.parse(originalPath) : Uri.fromFile(new File(originalPath));
        UCrop.of(uri, Uri.fromFile(new File(PictureFileUtils.getDiskCacheDir(getActivity()),
                        System.currentTimeMillis() + imgType)))
                .withAspectRatio(config.aspect_ratio_x, config.aspect_ratio_y)
                .withMaxResultSize(config.cropWidth, config.cropHeight)
                .withOptions(options)
                .start(getActivity());
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == RESULT_OK) {
            List<LocalMedia> medias = new ArrayList<>();
            LocalMedia media;
            String imageType;

            switch (requestCode) {
                case UCrop.REQUEST_CROP:
                    Uri resultUri = UCrop.getOutput(data);
                    String cutPath = resultUri.getPath();
                    if (gridAdapter != null) {
                        // 取单张裁剪已选中图片的path作为原图
                        List<LocalMedia> mediaList = gridAdapter.getSelectedImages();
                        media = mediaList != null && mediaList.size() > 0 ? mediaList.get(0) : null;
                        if (media != null) {
                            originalPath = media.getPath();
                            media = new LocalMedia(originalPath, media.getDuration(), false,
                                    media.getPosition(), media.getNum(), config.mimeType);
                            media.setCutPath(cutPath);
                            media.setCut(true);
                            imageType = PictureMimeType.createImageType(cutPath);
                            media.setPictureType(imageType);
                            medias.add(media);
                            handlerResult(medias, !isOrigin);
                        }
                    } else if (config.camera) {
                        // 单独拍照
                        media = new LocalMedia(cameraPath, 0, false,
                                config.isCamera ? 1 : 0, 0, config.mimeType);
                        media.setCut(true);
                        media.setCutPath(cutPath);
                        imageType = PictureMimeType.createImageType(cutPath);
                        media.setPictureType(imageType);
                        medias.add(media);
                        handlerResult(medias, !isOrigin);
                    }
                    break;
                case UCropMulti.REQUEST_MULTI_CROP:
                    List<CutInfo> mCuts = UCropMulti.getOutput(data);
                    for (CutInfo c : mCuts) {
                        media = new LocalMedia();
                        imageType = PictureMimeType.createImageType(c.getPath());
                        media.setCut(true);
                        media.setPath(c.getPath());
                        media.setCutPath(c.getCutPath());
                        media.setPictureType(imageType);
                        media.setMimeType(config.mimeType);
                        medias.add(media);
                    }
                    handlerResult(medias, !isOrigin);
                    break;
                case PictureConfig.REQUEST_CAMERA:
                    if (PictureMimeType.isContent(cameraPath)) {
                        // content: Processing rules
                        cameraPath = PictureFileUtils.getPath(getActivity(), Uri.parse(cameraPath));
                    }
                    // on take photo success
                    final File file = new File(cameraPath);
                    getActivity().sendBroadcast(new Intent(Intent.ACTION_MEDIA_SCANNER_SCAN_FILE, Uri.fromFile(file)));
                    String toType = PictureMimeType.fileToType(file);
                    if (config.mimeType != PictureMimeType.ofAudio()) {
                        int degree = PictureFileUtils.readPictureDegree(file.getAbsolutePath());
                        rotateImage(degree, file);
                    }
                    // 生成新拍照片或视频对象
                    media = new LocalMedia();
                    media.setPath(cameraPath);

                    boolean eqVideo = toType.startsWith(PictureConfig.VIDEO);
                    int duration = eqVideo ? PictureMimeType.getLocalVideoDuration(cameraPath) : 0;
                    String pictureType = "";
                    if (config.mimeType == PictureMimeType.ofAudio()) {
                        pictureType = "audio/mpeg";
                        duration = PictureMimeType.getLocalVideoDuration(cameraPath);
                    } else {
                        pictureType = eqVideo ? PictureMimeType.createVideoType(cameraPath)
                                : PictureMimeType.createImageType(cameraPath);
                    }
                    media.setPictureType(pictureType);
                    media.setDuration(duration);
                    media.setMimeType(config.mimeType);

                    // 因为加入了单独拍照功能，所有如果是单独拍照的话也默认为单选状态
                    if (config.camera) {
                        // 如果是单选 拍照后直接返回
                        boolean eqImg = toType.startsWith(PictureConfig.IMAGE);
                        if (config.enableCrop && eqImg) {
                            // 去裁剪
                            originalPath = cameraPath;
                            startCrop(cameraPath);
                        } else if (!isOrigin && eqImg) {
                            // 去压缩
                            medias.add(media);
                            compressImage(medias);
                            if (gridAdapter != null) {
                                images.add(0, media);
                                gridAdapter.notifyDataSetChanged();
                            }
                        } else {
                            // 不裁剪 不压缩 直接返回结果
                            medias.add(media);
                            onResult(medias);
                        }
                    } else {
                        // 多选 返回列表并选中当前拍照的
                        images.add(0, media);
                        if (gridAdapter != null) {
                            List<LocalMedia> selectedImages;
                            selectedImages = gridAdapter.getSelectedImages();
                            // 没有到最大选择量 才做默认选中刚拍好的
                            if (selectedImages.size() < config.maxSelectNum) {
                                pictureType = selectedImages.size() > 0 ? selectedImages.get(0).getPictureType() : "";
                                boolean toEqual = PictureMimeType.mimeToEqual(pictureType, media.getPictureType());
                                // 类型相同或还没有选中才加进选中集合中
                                if (toEqual || selectedImages.size() == 0) {
                                    if (selectedImages.size() < config.maxSelectNum) {
                                        // 如果是单选，则清空已选中的并刷新列表(作单一选择)
                                        if (config.selectionMode == PictureConfig.SINGLE) {
                                            singleRadioMediaImage();
                                        }
                                        selectedImages.add(media);
                                        gridAdapter.getSelectImageMap().put(media.getPath(), 0);

                                        if (imageSelectListener != null) {
                                            imageSelectListener.onPhotoSelect(selectedImages);
                                        }
                                        gridAdapter.bindSelectImages(selectedImages);
                                    }
                                }
                            }
                            gridAdapter.notifyDataSetChanged();
                        }
                    }
                    if (gridAdapter != null) {
                        // 解决部分手机拍照完Intent.ACTION_MEDIA_SCANNER_SCAN_FILE
                        // 不及时刷新问题手动添加
                        manualSaveFolder(media);
                        tv_empty.setVisibility(images.size() > 0
                                ? View.INVISIBLE : View.VISIBLE);
                    }

//                    if (config.mimeType != PictureMimeType.ofAudio()) {
//                        int lastImageId = getLastImageId(eqVideo);
//                        if (lastImageId != -1) {
//                            removeImage(lastImageId, eqVideo);
//                        }
//                    }
                    if (behavior != null) {
                        behavior.close();
                    }
                    break;
            }
        } else if (resultCode == RESULT_CANCELED) {
            if (config.camera) {
                closeActivity();
            }
        } else if (resultCode == UCrop.RESULT_ERROR) {
            Throwable throwable = (Throwable) data.getSerializableExtra(UCrop.EXTRA_ERROR);
            ToastManage.s(getActivity(), throwable.getMessage());
        }
    }

    /**
     * 手动添加拍照后的相片到图片列表，并设为选中
     *
     * @param media
     */
    private void manualSaveFolder(LocalMedia media) {
        try {
            createNewFolder(foldersList);
            LocalMediaFolder folder = getImageFolder(media.getPath(), foldersList);
            LocalMediaFolder cameraFolder = foldersList.size() > 0 ? foldersList.get(0) : null;
            if (cameraFolder != null && folder != null) {
                // 相机胶卷
                cameraFolder.setFirstImagePath(media.getPath());
                cameraFolder.setImages(images);
                cameraFolder.setImageNum(cameraFolder.getImageNum() + 1);
                // 拍照相册
                int num = folder.getImageNum() + 1;
                folder.setImageNum(num);
                folder.getImages().add(0, media);
                folder.setFirstImagePath(cameraPath);
                folderWindow.bindFolder(foldersList);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    /**
     * 单选图片
     */
    private void singleRadioMediaImage() {
        if (adapter != null) {
            List<LocalMedia> selectImages = gridAdapter.getSelectedImages();
            if (selectImages != null
                    && selectImages.size() > 0) {
                selectImages.clear();
            }
        }
    }

    @Override
    public void onItemClick(String folderName, List<LocalMedia> images) {
        boolean camera = StringUtils.isCamera(folderName);
        camera = config.isCamera ? camera : false;
        gridAdapter.setShowCamera(camera);
        picture_title.setText(folderName);
        gridAdapter.bindImagesData(images);
        folderWindow.dismiss();
    }

    @Override
    public void onItemClick(int positon) {

    }

    @Override
    public void onDetach() {
        super.onDetach();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

}
