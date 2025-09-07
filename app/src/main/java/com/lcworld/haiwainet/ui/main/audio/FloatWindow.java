package com.lcworld.haiwainet.ui.main.audio;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.io.Serializable;
import java.util.List;


public class FloatWindow extends BaseFloatDailog {
    private MarqueeTextview tvAudioName;
    private String playAudioName;
    private Context mContext;
    private static ImageView play_pause;
    private View llAudio;

    public interface IOnItemClicked {
        void onBackItemClick();//返回键按下

        void onCloseItemClick();//关闭键按下

        void onClose();//对话框折叠

        void onExpand();//对话框展开

        void onPlayPause();//播放暂停

    }


    IOnItemClicked itemClickedListener;

    /**
     * 构造函数
     *
     * @param context  上下文
     * @param location 悬浮窗停靠位置，0为左边，1为右边
     * @param callBack 点击按钮的回调
     */
    public FloatWindow(Context context, int location, int defaultY, IOnItemClicked callBack) {
        super(context, location, defaultY);
        this.mContext = context;
        openWidth = UiUtils.dpToPx(context, 291);
        ofFloatValue = 36.0f / 281;
        this.itemClickedListener = callBack;
    }


    public void setPlayAudioName(String playAudioName) {
        this.playAudioName = playAudioName;
        if (tvAudioName != null) {
            if (!TextUtils.isEmpty(playAudioName)) {
                tvAudioName.setText(playAudioName);
            }
        }
    }

    @Override
    protected View getLeftView(LayoutInflater inflater, View.OnTouchListener touchListener) {
        View view = inflater.inflate(R.layout.float_window_left, null);
        tvAudioName = view.findViewById(R.id.tv_audio_name);
        llAudio = view.findViewById(R.id.ll_audio);
        if (!TextUtils.isEmpty(playAudioName)) {
            tvAudioName.setText(playAudioName);
        }
        LinearLayout ll_play_pause = view.findViewById(R.id.ll_play_pause);
        play_pause = view.findViewById(R.id.play_pause);
        if (getPlayService() != null) {
            if (getPlayService().isPlaying()) {
                playPauseState(false);
            } else {
                playPauseState(true);
            }
        }
        llAudio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                List<BaseSearchBean> audioList = SharedPrefHelper.getInstance(mContext).getAudioList();
                if (audioList != null) {
                    TransitIntent.intentAudioDetailsActivity();
                } else {
                    return;
                }
            }
        });
        FrameLayout closeItem = (FrameLayout) view.findViewById(R.id.close_item);
        closeItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                itemClickedListener.onCloseItemClick();
            }
        });
        ll_play_pause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (itemClickedListener != null) {
                    itemClickedListener.onPlayPause();
                }
                setImageViewAnimate(play_pause);
                if (!getPlayService().isPlaying()) {
                    if (itemClickedListener != null) {
                        if (audio_lottie != null) {
                            audio_lottie.cancelAnimation();
                            audio_lottie.pauseAnimation();
                        }
                    }

                } else {
                    if (itemClickedListener != null) {
                        if (audio_lottie != null) {
                            audio_lottie.playAnimation();
                        }
                    }
                }
            }
        });
        return view;
    }

    private void playPauseState(boolean isSelected) {
        play_pause.setSelected(isSelected);
        if (getPlayService() != null) {
            getPlayService().setPlayState(!isSelected, false);
        }
    }


    @Override
    protected View getRightView(LayoutInflater inflater, View.OnTouchListener touchListener) {
        return null;
    }

    @Override
    protected View getLogoView(LayoutInflater inflater) {
        View view = inflater.inflate(R.layout.float_window_logo, null);
        audio_lottie = view.findViewById(R.id.audio_lottie);
        if (getPlayService() != null && getPlayService().isPlaying()) {
            audio_lottie.loop(true);
            audio_lottie.playAnimation();
        } else {
            audio_lottie.cancelAnimation();
            audio_lottie.pauseAnimation();
        }
        return view;
    }

    @Override
    protected void resetLogoViewSize(int hintLocation, View logoView) {
        logoView.setScaleX(1);
        logoView.setScaleY(1);
    }

    @Override
    protected void dragingLogoViewOffset(View logoView, boolean isDraging, boolean isResetPosition, float offset) {
    }

    @Override
    public void shrinkLeftLogoView(View smallView) {
    }

    @Override
    public void shrinkRightLogoView(View smallView) {
    }

    @Override
    public void leftViewOpened(View leftView) {
        tvAudioName = leftView.findViewById(R.id.tv_audio_name);
        playAudioName = getPlayService().getPlayingTitle();
        if (!TextUtils.isEmpty(playAudioName)) {
            tvAudioName.setText(playAudioName);
        }
        play_pause = leftView.findViewById(R.id.play_pause);
        if (getPlayService().isPlaying()) {
            playPauseState(false);
        } else {
            playPauseState(true);
        }
        isOpenLeft = true;

        LinearLayout ll_audio = leftView.findViewById(R.id.ll_audio);
        LinearLayout lin_inter = leftView.findViewById(R.id.lin_inter);
        final AnimatorSet animatorSet = new AnimatorSet();
        ll_audio.setPivotX(0);
        animatorSet.playTogether(
                ObjectAnimator.ofFloat(ll_audio, "scaleX", ofFloatValue, 1)
                        .setDuration(300)
        );
        animatorSet.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animator) {
                lin_inter.setVisibility(View.GONE);
            }

            @Override
            public void onAnimationEnd(Animator animator) {
                lin_inter.setVisibility(View.VISIBLE);
            }

            @Override
            public void onAnimationCancel(Animator animator) {

            }

            @Override
            public void onAnimationRepeat(Animator animator) {

            }
        });
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat(ll_audio, "translationX", 0f, translationX);
//      设置移动时间
        objectAnimator.setDuration(250);
