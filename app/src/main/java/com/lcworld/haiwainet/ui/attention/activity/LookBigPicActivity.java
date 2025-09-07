package com.lcworld.haiwainet.ui.attention.activity;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.ImageScaleAdapter;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.bean.PicDataBean;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.EvaluateUtil;
import com.lcworld.haiwainet.framework.util.SDcardUtil;
import com.lcworld.haiwainet.framework.widget.bigpic.HackyViewPager;
import com.lcworld.haiwainet.framework.widget.bigpic.photoview.PhotoView;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;

import java.util.ArrayList;
import java.util.List;


/**
 * 大图显示
 */
public class LookBigPicActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView, View.OnClickListener, ViewTreeObserver.OnPreDrawListener {
    private HackyViewPager viewPager;
    private LinearLayout ll_dots;
    private LinearLayout ll_root;

    public int barColor = R.color.rb_bottom_normal;

    private List<PicDataBean> picList;
    private List<View> dotList = new ArrayList<>();
    public static final String PICDATALIST = "PICDATALIST";
    public static final String CURRENTITEM = "CURRENTITEM";
    private int currentItem;
    public int mPositon;
    private ImageScaleAdapter imageScaleAdapter;

    private int height;
    private int width;
    private LookBigPicActivity mContext;

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_look_big_pic);
        showMusicControl();
        mContext = this;
        int flag = WindowManager.LayoutParams.FLAG_FULLSCREEN;
        //获得当前窗体对象
        Window window = getWindow();
        //设置当前窗体为全屏显示
        window.setFlags(flag, flag);
    }

    @Override
    public void initView() {
        Intent intent = getIntent();
        picList = (List<PicDataBean>) intent.getSerializableExtra("PICDATALIST");
        currentItem = intent.getIntExtra(CURRENTITEM, 0);
        mPositon = currentItem;
        imageScaleAdapter = new ImageScaleAdapter(this, picList);

   /*     llBack = (LinearLayout) findViewById(R.id.ll_back);
        llBack.setOnClickListener(this);
        llRight = (LinearLayout) findViewById(R.id.ll_right);
        llRight.setOnClickListener(this);
        tvTitle = (TextView) findViewById(R.id.tv_title);
        llTop = (LinearLayout) findViewById(R.id.ll_top);*/
        ll_dots = (LinearLayout) findViewById(R.id.ll_dots);
        viewPager = (HackyViewPager) findViewById(R.id.viewpager);

        ll_root = (LinearLayout) findViewById(R.id.ll_root);

        viewPager.setAdapter(imageScaleAdapter);
        viewPager.setCurrentItem(currentItem);
        setTitleNum(currentItem);

        setPagerChangeListener(viewPager);
        viewPager.getViewTreeObserver().addOnPreDrawListener(this);

        initDot(currentItem);

        imageScaleAdapter.setOnClickSave(new ImageScaleAdapter.OnLongClickSave() {
            @Override
            public void onSaveImage(final String imageUrl) {
                // 弹出保存图片的对话框
                AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
                builder.setTitle("提示");
                builder.setMessage("保存图片到本地");
                builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        //获取图片链接 //保存图片到相册
                        SDcardUtil.url2bitmap(mContext, imageUrl, "");
                    }
                });
                builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
                    // 自动dismiss
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                AlertDialog dialog = builder.create();
                dialog.show();
            }
        });
    }

    @Override
    public void dealLogicAfterInits() {

    }



    /**
     * 绘制前开始动画
     *
     * @return
     */
    @Override
    public boolean onPreDraw() {
        viewPager.getViewTreeObserver().removeOnPreDrawListener(this);
        final View view = imageScaleAdapter.getPrimaryItem();
        final PhotoView imageView = (PhotoView) ((ViewGroup) view).getChildAt(0);

        computeImageWidthAndHeight(imageView);
        if (picList.size() > mPositon && mPositon >= 0) {
            final PicDataBean picBean = picList.get(mPositon);
            final float vx = picBean.width * 1.0f / width;
            final float vy = picBean.height * 1.0f / height;

            final ValueAnimator valueAnimator = ValueAnimator.ofFloat(0, 1.0f);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {

                    float animatedFraction = animation.getAnimatedFraction();

                    view.setTranslationX(EvaluateUtil.evaluateInt(animatedFraction, picBean.x + picBean.width / 2 - imageView.getWidth() / 2, 0));
                    view.setTranslationY(EvaluateUtil.evaluateInt(animatedFraction, picBean.y + picBean.height / 2 - imageView.getHeight() / 2, 0));
                    view.setScaleX(EvaluateUtil.evaluateFloat(animatedFraction, vx, 1));
                    view.setScaleY(EvaluateUtil.evaluateFloat(animatedFraction, vy, 1));

                    ll_root.setBackgroundColor((int) EvaluateUtil.evaluateArgb(animatedFraction, 0x0, 0xff000000));
                }
            });

            addIntoListener(valueAnimator);
            valueAnimator.setDuration(300);
            valueAnimator.start();
            return true;
        } else {
            return false;
        }

    }

    /**
     * 进场动画过程监听
     *
     * @param valueAnimator
     */
    private void addIntoListener(ValueAnimator valueAnimator) {
        valueAnimator.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {
                ll_root.setBackgroundColor(0x0);
                /*   llTop.setVisibility(View.INVISIBLE);*/
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                /*   llTop.setVisibility(View.VISIBLE);*/
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
    }

    /**
     * 页面改动监听
     *
     * @param viewPager
     */
    private void setPagerChangeListener(HackyViewPager viewPager) {
        viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() {

            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                mPositon = position;
                setTitleNum(position);
                initDot(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
    }

    private void setTitleNum(int position) {
        /*   tvTitle.setText((position + 1) + "/" + picList.size());*/
    }

    /**
     * 初始化轮播图点
     */
    private void initDot(int index) {
        // 清空点所在集合
        dotList.clear();
        ll_dots.removeAllViews();
        for (int i = 0; i < picList.size(); i++) {
            ImageView view = new ImageView(this);
            if (i == index || picList.size() == 1) {
                view.setBackgroundResource(R.mipmap.type_selected);
            } else {
                view.setBackgroundResource(R.mipmap.type_normal);
            }
            // 指定点的大小
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
                    DensityUtils.dip2px(this, 5), DensityUtils.dip2px(this, 5));
            // 指定点的间距
            layoutParams.setMargins(DensityUtils.dip2px(this, 2), 0, DensityUtils.dip2px(this, 2), 0);
            // 添加到线性布局中
            ll_dots.addView(view, layoutParams);
            // 添加到集合中去
            dotList.add(view);
        }
    }

    @Override
    public void onClick(View v) {
     /*   if(v.getId()==R.id.ll_back){
            startActivityAnim();
        } else if(v.getId()==R.id.ll_right){
            rotation(-90.0f);
        }*/
    }

    /**
     * 旋转
     */
    private void rotation(float v) {
        View primaryView = imageScaleAdapter.getPrimaryItem();
        if (primaryView != null) {
            primaryView.getRotation();
            float rotation = primaryView.getRotation();
            primaryView.setRotation(rotation + v);
            primaryView.requestLayout();
        }
    }

    @Override
    public void onBackPressed() {
        startActivityAnim();
    }

    /**
     * 开始activity的动画
     */
    public void startActivityAnim() {
//        得到当前页的View
        final View view = imageScaleAdapter.getPrimaryItem();
        final PhotoView imageView = (PhotoView) ((ViewGroup) view).getChildAt(0);
//      当图片被放大时，需要把其缩放回原来大小再做动画
        imageView.setZoomable(false);
        computeImageWidthAndHeight(imageView);
        if (picList.size() > mPositon && mPositon >= 0) {
            final PicDataBean ealuationPicBean = picList.get(mPositon);
            final float vx = ealuationPicBean.width * 1.0f / width;
            final float vy = ealuationPicBean.height * 1.0f / height;

            final ValueAnimator valueAnimator = ValueAnimator.ofFloat(0, 1.0f);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public void onAnimationUpdate(ValueAnimator animation) {

                    float animatedFraction = animation.getAnimatedFraction();

                    view.setTranslationX(EvaluateUtil.evaluateInt(animatedFraction, 0, ealuationPicBean.x + ealuationPicBean.width / 2 - imageView.getWidth() / 2));
                    view.setTranslationY(EvaluateUtil.evaluateInt(animatedFraction, 0, ealuationPicBean.y + ealuationPicBean.height / 2 - imageView.getHeight() / 2));
                    view.setScaleX(EvaluateUtil.evaluateFloat(animatedFraction, 1, vx));
                    view.setScaleY(EvaluateUtil.evaluateFloat(animatedFraction, 1, vy));
                    ll_root.setBackgroundColor((int) EvaluateUtil.evaluateArgb(animatedFraction, 0xff000000, 0x0));

                    if (animatedFraction > 0.95) {
                        view.setAlpha(1 - animatedFraction);
                    }
                }
            });
            addOutListener(valueAnimator);
            valueAnimator.setDuration(300);
            valueAnimator.start();
        }
    }

    /**
     * 计算图片的宽高
     *
     * @param imageView
     */
    private void computeImageWidthAndHeight(PhotoView imageView) {

//      获取真实大小
        Drawable drawable = imageView.getDrawable();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        int intrinsicWidth = drawable.getIntrinsicWidth();
//        计算出与屏幕的比例，用于比较以宽的比例为准还是高的比例为准，因为很多时候不是高度没充满，就是宽度没充满
        float h = AppUtils.getScreenHeight(this) * 1.0f / intrinsicHeight;
        float w = AppUtils.getScreenWidth(this) * 1.0f / intrinsicWidth;
        if (h > w) {
            h = w;
        } else {
            w = h;
        }
//      得出当宽高至少有一个充满的时候图片对应的宽高
        height = (int) (intrinsicHeight * h);
        width = (int) (intrinsicWidth * w);
    }

    /**
     * 退场动画过程监听
     *
     * @param valueAnimator
     */
    private void addOutListener(ValueAnimator valueAnimator) {
        valueAnimator.addListener(new Animator.AnimatorListener() {
            @Override
            public void onAnimationStart(Animator animation) {
                ll_root.setBackgroundColor(0x0);
                /* llTop.setVisibility(View.INVISIBLE);*/
            }

            @Override
            public void onAnimationEnd(Animator animation) {
                finish();
            }

            @Override
            public void onAnimationCancel(Animator animation) {

            }

            @Override
            public void onAnimationRepeat(Animator animation) {

            }
        });
    }

}
