package com.lcworld.haiwainet.framework.widget.newspapers;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.ShowListView;
import com.lcworld.haiwainet.ui.home.adapter.DateListAdapter;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.view.NumberProgressBar;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class DatePopupWindow extends PopupWindow {
    private Context mContext;
    private OnItemClickListener mListener;
    private View mView;
    private ShowListView mMyListView;
    private DateListAdapter mAdapter;
    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日");
    // 报系切换状态值，false：人民日报，true:海外版
    private boolean mSysFlag = false;
    // 下载定时任务
    private Timer timer = new Timer();
    private TimerTask task;
    private NumberProgressBar progressbar;
    private ImageView downloadIv;
    private TextView tv;
    private int counter = 0;
    public Handler mHandler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case Constants.MSG_FRAGMENTDOWNLOAD_CLICK:

                    downloadIv = (ImageView) mMyListView.getChildAt(msg.arg1).findViewById(R.id.newspaper_download);
                    progressbar = (NumberProgressBar) mMyListView.getChildAt(msg.arg1).findViewById(R.id.newspaper_numberprogressbar);
                    tv = (TextView) mMyListView.getChildAt(msg.arg1).findViewById(R.id.newspaper_offline);
                    // 开始下载
                    downloadIv.setVisibility(View.GONE);
                    progressbar.setVisibility(View.VISIBLE);
                    tv.setVisibility(View.GONE);
                    // 启动定时器
                    startTimer();
                    break;
                case 1:
                    Random rand = new Random();
                    int i = rand.nextInt(10);
                    progressbar.incrementProgressBy(i);
                    counter = counter + i;
                    if (counter > 100) {
                        progressbar.setProgress(0);
                        stopTimer();
                        // 下载完成
                        downloadIv.setVisibility(View.GONE);
                        progressbar.setVisibility(View.GONE);
                        tv.setVisibility(View.VISIBLE);
                        ToastUtil.showToast(mContext, "离线下载成功");
                        if (mAdapter != null) {
                            mAdapter.setIsDownloading(false);
                        }
                    }
                    break;
                case Constants.MSG_FRAGMENTDOWNLOAD_CLICK_FAIL:
                    stopTimer();
                    ToastUtil.showToast(mContext, "离线下载失败");
                    if (mAdapter != null) {
                        mAdapter.setIsDownloading(false);
                    }
                    downloadIv.setVisibility(View.VISIBLE);
                    progressbar.setVisibility(View.GONE);
                    tv.setVisibility(View.GONE);
                    break;
            }
        }
    };

    public DatePopupWindow(Activity context, OnItemClickListener listener) {
        super(context);
        mContext = context;
        mListener = listener;

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mView = inflater.inflate(R.layout.newspaper_date, null);
        mMyListView = (ShowListView) mView.findViewById(R.id.newspaper_date_listview);

        mMyListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                mListener.listener(position);
                dismiss();
            }
        });

        this.setContentView(mView);
        this.setWidth(LayoutParams.MATCH_PARENT);
        this.setHeight(LayoutParams.WRAP_CONTENT);
        this.setFocusable(true);
        ColorDrawable dw = new ColorDrawable(0xb0000000);
        this.setBackgroundDrawable(dw);

    }

    private void startTimer() {
        if (timer != null && task != null) {
            timer.cancel();
            task.cancel();
            timer = null;
            task = null;
            counter = 0;
        }
        if (timer == null) {
            timer = new Timer();
        }
        if (task == null) {
            task = new TimerTask() {

                @Override
                public void run() {
                    Message message = new Message();
                    message.what = 1;
                    mHandler.sendMessage(message);
                }
            };
        }
        if (timer != null && task != null) {
            timer.schedule(task, 2000, 1000);
        }
    }

    private void stopTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
        if (task != null) {
            task.cancel();
            task = null;
        }
        counter = 0;
    }

    public interface OnItemClickListener {
        void listener(int pos);
    }

    public void setValue(Handler handler, List<TitleBean> list, int [] metrics) {
        mAdapter = new DateListAdapter(mContext, handler, mHandler, list, mSysFlag, metrics);
        mMyListView.setAdapter(mAdapter);
    }

    /**
     * 设置当前是人民日报版，还是海外版
     */
    public void setSysFlag(boolean bool) {
        mSysFlag = bool;
    }

    public void showPopWindow(View view) {
        showAsDropDown(view, 0, 0);
    }


}