//      开始动画
        objectAnimator.start();

        animatorSet.start();
        this.itemClickedListener.onExpand();
    }

    @Override
    public void rightViewOpened(View rightView) {
        this.itemClickedListener.onExpand();
    }

    @Override
    public void leftOrRightViewClosed(View smallView) {
        isOpenLeft = false;
        audio_lottie = smallView.findViewById(R.id.audio_lottie);
        if (getPlayService().isPlaying()) {
            audio_lottie.loop(true);
            audio_lottie.playAnimation();
        } else {
            audio_lottie.cancelAnimation();
            audio_lottie.pauseAnimation();
        }

        this.itemClickedListener.onClose();
    }

    @Override
    protected void onPlayPause() {
        setPlayerPause();
    }

    @Override
    protected void onDestoryed() {
        if (isApplictionDialog()) {
            if (getContext() instanceof Activity) {
                dismiss();
            }
        }
    }

    public void show(String info) {
        super.show();
        if (tvAudioName != null) {
            if (!TextUtils.isEmpty(info)) {
                tvAudioName.setText(info);
            }
        }
    }

    private void setImageViewAnimate(final ImageView imageView) {
        ObjectAnimator objectAnimator = ObjectAnimator.ofFloat(imageView, "rotation", 0f, 90f);
        ObjectAnimator scaleX = ObjectAnimator.ofFloat(imageView, "scaleX", 1f, 0f);
        ObjectAnimator scaleY = ObjectAnimator.ofFloat(imageView, "scaleY", 1f, 0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(scaleX, scaleY, objectAnimator);
        animatorSet.setDuration(300);
        animatorSet.start();
        objectAnimator.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animator) {

            }

            @Override
            public void onAnimationEnd(Animator animator) {
                if (getPlayService() != null) {
                    if (getPlayService().isPlaying()) {
                        imageView.setSelected(false);
                    } else {
                        imageView.setSelected(true);
                    }
                }
                ObjectAnimator objectAnimator = ObjectAnimator.ofFloat(imageView, "rotation", 90f, 0f);
                objectAnimator.start();
                ObjectAnimator scaleX1 = ObjectAnimator.ofFloat(imageView, "scaleX", 0f, 1f);
                ObjectAnimator scaleY1 = ObjectAnimator.ofFloat(imageView, "scaleY", 0f, 1f);
                AnimatorSet animatorSet1 = new AnimatorSet();
                animatorSet1.play(scaleX1).with(scaleY1);
                animatorSet1.setDuration(300);
                animatorSet1.start();
            }

            @Override
            public void onAnimationCancel(Animator animator) {

            }

            @Override
            public void onAnimationRepeat(Animator animator) {

            }
        });

    }

    public void setPlayerPause() {
        if (!isOpenLeft) {
            if (getPlayService() != null && getPlayService().isPlaying()) {
                audio_lottie.loop(true);
                audio_lottie.playAnimation();
            } else {
                audio_lottie.cancelAnimation();
                audio_lottie.pauseAnimation();
            }
        } else {
            if (getPlayService() != null) {
                if (getPlayService().isPlaying()) {
                    playPauseState(false);
                } else {
                    playPauseState(true);
                }
            }
        }
    }
}
