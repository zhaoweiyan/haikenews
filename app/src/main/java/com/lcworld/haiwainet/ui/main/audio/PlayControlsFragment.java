package com.lcworld.haiwainet.ui.main.audio;


import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.VideoUtil;
import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;

public class PlayControlsFragment extends Fragment implements OnPlayerEventListener, PlayService.ShowControlsListener {
    @BindView(R.id.mask)
    SpeedDialOverlayLayout mask;
    @BindView(R.id.fl_play_bar)
    FrameLayout flPlayBar;
    Unbinder unbinder;
    FloatWindow dialog;
    private BaseSearchBean baseSearchBean;

    public static PlayControlsFragment newInstance() {
        return new PlayControlsFragment();
    }

    Handler mHandler = new Handler() {
        @Override
        public void handleMessage(@NonNull Message msg) {
            super.handleMessage(msg);
            if (dialog != null) {
                dialog.dismiss(true);
            }
        }
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.play_controls, container, false);
        unbinder = ButterKnife.bind(this, view);
        int marginLeft = UiUtils.dpToPx(getActivity(), 0);
        int marginBottom = UiUtils.dpToPx(getActivity(), 70);
        dialog = new FloatWindow(getActivity(), marginLeft, marginBottom, new FloatWindow.IOnItemClicked() {
            @Override
            public void onBackItemClick() {
                dialog.openOrCloseMenu(false);
            }

            @Override
            public void onCloseItemClick() {
                mask.hide();
                dialog.openOrCloseMenu(true);
                if (getPlayService() != null) {
                    getPlayService().stop();
                }
                SharedPrefHelper.getInstance(getActivity()).saveIsShowPlayControl(false);
            }

            @Override
            public void onClose() {
                mask.hide();
            }

            @Override
            public void onExpand() {
                mask.show();
            }

            @Override
            public void onPlayPause() {
                getPlayService().playPause();
            }

        });
        if (getPlayService() != null) {
            getPlayService().setOnPlayEventListener(this);
        }
        return view;
    }

    public PlayService getPlayService() {
        return SoftApplication.getPlayService();
    }

    @OnClick({R.id.mask, R.id.fl_play_bar})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.mask:
                dialog.openOrCloseMenu(false);
                break;
        }
    }


    @Override
    public void onChange(BaseSearchBean baseSearchBean) {
        if (dialog != null) {
            this.baseSearchBean = baseSearchBean;
            dialog.setPlayAudioName(VideoUtil.getAudioName(baseSearchBean));
        }
    }

    @Override
    public void onPlayerPause() {
        dialog.setPlayerPause();
    }

    @Override
    public void onPlayerResume() {

    }


    @Override
    public void onDestroyView() {
        super.onDestroyView();
        unbinder.unbind();
    }

    public void packUp() {
        if (dialog.isExpaned) {
            dialog.openOrCloseMenu(false);
        }
    }

    public Boolean isExpaned() {
        LogUtils.d("是否展开=" + dialog.isExpaned + " " + dialog.isDismiss + " " + BaseFloatDailog.isOpenLeft);
        return false;
    }

    public void setShowPlayControl() {
        boolean isShowPlayControl = SharedPrefHelper.getInstance(getActivity()).getIsShowPlayControl();
        if (isShowPlayControl) {
            if (baseSearchBean != null) {
                dialog.show(VideoUtil.getAudioName(baseSearchBean));
            } else {
                dialog.show();
            }
        } else {
            dialog.dismiss();
        }
        if (getPlayService() == null) {
            return;
        }
        if (getPlayService().isPlaying()) {
            getPlayService().setPlayState(true, false);
        } else {
            getPlayService().setPlayState(false, false);
        }
    }

    public Boolean isShowing() {
        if (dialog != null) {
            return dialog.isExpaned;
        }
        return false;
    }

    @Override
    public void showControls(boolean isShow) {
        if (isShow) {
            if (baseSearchBean != null) {
                dialog.show(VideoUtil.getAudioName(baseSearchBean));
            } else {
                dialog.show();
            }
        } else {
            dialog.dismiss();
        }
    }

    public void dialogDismiss() {
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void delayedDismiss() {
        Message message = Message.obtain();
        mHandler.sendMessageDelayed(message, 240);
    }

}