package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;

import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.emotionkeyboard.EmotionKeyboard;
import com.lcworld.haiwainet.framework.widget.emotionkeyboard.viewpager.EmotionAdapter;
import com.lcworld.haiwainet.framework.widget.emotionkeyboard.viewpager.GlobalOnItemClickManager;
import com.lcworld.haiwainet.ui.haike.view.MyEditText;

import java.io.IOException;
import java.util.Timer;
import java.util.TimerTask;

public class CommentPop extends PopupWindow {

    private FrameLayout emotionView;
    public MyEditText mInputEt;
    private TextView mTvSend;
    private TextView contentView;
    private LinearLayout ll_emotion;
    private View mView;
    private Context mContext;
    private MyOnClickListener mListener;
    private EmotionKeyboard emotionKeyboard;
    private RadioGroup rgTipPoints;
    private RadioButton rbPoint;
    private ImageView img_reply_layout_emotion;
    private static final int emsNumOfEveryFragment = 20;//每页的表情数量

    private static class SingleInstance {
        public static CommentPop getInstance() {
            final CommentPop commentPop = new CommentPop();
            return commentPop;
        }
    }

    public static CommentPop getCommentPopInstance() {
        return SingleInstance.getInstance();
    }

    public void init(Activity context) {
        this.mContext = context;
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        mView = inflater.inflate(R.layout.dialog_comment_input, null);
        mInputEt = (MyEditText) mView.findViewById(R.id.edit_text);
        mTvSend = (TextView) mView.findViewById(R.id.tv_send);
        contentView = mView.findViewById(R.id.txt_main_content);
        emotionView = mView.findViewById(R.id.emotion_layout);
        ll_emotion = mView.findViewById(R.id.ll_emoj);
        img_reply_layout_emotion = mView.findViewById(R.id.img_reply_layout_emotion);
        mInputEt.setOnKeyBackListener(new MyEditText.OnKeyBackListener() {
            @Override
            public void onBack() {
                dismiss();
            }
        });
        mTvSend.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                String text = mInputEt.getText().toString();
                mListener.onClick(text);
                mInputEt.getText().clear();
                dismiss();
            }
        });
        setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        setOnDismissListener(new OnDismissListener() {
            @Override
            public void onDismiss() {
                setBackgroundAlpha(1.0f);
            }
        });
        this.setContentView(mView);
        this.setWidth(LayoutParams.MATCH_PARENT);
        this.setHeight(LayoutParams.WRAP_CONTENT);
        this.setFocusable(true);
        this.setAnimationStyle(R.style.AnimBottom);
        ColorDrawable dw = new ColorDrawable(0xb0000000);
        this.setBackgroundDrawable(dw);

        mInputEt.setFocusable(true);
        mInputEt.setFocusableInTouchMode(true);
        bindToEmotionKeyboard();
    }
public void setMyOnClickListener(MyOnClickListener listener){
    this.mListener = listener;
}
    public void setHint(String toUser) {
        mInputEt.setHint("回复" + toUser);
    }

    private void bindToEmotionKeyboard() {
        emotionKeyboard = EmotionKeyboard.with(mContext)
                .setEmotionView(emotionView)
                .bindToContent(contentView)
                .bindToEditText(mInputEt)
                .bindToEmotionButton(img_reply_layout_emotion)
                .build();
        setUpEmotionViewPager();
        //setUpExtendView();
    }

    /* 设置表情布局下的视图 */
    private void setUpEmotionViewPager() {
        int fragmentNum;
		/*获取ems文件夹有多少个表情  减1 是因为有个删除键
                         每页20个表情  总共有length个表情
                         先判断能不能整除  判断是否有不满一页的表情
		 */
        int emsTotalNum = getSizeOfAssetsCertainFolder("ems") - 1;//表情的数量(除去删除按钮)
        if (emsTotalNum % emsNumOfEveryFragment == 0) {
            fragmentNum = emsTotalNum / emsNumOfEveryFragment;
        } else {
            fragmentNum = (emsTotalNum / emsNumOfEveryFragment) + 1;
        }
        EmotionAdapter mViewPagerAdapter = new EmotionAdapter(((FragmentActivity) mContext).getSupportFragmentManager(), fragmentNum);
        ViewPager mViewPager = (ViewPager) mView.findViewById(R.id.pager);
        mViewPager.setAdapter(mViewPagerAdapter);
        mViewPager.setCurrentItem(0);

        GlobalOnItemClickManager globalOnItemClickListener = GlobalOnItemClickManager.getInstance();
        globalOnItemClickListener.attachToEditText((EditText) mView.findViewById(R.id.edit_text));

        /* 设置表情下的提示点 */
        setUpTipPoints(fragmentNum, mViewPager);
    }

    /* 获取assets下某个指定文件夹下的文件数量 */
    private int getSizeOfAssetsCertainFolder(String folderName) {
        int size = 0;
        try {
            size = mContext.getAssets().list(folderName).length;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return size;
    }

    /**
     * @param num 提示点的数量
     */
    private void setUpTipPoints(int num, ViewPager mViewPager) {
        rgTipPoints = (RadioGroup) mView.findViewById(R.id.rg_reply_layout);
        for (int i = 0; i < num; i++) {
            rbPoint = new RadioButton(mContext);
            RadioGroup.LayoutParams lp = new RadioGroup.LayoutParams(30, 30);
            lp.setMargins(10, 0, 10, 0);
            rbPoint.setLayoutParams(lp);
            rbPoint.setId(i);//为每个RadioButton设置标记
            rbPoint.setButtonDrawable(mContext.getResources().getDrawable(R.color.transparent));//设置button为@null
            rbPoint.setBackgroundResource(R.drawable.emotion_tip_points_selector);
            rbPoint.setClickable(false);
            if (i == 0) { // 第一个点默认为选中，与其他点显示颜色不同
                rbPoint.setChecked(true);
            } else {
                rbPoint.setChecked(false);
            }
            rgTipPoints.addView(rbPoint);
        }
        mViewPager.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            }

            @Override
            public void onPageSelected(int position) {
                rgTipPoints.check(position);
            }

            @Override
            public void onPageScrollStateChanged(int state) {
            }
        });
    }


    public EditText getInputEt() {
        return mInputEt;
    }

    public void setBackgroundAlpha(float backgroundAlpha) {
        WindowManager.LayoutParams lp = ((Activity) mContext).getWindow().getAttributes();
        lp.alpha = backgroundAlpha;
        ((Activity) mContext).getWindow().setAttributes(lp);

    }


    public interface MyOnClickListener {
        void onClick(String text);
    }

    private Timer timer;

    public void show(View view) {
        showAtLocation(view, Gravity.BOTTOM, 0, 0);
        if (timer == null) {
            timer = new Timer();
        }
        timer.schedule(new TimerTask() {

            public void run() {
                InputMethodManager inputManager = (InputMethodManager) mInputEt.getContext().getSystemService(Context.INPUT_METHOD_SERVICE);
                inputManager.showSoftInput(mInputEt, 0);
            }

        }, 100);


    }

    @Override
    public void dismiss() {
        if (timer != null) {
            timer = null;
        }
        super.dismiss();
    }
}
