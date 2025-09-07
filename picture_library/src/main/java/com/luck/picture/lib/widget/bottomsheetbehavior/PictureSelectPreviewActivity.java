package com.luck.picture.lib.widget.bottomsheetbehavior;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.luck.picture.lib.PictureBaseActivity;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.R;
import com.luck.picture.lib.adapter.SimpleFragmentAdapter;
import com.luck.picture.lib.anim.OptAnimationLoader;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.EventEntity;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.rxbus2.Subscribe;
import com.luck.picture.lib.rxbus2.ThreadMode;
import com.luck.picture.lib.tools.ScreenUtils;
import com.luck.picture.lib.tools.ToastManage;
import com.luck.picture.lib.tools.VoiceUtils;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropMulti;
import com.yalantis.ucrop.model.CutInfo;

import org.greenrobot.eventbus.EventBus;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * author：luck
 * project：PictureSelector
 * package：com.luck.picture.ui
 * email：893855882@qq.com
 * data：16/12/31
 */
public class PictureSelectPreviewActivity extends PictureBaseActivity implements
        View.OnClickListener, Animation.AnimationListener, SimpleFragmentAdapter.OnSingleClickListener {
    private ImageView picture_left_back;
    private TextView tv_img_num, tv_ok, tv_finish;
    private PreviewViewPager viewPager;
    private RelativeLayout rl_title;
    private LinearLayout ll_gallery;
    private LinearLayout id_ll_ok;
    private int position;
    private LinearLayout ll_check;
    private List<LocalMedia> images = new ArrayList<>();
    private List<LocalMedia> selectImages = new ArrayList<>();
    private Map<String, Integer> selectImageMap = new HashMap<>();
    private int positionPreview = -1;
    private TextView check;
    private RecyclerView rv_gallery;
    private SimpleFragmentAdapter adapter;
    private Animation animation;
    private boolean refresh;
    private int index;
    private int screenWidth;
    private Handler mHandler;
    private GalleryAdp galleryAdp;
    private LinearLayoutManager linearLayoutManager;
    private boolean isChecked;
    private boolean isOddNumber;

    /**
     * EventBus 3.0 回调
     *
     * @param obj
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBus(EventEntity obj) {
        switch (obj.what) {
            case PictureConfig.CLOSE_PREVIEW_FLAG:
                // 压缩完后关闭预览界面
                dismissDialog();
                mHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        onBackPressed();
                    }
                }, 150);
                break;
        }
    }

    @org.greenrobot.eventbus.Subscribe(threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    public void onMessage(EventEntity obj) {
        switch (obj.what) {
            case PictureConfig.CLOSE_PREVIEW_FLAG:
                // 压缩完后关闭预览界面
                dismissDialog();
                mHandler.postDelayed(new Runnable() {
                    @Override
                    public void run() {
                        onBackPressed();
                    }
                }, 150);
                break;
        }
    }

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.picture_select_preview);
        EventBus.getDefault().register(this);
        mHandler = new Handler();
        screenWidth = ScreenUtils.getScreenWidth(this);
        animation = OptAnimationLoader.loadAnimation(this, R.anim.modal_in);
        animation.setAnimationListener(this);
        picture_left_back = (ImageView) findViewById(R.id.picture_left_back);
        viewPager = (PreviewViewPager) findViewById(R.id.preview_pager);
        rl_title = findViewById(R.id.rl_title);
        ll_gallery = findViewById(R.id.ll_gallery);
        ll_check = (LinearLayout) findViewById(R.id.ll_check);
        id_ll_ok = (LinearLayout) findViewById(R.id.id_ll_ok);
        check = (TextView) findViewById(R.id.check);
        tv_finish = findViewById(R.id.tv_finish);
        rv_gallery = findViewById(R.id.rv_gallery);
        linearLayoutManager = new LinearLayoutManager(this, RecyclerView.HORIZONTAL, false);
        rv_gallery.setLayoutManager(linearLayoutManager);
        galleryAdp = new GalleryAdp(this, getLayoutInflater());
        rv_gallery.setAdapter(galleryAdp);
        //设置推荐适配器
        picture_left_back.setOnClickListener(this);
        tv_ok = (TextView) findViewById(R.id.tv_ok);
        tv_finish.setOnClickListener(this);
        id_ll_ok.setOnClickListener(this);
        tv_img_num = (TextView) findViewById(R.id.tv_img_num);
        position = getIntent().getIntExtra(PictureConfig.EXTRA_POSITION, 0);
        tv_ok.setText("原图");

        tv_img_num.setSelected(config.checkNumMode ? true : false);

        selectImages = (List<LocalMedia>) getIntent().
                getSerializableExtra(PictureConfig.EXTRA_SELECT_LIST);
        if (getIntent().
                getSerializableExtra(PictureConfig.EXTRA_SELECT_LIST_INFO) != null) {
            selectImageMap = (Map<String, Integer>) getIntent().
                    getSerializableExtra(PictureConfig.EXTRA_SELECT_LIST_INFO);
        } else {
            positionPreview = (int) getIntent().
                    getSerializableExtra(PictureConfig.EXTRA_POSITION_PREVIEW);
        }
        tv_finish.setText("完成(" + selectImages.size() + ")");
        setSelected(selectImages);
        galleryAdp.setData(selectImages);
        LinearSnapHelper mLinearSnapHelper = new LinearSnapHelper();
        mLinearSnapHelper.attachToRecyclerView(rv_gallery);
        galleryAdp.setOnItemListener(new GalleryAdp.OnItemListener() {
            @Override
            public void onItem(LocalMedia media, int position) {
                int size = images.size();
                for (int i = 0; i < size; i++) {
                    if (media.getPath().equals(images.get(i).getPath())) {
                        smoothScrollBy(position, false);
                        galleryAdp.setSelectPosition(position);
                        viewPager.setCurrentItem(i, false);
                        notifyCheckChangedNum(media);
                    }
                }

            }
        });
        boolean is_bottom_preview = getIntent().
                getBooleanExtra(PictureConfig.EXTRA_BOTTOM_PREVIEW, false);
//        if (is_bottom_preview) {
//            // 底部预览按钮过来
//            images = (List<LocalMedia>) getIntent().
//                    getSerializableExtra(PictureConfig.EXTRA_PREVIEW_SELECT_LIST);
//        } else {
        images = ImagesObservable.getInstance().readLocalMedias();
//        }
        initViewPageAdapterData();
        ll_check.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (images != null && images.size() > 0) {
                    LocalMedia image = images.get(viewPager.getCurrentItem());
                    String pictureType = selectImages.size() > 0 ?
                            selectImages.get(0).getPictureType() : "";
                    if (!TextUtils.isEmpty(pictureType)) {
                        boolean toEqual = PictureMimeType.
                                mimeToEqual(pictureType, image.getPictureType());
                        if (!toEqual) {
                            ToastManage.s(mContext, getString(R.string.picture_rule));
                            return;
                        }
                    }
                    // 刷新图片列表中图片状态
                    boolean isChecked;
                    if (!check.isSelected()) {
                        isChecked = true;
                        check.setSelected(true);
                        check.startAnimation(animation);
                    } else {
                        isChecked = false;
                        check.setSelected(false);
                    }
                    if (selectImages.size() >= config.maxSelectNum && isChecked) {
                        ToastManage.s(mContext, getString(R.string.picture_message_max_num, config.maxSelectNum));
                        check.setSelected(false);
                        return;
                    }
                    if (isChecked) {
                        VoiceUtils.playVoice(mContext, config.openClickSound);
                        // 如果是单选，则清空已选中的并刷新列表(作单一选择)
                        if (config.selectionMode == PictureConfig.SINGLE) {
                            singleRadioMediaImage();
                        }
                        selectImages.add(image);
                        selectImageMap.put(image.getPath(), viewPager.getCurrentItem());
                        galleryAdp.setData(selectImages);
                        setSelected(selectImages);
                        galleryAdp.setSelectPosition(selectImages.size() - 1);
                        rv_gallery.scrollToPosition(galleryAdp.getItemCount() - 1);
                        image.setNum(selectImages.size());
                        if (config.checkNumMode) {
                            check.setText(String.valueOf(image.getNum()));
                        }
                    } else {
                        for (LocalMedia media : selectImages) {
                            if (media.getPath().equals(image.getPath())) {
                                selectImages.remove(media);
                                selectImageMap.remove(image.getPath());
                                subSelectPosition();
                                galleryAdp.setData(selectImages);
                                setSelected(selectImages);
                                notifyCheckChanged(media);
                                break;
                            }
                        }
                    }
                    tv_finish.setText("完成(" + selectImages.size() + ")");
                    onSelectNumChange(true);
                }
            }
        });
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                isPreviewEggs(config.previewEggs, position, positionOffsetPixels);
            }

            @Override
            public void onPageSelected(int i) {
                position = i;
                LocalMedia media = images.get(position);
                index = media.getPosition();
                if (!config.previewEggs) {
                    if (config.checkNumMode) {
                        check.setText("");
                        notifyCheckChanged(media, position);
                    }
                    onImageChecked(position);
                }
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }

    /**
     * 这里没实际意义，好处是预览图片时 滑动到屏幕一半以上可看到下一张图片是否选中了
     *
     * @param previewEggs          是否显示预览友好体验
     * @param positionOffsetPixels 滑动偏移量
     */
    private void isPreviewEggs(boolean previewEggs, int position, int positionOffsetPixels) {
        if (previewEggs) {
            if (images.size() > 0 && images != null) {
                LocalMedia media;
                int num;
                if (positionOffsetPixels < screenWidth / 2) {
                    media = images.get(position);
                    check.setSelected(isSelected(media));
                    if (config.checkNumMode) {
                        notifyFirstCheckChanged(media);
                        onImageChecked(position);
                    }
                } else {
                    media = images.get(position + 1);
                    check.setSelected(isSelected(media));
                    if (config.checkNumMode) {
                        notifyFirstCheckChanged(media);
                        onImageChecked(position + 1);
                    }
                }
            }
        }
    }

    /**
     * 单选图片
     */
    private void singleRadioMediaImage() {
        if (selectImages != null
                && selectImages.size() > 0) {
            LocalMedia media = selectImages.get(0);
            EventBus.getDefault()
                    .post(new EventEntity(PictureConfig.UPDATE_FLAG,
                            selectImages, media.getPosition()));
            selectImages.clear();
        }
    }

    /**
     * 初始化ViewPage数据
     */
    private void initViewPageAdapterData() {
        adapter = new SimpleFragmentAdapter(images, this, this);
        viewPager.setAdapter(adapter);
        if (positionPreview != -1) {
            viewPager.setCurrentItem(positionPreview);
        } else {
            viewPager.setCurrentItem(position);
        }
        onSelectNumChange(false);
        onImageChecked(position);
        if (images.size() > 0) {
            LocalMedia media = images.get(position);
            index = media.getPosition();
//            if (config.checkNumMode) {
//                tv_img_num.setSelected(true);
//                check.setText("");
//                notifyCheckChanged(media);
//            }
            notifyFirstCheckChanged(media);
        }
    }

    /**
     * 选择按钮更新
     */
    private void notifyCheckChanged(LocalMedia imageBean) {
        if (config.checkNumMode) {
            check.setText("");
            isChecked = false;
            for (LocalMedia media : selectImages) {
                if (media.getPath().equals(imageBean.getPath())) {
                    imageBean.setNum(media.getNum());
                    check.setText(String.valueOf(imageBean.getNum()));
                    int idx = selectImages.indexOf(media);
                    galleryAdp.setSelectPosition(idx);
                    smoothScrollBy(idx, false);
                    isChecked = true;
                }
            }
            if (!isChecked) {
                galleryAdp.setSelectPosition(-1);
            }
        }
    }

    /**
     * 选择按钮更新
     */
    private void notifyFirstCheckChanged(LocalMedia imageBean) {
        if (config.checkNumMode) {
            check.setText("");
            isChecked = false;
            for (LocalMedia media : selectImages) {
                if (media.getPath().equals(imageBean.getPath())) {
                    imageBean.setNum(media.getNum());
                    check.setText(String.valueOf(imageBean.getNum()));
                    int idx = selectImages.indexOf(media);
                    galleryAdp.setSelectPosition(idx);

                    mHandler.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            if (idx>4) {
                                smoothScrollBy(idx, true);
                            }else {
                                smoothScrollBy(idx, false);
                            }
                        }
                    }, 150);
                    isChecked = true;
                }
            }
            if (!isChecked) {
                galleryAdp.setSelectPosition(-1);
            }
        }
    }

    /**
     * 选择按钮更新
     */
    private void notifyCheckChangedNum(LocalMedia imageBean) {
        if (config.checkNumMode) {
            check.setText("");
            for (LocalMedia media : selectImages) {
                if (media.getPath().equals(imageBean.getPath())) {
                    imageBean.setNum(media.getNum());
                    check.setText(String.valueOf(imageBean.getNum()));
                }
            }
        }
    }

    /**
     * 选择按钮更新
     */
    private void notifyCheckChanged(LocalMedia imageBean, int position) {
        if (config.checkNumMode) {
            check.setText("");
            isChecked = false;
            int idx;
            for (LocalMedia media : selectImages) {
                if (media.getPath().equals(imageBean.getPath())) {
                    imageBean.setNum(media.getNum());
                    check.setText(String.valueOf(imageBean.getNum()));
                    if (positionPreview != -1) {
                        idx = positionPreview;
                        galleryAdp.setSelectPosition(positionPreview);
                    } else {
                        idx = selectImages.indexOf(media);
                        galleryAdp.setSelectPosition(imageBean.getNum() - 1);
                    }
                    rv_gallery.smoothScrollToPosition(idx);
                    isChecked = true;
                }
            }
            if (!isChecked) {
                galleryAdp.setSelectPosition(-1);
            }
        }
        tv_finish.setText("完成(" + selectImages.size() + ")");
    }

    /**
     * 更新选择的顺序
     */
    private void subSelectPosition() {
        for (int index = 0, len = selectImages.size(); index < len; index++) {
            LocalMedia media = selectImages.get(index);
            media.setNum(index + 1);
        }
    }

    /**
     * 判断当前图片是否选中
     *
     * @param position
     */
    public void onImageChecked(int position) {
        if (images != null && images.size() > 0) {
            LocalMedia media = images.get(position);
            check.setSelected(isSelected(media));
        } else {
            check.setSelected(false);
        }
    }

    /**
     * 当前图片是否选中
     *
     * @param image
     * @return
     */
    public boolean isSelected(LocalMedia image) {
        for (LocalMedia media : selectImages) {
            if (media.getPath().equals(image.getPath())) {
                return true;
            }
        }
        return false;
    }

    /**
     * 更新图片选择数量
     */

    public void onSelectNumChange(boolean isRefresh) {
        this.refresh = isRefresh;
        boolean enable = selectImages.size() != 0;
        if (enable) {
            tv_ok.setSelected(true);
            id_ll_ok.setEnabled(true);
            if (numComplete) {
                tv_ok.setText(getString(R.string.picture_done_front_num, selectImages.size(),
                        config.selectionMode == PictureConfig.SINGLE ? 1 : config.maxSelectNum));
            } else {
                if (refresh) {
                    tv_img_num.startAnimation(animation);
                }
                tv_img_num.setVisibility(View.VISIBLE);
                tv_img_num.setText(String.valueOf(selectImages.size()));
                tv_ok.setText(getString(R.string.picture_completed));
            }
        } else {
            id_ll_ok.setEnabled(false);
            tv_ok.setSelected(false);
            if (numComplete) {
                tv_ok.setText(getString(R.string.picture_done_front_num, 0,
                        config.selectionMode == PictureConfig.SINGLE ? 1 : config.maxSelectNum));
            } else {
                tv_img_num.setVisibility(View.INVISIBLE);
                tv_ok.setText("原图");
            }
        }
//        updateSelector(refresh);
    }

    /**
     * 更新图片列表选中效果
     *
     * @param isRefresh
     */
    private void updateSelector(boolean isRefresh) {
        if (isRefresh) {
            EventEntity obj = new EventEntity(PictureConfig.UPDATE_FLAG, selectImages, index);
            EventBus.getDefault().post(obj);
        }
    }

    @Override
    public void onAnimationStart(Animation animation) {
    }

    @Override
    public void onAnimationEnd(Animation animation) {
        updateSelector(refresh);
    }

    @Override
    public void onAnimationRepeat(Animation animation) {
    }


    @Override
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.picture_left_back) {
            onBackPressed();
        }
        if (id == R.id.tv_finish) {
            if (config.enableCrop) {
                LocalMedia image = selectImages.size() > 0 ? selectImages.get(0) : null;
                String pictureType = image != null ? image.getPictureType() : "";
                if (pictureType.startsWith(PictureConfig.IMAGE)) {
                    if (config.selectionMode == PictureConfig.SINGLE) {
                        originalPath = image.getPath();
                        startCrop(originalPath);
                    } else {
                        // 是图片和选择压缩并且是多张，调用批量压缩
                        ArrayList<String> cuts = new ArrayList<>();
                        for (LocalMedia media : selectImages) {
                            cuts.add(media.getPath());
                        }
                        startCrop(cuts);
                    }
                }
            } else {
                EventBus.getDefault().post(new EventEntity(PictureConfig.SELECT_FINISH_DATA_FLAG, selectImages));
                finish();
            }
        }
