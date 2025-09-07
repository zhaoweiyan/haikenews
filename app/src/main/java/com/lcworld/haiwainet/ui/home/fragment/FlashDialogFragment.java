package com.lcworld.haiwainet.ui.home.fragment;


import android.app.Activity;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.RecyclerView;


import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.BoldTextView;
import com.lcworld.haiwainet.framework.widget.jzvd.LiveJzvdStd;
import com.lcworld.haiwainet.framework.widget.RoundShopImageView;
import com.lcworld.haiwainet.framework.widget.customlive.JZTextureView;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilBitmap;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilScreenCapture;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.SplashItemAdapter;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.home.manager.DkVideoView;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.render.TextureRenderView;

/**
 *
 */
public class FlashDialogFragment extends DialogFragment {

    private Activity context;
    @BindView(R.id.iv_bg)
    RoundShopImageView ivBg;
    @BindView(R.id.rl_bg)
    RelativeLayout rlBg;
    @BindView(R.id.rv_shop)
    RecyclerView rvShop;
    @BindView(R.id.tv_top)
    BoldTextView tvTop;
    //    @BindView(R.id.smart_refresh_layout)
//    SmartRefreshLayout smartRefreshLayout;
    private int currentPage = 1;
    private SplashItemAdapter mAdapter;
    private List<FlashBean> flashBeans = new ArrayList<>();
    private String liveId;
    protected static Timer UPDATE_PROGRESS_TIMER;
    protected ProgressTimerTask mProgressTimerTask;
    private String flashCommentType, cover;
    private IAdapterListener iAdapterListener;
    private boolean isVerticaVideo;
    private DkVideoView jzVerticaVideo;
    private Handler mHandler;

    public static FlashDialogFragment newInstance(Activity context, String cover, String liveId, String flashCommentType, DkVideoView jzHorVideo, DkVideoView jzVerticaVideo, boolean isVerticaVideo) {
        FlashDialogFragment fragment = new FlashDialogFragment();
        fragment.context = context;
        fragment.cover = cover;
        fragment.liveId = liveId;
        fragment.flashCommentType = flashCommentType;
        fragment.jzVerticaVideo = jzVerticaVideo;//竖屏播放器
        fragment.isVerticaVideo = isVerticaVideo;
        return fragment;
    }


