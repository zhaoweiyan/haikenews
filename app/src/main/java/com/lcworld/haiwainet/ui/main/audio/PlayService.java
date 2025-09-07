package com.lcworld.haiwainet.ui.main.audio;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import android.util.Log;

import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.VideoUtil;
import com.lcworld.haiwainet.ui.home.bean.AppAudioBean;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

import static android.media.AudioManager.AUDIOFOCUS_GAIN;
import static android.media.AudioManager.AUDIOFOCUS_LOSS;
import static android.media.AudioManager.AUDIOFOCUS_LOSS_TRANSIENT;

import java.util.List;

/**
 * 音乐播放后台服务
 * Created by wcy on 2015/11/27.
 */
public class PlayService extends Service implements IjkMediaPlayer.OnPreparedListener, IjkMediaPlayer.OnErrorListener, AudioManager.OnAudioFocusChangeListener, IjkMediaPlayer.OnBufferingUpdateListener {
    private Handler mHandler = new Handler();
    private OnPlayerEventListener mListener;
    private OnPlayerStateListener mStateListener;
    private OnPlayerPauseListener playerPauseListener;
    // 正在播放的歌曲[本地|网络]
    private static BaseSearchBean baseSearchBean;
    private static String mContentId;
    // 正在播放的本地歌曲的序号
    private static int mPlayingPosition;
    private static boolean isOnline = true;
    private OnCompletionNextListener listener;
    private AudioManager mAudioManager;
    // 电话管理器
    private TelephonyManager tm;
    // 监听器对象
    private PhoneListener phoneListener;
    private boolean isPhone;
    private boolean isPressPause;
    private boolean isPlaying;
    private boolean isComplete;
    MediaPlayer mMediaPlayer;

