package com.lcworld.haiwainet.ui.haike.view;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;

import android.os.Handler;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;


public class EditTextDialogLive
        extends DialogFragment implements View.OnClickListener {
    private View mView;
    private FrameLayout emotionView;
    private LinearLayout ll_emotion;
    public MyEditText mInputEt;
    private TextView mTvSend;
    private ImageView img_reply_layout_emotion;
    private EmotionKeyboard emotionKeyboard;
    private String mHint;
    private Context mContext;

    private static class SingleInstance {
        public static EditTextDialogLive getInstance() {
            final EditTextDialogLive editTextDialog = new EditTextDialogLive();
            return editTextDialog;
        }
    }

    public static EditTextDialogLive getEditTextDialogInstance() {
        return SingleInstance.getInstance();
    }

    public EditTextDialogLive initView(Context context, View activityRootView, String hint) {
        this.mHint = hint;
        this.mContext = context;
        initView(activityRootView);
        return this;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setStyle(STYLE_NO_TITLE, R.style.dialog_edit);
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_comment_input, null);
        initView(view, false);
        Window window = getDialog().getWindow();
        window.setGravity(Gravity.BOTTOM);
        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        getDialog().requestWindowFeature(Window.FEATURE_NO_TITLE);
        getDialog().getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        getDialog().setCancelable(true);
        getDialog().setCanceledOnTouchOutside(true);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        LogUtils.d("show===2");
        getDialog().getWindow().setLayout(-1, -2);
        /**
         * 吕杰android13的手机闪屏，所以延迟弹出软键盘
         */
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    LogUtils.d("show===3");
                    InputMethodManager imm = (InputMethodManager) mInputEt.getContext()// 弹出软键盘 
                            .getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.toggleSoftInput(0, InputMethodManager.HIDE_NOT_ALWAYS);
                }
            }, 200);
        } else {
            LogUtils.d("show===4");
            InputMethodManager imm = (InputMethodManager) mInputEt.getContext()// 弹出软键盘
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            imm.toggleSoftInput(0, InputMethodManager.HIDE_NOT_ALWAYS);
        }
    }

    @Override
    public void show(@NonNull FragmentManager manager, @Nullable String tag) {
        super.show(manager, tag);
        LogUtils.d("show===1");
    }

    public EditTextDialogLive initView(View view, Boolean isPopuWindow) {
        mView = view;
        mInputEt =  mView.findViewById(R.id.edit_text);
        if (!TextUtils.isEmpty(mHint)) {
            mInputEt.setHint(mHint);
        }
        mTvSend = mView.findViewById(R.id.tv_send);
        emotionView = mView.findViewById(R.id.emotion_layout);
        ll_emotion = mView.findViewById(R.id.ll_emoj);
        img_reply_layout_emotion = mView.findViewById(R.id.img_reply_layout_emotion);
        mTvSend.setOnClickListener(this);
        mInputEt.setFocusable(true);
        mInputEt.setFocusableInTouchMode(true);
        mInputEt.requestFocus();
        mInputEt.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (editable.length() >= 1) {
                    mTvSend.setEnabled(true);
                    mTvSend.setTextColor(mContext.getResources().getColor(R.color.a44A8FE));
                } else {
                    mTvSend.setEnabled(false);
                    mTvSend.setTextColor(mContext.getResources().getColor(R.color.a747779));
                }
            }
        });

        if (!isPopuWindow) {
            bindToEmotionKeyboard();
        }
        return this;
    }

    private void initView(View activityRootView) {

        SoftKeyboardStateHelper softKeyboardStateHelper = new SoftKeyboardStateHelper(activityRootView);
        softKeyboardStateHelper.addSoftKeyboardStateListener(new SoftKeyboardStateHelper.SoftKeyboardStateListener() {
            @Override
            public void onSoftKeyboardOpened(int keyboardHeightInPx) {

            }

            @Override
            public void onSoftKeyboardClosed() {
                LogUtils.d("show===5");
                dismiss();
            }
        });
    }


    public EditTextDialogLive setHint(String toUser) {
        mInputEt.setHint("回复" + toUser);
        return this;
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_send:
                //评论提交
                String text = mInputEt.getText().toString();
                if (mListener != null) {
                    mListener.onClick(text);
                }
                mInputEt.getText().clear();
                LogUtils.d("show===6");
                dismiss();
                break;
        }
    }

    public interface MyOnClickListener {
        void onClick(String text);
    }

    private MyOnClickListener mListener;

    public EditTextDialogLive setMyOnClickListener(MyOnClickListener listener) {
        this.mListener = listener;
        return this;
    }


    private EditTextDissmissListener editTextDissmissListener;


    /**
     * Dialog关闭时，会返回当前dittText的文字
     */
    public interface EditTextDissmissListener {
        void editTextContent(String contentStr);
    }

    private void bindToEmotionKeyboard() {
        emotionKeyboard = EmotionKeyboard.with(getActivity())
                .setEmotionView(emotionView)
                .bindToEditText(mInputEt)
                .bindToEmotionButton(img_reply_layout_emotion)
                .build();
    }


}