    public FlashDialogFragment setOnItemClick(IAdapterListener iAdapterListener) {
        this.iAdapterListener = iAdapterListener;
        return this;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.FlashBottomDialog);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View contentView = View.inflate(getActivity(), R.layout.dialog_splash, null);
        return contentView;

    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);

        rvShop.setLayoutManager(new WrapContentLinearLayoutManager(getActivity()));
        mAdapter = new SplashItemAdapter(getActivity(), flashBeans);
        rvShop.setAdapter(mAdapter);
        tvTop.setmTextboldwidth(1);
        mAdapter.setOnItemClick(new IAdapterListener() {
            @Override
            public void onClick(Object o, int pos) {
                if (o instanceof FlashBean) {
                    FlashBean flashBean = (FlashBean) o;
                    if (flashBean != null) {
                        if (iAdapterListener != null) {
                            iAdapterListener.onClick(flashBean, 0);
                        }
                        dismiss();
                    }
                }
            }
        });
        mHandler=new Handler();
        UPDATE_PROGRESS_TIMER = new Timer();
        mProgressTimerTask = new ProgressTimerTask();
        if (isVerticaVideo) {
            UPDATE_PROGRESS_TIMER.schedule(mProgressTimerTask, 0, 300);
        } else {
            UPDATE_PROGRESS_TIMER.schedule(mProgressTimerTask, 0, 10000);
        }
        loadData(currentPage);
    }

    /**
     * 加载数据
     *
     * @param pageNum 页
     */
    private void loadData(int pageNum) {
        if (liveId != null)
            RetrofitUtils.getBaseAppInstance().loadFlashList(liveId, flashCommentType, pageNum).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<FlashBean>>>(null) {

                @Override
                public void onFailed(String message) {
                    ToastUtil.showShort(StringUtil.setStrText(message));
                }

                @Override
                public void onSuccess(BaseDataResponse<List<FlashBean>> baseResponse) {
                    if (baseResponse == null || baseResponse.getData() == null) {
                        return;
                    }
                    flashBeans.clear();
                    flashBeans.addAll(baseResponse.getData());
                    mAdapter.setData(flashBeans);
                    ;
                }
            });
    }

    @OnClick({R.id.iv_close})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_close:
                dismiss();
                break;
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        Window window = getDialog().getWindow();
        if (window == null) {
            return;
        }
        window.setBackgroundDrawableResource(android.R.color.transparent);
        /*底部显示*/
        WindowManager.LayoutParams params = window.getAttributes();
        DisplayMetrics dm = new DisplayMetrics();
        window.getWindowManager().getDefaultDisplay().getMetrics(dm);
        int widthPixels = dm.widthPixels;
        int heightPixels = dm.heightPixels;
        params.width = widthPixels;
        params.height = heightPixels * 2 / 4;
        params.gravity = Gravity.BOTTOM;
        params.dimAmount = 0.0f;
        window.setAttributes(params);

    }

    public class ProgressTimerTask extends TimerTask {
        @Override
        public void run() {
            mHandler.post(() -> {
                setBlurBitmap();
            });
        }

        public void setPeriod(long period) {
            //更改执行频率
            setDeclaredField(TimerTask.class, this, "period", period);
        }

        //通过反射修改字段的值
        boolean setDeclaredField(Class<?> clazz, Object obj,
                                 String name, Object value) {
            try {
                Field field = clazz.getDeclaredField(name);
                field.setAccessible(true);
                field.set(obj, value);
                return true;
            } catch (Exception ex) {
                ex.printStackTrace();
                return false;
            }
        }
    }

    public void setBlurBitmap() {
        if (isVerticaVideo) {
            //要执行的操作
            if (jzVerticaVideo != null && jzVerticaVideo.getRanderView() != null && jzVerticaVideo.getRanderView().getBitmap() != null) {
                TextureRenderView jzTextureView = jzVerticaVideo.getRanderView();
                Bitmap bitmap = jzTextureView.getBitmap();
                setIntoBlurBitmap(bitmap, false);
            } else {
                cancelProgressTimer();
                UPDATE_PROGRESS_TIMER = new Timer();
                mProgressTimerTask = new ProgressTimerTask();
                UPDATE_PROGRESS_TIMER.schedule(mProgressTimerTask, 0, 10000);
                mProgressTimerTask.setPeriod(60000);
                Bitmap bitmap = UtilScreenCapture.getDrawing(context);
                setIntoBlurBitmap(bitmap, true);
            }
        } else {
            Bitmap bitmap = UtilScreenCapture.getDrawing(context);
            setIntoBlurBitmap(bitmap, false);
        }
    }


    private void setIntoBlurBitmap(Bitmap bitmap, Boolean allDraw) {
        if (bitmap == null) {
            setCover();
        } else {
            int w = bitmap.getWidth(); // 得到图片的宽，高
            int h = bitmap.getHeight();
            int cropWidth = w;// 裁切后所取的正方形区域边长
            int cropHeight = h;
            Bitmap cropBitmap = null;
//            if(allDraw){
//                cropBitmap=Bitmap.createBitmap(bitmap, 0, h / 3, cropWidth, cropHeight / 3, null, false);
//            }else{
            cropBitmap = Bitmap.createBitmap(bitmap, 0, h / 2, cropWidth, cropHeight / 2, null, false);
//            }

            if (ivBg != null) {
                if (cropBitmap != null) {
                    // 将截屏Bitma放入ImageView
                    ivBg.setImageBitmap(cropBitmap);
                    // 将ImageView进行高斯模糊【25是最高模糊等级】【0x77000000是蒙上一层颜色，此参数可不填】
                    UtilBitmap.blurImageView(context, cropBitmap, ivBg, rlBg, 25, 0x802B2727);
                } else {
                    // 获取的Bitmap为null时
                    setCover();
                }
            }
        }

    }

    private void setCover() {
        ivBg.setBackgroundColor(0x802B2727);
    }


    public void cancelProgressTimer() {
        if (UPDATE_PROGRESS_TIMER != null) {
            UPDATE_PROGRESS_TIMER.cancel();
            UPDATE_PROGRESS_TIMER = null;
        }
        if (mProgressTimerTask != null) {
            mProgressTimerTask.cancel();
            mProgressTimerTask = null;
        }
    }

    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        cancelProgressTimer();
    }
}
