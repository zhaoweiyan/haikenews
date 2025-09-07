package com.lcworld.haiwainet.ui.haike.view;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ActionMode;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.emotionkeyboard.EmotionKeyboard;
import com.lcworld.haiwainet.framework.widget.emotionkeyboard.viewpager.EmotionAdapter;
import com.lcworld.haiwainet.framework.widget.emotionkeyboard.viewpager.GlobalOnItemClickManager;
import com.lcworld.haiwainet.ui.home.adapter.NewsSplashItemAdapter;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.fragment.DetailFlashDialogFragment;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * D
 * Created by xz on 2017/6/14 0014.
 * 用户输入dialog
 */

public class EditTextDialog implements View.OnClickListener {
    private Context mContext;
    private AlertDialog mAlertDialog;
    private View mView;
    private FrameLayout emotionView;
    private RelativeLayout rlFlash;
    private TextView contentView;
    private LinearLayout ll_emotion;
    public MyEditText mInputEt;
    private TextView mTvSend;
    private RadioGroup rgTipPoints;
    private RadioButton rbPoint;
    private ImageView img_reply_layout_emotion;
    private static final int emsNumOfEveryFragment = 20;//每页的表情数量
    private EmotionKeyboard emotionKeyboard;
    private static int position = -1;
    private static boolean isHasChild = false;
    private static Object replyObject;
    private static Object replyCommentObject;
    private ContentServiceBusiness business;
    private BaseSearchBean newsInfoBean;
    private List<NewsFlashBean> flashComments = new ArrayList<>();
    private FlashCommentListener flashCommentListener;
    private RecyclerView rvFlashComment;
    private NewsSplashItemAdapter mAdapter;
    private LinearLayout linFlashComment;

    private static class SingleInstance {
        public static EditTextDialog getInstance() {
            final EditTextDialog editTextDialog = new EditTextDialog();
            isHasChild = false;
            return editTextDialog;
        }
    }

    public static EditTextDialog getEditTextDialogInstance() {
        return SingleInstance.getInstance();
    }

    public EditTextDialog initView(Context context, View activityRootView, ContentServiceBusiness business, BaseSearchBean newsInfoBean) {
        initView(context, activityRootView, business, newsInfoBean, false);
        return this;
    }

    public EditTextDialog initView(Context context, View activityRootView, ContentServiceBusiness business, BaseSearchBean newsInfoBean, Boolean isPopuWindow) {
        this.mContext = context;
        this.business = business;
        this.newsInfoBean = newsInfoBean;
        replyObject = null;
        mView = LayoutInflater.from(mContext).inflate(R.layout.dialog_comment_input, null);
        rlFlash = mView.findViewById(R.id.rl_flash);
        linFlashComment = mView.findViewById(R.id.lin_flash_comment);
        mInputEt = (MyEditText) mView.findViewById(R.id.edit_text);
        mTvSend = (TextView) mView.findViewById(R.id.tv_send);
        contentView = mView.findViewById(R.id.txt_main_content);
        emotionView = mView.findViewById(R.id.emotion_layout);
        ll_emotion = mView.findViewById(R.id.ll_emoj);
        img_reply_layout_emotion = mView.findViewById(R.id.img_reply_layout_emotion);
        rvFlashComment = mView.findViewById(R.id.rv_flash_comment);
        rvFlashComment.setLayoutManager(new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false));
        mAdapter = new NewsSplashItemAdapter(context, flashComments, true);
        rvFlashComment.setAdapter(mAdapter);
        mAdapter.setOnItemClick((o, position) -> {
            if (o instanceof NewsFlashBean) {
                NewsFlashBean flashBean = (NewsFlashBean) o;
                if (flashCommentListener != null) {
                    flashCommentListener.onClickFlash(flashBean.getId());
                    mAlertDialog.dismiss();
                }
            }
        });

        mTvSend.setOnClickListener(this);
        linFlashComment.setOnClickListener(this);
        mInputEt.setFocusable(true);
        mInputEt.setFocusableInTouchMode(true);
        mInputEt.requestFocus();
        mInputEt.setCustomSelectionActionModeCallback(new ActionMode.Callback() {
            @Override
            public boolean onCreateActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
                return false;
            }

            @Override
            public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
                return false;
            }

