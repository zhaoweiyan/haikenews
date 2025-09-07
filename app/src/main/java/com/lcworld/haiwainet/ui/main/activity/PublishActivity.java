package com.lcworld.haiwainet.ui.main.activity;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.ShowGridView;
import com.lcworld.haiwainet.framework.widget.dialog.AttentionBottomSheetDialog;
import com.lcworld.haiwainet.framework.widget.dialog.BaseBottomSheetDialog;
import com.lcworld.haiwainet.framework.widget.dialog.CircleBottomSheetDialog;
import com.lcworld.haiwainet.framework.widget.dialog.HuatiBottomSheetDialog;
import com.lcworld.haiwainet.framework.widget.edit.MentionEditText;
import com.lcworld.haiwainet.framework.widget.edit.MyItemDecoration;
import com.lcworld.haiwainet.framework.widget.edit.bean.SoftKeyBroadManager;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagTopic;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagUser;
import com.lcworld.haiwainet.framework.widget.edit.listener.InsertData;
import com.lcworld.haiwainet.framework.widget.switchbutton.SwitchView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.circle.activitiy.FindCircleActivtiy;
import com.lcworld.haiwainet.ui.circle.adapter.CircleAdapter;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.main.adapter.PublishPicAdapter;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.bean.PublishRequestBean;
import com.lcworld.haiwainet.ui.main.bean.PublishResponseBean;
import com.lcworld.haiwainet.ui.main.bean.TagTopicPublish;
import com.lcworld.haiwainet.ui.main.bean.TagUserVideo;
import com.lcworld.haiwainet.ui.main.model.PublishModel;
import com.lcworld.haiwainet.ui.main.modelimpl.PublishImpl;
import com.lcworld.haiwainet.ui.main.presenter.PublishPresenter;
import com.lcworld.haiwainet.ui.main.view.PublishView;
import com.lcworld.haiwainet.ui.mine.activity.SearchAttentionActivity;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.inteface.ICircleLisnter;
import com.lcworld.haiwainet.ui.video.inteface.ISelectHuatiListner;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.bottomsheetbehavior.PictureBehaviorFragment;
import com.luck.picture.lib.widget.bottomsheetbehavior.Utils;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;


/**
 * 发布新鲜事
 */
@Route(path = ConstantUtils.ACTIVITY_PUBLISH_REFREASH)
public class PublishActivity extends BaseActivity<PublishModel, PublishView, PublishPresenter> implements PublishView, View.OnClickListener, PictureBehaviorFragment.OnPhotoSelectListener, PictureBehaviorFragment.OnBehaviorCloseListener {
    private PublishPicAdapter adapter;
    private List<LocalMedia> mList;
    private List<String> imageList;
    private Boolean isOpen = false;  // 是否传位置
    private String fileId;     //上传图片之后获取的的图片id
    private String freshType = "0";    //0新鲜事 1爆料 2转发

