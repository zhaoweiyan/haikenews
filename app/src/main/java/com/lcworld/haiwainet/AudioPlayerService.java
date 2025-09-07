package com.lcworld.haiwainet;

import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Binder;
import android.os.IBinder;

public class AudioPlayerService extends Service {
    private MediaPlayer mMediaPlayer;
    private boolean mIsPlaying = false;

    public class LocalBinder extends Binder {

        public AudioPlayerService getService() {
            return AudioPlayerService.this;
        }
    }

    private final IBinder mBinder = new LocalBinder();

    @Override
    public IBinder onBind(Intent intent) {

        return mBinder;


    }

    @Override
    public void onCreate() {
        super.onCreate();
        mMediaPlayer = MediaPlayer.create(this, R.raw.qrcode);
        mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mp) {
                mIsPlaying = false;
            }
        });
    }

    public void playPause() {
        if (mIsPlaying) {
            mMediaPlayer.pause();
            mIsPlaying = false;
        } else {
            mMediaPlayer.start();
            mIsPlaying = true;
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        mMediaPlayer.release();
    }
}