            @Override
            public void onDestroyActionMode(ActionMode mode) {

            }
        });
        mInputEt.setLongClickable(false);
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
                } else {
                    mTvSend.setEnabled(false);
                }
            }
        });
        SoftKeyboardStateHelper softKeyboardStateHelper = new SoftKeyboardStateHelper(activityRootView);
        softKeyboardStateHelper.addSoftKeyboardStateListener(new SoftKeyboardStateHelper.SoftKeyboardStateListener() {
            @Override
            public void onSoftKeyboardOpened(int keyboardHeightInPx) {

            }

            @Override
            public void onSoftKeyboardClosed() {
                if (mAlertDialog != null) {
                    mAlertDialog.dismiss();
                }
            }
        });
        if (!isPopuWindow) {
            bindToEmotionKeyboard();
        }
        return this;
    }

    public static void setPosition(int position) {
        EditTextDialog.position = position;
    }

    public static void setIsHasChild(boolean isHasChild) {
        EditTextDialog.isHasChild = isHasChild;
    }

    public static void setReplyObject(Object replyObject) {
        EditTextDialog.replyObject = replyObject;
    }

    public static void setReplyComment(Object replyCommentObject) {
        EditTextDialog.replyCommentObject = replyCommentObject;
    }

    public EditTextDialog setHint(String toUser) {
        mInputEt.setHint("回复" + toUser);
        return this;
    }

    public void dissmissmAlertDialog() {
        if (mAlertDialog != null) {
            mAlertDialog.dismiss();
            mAlertDialog = null;
        }
    }

    public void showDialog() {
//        // 创建对话
        mAlertDialog = new AlertDialog.Builder(mContext, R.style.EdittextAlertDialog).create();
        mAlertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface dialog) {
                if (editTextDissmissListener != null) {
                    editTextDissmissListener.editTextContent(mInputEt.getText().toString());
                }
                mContext = null;
                mAlertDialog = null;
                mInputEt = null;
                mView = null;
            }
        });
        mAlertDialog.show();
        mAlertDialog.getWindow().setContentView(mView);
        mAlertDialog.getWindow().clearFlags(
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_ALT_FOCUSABLE_IM);
        mAlertDialog.getWindow().setSoftInputMode(
                WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);


        // 必须放到显示对话框下面，否则显示不出效果
        Window window = mAlertDialog.getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = ViewGroup.LayoutParams.MATCH_PARENT;
        params.height = ViewGroup.LayoutParams.WRAP_CONTENT;
        params.gravity = Gravity.BOTTOM;
        window.setAttributes(params);
        /**
         * 部分手机闪屏，所以延迟弹出软键盘
         */
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (mInputEt != null) {
                    InputMethodManager imm = (InputMethodManager) mInputEt.getContext()// 弹出软键盘
                            .getSystemService(Context.INPUT_METHOD_SERVICE);
                    imm.toggleSoftInput(0, InputMethodManager.HIDE_NOT_ALWAYS);
                }

            }
        }, 100);

        // 加载布局组件
        mInputEt.setOnKeyBackListener(new MyEditText.OnKeyBackListener() {
            @Override
            public void onBack() {
                mAlertDialog.dismiss();
            }
        });

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_send:
                //评论提交
                String text = mInputEt.getText().toString();
                if (mListener != null) {
                    mListener.onClick(text, isHasChild, replyObject, replyCommentObject, position);
                }
                if (!isHasChild) {
                    addComment(text, Constants.COMMENT_TYPE_NORMAL);
                }
                mInputEt.getText().clear();
                mAlertDialog.dismiss();
                break;
            case R.id.lin_flash_comment:
                //评论提交
                if (mListener != null) {
                    mListener.onClick("0x000", isHasChild, replyObject, replyCommentObject, position);
                }
                mInputEt.getText().clear();
                mAlertDialog.dismiss();
                break;
        }
    }

    public interface MyOnClickListener {
        void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position);
    }

    private MyOnClickListener mListener;

    public EditTextDialog setMyOnClickListener(MyOnClickListener listener) {
        this.mListener = listener;
        return this;
    }

    public void isShowFlash(boolean isShow) {
        if (isShow) {
            rlFlash.setVisibility(View.VISIBLE);
        } else {
            rlFlash.setVisibility(View.GONE);
        }
    }


    private EditTextDissmissListener editTextDissmissListener;


    /**
     * Dialog关闭时，会返回当前dittText的文字
     */
    public interface EditTextDissmissListener {
        void editTextContent(String contentStr);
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

    private void addComment(String text, String commentType) {
        if (newsInfoBean == null || business == null) {
            return;
        }

        if (StringUtil.setStrText(newsInfoBean.getCommentSwitch()).equals("0")) {
            ToastUtil.showShort("当前内容不支持评论");
            return;
        }

        if (Constants.COMMENT_TYPE_FLASH.equals(commentType) &&!"1".equals(StringUtil.setStrText(newsInfoBean!= null? newsInfoBean.getFlashSwitch() : null))) {
            ToastUtil.showShort("当前内容不支持发布闪评");
            return;
        }
        CommentRequestBean requestBean = CommentRequestBean.getInstance();
        requestBean.setContent(text);
        requestBean.setContentType(newsInfoBean.getContentType());
        int isAuthor = StringUtil.isUser(newsInfoBean) ? 1 : 0;
        requestBean.setIsAuthor(isAuthor);
        requestBean.setRelatedId(newsInfoBean.getId());
        requestBean.setRelatedMediaId(newsInfoBean.getMediaId());
        requestBean.setRelatedMediaType(newsInfoBean.getMediaType());
        requestBean.setRelatedPgcId(newsInfoBean.getPgcId());
        if (newsInfoBean != null) {
            requestBean.setRelatedTitle(newsInfoBean.getTitle());
            if (newsInfoBean.getCover() != null && newsInfoBean.getCover().size() > 0) {
                requestBean.setRelatedCover(newsInfoBean.getCover().get(0));
            }
        }
        if (Constants.COMMENT_TYPE_FLASH.equals(commentType)) {
            if (UserData.getNowToken()!= null) {
                requestBean.setMediaId(UserData.getUserInfo().getMediaId());
                requestBean.setMediaType(UserData.getUserInfo().getMediaType());
            } else if (UserData.getSgcLoginInfo()!= null) {
                requestBean.setMediaId(UserData.getSgcLoginInfo().getMediaId());
                requestBean.setMediaType(UserData.getSgcLoginInfo().getMediaType());
            }
            requestBean.setProductCode(Constants.PRODUCTCODE);
            requestBean.setSourceType(Constants.SOURCETYPE);
            requestBean.setFlashCommentId(text);
            business.sendFlashComment(requestBean, -1, new CommentListener() {
                @Override
                public void comment(PublishCommentBean commentBean, int position) {
                    if (commentSuccessListener != null) {
                        commentSuccessListener.commentSuccess(commentBean, isHasChild, text, position);
                    }
                }

                @Override
                public void deleteComment(int position) {
                    // 这里保持空实现，按原Kotlin逻辑
                }
            });
        } else {
            business.sendComment(requestBean, -1, new CommentListener() {
                @Override
                public void comment(PublishCommentBean commentBean, int position) {
                    ToastUtil.showShort("评论成功");
                    if (commentSuccessListener != null) {
                        commentSuccessListener.commentSuccess(commentBean, isHasChild, text, position);
                    }
                }

                @Override
                public void deleteComment(int position) {
                }
            });
        }

    }

    private CommentSuccessListener commentSuccessListener;

    public EditTextDialog setCommentSuccessListener(CommentSuccessListener listener) {
        this.commentSuccessListener = listener;
        return this;
    }

    public interface CommentSuccessListener {
        void commentSuccess(PublishCommentBean dataBean, boolean isHasChild, String text, int position);
    }

    public interface FlashCommentListener {
        void onClickFlash(String text);
    }

    public void setFlashCommentListener(List<NewsFlashBean> flashComments, FlashCommentListener flashCommentListener) {
        if (flashComments.size() > 5) {
            for (int i = 0; i < 5; i++) {
                this.flashComments.add(flashComments.get(i));
            }
        } else {
            this.flashComments = flashComments;
        }


        if (flashComments != null && !flashComments.isEmpty()&&flashComments.size()>0) {
            mAdapter.setData(this.flashComments);
            rlFlash.setVisibility(View.VISIBLE);
        } else {
            rlFlash.setVisibility(View.GONE);
        }

        this.flashCommentListener = flashCommentListener;
    }
}