//        if (id == R.id.tv_finish) {
//            // 如果设置了图片最小选择数量，则判断是否满足条件
//            int size = selectImages.size();
//            LocalMedia image = selectImages.size() > 0 ? selectImages.get(0) : null;
//            String pictureType = image != null ? image.getPictureType() : "";
//            if (config.minSelectNum > 0) {
//                if (size < config.minSelectNum && config.selectionMode == PictureConfig.MULTIPLE) {
//                    boolean eqImg = pictureType.startsWith(PictureConfig.IMAGE);
//                    String str = eqImg ? getString(R.string.picture_min_img_num, config.minSelectNum)
//                            : getString(R.string.picture_min_video_num, config.minSelectNum);
//                    ToastManage.s(mContext, str);
//                    return;
//                }
//            } else {
//                onResult(selectImages);
//            }
//        }
    }

    @Override
    public void onResult(List<LocalMedia> images) {
        EventBus.getDefault().post(new EventEntity(PictureConfig.PREVIEW_DATA_FLAG, images));
        // 如果开启了压缩，先不关闭此页面，PictureImageGridActivity压缩完在通知关闭
        if (!config.isCompress) {
            onBackPressed();
        } else {
            showPleaseDialog();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            switch (requestCode) {
                case UCropMulti.REQUEST_MULTI_CROP:
                    List<CutInfo> list = UCropMulti.getOutput(data);
                    setResult(RESULT_OK, new Intent().putExtra(UCropMulti.EXTRA_OUTPUT_URI_LIST,
                            (Serializable) list));
                    finish();
                    break;
                case UCrop.REQUEST_CROP:
                    if (data != null) {
                        setResult(RESULT_OK, data);
                    }
                    finish();
                    break;
            }
        } else if (resultCode == UCrop.RESULT_ERROR) {
            Throwable throwable = (Throwable) data.getSerializableExtra(UCrop.EXTRA_ERROR);
            ToastManage.s(mContext, throwable.getMessage());
        }
    }


    @Override
    public void onBackPressed() {
        closeActivity();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        if (mHandler != null) {
            mHandler.removeCallbacksAndMessages(null);
            mHandler = null;
        }
        if (animation != null) {
            animation.cancel();
            animation = null;
        }
    }

    @Override
    public void onSingleClick() {
        if (!isOddNumber) {
            isOddNumber = true;
            rl_title.setVisibility(View.GONE);
            ll_gallery.setVisibility(View.INVISIBLE);
        } else {
            isOddNumber = false;
            rl_title.setVisibility(View.VISIBLE);
            ll_gallery.setVisibility(View.VISIBLE);
        }

//        onBackPressed();
    }

    public void smoothScrollBy(int position, boolean isRight) {
        int firstPosition = linearLayoutManager.findFirstVisibleItemPosition();
        int lastPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (isRight) {
            rv_gallery.smoothScrollToPosition(galleryAdp.getItemCount() - 1);
        } else {
            if (rv_gallery != null && rv_gallery.getChildAt(position - firstPosition) != null && rv_gallery.getChildAt(lastPosition - position) != null) {
                int left = rv_gallery.getChildAt(position - firstPosition).getLeft();
                int right = rv_gallery.getChildAt(lastPosition - position).getLeft();
                rv_gallery.scrollBy((left - right) / 2, 0);
            }
        }
    }

    public void setSelected(List<LocalMedia> selectionMedias) {
        if (selectionMedias.size() > 0) {
            tv_finish.setBackgroundResource(R.drawable.bg_save_gr);
            tv_finish.setClickable(true);
            tv_finish.setText("完成(" + selectionMedias.size() + ")");
            tv_finish.setClickable(true);
        } else {
            tv_finish.setBackgroundResource(R.drawable.bg_save_back);
            tv_finish.setClickable(false);
            tv_finish.setClickable(false);
            tv_finish.setText("完成");
        }
    }

}