    private String newsId;
    private String newsTitle;  //关联新闻的标题
    private String newsImg;
    @BindView(R.id.lin_root)
    LinearLayout linRoot;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_next)
    TextView tvNext;
    @BindView(R.id.gv_pic)
    ShowGridView gvPic;
    @BindView(R.id.lins_tocircle)
    LinearLayout linsToCircle;
    @BindView(R.id.tv_circle)
    TextView tvCircle;
    @BindView(R.id.my_circle)
    RecyclerView myCircle;

    @BindView(R.id.fl_center_circle)
    FrameLayout flCenterCircle;
    @BindView(R.id.rv_circle)
    RoundAngleImageView rvCircle;
    @BindView(R.id.tv_circle_name)
    TextView tvCircleName;
    @BindView(R.id.list_circle)
    LinearLayout listCircle;

    @BindView(R.id.ll_news)
    LinearLayout llNews;
    @BindView(R.id.iv_news)
    RoundAngleImageView ivNews;
    @BindView(R.id.tv_news)
    TextView tvNews;
    @BindView(R.id.address_switch)
    SwitchView addressSwitch;
    @BindView(R.id.iv_huati)
    ImageView ivHuati;
    @BindView(R.id.iv_attention)
    ImageView ivAttention;
    @BindView(R.id.lins_bottom)
    LinearLayout linsBottom;
    @BindView(R.id.et_content)
    MentionEditText mMentionedittext;
    @BindView(R.id.iv_delete_circle)
    ImageView ivDeleteCircle;
    private View touch_outside;
    private View view_bottom;
    PictureBehaviorFragment pictureBehaviorFragment;
    private CircleBean cirCBean;
    private CircleAdapter circleAdapter;

    private static final int HUATI = 1003;
    private static final int ATTENTION = 1004;
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int PERMISSION_REQUEST_CODE_IMG = 1002;
    private String newsType;
    private boolean isShowBehavior;

    private TagTopic tagTopic;
    private List<CircleBean> circleBeans;
    private AttentionBottomSheetDialog attentionBottomSheetDialog;
    private HuatiBottomSheetDialog huatiBottomSheetDialog;
    private CircleBottomSheetDialog circleBottomSheetDialog;
    private Boolean isCompress = true;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onCreate() {
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        }
        View decorView = window.getDecorView();
        int option = (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        decorView.setSystemUiVisibility(option);
        window.setStatusBarColor(Color.TRANSPARENT);
        setContentView(R.layout.act_publish);
        touch_outside = findViewById(R.id.touch_outside);
        view_bottom = findViewById(R.id.view_bottom);
        setOutSideHeight(false);
    }

    @Override
    public PublishPresenter createPresenter() {
        return new PublishPresenter();
    }

    @Override
    public PublishModel createModel() {
        return new PublishImpl();
    }

    @Override
    public void initView() {
        mImmersionBar.fitsSystemWindows(false)
                .statusBarDarkFont(true).init();
        EventBus.getDefault().register(this);
        StringUtil.setTypeFaceBold(tvNext, this);
        StringUtil.setTypeFaceBold(tvCircle, this);
        mMentionedittext.clear();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            freshType = bundle.getString("type");
            //关联新闻---正文详情带过来的数据
            newsId = bundle.getString("newsId");
            newsTitle = bundle.getString("newsTitle");
            newsImg = bundle.getString("newsImg");
            newsType = bundle.getString("newsType");
            //话题详情点击发布带过来的
            tagTopic = (TagTopic) getIntent().getSerializableExtra("tagTopic");

        }
        ButterKnife.bind(this);
