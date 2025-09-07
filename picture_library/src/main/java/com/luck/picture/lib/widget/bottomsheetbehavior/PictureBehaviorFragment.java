package com.luck.picture.lib.widget.bottomsheetbehavior;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.view.NestedScrollingChild;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.luck.picture.lib.R;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.tools.ScreenUtils;

import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 使用BottomSheetBehavior实现，可以添加其他的fragment
 *
 * @author admin on 2018/9/10.
 */
public class PictureBehaviorFragment extends SelectPictureFragment implements PictureFragment.OnPhotoSelectListener {
    private BottomSheetBehavior<ViewGroup> behavior;
    private View touch_outside;
    private RelativeLayout rl_bottom;
    public LinearLayout id_ll_ok, id_titleBar, ll_origin;
    public TextView picture_title, picture_tv_ok,
            picture_tv_img_num, picture_id_preview;
    private SwitchView addRessSwitch;
    private boolean isFirst = true;
    private int peekHeight;
    private int marginBottom;
    private View mView;
    private int expandState;
    private final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new MyOnGlobalLayoutListener();
    private int screenHeight;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = super.onCreateView(inflater, container, savedInstanceState);
        View root = inflater.inflate(R.layout.fragment_picture_behavior, container, false);
        touch_outside = root.findViewById(R.id.touch_outside);
        rl_bottom = root.findViewById(R.id.rl_bottom);
        id_ll_ok = root.findViewById(R.id.id_ll_ok);
        id_titleBar = root.findViewById(R.id.id_titleBar);
        screenHeight = ScreenUtils.getScreenHeight(getActivity());
        ll_origin = root.findViewById(R.id.ll_origin);
        picture_tv_ok = root.findViewById(R.id.picture_tv_ok);
        picture_id_preview = root.findViewById(R.id.picture_id_preview);
        picture_tv_img_num = root.findViewById(R.id.picture_tv_img_num);
        addRessSwitch = root.findViewById(R.id.address_switch);
        FrameLayout frameLayout = root.findViewById(R.id.root);
        peekHeight = ScreenUtils.dip2px(getActivity(), 350);
        frameLayout.addView(view, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        return root;
    }

