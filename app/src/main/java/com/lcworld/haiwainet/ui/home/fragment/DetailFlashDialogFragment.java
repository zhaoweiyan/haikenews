package com.lcworld.haiwainet.ui.home.fragment;


import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.BoldTextView;
import com.lcworld.haiwainet.framework.widget.MaxHeightRecyclerView;
import com.lcworld.haiwainet.framework.widget.RoundShopImageView;
import com.lcworld.haiwainet.framework.widget.customlive.JZTextureView;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilBitmap;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilScreenCapture;
import com.lcworld.haiwainet.framework.widget.jzvd.LiveJzvdStd;
import com.lcworld.haiwainet.ui.home.WrapContentLinearLayoutManager;
import com.lcworld.haiwainet.ui.home.adapter.NewsSplashItemAdapter;
import com.lcworld.haiwainet.ui.home.adapter.SplashItemAdapter;
import com.lcworld.haiwainet.ui.home.bean.FlashBean;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.view.taglayout.FlowLayoutTiktok;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import xyz.doikki.videoplayer.util.PlayerUtils;

/**
 * 图文详情里的闪屏弹窗
 * 流式布局
 */
public class DetailFlashDialogFragment extends DialogFragment {

    private Context mContext;
    //    @BindView(R.id.rv_shop)
//    RecyclerView rvShop;
    @BindView(R.id.tv_top)
    BoldTextView tvTop;
    @BindView(R.id.rl_bg)
    RelativeLayout rlBg;
    private int currentPage = 1;
    private NewsSplashItemAdapter mAdapter;
    private List<NewsFlashBean> flashBeans = new ArrayList<>();
    private String newsId;
    private IAdapterListener iAdapterListener;
    private Handler mHandler;

    public static DetailFlashDialogFragment newInstance(Context context, String newsId, List<NewsFlashBean> flashBeans) {
        DetailFlashDialogFragment fragment = new DetailFlashDialogFragment();
        fragment.mContext = context;
        fragment.newsId = newsId;
        fragment.flashBeans.clear();
        fragment.flashBeans.addAll(flashBeans);
        return fragment;
    }


    public DetailFlashDialogFragment setOnItemClick(IAdapterListener iAdapterListener) {
        this.iAdapterListener = iAdapterListener;
        return this;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_TITLE, R.style.FlashCommentBottomDialog);
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View contentView = View.inflate(getActivity(), R.layout.dialog_news_flash_comment, null);
        return contentView;

    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ButterKnife.bind(this, view);
//        rvShop.setMaxHeight(ScreenUtil.dip2px(requireContext(),656f));
//        rvShop.setLayoutManager(new WrapContentLinearLayoutManager(getActivity()));
//        mAdapter = new NewsSplashItemAdapter(getActivity(), flashBeans, false);
//        rvShop.setAdapter(mAdapter);
//        tvTop.setmTextboldwidth(1);
//        mAdapter.setOnItemClick(new IAdapterListener() {
//            @Override
//            public void onClick(Object o, int pos) {
//                if (o instanceof NewsFlashBean) {
//                    NewsFlashBean flashBean = (NewsFlashBean) o;
//                    if (flashBean != null) {
//                        if (iAdapterListener != null) {
//                            iAdapterListener.onClick(flashBean, 0);
//                        }
//                        dismiss();
//                    }
//                }
//            }
//        });
//        mAdapter.setData(flashBeans);
        FlowLayoutTiktok flowLayoutTiktok = view.findViewById(R.id.flow_layout);
        if (flashBeans != null && flashBeans.size() > 0) {
            for (NewsFlashBean flashBeanItem : flashBeans) {
                if (flashBeanItem != null && flashBeanItem.getContent() != null) {
                    TextView tv = (TextView) LayoutInflater.from(getActivity()).inflate(R.layout.tv_flash,
                            flowLayoutTiktok, false);
                    tv.setText(flashBeanItem.getContent());
                    int dp8 = ScreenUtil.dip2px(mContext, 8f);
                    int dp15 = ScreenUtil.dip2px(mContext, 15f);
                    int dp30 = ScreenUtil.dip2px(mContext, 30f);
                    if (flashBeanItem.getContent().length() > 60) {
                        tv.setPadding(dp30, dp8, dp30, dp8);
                    } else {
                        tv.setPadding(dp15, dp8, dp15, dp8);
                    }
                    tv.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            if (iAdapterListener != null) {
                                iAdapterListener.onClick(flashBeanItem, 0);
                                dismiss();
                            }
                        }
                    });
                    flowLayoutTiktok.addView(tv);
                }
            }
        }

        getDialog().getWindow().getDecorView().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                ViewGroup.LayoutParams params = getDialog().getWindow().getDecorView().findViewById(android.R.id.content).getLayoutParams();
                int contentHeight = view.getMeasuredHeight();
                int maxHeight = (int) (ScreenUtil.getScreenHeight(mContext) * 0.45);

                int dialogHeight = Math.max(ScreenUtil.dip2px(mContext, 215), Math.min(maxHeight, contentHeight));

                if (params.height != dialogHeight) {
                    params.height = dialogHeight;
                    getDialog().getWindow().getDecorView().findViewById(android.R.id.content).setLayoutParams(params);
                }

                // Remove the listener to avoid redundant calls
                getDialog().getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        });
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                rlBg.setVisibility(View.VISIBLE);
            }
        },200);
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
        /*底部显示*/
        WindowManager.LayoutParams params = window.getAttributes();
        DisplayMetrics dm = new DisplayMetrics();
        window.getWindowManager().getDefaultDisplay().getMetrics(dm);
        int widthPixels = dm.widthPixels;
        int heightPixels = dm.heightPixels;
        params.width = widthPixels;
        params.height = WindowManager.LayoutParams.WRAP_CONTENT;
        params.gravity = Gravity.BOTTOM;
        window.setAttributes(params);
    }


    @Override
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
    }
}