    @Override
    public void onCreate() {
        super.onCreate();
        initPlayer();
        mAudioManager = (AudioManager) getSystemService(AUDIO_SERVICE);
        tm = (TelephonyManager) this.getSystemService(TELEPHONY_SERVICE);
        phoneListener = new PhoneListener();
        try {
            tm.listen(phoneListener, PhoneStateListener.LISTEN_CALL_STATE);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void initPlayer() {
        if (mMediaPlayer == null) {
            mMediaPlayer = new MediaPlayer();
        }
        mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                isPlaying = false;
                isComplete = true;
                if (mListener != null) {
                    mListener.onPlayerPause();
                }
                if (mStateListener != null) {
                    mStateListener.onPlayerPause();
                }
                if (playerPauseListener != null) {
                    playerPauseListener.onPlayFinishPause();
                }
            }
        });
    }

    private final BroadcastReceiver mIntentReceiver = new BroadcastReceiver() {

        @Override
        public void onReceive(final Context context, final Intent intent) {
            handleCommandIntent(intent);
        }
    };

    @Override
    public IBinder onBind(Intent intent) {
        return new PlayBinder();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null || intent.getAction() == null) {
            return START_NOT_STICKY;
        }
        switch (intent.getAction()) {
            case ConstantUtils.ACTION_MEDIA_PLAY_PAUSE:
                playPause();
                break;
            case ConstantUtils.ACTION_MEDIA_NEXT:
//                next(isOnline);
                break;
            case ConstantUtils.ACTION_MEDIA_PREVIOUS:
//                prev(isOnline);
                break;
        }

        return START_STICKY;
    }


    public void setOnPlayEventListener(OnPlayerEventListener listener) {
        mListener = listener;
    }

    public void setOnPlayerStateListener(OnPlayerStateListener listener) {
        mStateListener = listener;
    }

    public interface OnPlayerPauseListener {
        void onPlayFinishPause();
    }

    public void setOnPlayPauseListener(OnPlayerPauseListener listener) {
        playerPauseListener = listener;
    }


    public int play(BaseSearchBean baseSearchBean) {
        try {
            if (mMediaPlayer == null) {
                mMediaPlayer = new MediaPlayer();
            }
            mMediaPlayer.reset();
            if (baseSearchBean != null) {
                String pendantAudioUrl = VideoUtil.getPendantAudioUrl(baseSearchBean);
                if (pendantAudioUrl != null) {
                    mMediaPlayer.setDataSource(VideoUtil.getPendantAudioUrl(baseSearchBean));
                    mMediaPlayer.prepare();
                    if (mListener != null) {
                        mListener.onChange(baseSearchBean);
                    }
                }
            }

            start();
            mAudioManager.requestAudioFocus(this, 3, AudioManager.AUDIOFOCUS_GAIN);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return mPlayingPosition;
    }

    public void seekToInAdvance(long seekToInAdvance) {
        if (mMediaPlayer == null) {
            return;
        }
        mMediaPlayer.seekTo((int) seekToInAdvance);
    }

    public long getCurrentPositionWhenPlaying() {
        if (mMediaPlayer == null) {
            return 0l;
        }
        return mMediaPlayer.getCurrentPosition();
    }

    public void isNextBaseSearch() {
        if (isComplete) {
            isSelctBean();//音频列表，播放完成的点击播放按钮事件
            setPlayState(true, false);
            isComplete = false;
        }
    }

    public void playPause() {
        if (isComplete) {
            isSelctBean();//音频列表，播放完成的点击播放按钮事件
            play(baseSearchBean);
            setPlayState(true, false);
            isComplete = false;
            return;
        }

        if (isPlaying()) {
            pause();
            isPressPause = true;
            setPlayState(false, true);
        } else if (isPause()) {
            resume();
            isPressPause = false;
            setPlayState(true, false);
        }
    }

    public void setPlayState(boolean isPlay, boolean isCancel) {
        if (stateListener != null) {
            stateListener.playState(isPlay, isCancel);
        }
    }


    public void start() {
        isPlaying = true;
        isComplete = false;
        if (mMediaPlayer == null) {
            mMediaPlayer = new MediaPlayer();
        }
        mMediaPlayer.start();
    }

    public MediaPlayer getMediaPlayer() {
        if (mMediaPlayer == null) {
            mMediaPlayer = new MediaPlayer();
        }
        return mMediaPlayer;
    }

    public void pause() {
        if (!isPlaying()) {
            return;
        }
        setPause();
    }

    public void resume() {
        isPlaying = true;
        if (isPlaying()) {
            return;
        }
        mAudioManager.requestAudioFocus(this, 3, 1);
        start();
        if (mListener != null) {
            mListener.onPlayerResume();
        }
        if (mStateListener != null) {
            mStateListener.onPlayerResume();
        }
    }

    public void isSelctBean() {
        if (baseSearchBean != null && baseSearchBean.getVideo() != null && baseSearchBean.getVideo().size() > 0 && baseSearchBean.getVideo().get(0) != null) {
            List<BaseSearchBean> audioList = SharedPrefHelper.getInstance(SoftApplication.softApplication).getAudioList();
            for (int i = 0; i < audioList.size(); i++) {
                if (StringUtil.setStrText(audioList.get(i).getId()).equals(StringUtil.setStrText(baseSearchBean.getId()))) {
                    if (i == audioList.size() - 1) {
                        baseSearchBean = audioList.get(0);
                    } else {
                        baseSearchBean = audioList.get(i + 1);
                    }
                    SharedPrefHelper.getInstance(this).setAudio(baseSearchBean, audioList);
                    break;
                }
            }
        }
    }

    public BaseSearchBean getNowBaseSearchBean() {
        return baseSearchBean;
    }

    public boolean isPlaying() {
        return mMediaPlayer != null && mMediaPlayer.isPlaying() && isPlaying;
    }

    public boolean isPause() {
        return mMediaPlayer != null && !mMediaPlayer.isPlaying();
    }


    public String getAudioId() {
        if (baseSearchBean != null && baseSearchBean.getAppAudioBean() != null) {
            return baseSearchBean.getAppAudioBean().getAudioId();
        }
        return "";
    }

    public String getPlayingTitle() {
        return VideoUtil.getAudioName(baseSearchBean);
    }

    public static String getContentId() {
        return mContentId;
    }

    public static void setContentId(String contentId) {
        PlayService.mContentId = contentId;
    }

    @Override
    public void onAudioFocusChange(int focusChange) {
        switch (focusChange) {
            case AUDIOFOCUS_LOSS:
            case AUDIOFOCUS_LOSS_TRANSIENT:
            case AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK:
                if (isPlaying()) {
                    if (playListener != null) {
                        playListener.playState(false);
                    }
                    if (mListener != null) {
                        mListener.onPlayerPause();
                    }
                    if (mStateListener != null) {
                        mStateListener.onPlayerPause();
                    }
                    pause();
                }
                break;
            case AUDIOFOCUS_GAIN:
//                if (!isPressPause) {
//                    if (playListener != null) {
//                        playListener.playState(true);
//                    }
//                    resume(false);
//                }
                break;
        }
    }

    public void setPause() {
        isPlaying = false;
        mMediaPlayer.pause();
        if (mListener != null) {
            mListener.onPlayerPause();
        }
        if (mStateListener != null) {
            mStateListener.onPlayerPause();
        }

    }

    @Override
    public boolean onUnbind(Intent intent) {
        mListener = null;
        mStateListener = null;
        return true;
    }

    public void stop() {
        if (playerPauseListener != null) {
            playerPauseListener.onPlayFinishPause();
        }

        pause();
        if (mMediaPlayer != null) {
            mMediaPlayer.reset();
            mMediaPlayer.release();
            mMediaPlayer = null;
        }
        stopSelf();
    }


    @Override
    public boolean onError(IMediaPlayer iMediaPlayer, int i, int i1) {
        return true;
    }

    @Override
    public void onPrepared(IMediaPlayer iMediaPlayer) {

    }

    @Override
    public void onBufferingUpdate(IMediaPlayer iMediaPlayer, int i) {

    }

    public class PlayBinder extends Binder {
        public PlayService getService() {
            return PlayService.this;
        }
    }

    private void handleCommandIntent(Intent intent) {
        final String action = intent.getAction();
        switch (action) {
            case ConstantUtils.NEXT_ACTION:
//                next(isOnline);
                break;
            case ConstantUtils.TOGGLEPAUSE_ACTION:
                playPause();
                sendToUpdateUI();
                break;
            case ConstantUtils.STOP_ACTION:
                pause();
                isPressPause = true;
                sendToUpdateUI();
                break;
        }
    }


    @Override
    public void onDestroy() {
        super.onDestroy();
        Intent sevice = new Intent(this, PlayService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(sevice);
        } else {
            startService(sevice);
        }
    }

    public static void updateAppAudioBean(BaseSearchBean bean) {
        if (bean == null) {
            return;
        }
        baseSearchBean = bean;
    }

    public void sendToUpdateUI() {
        //发送广播使用sendBroadcast，需要指定Intent的action来说明发送什么样的广播。
        //Intent里面的参数是action，要和动态注册的广播的actin对应
        Intent intent = new Intent(ConstantUtils.MUSIC_PLAY_STATE);
        sendBroadcast(intent);
    }


    public void setOnCompletionNextListener(OnCompletionNextListener onCompletionNextListener) {
        this.listener = onCompletionNextListener;
    }

    public interface OnCompletionNextListener {
        void onCompletionNext(int position);
    }

    private PlayStateListener stateListener;

    public void setPlayStateListener(PlayStateListener playStateListener) {
        this.stateListener = playStateListener;
    }

    public interface PlayStateListener {
        void playState(boolean play, boolean isCancel);
    }

    private class PhoneListener extends PhoneStateListener {

        // 当电话的呼叫状态发生变化的时候调用的方法
        @Override
        public void onCallStateChanged(int state, String incomingNumber) {
            super.onCallStateChanged(state, incomingNumber);
            try {
                switch (state) {
                    case TelephonyManager.CALL_STATE_IDLE://空闲状态。
                        //继续播放音乐
                        if (isPhone) {
                            resume();
                            isPhone = false;
                        }
                        break;
                    case TelephonyManager.CALL_STATE_RINGING://铃响状态。
                        //暂停播放音乐
                        if (getMediaPlayer().isPlaying()) {
                            pause();
                            isPhone = true;
                        }
                        break;
                    case TelephonyManager.CALL_STATE_OFFHOOK://通话状态
                        if (getMediaPlayer().isPlaying()) {
                            pause();
                            isPhone = true;
                        }
                        break;
                    default:
                        break;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    ShowControlsListener showControlsListener;

    public void setShowControlsListener(ShowControlsListener listener) {
        this.showControlsListener = listener;
    }

    public interface ShowControlsListener {
        void showControls(boolean isShow);
    }


    PlayListener playListener;

    public void setPlayListener(PlayListener listener) {
        this.playListener = listener;
    }

    public interface PlayListener {
        void playState(boolean isPlay);
    }
//    PlayListener playListener;
//
//    public void setPlayListener(PlayListener listener) {
//        this.playListener = listener;
//    }
//
//    public interface PlayListener {
//        void playState(boolean isPlay);
//    }

}