//        showMusicControl();
        initLisnter();
        initAdapter();
        if ("1".equals(freshType) || "2".equals(freshType)) {
            //新闻
            llNews.setVisibility(View.VISIBLE);
            tvNews.setText(newsTitle);
            if (!TextUtils.isEmpty(newsImg)) {
                ivNews.setVisibility(View.VISIBLE);
                GlideUtil.showHkImage(newsImg, ivNews);
            } else {
                ivNews.setVisibility(View.GONE);
            }
        } else {
            llNews.setVisibility(View.GONE);
        }
        mList = new ArrayList<>();
        imageList = new ArrayList<>();
        if (PermissionUtils.checkPermissionImage(this, PERMISSION_REQUEST_CODE_IMG)) {
            openGoodsBehaviorFragment();
        }

        getFoucse();
    }

    /**
     * 新鲜事发布，无法调起半屏相册
     * MEIZU 8.1.0特殊手机型号出现的，设置了内容输入框一小时延迟获取焦点
     */
    private void getFoucse() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                mMentionedittext.setFocusable(true);
                mMentionedittext.setFocusableInTouchMode(true);
            }
        }, 1000);
    }

    private void initAdapter() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        circleAdapter = new CircleAdapter(this, false);
        myCircle.setAdapter(circleAdapter);
        if (getIntent() != null && getIntent().getExtras() != null) {
            CircleBean circleBean1 = (CircleBean) getIntent().getExtras().getSerializable("circleBean");
            addCircle(circleBean1);
        }

        myCircle.setLayoutManager(linearLayoutManager);
        myCircle.addItemDecoration(new MyItemDecoration(DensityUtils.dip2px(this, 10)));
        circleAdapter.setCircleLisner(new ICircleLisnter() {
            @Override
            public void getCircleBean(int position, CircleBean circleBean) {
                if (cirCBean == circleBean) {
                    cirCBean = null;
                    circleAdapter.setPosition(-1);
                } else {
                    cirCBean = circleBean;
                    circleAdapter.setPosition(position);
                }

            }
        });
    }

    private void initLisnter() {
        mMentionedittext.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    if (pictureBehaviorFragment == null) {
                        pictureBehaviorFragment = new PictureBehaviorFragment();
                    }
                    view_bottom.setVisibility(View.GONE);
                    pictureBehaviorFragment.setTitleBarGone();
                    pictureBehaviorFragment.close();
                }
            }
        });
        mMentionedittext.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (count == 1 && !TextUtils.isEmpty(s)) {
                    char mentionChar = s.toString().charAt(start);
                    int selectionStart = mMentionedittext.getSelectionStart();
                    if (mentionChar == '@') {
                        showAttDialog();
                        mMentionedittext.getText().delete(selectionStart - 1, selectionStart);
                    } else if (mentionChar == '#') {
                        showHuatiDialog();
                        mMentionedittext.getText().delete(selectionStart - 1, selectionStart);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

                isImageOrEditNotNUll(s.toString());
            }
        });
        addressSwitch.setOpened(false);
        isOpen = false;

        addressSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (PermissionUtils.checkPermissionLocation(PublishActivity.this, PERMISSION_REQUEST_CODE)) {
                    isOpen = addressSwitch.isOpened();
                }
            }
        });

        addressSwitch.setOnStateChangedListener(new SwitchView.OnStateChangedListener() {
            @Override
            public void toggleToOn(SwitchView view) {
                view.toggleSwitch(true); // or false
            }

            @Override
            public void toggleToOff(SwitchView view) {
                view.toggleSwitch(false); // or false
            }
        });
        SoftKeyBroadManager softKeyBroadManager = new SoftKeyBroadManager(linRoot);
        softKeyBroadManager.addSoftKeyboardStateListener(new SoftKeyBroadManager.SoftKeyboardStateListener() {
            @Override
            public void onHideKeyboard(int keyboardHeight) {
                linsBottom.requestLayout();
//                ivHuati.setImageResource(R.mipmap.to_top_uncan_edit);
//                ivAttention.setImageResource(R.mipmap.to_attention_uncan_edit);
            }

            @Override
            public void onOpenKeyboard(int keyboardHeight) {
                linsBottom.requestLayout();
//                ivHuati.setImageResource(R.mipmap.to_top_can_edit);
//                ivAttention.setImageResource(R.mipmap.to_attention_can_edit);
            }
        });
        if (tagTopic != null) {
            mMentionedittext.insert(tagTopic);
        }
    }

    private int getStatuBarHeight() {
        int height = 0;
        int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId > 0) {
            height = getResources().getDimensionPixelSize(resourceId);
        }
        return height;
    }

    @Override
    public void dealLogicAfterInits() {
        listCircle.setVisibility(View.GONE);
        adapter = new PublishPicAdapter(this, mList, 3, 9);
        gvPic.setAdapter(adapter);
        adapter.setMyCallback(new PublishPicAdapter.MyCallback() {
            @Override
            public void del(int pos, String path) {
                if (mList.size() > pos) {
                    mList.remove(pos);
                }
                if (pictureBehaviorFragment != null) {
                    pictureBehaviorFragment.setSelectImages(mList);
                }
                isImageOrEditNotNUll(String.valueOf(mMentionedittext.getFormatCharSequence()));
                adapter.setDataList(mList);
            }

            @Override
            public void add() {
                if (PermissionUtils.checkPermissionImage(PublishActivity.this, PERMISSION_REQUEST_CODE_IMG)) {
                    if (pictureBehaviorFragment != null && pictureBehaviorFragment.isVisible()) {
                        pictureBehaviorFragment.setExpanded();
                    } else {
                        openGoodsBehaviorFragment();
                    }
                }
            }
        });
        /**
         * 只走推荐的圈子，不走我的圈子了--王勇-银铃-宇鹏-王琰
         */
//        getPresenter().getCommendCircle();

    }

    @Override
    public void onBackPressed() {
        canclePush();
    }


    @OnClick({R.id.iv_back, R.id.tv_next, R.id.lin_huati, R.id.lin_attention, R.id.lin_circle, R.id.lin_picture, R.id.iv_delete_circle})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_back:
                canclePush();
                break;
            case R.id.tv_next:
                tvNext.setClickable(false);
                if (mList != null && mList.size() > 0) {
                    //有图片的时候先获取图片的信息;
                    getPresenter().putImage(imgToString(), isCompress);
                } else {
                    createPublish();
                }
                break;
            case R.id.lin_huati:
                showHuatiDialog();
                break;
            case R.id.lin_attention:
                showAttDialog();
                break;
            case R.id.lin_circle:
                showCircleDialog();
                break;
            case R.id.lin_picture:
                if (PermissionUtils.checkPermissionImage(PublishActivity.this, PERMISSION_REQUEST_CODE_IMG)) {
                    setOutSideHeight(false);
                    touch_outside.setVisibility(View.VISIBLE);
                    openGoodsBehaviorFragment();
                    InputMethodManager im1 = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    View view1 = getCurrentFocus();
                    if (view1 != null) {
                        view1.clearFocus();
                        im1.hideSoftInputFromWindow(view1.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
                    }
                }
                break;
            case R.id.iv_delete_circle:
                flCenterCircle.setVisibility(View.GONE);
                cirCBean = null;
                tvCircleName.setText("");
                break;
            /**
             * 新闻不需要跳转，需求如此，和银铃确认了
             */
            case R.id.ll_news:

                break;
        }
    }


    private void canclePush() {
        new CommonDialog.Builder(this)
                .setTitle("确定取消此次操作？")
                .setLeftBtnText("取消")
                .setRightBtnText("确认")
                .setPositiveClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        finish();
                    }
                })
                .builder().show();
    }

    private void showCircleDialog() {

        InputMethodManager im = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        View view = getCurrentFocus();
        if (view != null) {
            view.clearFocus();
            im.hideSoftInputFromWindow(view.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        }
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (circleBottomSheetDialog == null) {
                    circleBottomSheetDialog = new CircleBottomSheetDialog(PublishActivity.this);
                }
                circleBottomSheetDialog.show(getSupportFragmentManager());
                setOutSideHeight(true);
                circleBottomSheetDialog.setOnSelectHuati(new ISelectHuatiListner() {
                    @Override
                    public void onSlide(@Nullable Float slideOffset) {
                        setOutSideApla(slideOffset);
                    }

                    @Override
                    public void onSelectHuati(@Nullable Object object) {
                        if (object instanceof CircleBean)
                            addCircle((CircleBean) object);
                    }
                });
            }
        }, 200);

    }

    private void showAttDialog() {
        InputMethodManager im = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        View view = getCurrentFocus();
        if (view != null) {
            view.clearFocus();
            im.hideSoftInputFromWindow(view.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        }
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (attentionBottomSheetDialog == null) {
                    attentionBottomSheetDialog = new AttentionBottomSheetDialog(PublishActivity.this);
                }
                attentionBottomSheetDialog.show(getSupportFragmentManager());
                setOutSideHeight(true);
                attentionBottomSheetDialog.setOnSelectHuati(new ISelectHuatiListner() {
                    @Override
                    public void onSlide(@Nullable Float slideOffset) {
                        setOutSideApla(slideOffset);
                    }

                    @Override
                    public void onSelectHuati(@Nullable Object obj) {
                        String name = "", mediaId = "", mediaType = "";
                        if (obj instanceof AttentionBean) {
                            AttentionBean attentionBean = (AttentionBean) obj;
                            name = attentionBean.getName();
                            mediaId = StringUtil.isNotNull(attentionBean.getPgcId()) ? attentionBean.getPgcId() : attentionBean.getMediaId();
                            mediaType = attentionBean.getMediaType();
                        } else if (obj instanceof SearchHaikeHaoBean) {
                            SearchHaikeHaoBean searchHaikeHaoBean = (SearchHaikeHaoBean) obj;
                            name = searchHaikeHaoBean.getName();
                            mediaId = searchHaikeHaoBean.getMediaId();//已经给的就是最终的media，不需要比较pgcId--付轩
                            mediaType = searchHaikeHaoBean.getMediaType();
                        }
                        TagUser tagUser = new TagUser(mediaId, StringUtil.setStrText(name), mediaType);
                        inputUser(tagUser);
                    }
                });
            }
        }, 200);


    }

    private void showHuatiDialog() {
        InputMethodManager im = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
        View view = getCurrentFocus();
        if (view != null) {
            view.clearFocus();
            im.hideSoftInputFromWindow(view.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
        }
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (huatiBottomSheetDialog == null) {
                    huatiBottomSheetDialog = new HuatiBottomSheetDialog(PublishActivity.this);
                }
                huatiBottomSheetDialog.show(getSupportFragmentManager());
                setOutSideHeight(true);
                huatiBottomSheetDialog.setOnSelectHuati(new ISelectHuatiListner() {
                    @Override
                    public void onSlide(@Nullable Float slideOffset) {
                        setOutSideApla(slideOffset);
                    }

                    @Override
                    public void onSelectHuati(@Nullable Object obj) {
                        if (obj instanceof HuatiBean) {
                            HuatiBean huatiBean = (HuatiBean) obj;
                            TagTopic tagTopic = new TagTopic(huatiBean.getTitle(), huatiBean.getTopicId());
                            inputTopic(tagTopic);
                        }

                    }
                });
            }
        }, 200);

    }

    private void setOutSideHeight(boolean isFullScreen) {
        if (isFullScreen) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT);
            touch_outside.setLayoutParams(layoutParams);
            touch_outside.setVisibility(View.VISIBLE);
            touch_outside.setAlpha(1);
        } else {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT);
            layoutParams.height = getStatuBarHeight();
            touch_outside.setLayoutParams(layoutParams);
        }

    }


    private void setOutSideApla(Float slideOffset) {
        LogUtils.d("slideOffset==" + slideOffset);
        if (slideOffset >= 0 && slideOffset <= 1) {
            touch_outside.setAlpha(1 - slideOffset);
        } else if (slideOffset > 1) {
            touch_outside.setAlpha(1);
        } else if (slideOffset < 0) {
            touch_outside.setAlpha(0);
        } else {
            touch_outside.setAlpha(1);
        }
    }

    public String[] imgToString() {
        String[] s = new String[mList.size()];
        for (int i = 0; i < mList.size(); i++) {
            s[i] = mList.get(i).getPath();
        }
        return s;
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PictureConfig.CHOOSE_REQUEST && data != null) {
            // 图片选择结果回调
            List<LocalMedia> selectList = PictureSelector.obtainMultipleResult(data);
            // 例如 LocalMedia 里面返回三种path
            // 1.media.getPath(); 为原图path
            // 2.media.getCutPath();为裁剪后path，需判断media.isCut();是否为true
            // 3.media.getCompressPath();为压缩后path，需判断media.isCompressed();是否为true
            // 如果裁剪并压缩了，以取压缩路径为准，因为是先裁剪后压缩的
            //部分机型出现旋转的额问题,需处理
            resolveRotate(selectList, false);
        } else if (resultCode == RESULT_OK) {
            if (requestCode == HUATI) {
                TagTopic tagTopic = (TagTopic) data.getSerializableExtra(HuatiActivity.RESULT_TOPIC);
                inputTopic(tagTopic);
            } else if (requestCode == ATTENTION) {
                TagUser tagUser = (TagUser) data.getSerializableExtra(SearchAttentionActivity.RESULT_USER);
                inputUser(tagUser);
            } else if (requestCode == FindCircleActivtiy.NEEDCIRCLE_CODE) {
                CircleBean circleBean = (CircleBean) data.getSerializableExtra("circleBean");
                addCircle(circleBean);
            }

        }
    }

    private void inputUser(TagUser tagUser) {
        if (tagUser == null || tagUser.getUserName() == null) {
            ToastUtil.showShort("联系人名称为空");
            return;
        }
        if (mMentionedittext != null && (mMentionedittext.getText().toString().length() + tagUser.getUserName().toString().length()) >= 2000) {
            ToastUtil.showShort("字数超出限制");
            return;
        }
        mMentionedittext.insert(tagUser);
    }

    private void inputTopic(TagTopic topic) {
        if (topic == null || topic.getTagLable() == null) {
            ToastUtil.showShort("话题标题为空");
            return;
        }
        if (mMentionedittext != null && (mMentionedittext.getText().toString().length() + topic.getTagLable().toString().length()) >= 2000) {
            ToastUtil.showShort("字数超出限制");
            return;
        }
        mMentionedittext.insert(topic);
    }

    private void addCircle(CircleBean circleBean) {
        if (circleBean != null) {
            flCenterCircle.setVisibility(View.VISIBLE);
            cirCBean = circleBean;
            tvCircleName.setText(StringUtil.setStrText(circleBean.getCircleName()));
            GlideUtil.showHkImage(circleBean.getCover(), rvCircle);
        }
    }

    /**
     * 处理图片旋转的问题
     *
     * @param selectList
     */
    private void resolveRotate(final List<LocalMedia> selectList, boolean isClear) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (isClear && selectList.size() == 0) {
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            mList.clear();
                            adapter.setData(selectList);
                        }
                    });

                }
                if (selectList != null && selectList.size() > 0) {
//                    for (LocalMedia media : selectList) {
//                        int degree = ImageUtils.readPictureDegree(media.getPath());
//                        if (degree != 0) {
//                            String path = Environment.getExternalStorageDirectory() + "/haike";
//                            File file = new File(path);
//                            if (!file.exists()) {
//                                file.mkdirs();
//                            }
//                            String outPath = ImageUtils.rotaingImageView(degree, media.getPath(), path);
//                            media.setPath(outPath);
//                        }
//                    }

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if (isClear) {
                                mList.clear();
                                mList.addAll(selectList);
                                adapter.setData(selectList);
                            } else {
                                mList.addAll(selectList);
                                adapter.notifyDataSetChanged();
                            }

                            isImageOrEditNotNUll(String.valueOf(mMentionedittext.getFormatCharSequence()));
                        }
                    });

                }

            }
        }).start();
    }

    private void isImageOrEditNotNUll(String editText) {
        if (!TextUtils.isEmpty(editText) || (mList != null && mList.size() > 0)) {
            tvNext.setClickable(true);
            tvNext.setBackground(PublishActivity.this.getResources().getDrawable(R.drawable.first_time_tag_bg));
        } else {
            tvNext.setClickable(false);
            tvNext.setBackground(PublishActivity.this.getResources().getDrawable(R.drawable.shape2_d8d8d8));
        }
    }

    @Override
    public void publishSucc(PublishResponseBean publishBean) {
        ToastUtil.showShort("发布成功");
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        finish();
    }

    @Override
    public void publishFail() {
        tvNext.setClickable(true);
    }

    /**
     * 获取我的圈子和推荐圈子
     *
     * @param circleBean
     */
    @Override
    public void getMyCircleSucc(List<CircleBean> circleBean) {
        if (circleBean != null && circleBean.size() > 0) {
            setCircleAdapter(circleBean);
        } else {
            getPresenter().getAllCircle("",1);
        }
    }


    @Override
    public void getCommendCircleSucc(List<CircleBean> circleBean) {
        if (circleBean != null && circleBean.size() > 0) {
            setCircleAdapter(circleBean);
        }
    }


    public void setCircleAdapter(List<CircleBean> circleBean) {
        if (circleBean.size() > 4) {
            circleBeans = circleBean.subList(0, 4);
            circleAdapter.setCircleBeanList(circleBeans);
        } else {
            circleBeans = circleBean;
            circleAdapter.setCircleBeanList(circleBean);
        }
        if (getIntent() != null && getIntent().getExtras() != null) {
            CircleBean circleBean1 = (CircleBean) getIntent().getExtras().getSerializable("circleBean");
            addCircle(circleBean1);
        }

    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.PUBLISH_FINISH) {
                finish();
            } else if (event.getCode() == MessageEvent.SELECT_NEWS) {
                newsId = event.getParam1();
                newsTitle = event.getParam2();
                //新闻
                llNews.setVisibility(View.VISIBLE);
                tvNews.setText(newsTitle);
                if (!TextUtils.isEmpty(newsImg)) {
                    ivNews.setVisibility(View.VISIBLE);
                    GlideUtil.showHkImage(newsImg, ivNews);
                } else {
                    ivNews.setVisibility(View.GONE);
                }
            }
        }
    }

    @Override
    protected void onDestroy() {
        EventBus.getDefault().unregister(this);
        Utils.setSelectMedias(new ArrayList<>());
        Utils.setIsOrigin(false);
//        if (pictureBehaviorFragment != null) {
//            pictureBehaviorFragment.setSelectImageAllSize();
//        }
        super.onDestroy();
    }

    @Override
    public void getImgSucc(List list) {
        imageList.clear();
        imageList.addAll(list);
        if (imageList.size() > 0) {
            fileId = imageList.get(0);
        } else {
            fileId = SharedPrefHelper.getInstance(PublishActivity.this).getAvatar();
        }
        createPublish();
    }

    private void createPublish() {

        if (TextUtils.isEmpty(mMentionedittext.getFormatCharSequence()) && (imageList == null || imageList.size() <= 0)) {
            Toast.makeText(this, getResources().getText(R.string.enter_content), Toast.LENGTH_SHORT).show();
            return;
        }
        /**
         * @联系人和话题和关注
         */
        PublishRequestBean requestBean = new PublishRequestBean();

        Map<String, Object> insertDataListBean = mMentionedittext.getBean();

        if (insertDataListBean != null && insertDataListBean.containsKey(InsertData.TAGUSER_LIST)) {
            List<TagUser> tagUserList = insertDataListBean.get(InsertData.TAGUSER_LIST) == null ? null : (List<TagUser>) insertDataListBean.get(InsertData.TAGUSER_LIST);
            List<TagUserVideo> tagUserVideos = new ArrayList<>();
            for (int i = 0; i < tagUserList.size(); i++) {
                TagUser tagUser = tagUserList.get(i);
                TagUserVideo tagUserVideo = new TagUserVideo();
                tagUserVideo.mediaId = String.valueOf(tagUser.getUserId());
                tagUserVideo.mediaName = String.valueOf(tagUser.getUserName());
                tagUserVideo.mediaType = String.valueOf(tagUser.getUserType());
                tagUserVideos.add(tagUserVideo);
            }
            requestBean.setAtList(tagUserVideos);
        }

        if (insertDataListBean != null && insertDataListBean.containsKey(InsertData.TAGTOPIC_LIST)) {
            List<TagTopic> tagTopicList = insertDataListBean.get(InsertData.TAGTOPIC_LIST) == null ? null : (List<TagTopic>) insertDataListBean.get(InsertData.TAGTOPIC_LIST);
            List<TagTopicPublish> tagTopicVideos = new ArrayList<>();
            for (int i = 0; i < tagTopicList.size(); i++) {
                TagTopic tagTopic = tagTopicList.get(i);
                TagTopicPublish tagTopicVideo = new TagTopicPublish();
                tagTopicVideo.topicId = String.valueOf(tagTopic.getTagId());
                tagTopicVideo.topicName = String.valueOf(tagTopic.getTagLable());
                tagTopicVideos.add(tagTopicVideo);
            }
            requestBean.setTopicList(tagTopicVideos);
        }

        Location locations = UNBDLocationUtil.getInstance().getLocations(this);

        requestBean.setContent(String.valueOf(mMentionedittext.getFormatCharSequence()));

        requestBean.setFreshType(freshType);
        requestBean.setFileList(imageList);

        if (isOpen) {
            requestBean.setLocation(locations);
        } else {
            requestBean.setLocation(null);
        }
        requestBean.setCircleBean(cirCBean);
        requestBean.setRelatedId(newsId);
        requestBean.setRelatedTitle(newsTitle);
        requestBean.setRelatedCover(newsImg);
        requestBean.setRelatedType(newsType);

        getPresenter().publish(requestBean);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean isAllGranted = true;
            PermissonDialog.releaseInstance();
            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                if (pictureBehaviorFragment != null)
                    pictureBehaviorFragment.setSwitch(false);
                addressSwitch.setOpened(true);
                isOpen = addressSwitch.isOpened();
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        } else if (requestCode == PERMISSION_REQUEST_CODE_IMG) {
            boolean isAllGranted = true;
            PermissonDialog.releaseInstance();
            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                openGoodsBehaviorFragment();
            }
        }
    }

    /**
     * 系统授权设置的弹框
     */
    AlertDialog openAppDetDialog;

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name)
                + "需要访问 \"位置读写权限\",否则会影响获取位置的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
        builder.setPositiveButton("去设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                intent.addCategory(Intent.CATEGORY_DEFAULT);
                intent.setData(Uri.parse("package:" + getPackageName()));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);
                intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS);
                startActivity(intent);
            }
        });
        builder.setCancelable(false);
        builder.setNegativeButton("暂不设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                //finish();
                addressSwitch.setOpened(false);
                isOpen = addressSwitch.isOpened();
                if (pictureBehaviorFragment != null)
                    pictureBehaviorFragment.setSwitch(false);
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }

    public void openGoodsBehaviorFragment() {
        if (mPreference != null && mPreference.getDayNightMode() == 1) {
            Utils.setDayNight(true);
        } else {
            Utils.setDayNight(false);
        }
        if (pictureBehaviorFragment == null) {
            pictureBehaviorFragment = new PictureBehaviorFragment();
        }
        pictureBehaviorFragment.setOnBehaviorSlideListener(new PictureBehaviorFragment.OnBehaviorSlideListener() {
            @Override
            public void onSlide(float slideOffset) {
                if (slideOffset > 0) {
                    touch_outside.setAlpha(slideOffset);
                }
            }

            @Override
            public void onVisiable(int visibility) {
                if (visibility == View.VISIBLE) {
                    setOutSideHeight(false);
                }
                touch_outside.setVisibility(visibility);
            }

        });
//        isCompress = pictureBehaviorFragment.getPictureTvImgNum();

        pictureBehaviorFragment.setOnPhotoSelectListener(this);
        pictureBehaviorFragment.setOnBehaviorCloseListener(this);
        if (pictureBehaviorFragment.isVisible()) {
            pictureBehaviorFragment.close();
        } else {
            pictureBehaviorFragment.show(this, R.id.container);
            pictureBehaviorFragment.setSelectImages(mList);
        }

    }

    public String strOnePointOfFloat(float f) {
        return String.format("%.2f", Double.valueOf(String.valueOf(f)));
    }

    @Override
    public void onPhotoSelect(List<LocalMedia> selectImages) {
        resolveRotate(selectImages, true);
        isCompress = pictureBehaviorFragment != null ? pictureBehaviorFragment.getPictureTvImgNum() : true;
    }


    @Override
    public void onClickSheetBottom(int position) {
        switch (position) {
            case 0:
                if (getWindow().getAttributes().softInputMode == WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE) {
                    openGoodsBehaviorFragment();
                    InputMethodManager im = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                    View v = getCurrentFocus();
                    if (v != null) {
                        v.clearFocus();
                        im.hideSoftInputFromWindow(v.getWindowToken(), InputMethodManager.HIDE_NOT_ALWAYS);
                    }
                    setOutSideHeight(false);
                    touch_outside.setVisibility(View.VISIBLE);
                    view_bottom.setVisibility(View.GONE);
                }
                break;
            case 1:
                showAttDialog();
                break;
            case 2:
                showHuatiDialog();
                break;
            case 3:
                showCircleDialog();
                break;
            case 4:
                if (PermissionUtils.checkPermissionLocation(PublishActivity.this, PERMISSION_REQUEST_CODE)) {
                    addressSwitch.setOpened(true);
                    isOpen = true;
                }
                break;
            case 5:
                addressSwitch.setOpened(false);
                isOpen = false;
                break;
        }
    }

    @Override
    public void isOrigin(Boolean isOrigin) {
        isCompress = !isOrigin;
    }

    @Override
    public void onBehaviorClose() {
//        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.white).statusBarDarkFont(true).init();
    }

    @Override
    public void onStatuBarMaskShow() {
//        mImmersionBar.fitsSystemWindows(false).statusBarColor(R.color.behavior_mask).statusBarDarkFont(false).init();
    }

    @Override
    public void finish() {
        super.finish();
        this.overridePendingTransition(0, R.anim.bottom_end);
    }
}
