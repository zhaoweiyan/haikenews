package com.lcworld.haiwainet.ui.home.fragment.newspapers;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.core.view.GestureDetectorCompat;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.newspapers.MyButton;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutItemBean;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/11/11.
 * 描述 版面
 */

public class PlaceholderFragment extends BaseFragment<TestModel, TestView, TestPresenter> implements TestView {

    private static final String ARG_SECTION_NUMBER = "section_number";
    private static final String ARG_SECTION_BEAN = "bean";
    private static final String ARG_SECTION_HWBEAN = "hwbean";
    private static final String ARG_SECTION_TYPE = "type";

    private ImageView ivImg;
    private RelativeLayout llLinear;
    private GestureDetectorCompat mDetector;

    private LayoutBean bean;
    private LayoutBean hwBean;
    private boolean isHw;   //0国内版   1海外版
    private int number;

    // 当前点击版面对应的参数
    private String mCurrentNewsid = "";
    private String mCurrentDetailUrl = "";
    private String mCurrentShareUrl = "";
    private String mCurrentShareTitle = "";

    private MyButton selectView;
    private List<MyButton> mBtnShadeList;

    public static PlaceholderFragment newInstance(int sectionNumber, boolean type, LayoutBean bean, LayoutBean hwBean) {
        PlaceholderFragment fragment = new PlaceholderFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_SECTION_NUMBER, sectionNumber);
        args.putBoolean(ARG_SECTION_TYPE, type);
        args.putSerializable(ARG_SECTION_BEAN, (Serializable) bean);
        args.putSerializable(ARG_SECTION_HWBEAN, (Serializable) hwBean);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fragment_layout, container, false);
        return mView;
    }

    @Override
    public void initView(View view) {
        Bundle bundle = getArguments();
        if (bundle != null) {
            number = bundle.getInt(ARG_SECTION_NUMBER);
            isHw = bundle.getBoolean(ARG_SECTION_TYPE, true);
            bean = (LayoutBean) bundle.getSerializable(ARG_SECTION_BEAN);
            hwBean = (LayoutBean) bundle.getSerializable(ARG_SECTION_HWBEAN);
        }
        ivImg = (ImageView) mView.findViewById(R.id.iv_img);
        llLinear = (RelativeLayout) mView.findViewById(R.id.ll_linear);

        DisplayMetrics dm = new DisplayMetrics();
        // 获取屏幕信息
        mActivity.getWindowManager().getDefaultDisplay().getMetrics(dm);
        int screenWidth = dm.widthPixels;
        int screenHeigh = dm.heightPixels;

//        ViewTreeObserver viewTreeObserver = ivImg.getViewTreeObserver();
//        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
//
//            @Override
//            public boolean onPreDraw() {
//                height_image = ivImg.getHeight();
//                width_image = ivImg.getWidth();
//                return true;
//            }
//        });

    }

    @Override
    public void dealLogicAfterInits() {
        mDetector = new GestureDetectorCompat(mActivity, new MyGestureListener());

        mBtnShadeList = new ArrayList<>();

        //阴影占10dp，所以内部padding间距需要加大，外部间距需要缩小
        LogUtils.d("llNewspapersHeight=3=" + AppUtils.getMeasureHeight(llLinear));
        if (isHw) {
            if (hwBean != null) {
                llLinear.setPadding(ScreenUtil.dip2px(mActivity, 12),
                        ScreenUtil.dip2px(mActivity, 18),
                        ScreenUtil.dip2px(mActivity, 12),
                        ScreenUtil.dip2px(mActivity, 46));

                GlideUtil.showPaperImage(hwBean.getPagePic(), ivImg);
            }
        } else {
            if (bean != null) {
                llLinear.setPadding(ScreenUtil.dip2px(mActivity, 22),
                        ScreenUtil.dip2px(mActivity, 34),
                        ScreenUtil.dip2px(mActivity, 22),
                        ScreenUtil.dip2px(mActivity, 50));
                GlideUtil.showPaperImage(bean.getPagePic(), ivImg);
            }
        }
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) ivImg.getLayoutParams();
        params.height = Constants.PAPER_HEIGHT;
        params.width = Constants.PAPER_WIDTH;
        ivImg.setLayoutParams(params);
        addBtnShade();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    /**
     * 手势操作
     */
    class MyGestureListener extends GestureDetector.SimpleOnGestureListener {

        private double downX = 0, downY = 0, upX = 0, upY = 0;

        @Override
        public boolean onSingleTapUp(MotionEvent event) {
            upX = event.getX();
            upY = event.getY();
            if (Math.abs(upX - downX) < 5 || Math.abs(upY - downY) < 5) {
//                if (selectView != null) {
//                     if (isHw) {
//                        selectView.setPaintColor(0x66000000);
//                        selectView.invalidate();
//                        LayoutItemBean bean = selectView.getItemBean();
//                         if (bean!=null){
//                             clickToDetail(bean.getId());
//                         }
//                    } else {
//                         HWLayoutItemBean beanHw = selectView.getItemBeanHW();
//                         if (bean!=null){
//                             clickToHWDetail(beanHw.getNewsid(),beanHw.getDetail_url(),beanHw.getShare_url(),beanHw.getTitle());
//                         }
//                    }
//                }

//                if(selectView != null){
//                    selectView.setPaintColor(Color.TRANSPARENT);
//                    selectView.invalidate();
//                    selectView = null;
//                }

            }
            return super.onSingleTapUp(event);
        }

        @Override
        public boolean onScroll(MotionEvent e1, MotionEvent e2,
                                float distanceX, float distanceY) {
            return super.onScroll(e1, e2, distanceX, distanceY);
        }

        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX,
                               float velocityY) {
            return super.onFling(e1, e2, velocityX, velocityY);
        }

        @Override
        public boolean onDown(MotionEvent event) {
            downX = event.getX();
            downY = event.getY();
            return super.onDown(event);
        }
    }

    /**
     * 添加点击遮罩
     */
    public void addBtnShade() {
        if (!isHw) {
            if (bean != null && bean.getItems() != null && bean.getItems().size() != 0) {
                for (int i = 0; i < bean.getItems().size(); i++) {
                    final LayoutItemBean itemBean = bean.getItems().get(i);
                    if (!TextUtils.isEmpty(itemBean.getPoints())) {
                        int[] xy = getXYfromStr(itemBean.getPoints());
                        String pointStr = itemBean.getPoints();
                        ArrayList<PointF> pinList = getPointListFromPointStr(pointStr);

                        // 根据得到的xy坐标，计算margin值
                        final MyButton btn = new MyButton(mActivity);
                        btn.init(pinList, itemBean);
                        btn.setBackgroundColor(Color.TRANSPARENT);

                        btn.setOnTouchListener(new View.OnTouchListener() {
                            private float lastX;
                            private float lastY;

                            @Override
                            public boolean onTouch(View v, MotionEvent event) {
                                btn.setEnabled(true);
                                mCurrentNewsid = itemBean.getMyId();
                                mDetector.onTouchEvent(event);
                                switch (event.getAction()) {
                                    case MotionEvent.ACTION_DOWN:
                                        lastX = event.getX();
                                        lastY = event.getY();
                                        if (getSelectView(event)) {
                                            if (selectView != null) {
//                                                selectView.setPaintColor(getResources().getColor(R.color.tans_60));
                                                selectView.setPaintColor(getResources().getColor(R.color.tans_0));
                                                selectView.invalidate();
                                            }
                                            return true;
                                        }
                                        break;

                                    case MotionEvent.ACTION_CANCEL:
                                    case MotionEvent.ACTION_UP:
                                        if (selectView != null) {
                                            selectView.setPaintColor(Color.TRANSPARENT);
                                            selectView.invalidate();
                                            if (Math.abs(lastX - event.getX()) < 12 && Math.abs(lastY - event.getY()) < 12) {
                                                LayoutItemBean bean = selectView.getItemBean();
                                                clickToDetail(bean.getContentCode());
                                            }
                                            selectView = null;
                                        }


                                        break;
                                }
                                return false;
                            }
                        });
                        RelativeLayout.LayoutParams param = new RelativeLayout.LayoutParams(
                                RelativeLayout.LayoutParams.MATCH_PARENT,
                                RelativeLayout.LayoutParams.MATCH_PARENT);
                        mBtnShadeList.add(btn);
                        llLinear.addView(btn, param);
                    }
                }
            }
        } else {
            if (hwBean != null && hwBean.getItems() != null && hwBean.getItems().size() != 0) {
                for (int i = 0; i < hwBean.getItems().size(); i++) {
                    final LayoutItemBean itemBean = hwBean.getItems().get(i);
                    if (!TextUtils.isEmpty(itemBean.getPoints())) {
                        int[] xy = getXYfromStr(itemBean.getPoints());
                        String pointStr = itemBean.getPoints();
                        ArrayList<PointF> pinList = getPointListFromPointStr(pointStr);
                        // 根据得到的xy坐标，计算margin值
                        final MyButton btn = new MyButton(mActivity);
                        btn.init(pinList, itemBean);
                        btn.setBackgroundColor(Color.TRANSPARENT);

                        RelativeLayout.LayoutParams param = new RelativeLayout.LayoutParams(
                                RelativeLayout.LayoutParams.MATCH_PARENT,
                                RelativeLayout.LayoutParams.MATCH_PARENT);
                        mBtnShadeList.add(btn);
                        llLinear.addView(btn, param);

                        btn.setOnTouchListener(new View.OnTouchListener() {

                            private float lastX;
                            private float lastY;

                            @Override
                            public boolean onTouch(View v, MotionEvent event) {
                                mCurrentNewsid = itemBean.getMyId();
                                mCurrentDetailUrl = itemBean.getNewsLink();
                                mCurrentShareUrl = itemBean.getNewsLink();
                                mCurrentShareTitle = itemBean.getTitle();
                                mDetector.onTouchEvent(event);
                                switch (event.getAction()) {
                                    case MotionEvent.ACTION_DOWN:
                                        lastX = event.getX();
                                        lastY = event.getY();
                                        if (getSelectView(event)) {
                                            if (selectView != null) {
//                                                selectView.setPaintColor(getResources().getColor(R.color.tans_60));
                                                selectView.setPaintColor(getResources().getColor(R.color.tans_0));
                                                selectView.invalidate();
                                            }
                                            return true;
                                        }
                                        break;
                                    case MotionEvent.ACTION_CANCEL:
                                    case MotionEvent.ACTION_UP:
                                        if (selectView != null) {
                                            selectView.setPaintColor(Color.TRANSPARENT);
                                            selectView.invalidate();
                                            if (Math.abs(lastX - event.getX()) < 12 && Math.abs(lastY - event.getY()) < 12) {
                                                LayoutItemBean beanHw = selectView.getItemBean();
                                                clickToHWDetail(beanHw.getContentCode(), beanHw.getNewsLink(), beanHw.getNewsLink(), beanHw.getTitle());
                                            }
                                            selectView = null;
                                        }
                                        break;
                                }
                                return false;
                            }
                        });
                    }
                }
            }
        }
    }

    /**
     * 清除当前保存的点击遮罩
     */
    public void removeBtnShade() {
        if (mBtnShadeList != null && mBtnShadeList.size() != 0) {
            for (int i = 0; i < mBtnShadeList.size(); i++) {
                View view = mBtnShadeList.get(i);
                llLinear.removeView(view);
            }
            mBtnShadeList.clear();
        }
    }

    /**
     * 从字符串中解析出minX,maxX,minY,maxY
     */
    public int[] getXYfromStr(String str) {
        int[] xy = new int[4];
        ArrayList<Integer> x_list = new ArrayList<Integer>();
        ArrayList<Integer> y_list = new ArrayList<Integer>();
        String[] str_xy = str.split(";");
        // 把所有的xy坐标，分别解析进X集合，y集合
        for (int i = 0; i < str_xy.length; i++) {
            String[] str_xy_child = str_xy[i].split(",");
            x_list.add(Integer.valueOf(StringUtil.setIntText(str_xy_child[0])));
            if (str_xy_child.length > 1) {
                y_list.add(Integer.valueOf(StringUtil.setIntText(str_xy_child[1])));
            }
        }
        // 对x、y集合分别进行排序-升序
        Collections.sort(x_list);
        Collections.sort(y_list);
        if (x_list.size() > 0) {
            xy[0] = x_list.get(0);
        }
        // 判断如果x最大值超出屏幕，就用屏幕宽度
        if (x_list.size() >= 1 && x_list.get(x_list.size() - 1) > AppUtils
                .getScreenWidth(mActivity)) {
            xy[1] = AppUtils.getScreenWidth(mActivity);
        } else {
            if (x_list.size() >= 1) {
                xy[1] = x_list.get(x_list.size() - 1);
            }
        }

        xy[2] = y_list.get(0);
        // 判断如果x最大值超出屏幕，就用屏幕宽度
        if (x_list.size() >= 1 && y_list.get(y_list.size() - 1) > AppUtils
                .getScreenHeight(mActivity)) {
            xy[3] = AppUtils.getScreenHeight(mActivity);
        } else {
            if (x_list.size() >= 1) {
                xy[3] = y_list.get(y_list.size() - 1);
            }
        }
        return xy;
    }

    @NonNull
    private ArrayList<PointF> getPointListFromPointStr(String pointStr) {
        String[] points = pointStr.split(";");
        ArrayList<PointF> pinList = new ArrayList<PointF>();

        int y_three = Integer.parseInt(points[2].split(",")[1]);
        int y_two = Integer.parseInt(points[1].split(",")[1]);
        int dec = y_three - y_two;

        for (int j = 0; j < points.length; j++) {
            String[] point = points[j].split(",");

//            int poi = Integer.parseInt(point[1]);
//
//            //调整纵坐标
//            if (dec < height_image*2/5) {//顶部
//                    poi -= 10;
//            } else if (dec < height_image*2/3 && dec >= height_image*2/5) {
//                    poi -= 30;
//            } else if (dec < height_image*4/5 && dec >= height_image*2/3) {
//                    poi -= 50;
//            } else {//底部
//                    poi -= 55;
//            }

            pinList.add(new PointF(Float.valueOf(point[0]), Float.valueOf(point[1])));
        }
        return pinList;
    }

    private boolean getSelectView(MotionEvent event) {
        PointF pointF = new PointF();
        pointF.set(event.getX(), event.getY());
        for (int i = 1; i < llLinear.getChildCount(); i++) {
            MyButton btn = (MyButton) llLinear.getChildAt(i);
            List<PointF> ps = btn.getPs();
            if (isPolygonContainPoint(pointF, ps)) {
                selectView = btn;
                return true;
            }
        }
        return false;
    }

    private boolean isPolygonContainPoint(PointF pointF, List<PointF> vertexPointFs) {
        int nCross = 0;
        for (int i = 0; i < vertexPointFs.size(); i++) {
            PointF p1 = vertexPointFs.get(i);
            PointF p2 = vertexPointFs.get((i + 1) % vertexPointFs.size());
            if (p1.y == p2.y) {
                continue;
            }
            if (pointF.y < Math.min(p1.y, p2.y)) {
                continue;
            }
            if (pointF.y >= Math.max(p1.y, p2.y)) {
                continue;
            }
            double x = (double) (pointF.y - p1.y) * (double) (p2.x - p1.x) / (double) (p2.y - p1.y) + p1.x;
            if (x > pointF.x) {
                nCross++;
            }
        }
        return (nCross % 2 == 1);
    }

    /**
     * 点击遮罩区域，进入详情-人民日报
     */
    public void clickToDetail(String id) {
        Bundle bundle = new Bundle();
        bundle.putString("id", id);
        TransitIntent.intentNewsDetailsActivity(bundle);
    }

    /**
     * 点击遮罩区域，进入详情-人民日报海外版
     */
    public void clickToHWDetail(String id, String url, String share_url, String share_title) {
        Bundle bundle = new Bundle();
        bundle.putString("id", id);
        TransitIntent.intentNewsDetailsActivity(bundle);
//        ARouter.getInstance()
//                .build(ConstantUtils.ACTIVITY_URL_PAPERDETAILACTIVITY)
//                .withString("news_id", id)
//                .withBoolean("systemflag", isHw)
//                .withString("detail_url", url)
//                .withString("share_url", share_url)
//                .withString("share_titel", share_title)
//                .navigation();

    }


}
