package com.lcworld.haiwainet.ui.home.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.ImageViewState;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.bigpic.photoview.PhotoViewAttacher;

import java.io.File;

import static com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView.ZOOM_FOCUS_CENTER_IMMEDIATE;


public class ScaleImageDetailFragment extends Fragment {
    ProgressBar loading;
    private String mImageUrl;
    private SubsamplingScaleImageView mImageView;
    private ImageView imageView;
    private GestureDetector gestureDetector;
    public static int position;
    private static Activity activity;
    private PhotoViewAttacher mAttacher;
    private String type;
    private boolean isNoBackCurrentPosition;
    public static ScaleImageDetailFragment newInstance(Activity activity, String imageUrl, String type, boolean isNoBackCurrentPosition) {
        final ScaleImageDetailFragment fragment = new ScaleImageDetailFragment();
        final Bundle args = new Bundle();
        args.putString("url", imageUrl);
        args.putString("type", type);
        args.putBoolean("isNoBackCurrentPosition", isNoBackCurrentPosition);
        fragment.setArguments(args);

        ScaleImageDetailFragment.activity = activity;
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mImageUrl = getArguments() != null ? getArguments().getString("url") : null;
        type = getArguments() != null ? getArguments().getString("type") : null;
        isNoBackCurrentPosition = getArguments() != null ? getArguments().getBoolean("isNoBackCurrentPosition"):false;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        final View v = inflater.inflate(R.layout.fragment_scale_image_detail, container, false);
        mImageView = v.findViewById(R.id.imageView);
        imageView = v.findViewById(R.id.img);
        loading = v.findViewById(R.id.loading);
        if (type.contains(".gif")) {
            mImageView.setVisibility(View.GONE);
            imageView.setVisibility(View.VISIBLE);
            loading.setVisibility(View.VISIBLE);
            Glide.with(getActivity()).load(mImageUrl).listener(new RequestListener<Drawable>() {
                @Override
                public boolean onLoadFailed(@Nullable GlideException e, Object model, Target<Drawable> target, boolean isFirstResource) {
                    loading.setVisibility(View.GONE);
                    return false;
                }

                @Override
                public boolean onResourceReady(Drawable resource, Object model, Target<Drawable> target, DataSource dataSource, boolean isFirstResource) {
                    loading.setVisibility(View.GONE);
                    return false;
                }
            }
            ).into(imageView);

//            Glide.with(getActivity()).load(mImageUrl).listener(new RequestListener<String, GlideDrawable>() {
//                @Override
//                public boolean onException(Exception e, String model, Target<GlideDrawable> target, boolean isFirstResource) {
//                    loading.setVisibility(View.GONE);
//                    return false;
//                }
//
//                @Override
//                public boolean onResourceReady(GlideDrawable resource, String model, Target<GlideDrawable> target, boolean isFromMemoryCache, boolean isFirstResource) {
//                    loading.setVisibility(View.GONE);
//                    return false;
//                }
//            }).into(imageView);
            mAttacher = new PhotoViewAttacher(imageView);
            mAttacher.setOnPhotoTapListener(new PhotoViewAttacher.OnPhotoTapListener() {
                @Override
                public void onPhotoTap(View arg0, float arg1, float arg2) {
                    if (isNoBackCurrentPosition){
                        activity.finish();
                    }else {
                        Intent i = new Intent();
                        i.putExtra("result", position);
                        activity.setResult(1000, i);
                        activity.finish();
                        activity.overridePendingTransition(0, 0);
                    }
                }
            });
        } else {
            loading.setVisibility(View.VISIBLE);
            gestureDetector = new GestureDetector(getActivity(), new GestureDetector.SimpleOnGestureListener() {
                @Override
                public boolean onSingleTapConfirmed(MotionEvent e) {
                    if (mImageView.isReady()&&activity!=null) {
                        if (isNoBackCurrentPosition){
                            activity.finish();
                        }else {
                            Intent i = new Intent();
                            i.putExtra("result", position);
                            activity.setResult(1000, i);
                            activity.finish();
                            activity.overridePendingTransition(0, 0);
                        }
                    }
                    return false;
                }

                @Override
                public void onLongPress(MotionEvent e) {
                }

                @Override
                public boolean onDoubleTap(MotionEvent e) {
                    return false;
                }
            });
            mImageView.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return gestureDetector.onTouchEvent(motionEvent);
                }
            });
            mImageView.setMaxScale(10);
            mImageView.setZoomEnabled(true);
            mImageView.setMinimumScaleType(SubsamplingScaleImageView.SCALE_TYPE_CUSTOM);
            mImageView.setVisibility(View.VISIBLE);
            imageView.setVisibility(View.GONE);
            Glide.with(getActivity()).load(mImageUrl).downloadOnly(new SimpleTarget<File>() {
                @Override
                public void onResourceReady(@NonNull File resource, @Nullable Transition<? super File> transition) {
                    // 将保存的图片地址给SubsamplingScaleImageView,这里注意设置ImageViewState设置初始显示比例
                    int sWidth = BitmapFactory.decodeFile(resource.getAbsolutePath()).getWidth();
                    int sHeight = BitmapFactory.decodeFile(resource.getAbsolutePath()).getHeight();
                    WindowManager wm = (WindowManager) getActivity().getSystemService(Context.WINDOW_SERVICE);
                    int height = wm.getDefaultDisplay().getHeight();
                    if (sHeight >= height && sHeight / sWidth >= 3) {
                        mImageView.setMinimumScaleType(SubsamplingScaleImageView.SCALE_TYPE_CENTER_CROP);
                        mImageView.setImage(ImageSource.uri(Uri.fromFile(resource)), new ImageViewState(1.0F, new PointF(0, 0), 0));
                    } else {
                        mImageView.setMinimumScaleType(SubsamplingScaleImageView.SCALE_TYPE_CUSTOM);
                        mImageView.setImage(ImageSource.uri(Uri.fromFile(resource)));
                        mImageView.setDoubleTapZoomStyle(ZOOM_FOCUS_CENTER_IMMEDIATE);
                    }
                    loading.setVisibility(View.GONE);
                }

            });
        }
        return v;
    }

    @Override
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
    }
}