    public static boolean isMIUI() {
        String manufacturer = Build.MANUFACTURER;
        //这个字符串可以自己定义,例如判断华为就填写huawei,魅族就填写meizu
        if ("xiaomi".equalsIgnoreCase(manufacturer)) {
            return true;
        }
        return false;
    }


    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        pictureFragment.setOnPhotoSelectListener(this);
        pictureFragment.setBehavior(this);
        this.mView = view;
        pictureFragment.setView(ll_origin, picture_tv_ok, picture_id_preview, picture_tv_img_num);
        initListner(view);
        behavior = BottomSheetBehavior.from((ViewGroup) view.findViewById(R.id.root));
        behavior.setHideable(true);
        behavior.setPeekHeight(peekHeight);
        behavior.setSkipCollapsed(true);
        behavior.setBottomSheetCallback(new MyBottomSheetCallback());
        view.post(new Runnable() {
            @Override
            public void run() {
                if (isFirst) {
                    isFirst = false;
                    behavior.setState(BottomSheetBehavior.STATE_COLLAPSED);
                } else {
                    behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
                }
            }
        });
        setOnCloseListener(new OnCloseListener() {
            @Override
            public void onClose() {
//                if (pictureFragment != null) {
//                    pictureFragment.setSelectImageAllSize();
//                }
                close();
            }
        });
    }

    public int getState() {
        return behavior.getState();
    }

    public void setExpanded() {
        if (mView == null) {
            return;
        }
        mView.post(new Runnable() {
            @Override
            public void run() {
                behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
            }
        });
    }

    public Boolean getPictureTvImgNum() {
        return pictureFragment != null ? pictureFragment.getPictureTvImgNum() : true;
    }


    public void setSwitch(Boolean isopen){
        addRessSwitch.setOpened(isopen);
    }
    private void initListner(View view) {
        view.findViewById(R.id.lin_picture).setOnClickListener(this);
        view.findViewById(R.id.lin_attention).setOnClickListener(this);
        view.findViewById(R.id.lin_huati).setOnClickListener(this);
        view.findViewById(R.id.lin_circle).setOnClickListener(this);
        addRessSwitch.setOpened(false);
        addRessSwitch.setOnStateChangedListener(new SwitchView.OnStateChangedListener() {
            @Override
            public void toggleToOn(SwitchView view) {
                view.toggleSwitch(true); // or false
                imageSelectListener.onClickSheetBottom(4);
            }

            @Override
            public void toggleToOff(SwitchView view) {
                view.toggleSwitch(false); // or false
                imageSelectListener.onClickSheetBottom(5);
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        View view = getView();
        if (view != null) {
            view.getViewTreeObserver().removeGlobalOnLayoutListener(onGlobalLayoutListener);
        }
    }

    @Override
    public void close() {
//        if (pictureFragment != null) {
//            pictureFragment.setSelectImageAllSize();
//        }
        if (onBehaviorSlideListener != null) {
            onBehaviorSlideListener.onVisiable(View.GONE);
            touch_outside.setVisibility(View.GONE);
        }
        if (closeListener != null) {
            closeListener.onBehaviorClose();
        }
        if (behavior != null) {
            behavior.setState(BottomSheetBehavior.STATE_HIDDEN);
        }
    }

//    public void setSelectImageAllSize() {
//        if (pictureFragment != null) {
//            pictureFragment.setSelectImageAllSize();
//        }
//    }

    public void onBackPressed() {
        if (pictureFragment != null && pictureFragment.isVisible()) {
        } else {
//            if (pictureFragment != null) {
//                pictureFragment.setSelectImageAllSize();
//            }
            close();
        }
    }

    @Override
    public void onPhotoSelect(List<LocalMedia> selectImages) {
        if (imageSelectListener != null) {
            imageSelectListener.onPhotoSelect(selectImages);
        }
    }

    @Override
    public void isOrigin(Boolean isOrigin) {
        if (imageSelectListener != null) {
            imageSelectListener.isOrigin(isOrigin);
        }
    }

    public void setSelectImages(List<LocalMedia> selectImages) {
        if (pictureFragment != null) {
            pictureFragment.setSelectImages(selectImages);
        }
    }

    public void setRecyclerVisibility(int visible) {
        if (pictureFragment != null) {
            pictureFragment.setRecyclerVisibility(visible);
        }
    }

    public void setTitleBarGone() {
        if (id_titleBar != null) id_titleBar.setVisibility(View.GONE);
    }

    private class MyBottomSheetCallback extends BottomSheetBehavior.BottomSheetCallback {
        @Override
        public void onStateChanged(View bottomSheet, int newState) {
            if (newState == BottomSheetBehavior.STATE_COLLAPSED) {
                behavior.setState(BottomSheetBehavior.STATE_HIDDEN);
            }
            if (newState == BottomSheetBehavior.STATE_HIDDEN) {
                if (onBehaviorSlideListener != null) {
                    onBehaviorSlideListener.onVisiable(View.GONE);
                    touch_outside.setVisibility(View.GONE);
                }
                PictureBehaviorFragment.super.close();
            }

        }

        @Override
        public void onSlide(View bottomSheet, float slideOffset) {
            Log.e("tag","slideOffset=="+slideOffset);
            if (expandState == 1 && onBehaviorSlideListener != null) {
                onBehaviorSlideListener.onSlide(slideOffset);
                touch_outside.setAlpha(slideOffset);
            }
            if (slideOffset < 0) {
                rl_bottom.setVisibility(View.GONE);
                id_titleBar.setVisibility(View.GONE);
                if (onBehaviorSlideListener != null) {
                    onBehaviorSlideListener.onVisiable(View.GONE);
                    touch_outside.setVisibility(View.GONE);
                }
            }
            if (slideOffset == 1) {
                expandState = 2;
            } else if (slideOffset > 0) {
                expandState = 1;
                if (onBehaviorSlideListener != null) {
                    onBehaviorSlideListener.onVisiable(View.VISIBLE);
                    touch_outside.setVisibility(View.VISIBLE);
                }
                id_titleBar.setVisibility(View.GONE);
                pictureFragment.setVisibility(View.GONE);
                rl_bottom.setVisibility(View.VISIBLE);
            } else if (slideOffset == 0) {
                expandState = 0;
//                behavior.setState(BottomSheetBehavior.STATE_HIDDEN);
            } else {
                if (onBehaviorSlideListener != null) {
                    onBehaviorSlideListener.onVisiable(View.GONE);
                    touch_outside.setVisibility(View.GONE);
                }
                expandState = 0;
                pictureFragment.setVisibility(View.VISIBLE);
                rl_bottom.setVisibility(View.GONE);
            }
        }
    }

    private class MyOnGlobalLayoutListener implements ViewTreeObserver.OnGlobalLayoutListener {
        @Override
        public void onGlobalLayout() {
            updateBehavior();
        }

        /**
         * BottomSheetBehavior#mNestedScrollingChildRef字段保存了嵌套滑动的子滑动View。
         * 所以这里根据当前展示的fragment手动设置一下BottomSheetBehavior#mNestedScrollingChildRef
         */
        private void updateBehavior() {
            View list = null;
            if (pictureFragment != null && pictureFragment.isVisible()) {
                View view = pictureFragment.getView();
                list = findScrollingChild(view);

            }

            if (list != null) {
                try {
                    Field field = BottomSheetBehavior.class.getDeclaredField("mNestedScrollingChildRef");
                    if (field != null) {
                        field.setAccessible(true);
                        field.set(behavior, new WeakReference<>(list));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        private View findScrollingChild(View view) {
            if (view instanceof NestedScrollingChild) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup group = (ViewGroup) view;
                for (int i = 0, count = group.getChildCount(); i < count; i++) {
                    View scrollingChild = findScrollingChild(group.getChildAt(i));
                    if (scrollingChild != null) {
                        return scrollingChild;
                    }
                }
            }
            return null;
        }
    }


    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.lin_picture) {
            behavior.setState(BottomSheetBehavior.STATE_EXPANDED);
            imageSelectListener.onClickSheetBottom(0);
        }
        if (id == R.id.lin_attention) {
            imageSelectListener.onClickSheetBottom(1);
        }
        if (id == R.id.lin_huati) {
            imageSelectListener.onClickSheetBottom(2);
        }
        if (id == R.id.lin_circle) {
            imageSelectListener.onClickSheetBottom(3);
        }

    }

    private OnBehaviorSlideListener onBehaviorSlideListener;

    public interface OnBehaviorSlideListener {
        void onSlide(float slideOffset);

        void onVisiable(int visibility);
    }

    public void setOnBehaviorSlideListener(OnBehaviorSlideListener
                                                   listener) {
        this.onBehaviorSlideListener = listener;
    }

    private OnPhotoSelectListener imageSelectListener;

    public interface OnPhotoSelectListener {
        /**
         * 已选Media回调
         *
         * @param selectImages
         */
        void onPhotoSelect(List<LocalMedia> selectImages);

        void onClickSheetBottom(int position);

        void isOrigin(Boolean isOrigin);
    }

    public void setOnPhotoSelectListener(OnPhotoSelectListener
                                                 imageSelectListener) {
        this.imageSelectListener = imageSelectListener;
    }

}
