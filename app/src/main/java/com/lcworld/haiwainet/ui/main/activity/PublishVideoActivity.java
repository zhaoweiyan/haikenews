package com.lcworld.haiwainet.ui.main.activity;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSS;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.aliyun.common.global.AliyunTag;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.aliyun.svideo.common.utils.ThreadUtils;
import com.aliyun.svideo.common.utils.UriUtils;
import com.aliyun.svideo.editor.publish.ALIConstants;
import com.aliyun.svideo.editor.publish.ComposeFactory;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.aliyun.svideosdk.editor.AliyunIVodCompose;
import com.aliyun.svideosdk.editor.impl.AliyunVodCompose;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.ServerConstants;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DateUtils;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.HttpUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.dialog.AttentionBottomSheetDialog;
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
import com.lcworld.haiwainet.ui.circle.bean.BaseCircleBean;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.huodong.widget.CommonDialog;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.bean.ImageAuthInfo;
import com.lcworld.haiwainet.ui.main.bean.PublishVideoParams;
import com.lcworld.haiwainet.ui.main.bean.TagTopicVideo;
import com.lcworld.haiwainet.ui.main.bean.TagUserVideo;
import com.lcworld.haiwainet.ui.main.bean.VideoInfoBean;
import com.lcworld.haiwainet.ui.main.bean.VideoUploadBean;
import com.lcworld.haiwainet.ui.main.model.PublishVideoModel;
import com.lcworld.haiwainet.ui.main.modelimpl.PublishVideoImpl;
import com.lcworld.haiwainet.ui.main.presenter.OSSProvider;
import com.lcworld.haiwainet.ui.main.presenter.PublishVideoPresenter;
import com.lcworld.haiwainet.ui.main.view.PublishVideoView;
import com.lcworld.haiwainet.ui.mine.activity.SearchAttentionActivity;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.OSSManager;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.inteface.ICircleLisnter;
import com.lcworld.haiwainet.ui.video.inteface.ISelectHuatiListner;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.Nullable;
import org.xml.sax.XMLReader;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/11/3
 * Description :
 * 字幕 MV 道具特效不能用，没花钱
 */
@Route(path = ConstantUtils.ACTIVITY_PUBLISH_VIDEO)
public class PublishVideoActivity extends BaseActivity<PublishVideoModel, PublishVideoView, PublishVideoPresenter> implements PublishVideoView, View.OnClickListener {

    public static final String TAG = "PublishActivity";
    public static final int CROP_IMAGE_REQUEST_CODE = 2111;
    private static final int HUATI = 1003;
    private static final int ATTENTION = 1004;
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;

    @BindView(R.id.lin_root)
    LinearLayout linRoot;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_publish_publish)
    TextView tvPublishPublish;
    @BindView(R.id.iv_cover)
    RoundAngleImageView ivCover;
    @BindView(R.id.et_publish_title)
    EditText etPublisTitle;
    @BindView(R.id.et_publish_des)
    MentionEditText mMentionEditText;
    @BindView(R.id.lins_tocircle)
    LinearLayout linsTocircle;
    @BindView(R.id.tv_circle)
    TextView tvCircle;
    @BindView(R.id.my_circle)
    RecyclerView myCircle;
    @BindView(R.id.address_switch)
    SwitchView addressSwitch;
    @BindView(R.id.iv_attention)
    ImageView ivAttention;
    @BindView(R.id.iv_huati)
    ImageView ivHuati;
    @BindView(R.id.lins_bottom)
    LinearLayout linsBottom;
    @BindView(R.id.lins_progress)
    LinearLayout linsProgress;
    @BindView(R.id.progress_text)
    TextView mProgressText;
    @BindView(R.id.view_top)
    View viewTop;
    @BindView(R.id.touch_outside)
    View touch_outside;


    /**
     * 视频来源
     */
    private int mVideoSource;

    /**
     * 视频路径
     */
    private String mVideoPath;
    /**
     * 封面路径
     */
    private String mCoverImagePath;
    /**
     * 视频时长（ms）
     */
    private long mVideoDuration;
    /**
     * 视频宽
     */
    private int mVideoWidth;
    /**
     * 视频高
     */
    private int mVideoHeight;
    /**
     * 1：已通过，2：撤回 ， 3：草稿 4 ：删除 5 待审核 6 已驳回
     */
    private int publishStatus;

    /**
     * 是否是从我的视频过来的  id不为null则从草稿进来  coverCrop是否裁切了图片
     */
    private boolean isReedit;
    private boolean coverCrop = false;

    private OSS oss;
    private ImageAuthInfo imageAuthInfo;
    private ImageAuthInfo videoAuthInfo;
    private AliyunVodCompose mComposeClient;
    private boolean mIsUpload;
    private CircleBean cirCBean;
    private CircleAdapter circleAdapter;
    private boolean isOpen = false;
    /**
     * 视频文件大小
     */
    private long videoSize;
    /**
     * OSS oss;
     */
    private String videoTaskId;
    private String objectVideoName, objectImageName, objectVideoPath, objectImagePath;
    private List<String> coverList;
    /**
     * 图片文件大小
     */
    private long imageSize;
    private String mFronReeditPath;
    private String contentCode;
    private String savePath;
    private String saveFileName; // 完整路径名
    private int progress; // 下载进度
    private AlertDialog alertDialog2;
    private static final int DOWNLOADING = 1; // 表示正在下载
    private static final int DOWNLOADED = 2; // 下载完毕
    private static final int DOWNLOAD_FAILED = 3; // 下载失败
    private static final int FINISH = 4; // 不让进入

    private static final int UPLOAD_SUCCESS = 101; // 上传成功
    private static final int UPLOADING = 102; // 正在上传
    private static final int UPLOAD_FAILED = 103; // 上传失败

    private AttentionBottomSheetDialog attentionBottomSheetDialog;
    private HuatiBottomSheetDialog huatiBottomSheetDialog;
    private CircleBottomSheetDialog circleBottomSheetDialog;


    private Handler mHandler = new Handler() {
        @Override
        public void handleMessage(Message msg) {
            // TODO Auto-generated method stub
            switch (msg.what) {
                case DOWNLOADING:
                    mprogress.setProgress(progress);
                    break;
                case DOWNLOADED:
                    if (alertDialog2 != null)
                        alertDialog2.dismiss();
                    File apkFile = new File(saveFileName);
                    if (!apkFile.exists()) {
                        return;
                    }
                    mVideoPath = apkFile.getPath();
                    break;
                case DOWNLOAD_FAILED:
                    isClick = true;
                    Toast.makeText(PublishVideoActivity.this, "获取视频路径失败，请稍候再试", Toast.LENGTH_LONG).show();
                    mHandler.sendEmptyMessageDelayed(FINISH, 2000);
                    break;
                case UPLOAD_SUCCESS:
                    publishMyVideo();
                    break;

                case FINISH:
                    if (alertDialog2 != null)
                        alertDialog2.dismiss();
                    finish();
                    break;
                case UPLOADING:
                    int process = (int) msg.obj;
                    mProgressText.setText("正在上传 " + process + "%");
                    break;
                case UPLOAD_FAILED:
                    isClick = true;
                    String info = (String) msg.obj;
                    mProgressText.setText("上传失败" + ":" + info);
                    mProgressText.postDelayed(new Runnable() {
                        @Override
                        public void run() {
//                            dismissLoading();
                            mProgressText.setVisibility(View.GONE);
                            linsProgress.setVisibility(View.GONE);
                        }
                    }, 2000);
                    break;
                default:
                    break;
            }
        }
    };
    /**
     * materialCode  素材库编号，转码使用
     * vod上传是获取视频凭证后返回的视频id值
     * oss上传是uuid.mp4的值
     * 草稿发布必须
     */
    private String materialCode;
    private List<CircleBean> circleBeans;
    private boolean isClick = true;
    /**
     * 上传视频的封面无原图一说 ,所以还按照之前的压缩逻辑
     */
    private Boolean isCompress = true;
    private boolean isPublishing = false;


    @OnClick({R.id.iv_back, R.id.tv_publish_publish, R.id.rl_cover, R.id.iv_huati, R.id.iv_attention, R.id.lins_tocircle})
    public void onClick(View view) {
        if (!isClick) {
            return;
        }
        switch (view.getId()) {
            case R.id.iv_huati:
//                TransitIntent.getInstance().intentHuatiActivtiy(this, HUATI);
                showHuatiDialog();
                break;
            case R.id.iv_attention:
                showAttDialog();
                break;
            case R.id.lins_tocircle:
                showCircleDialog();
                break;
            case R.id.iv_back:
                showBack();
                break;
            case R.id.tv_publish_publish:
                if (TextUtils.isEmpty(etPublisTitle.getText().toString().trim())) {
                    ToastUtil.showShort("您还没有填写标题");
                    return;
                }
//                isClick = false;
                publishStatus = 1;
//                linsProgress.setVisibility(View.VISIBLE);
//                mProgressText.setVisibility(View.VISIBLE);
                if (isPublishing) {
                    ToastUtil.showShort("上一段视频还未发布完成，请稍后重试");
                } else {
                    if (mCoverImagePath != null && !mCoverImagePath.contains("http")) {
                        getPresenter().putImage(new String[]{mCoverImagePath}, isCompress);
                    } else {
                        publishMyVideo();
                    }
                }

                break;
            case R.id.rl_cover:
                Intent intent = new Intent(this, CoverEditActivity.class);
                intent.putExtra(CoverEditActivity.KEY_PARAM_VIDEO, mVideoPath);
                intent.putExtra(ALIConstants.VIDEO_WIDTH, mVideoWidth);
                intent.putExtra(ALIConstants.VIDEO_HEIGHT, mVideoHeight);
                intent.putExtra(ALIConstants.VIDEO_RECORD_TYPE, mVideoSource);
                startActivityForResult(intent, CROP_IMAGE_REQUEST_CODE);
                break;
        }
    }

    @Override
    public void initView() {
        EventBus.getDefault().register(this);
        mImmersionBar.fitsSystemWindows(false).transparentStatusBar()
                .statusBarDarkFont(false).init();
        ButterKnife.bind(this);
        ivAttention.setEnabled(false);
        ivHuati.setEnabled(false);
//        if (Build.VERSION.SDK_INT >= 19) {
//            viewTop.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
//                    AppUtils.getStatusBarHeight(this)));
//        }
        StringUtil.setTypeFaceBold(tvPublishPublish, this);
        StringUtil.setTypeFaceBold(tvCircle, this);

        Intent intent = getIntent();
        mVideoSource = intent.getIntExtra(ALIConstants.VIDEO_RECORD_TYPE, ALIConstants.VIDEO_RECORD_TYPE_EDIT);
        mVideoPath = intent.getStringExtra(ALIConstants.VIDEO_RECORD_VIDEPATH);
        mFronReeditPath = mVideoPath;
        mCoverImagePath = intent.getStringExtra(ALIConstants.VIDEO_RECORD_COVERPATH);
        mVideoDuration = intent.getLongExtra(ALIConstants.VIDEO_RECORD_DURATION, 0) / 1000;
        mVideoWidth = intent.getIntExtra(ALIConstants.VIDEO_WIDTH, 360);
        mVideoHeight = intent.getIntExtra(ALIConstants.VIDEO_HEIGHT, 640);
        /**
         * 用于后端判断是草稿还是一键发布
         */
        contentCode = getIntent().getStringExtra("contentCode");
        materialCode = getIntent().getStringExtra("materialCode");
        if (mMentionEditText != null) {
            mMentionEditText.clear();
        }
        String title = getIntent().getStringExtra("title");
        String content = getIntent().getStringExtra("content");

        if (contentCode != null) {
            isReedit = true;
            insertMentionEdit(content);
        }
        if (isReedit) {
            etPublisTitle.setText(StringUtil.setStrText(title));
            //android11 不再开放/Android/data/  访问权限，只能更改存储目录
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                savePath = getExternalFilesDir("") + "/Media/" + getPackageName();
            } else {
                savePath = Environment.getExternalStorageDirectory() + "/haike/" + getPackageName();
            }

            saveFileName = savePath + "/editVideo.mp4"; // 完整路径名
            showDownloadDialog();
        }

        if (mCoverImagePath != null && !mCoverImagePath.isEmpty()) {
            Glide.with(this).load(mCoverImagePath).into(ivCover);
        }

        setListener();
        initAdapter();
        mComposeClient = ComposeFactory.INSTANCE.getAliyunVodCompose();
        mComposeClient.init(this);
        if (!isReedit) {
            videoSize = new File(mVideoPath).length();
            imageSize = new File(mCoverImagePath).length();
        }

    }

    private void showCircleDialog() {
        if (circleBottomSheetDialog == null) {
            circleBottomSheetDialog = new CircleBottomSheetDialog(this);
        }
        circleBottomSheetDialog.show(getSupportFragmentManager());
        setOutSideHeight();
        circleBottomSheetDialog.setOnSelectHuati(new ISelectHuatiListner() {
            @Override
            public void onSlide(@Nullable Float slideOffset) {
                setOutSideApla(slideOffset);
            }

            @Override
            public void onSelectHuati(@Nullable Object object) {
                if (object instanceof CircleBean){
                    addCircle((CircleBean) object);
                }
            }
        });
    }

    private void showAttDialog() {
        if (attentionBottomSheetDialog == null) {
            attentionBottomSheetDialog = new AttentionBottomSheetDialog(this);
        }
        attentionBottomSheetDialog.show(getSupportFragmentManager());
        setOutSideHeight();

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

    private void showHuatiDialog() {
        if (huatiBottomSheetDialog == null) {
            huatiBottomSheetDialog = new HuatiBottomSheetDialog(this);
        }
        huatiBottomSheetDialog.show(getSupportFragmentManager());
        setOutSideHeight();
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


    private void setOutSideHeight() {
        touch_outside.setVisibility(View.VISIBLE);
        touch_outside.setAlpha(1);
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

    private void inputTopic(TagTopic tagTopic) {
        if (tagTopic == null || tagTopic.getTagLable() == null) {
            ToastUtil.showShort("话题标题为空");
            return;
        }
        if (mMentionEditText != null && (mMentionEditText.getText().toString().length() + tagTopic.getTagLable().toString().length()) >= 200) {
            ToastUtil.showShort("字数超出限制");
            return;
        }
        mMentionEditText.insert(tagTopic);
    }


    private void inputUser(TagUser tagUser) {
        if (tagUser == null || tagUser.getUserName() == null) {
            ToastUtil.showShort("联系人名称为空");
            return;
        }
        if (mMentionEditText != null && (mMentionEditText.getText().toString().length() + tagUser.getUserName().toString().length()) >= 200) {
            ToastUtil.showShort("字数超出限制");
            return;
        }
        mMentionEditText.insert(tagUser);
    }

    private void insertMentionEdit(String content) {
        final int[] startEndTag = new int[1];
        startEndTag[0] = 0;
        final int[] start = new int[1];
        final Tag[] myTag = new Tag[1];
        final Editable[] op = new Editable[1];
        if (content.contains("\n")) {
            content = content.replaceAll("\\n", "<br>");
        }
        Html.fromHtml("<html>" + content + "</html>", null, new Html.TagHandler() {
            @Override
            public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
                op[0] = output;
                if (tag.toLowerCase().startsWith("tag")) {
                    if (opening) {
                        mMentionEditText.insert(output.subSequence(startEndTag[0], output.length()));
                        myTag[0] = XmlParseUtil.parseStart(xmlReader);
                        start[0] = output.length();
                    } else {
                        final Tag t = myTag[0];
                        if ("media".equals(t.getData_type())) {
                            if ((start[0] + 1) < output.length()) {
                                TagUser tagUser = new TagUser(t.getData_mediaId(), output.subSequence(start[0] + 1, output.length()), t.getData_mediaType());
                                mMentionEditText.insert(tagUser);
                            }

                        } else if ("topic".equals(t.getData_type())) {
                            if ((start[0] + 1) < (output.length() - 2)) {
                                TagTopic tagTopic = new TagTopic(output.subSequence(start[0] + 1, output.length() - 2), t.getData_id());
                                mMentionEditText.insert(tagTopic);
                            }

                        } else {
                            mMentionEditText.insert(output.subSequence(startEndTag[0], output.length()));
                        }
                        startEndTag[0] = output.length();
                    }
                } else if (tag.toLowerCase().startsWith("body")) {
                    mMentionEditText.insert(output.subSequence(startEndTag[0], output.length()));
                }
            }
        });
    }

    private void initAdapter() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.HORIZONTAL);
        circleAdapter = new CircleAdapter(this, true);
        myCircle.setAdapter(circleAdapter);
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


    @Override
    public void onCreate() {
//        requestWindowFeature(Window.FEATURE_NO_TITLE);//去掉标题栏
//        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);//这一句导致软键盘无法顶起底部view
        setContentView(R.layout.activity_publish_video);
//        showMusicControl();
    }

    @Override
    public PublishVideoModel createModel() {
        return new PublishVideoImpl();
    }

    @Override
    public PublishVideoPresenter createPresenter() {
        return new PublishVideoPresenter();
    }

    private void setListener() {
        etPublisTitle.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (editable.length() >= 50) {
                    ToastUtil.showShort("标题不能超过50个字");
                }
                tvPublishPublishIsClick();
            }
        });
        mMentionEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (count == 1 && !TextUtils.isEmpty(s)) {
                    char mentionChar = s.toString().charAt(start);
                    int selectionStart = mMentionEditText.getSelectionStart();
                    if (mentionChar == '@') {
                        showAttDialog();
                        mMentionEditText.getText().delete(selectionStart - 1, selectionStart);
                    } else if (mentionChar == '#') {
                        showHuatiDialog();
                        mMentionEditText.getText().delete(selectionStart - 1, selectionStart);
                    }
                }
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() >= 2000) {
                    ToastUtil.showShort("内容不能超过2000个字");
                }
//                tvPublishPublishIsClick();  只针对标题
            }
        });
        mMentionEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override
            public void onFocusChange(View v, boolean hasFocus) {
                if (hasFocus) {
                    ivAttention.setEnabled(true);
                    ivHuati.setEnabled(true);
                } else {
                    ivAttention.setEnabled(false);
                    ivHuati.setEnabled(false);
                }
            }
        });
        SoftKeyBroadManager softKeyBroadManager = new SoftKeyBroadManager(linRoot);
        softKeyBroadManager.addSoftKeyboardStateListener(new SoftKeyBroadManager.SoftKeyboardStateListener() {
            @Override
            public void onHideKeyboard(int keyboardHeight) {
                linsBottom.requestLayout();
                ivHuati.setImageResource(R.mipmap.to_top_uncan_edit_video);
                ivAttention.setImageResource(R.mipmap.to_attention_uncan_edit_video);
            }

            @Override
            public void onOpenKeyboard(int keyboardHeight) {
                linsBottom.requestLayout();
                ivHuati.setImageResource(R.mipmap.to_top_can_edit_video);
                ivAttention.setImageResource(R.mipmap.to_attention_can_edit_video);
            }
        });
//        boolean checkResult = PermissionUtils.checkPermissionsGroup(this, permission);
//        if (!checkResult) {
//            PermissionUtils.requestPermissions(this, permission, PERMISSION_REQUEST_CODE);
//        } else {
        addressSwitch.setOpened(false);
        isOpen = false;
//        }
        addressSwitch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (PermissionUtils.checkPermissionLocation(PublishVideoActivity.this, PERMISSION_REQUEST_CODE)) {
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
    }

    private void tvPublishPublishIsClick() {
        if (mMentionEditText == null) {
            return;
        }
        if (etPublisTitle == null) {
            return;
        }

        if (!TextUtils.isEmpty(etPublisTitle.getText().toString())) {
            tvPublishPublish.setClickable(true);
            tvPublishPublish.setBackground(PublishVideoActivity.this.getResources().getDrawable(R.drawable.first_time_tag_bg));
        } else {
            tvPublishPublish.setClickable(false);
            tvPublishPublish.setBackground(PublishVideoActivity.this.getResources().getDrawable(R.drawable.shape_2_white_alpha70));
        }
    }

    @Override
    public void onBackPressed() {
        if (isClick) {
            showBack();
        }
    }

    @Override
    public void dealLogicAfterInits() {
        /**
         * 只走推荐的圈子，不走我的圈子了--王勇-银铃-宇鹏-王琰
         */
        getPresenter().getAllCircle();
    }

    @Override
    public void publishVideoFail() {
        isClick = true;
        if (publishStatus == 1) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    ToastUtil.showShort("发布失败请重试");
                }
            });

        } else if (publishStatus == 3) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    ToastUtil.showShort("保存失败请重试");
                }
            });

        }

    }


    /**
     * 显示返回
     */
    public void showBack() {
        if (isReedit) {
            finish();
            return;
        }
        CommonDialog.Builder builder = new CommonDialog.Builder(this);
        builder.setTitle("是否保存到草稿箱？");
        builder.setLeftBtnText("否");
        builder.setRightBtnText("是");
        builder.setPositiveClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                publishStatus = 3;
                linsProgress.setVisibility(View.VISIBLE);
                mProgressText.setVisibility(View.VISIBLE);
                if (mCoverImagePath != null && !mCoverImagePath.contains("http")) {
                    getPresenter().putImage(new String[]{mCoverImagePath}, isCompress);
                } else {
                    publishToALI();
                }
            }
        });
        builder.setNegativeClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//                deleteVideoFile();
                ActivitiesAdd.finishAllActivity();
                finish();
            }
        });
        builder.builder().show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (mIsUpload) {
            mComposeClient.resumeUpload();
        }
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (mIsUpload) {
            mComposeClient.pauseUpload();
        }

    }

    /**
     * 上传图片不再需要，先注释(vod因为阿里云的问题，导致依然需要获取图片凭证)，就怕后期会加上-威岩--润远
     * oss方式不再使用，现在是vod模式
     */
    private void publishToALI() {
        if (isReedit) {
            publishMyVideo();
        } else {
            if (OSSManager.getOSSInfo() != null && "oss".equals(StringUtil.setStrText(OSSManager.getOSSInfo().getUploadType()))) {
                publishToOSS();
            } else {
//                if (!StringUtils.isEmpty(mCoverImagePath)) {
                //跟ios的顺序不同，我需要先上传图片再上传视频，所以这里videoID设置为“”
//                    getPresenter().getImageAuthInfo(StringUtil.setStrText(etPublisTitle.getText().toString().trim()), StringUtil.setStrText(mCoverImagePath), "");
//                    createObjectPath(null);
//                    getPresenter().getVideoAuthInfo(StringUtil.setStrText(etPublisTitle.getText().toString().trim()), objectVideoName, objectVideoPath, objectImagePath);
                PublishVideoParams publishVideoParams = jsonToVideoParams();
                EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRESH_PULISHVIDEO_PROGRESS, publishVideoParams));
                ActivitiesAdd.finishAllActivity();
                finish();
//                }

            }
        }


    }

    private void publishToOSS() {
        oss = initOSS();
        upLoadOSS(oss);
    }

    private OSS initOSS() {
        OSSCredentialProvider credentialProvider;
        //使用自己的获取STSToken的类
        credentialProvider = new OSSProvider(ServerConstants.BASE_URL + "material/oss/sts?regionId=" + OSSManager.getOSSInfo().getRegion());
        ClientConfiguration conf = new ClientConfiguration();
        conf.setConnectionTimeout(15 * 1000); // 连接超时，默认15秒
        conf.setSocketTimeout(15 * 1000); // socket超时，默认15秒
        conf.setMaxConcurrentRequest(5); // 最大并发请求书，默认5个
        conf.setMaxErrorRetry(2); // 失败后最大重试次数，默认2次
        OSS oss = new OSSClient(getApplicationContext(), OSSManager.getOSSInfo().getEndpoint(), credentialProvider, conf);
        return oss;
    }

    /**
     * OSS上传不能设置代理，设置wifi代理就会失败
     *
     * @param oss
     */
    private void upLoadOSS(OSS oss) {
        createObjectPath(oss);
        ObjectMetadata meta = new ObjectMetadata();
        meta.addUserMetadata("x-oss-meta-localvideopath", objectVideoPath);
        meta.addUserMetadata("x-oss-meta-localcoverpath", objectImagePath);
        meta.addUserMetadata("x-oss-meta-productcode", Constants.PRODUCTCODE);
        if (UserData.getUserInfo() != null) {
            if ("pgc".equals(UserData.getUserInfo().getMediaType())) {
                meta.addUserMetadata("x-oss-meta-pgcid", UserData.getUserInfo().getMediaId());
            } else {
                meta.addUserMetadata("x-oss-meta-mediaid", UserData.getUserInfo().getMediaId());
            }
            meta.addUserMetadata("x-oss-meta-mediatype", UserData.getUserInfo().getMediaType());
        } else {
            ToastUtil.showShort("请先登录");
            return;
        }
        meta.addUserMetadata("x-oss-meta-plt", "android");
        meta.addUserMetadata("x-oss-meta-vodregion", OSSManager.getOSSInfo().getVodRegion());
        meta.addUserMetadata("x-oss-meta-filetype", "video");
        meta.addUserMetadata("x-oss-meta-cover", objectImageName);

        //加一个文件类型和文件名称
        PutObjectRequest put = null;
        put = new PutObjectRequest(OSSManager.getOSSInfo().getBucketName(), objectVideoName, mVideoPath, meta);
        put.setCRC64(OSSRequest.CRC64Config.YES);
        // 异步上传时可以设置进度回调
        put.setProgressCallback(new OSSProgressCallback<PutObjectRequest>() {
            @Override
            public void onProgress(PutObjectRequest request, long currentSize, long totalSize) {
                Log.d("PutObject", "currentSize: " + currentSize + " totalSize: " + totalSize);
                int progress = (int) (100 * currentSize / totalSize);
                Message message = new Message();
                message.obj = progress;
                message.what = UPLOADING;
                mHandler.sendMessage(message);
            }
        });

        OSSAsyncTask task = oss.asyncPutObject(put, new OSSCompletedCallback<PutObjectRequest, PutObjectResult>() {
            @Override
            public void onSuccess(PutObjectRequest request, PutObjectResult result) {
                Log.d("PutObject", "UploadSuccess");
                Message message = new Message();
                message.what = UPLOAD_SUCCESS;
                mHandler.sendMessage(message);
            }

            @Override
            public void onFailure(PutObjectRequest request, ClientException clientExcepion, ServiceException serviceException) {
                String info = "";
                // 请求异常
                if (clientExcepion != null) {
                    // 本地异常如网络异常等
                    clientExcepion.printStackTrace();
                    info = "endPoint==" + OSSManager.getOSSInfo().getEndpoint() + "     bucketName==" + OSSManager.getOSSInfo().getBucketName() + "    " + clientExcepion.toString();
                }
                if (serviceException != null) {
                    // 服务异常
                    info = "endPoint==" + OSSManager.getOSSInfo().getEndpoint() + "     bucketName==" + OSSManager.getOSSInfo().getBucketName() + "    " + serviceException.toString();
                }
                LogUtils.d("PutObject failure==" + info);
                Message message = new Message();
                message.obj = info;
                message.what = UPLOAD_FAILED;
                mHandler.sendMessage(message);
            }
        });
    }

    private void createObjectPath(OSS oss) {
        String videoUUID = UUID.randomUUID().toString();
        String imageUUID = UUID.randomUUID().toString();
        if (oss != null) {
            objectVideoName = "hk60/" + videoUUID + ".mp4";
        } else {
            objectVideoName = videoUUID + ".mp4";
        }
        materialCode = objectVideoName;
        objectImageName = imageUUID + ".jpg";

        objectVideoPath = OSSManager.getOSSDomainName() + File.separator + "video" + DateUtils.getDateCatalog() + objectVideoName;
        objectImagePath = OSSManager.getOSSDomainName() + File.separator + "image" + DateUtils.getDateCatalog() + objectImageName;
    }


    /**
     * 封装发表--张威
     * 关联视频相关
     * 高度，宽度，预置的地址url
     * materialType 素材类型(1 缩略图 2 大图 3 图集 4 视频)
     * sourceType  SUT01  编辑平台  SUT02 客户端平台  SUT03 海客户平台
     * materialSize  视频时长
     * 腾讯换成了阿里云--返回结果
     */
    private void publishMyVideo() {

        Map<String, Object> params = new HashMap<>();
        /**
         * 草稿和一键发布会不同的参数(只有图片和视频地址这俩)
         */
        VideoInfoBean videoInfoBean = new VideoInfoBean();
        videoInfoBean.width = mVideoWidth;
        videoInfoBean.height = mVideoHeight;
        videoInfoBean.materialSize = mVideoDuration;
        videoInfoBean.materialType = "4";

        /**
         * 只要传入的视频地址的值不为空并且含http，代表肯定是草稿进入，并且视频url不会更改
         * 如果不包含http，那么必须预设地址objectVideoPath
         */
        if (mFronReeditPath != null && mFronReeditPath.contains("http")) {
            videoInfoBean.materialUrl = mFronReeditPath;
        } else {
            videoInfoBean.materialUrl = objectVideoPath;
        }

        videoInfoBean.audioUrl = videoInfoBean.materialUrl.replace("video", "audio").replace("mp4", "mp3");
        videoInfoBean.materialCode = materialCode;

        List<VideoInfoBean> materialList = new ArrayList<>();
        materialList.add(videoInfoBean);
        params.put(HttpParamsManager.KEY_MATERIA_LIST, materialList);
        /**
         * 只要coverList不为空，代表封面进行了切换，那么封面必然经过上传putImage() 我们自己的接口
         * 不为空并且包含http，只有一种情况，那就是草稿进入，封面没有切换
         * 不为空并且不包含http，那么必然经过了图片上传接口
         */
        if (coverList != null) {
            params.put("coverUrlList", coverList);
        } else if (mCoverImagePath != null && mCoverImagePath.contains("http")) {
            List<String> mList = new ArrayList<>();
            mList.add(mCoverImagePath);
            params.put("coverUrl", mList);
        }

        /**
         * 标题，内容，类型，封面
         */
        params.put(HttpParamsManager.KEY_TITLE, etPublisTitle.getText().toString().trim());
        if (mMentionEditText.getFormatCharSequence() != null && mMentionEditText.getFormatCharSequence().length() > 0) {
            params.put(HttpParamsManager.KEY_CONTENT, String.valueOf(mMentionEditText.getFormatCharSequence()));
        }
        params.put(HttpParamsManager.KEY_CONTENT_TYPE, Constants.TYPE_SMALL_VIDEO);
        params.put("productCode", Constants.PRODUCTCODE);
        params.put("onePublish", Constants.PRODUCTCODE);
        params.put("releaseTime", System.currentTimeMillis());
        params.put("contentCode", contentCode);
        params.put("isPublish", false);//是否不审核直接发布

        /**
         * @ 联系人 和话题
         */
        Map<String, Object> insertDataListBean = mMentionEditText.getBean();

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
            params.put("atList", tagUserVideos);
        }

        if (insertDataListBean != null && insertDataListBean.containsKey(InsertData.TAGTOPIC_LIST)) {
            List<TagTopic> tagTopicList = insertDataListBean.get(InsertData.TAGTOPIC_LIST) == null ? null : (List<TagTopic>) insertDataListBean.get(InsertData.TAGTOPIC_LIST);
            List<TagTopicVideo> tagTopicVideos = new ArrayList<>();
            for (int i = 0; i < tagTopicList.size(); i++) {
                TagTopic tagTopic = tagTopicList.get(i);
                TagTopicVideo tagTopicVideo = new TagTopicVideo();
                tagTopicVideo.correlationCode = String.valueOf(tagTopic.getTagId());
                tagTopicVideo.contentType = Constants.TYPE_TOPIC;//张威-吕杰--这里将类型topic改成了CT006
                tagTopicVideo.title = String.valueOf(tagTopic.getTagLable());
                tagTopicVideos.add(tagTopicVideo);
            }
            params.put("articleList", tagTopicVideos);
        }

        /**
         * 圈子
         */
        if (cirCBean != null) {
            List<BaseCircleBean> mList = new ArrayList<>();
            BaseCircleBean baseCircleBean = new BaseCircleBean();
            baseCircleBean.setCircleId(cirCBean.getId());
            baseCircleBean.setCircleName(cirCBean.getCircleName());
            mList.add(baseCircleBean);
            params.put("circle", mList);
        }

        if (publishStatus == 3) {
            params.put("auditStatus", "AUDIT-03");
        }
        Location locations = UNBDLocationUtil.getInstance().getLocations(this);
        if (locations != null && isOpen) {
            params.put("longitude", locations.getLongitude());
            params.put("latitude", locations.getLatitude());
        }
//        printParms(params);
        publishVideo(params);
    }

    /**
     * 封装参数，传给首页，方便上传视频
     * 关联视频相关
     * 高度，宽度，预置的地址url
     * materialType 素材类型(1 缩略图 2 大图 3 图集 4 视频)
     * sourceType  SUT01  编辑平台  SUT02 客户端平台  SUT03 海客户平台
     * materialSize  视频时长
     * 腾讯换成了阿里云--返回结果
     */
    private PublishVideoParams jsonToVideoParams() {

        PublishVideoParams publishVideoParams = new PublishVideoParams();

        publishVideoParams.mVideoPath = mVideoPath;

        /**
         * 草稿和一键发布会不同的参数(只有图片和视频地址这俩)
         */
        VideoInfoBean videoInfoBean = new VideoInfoBean();
        videoInfoBean.width = mVideoWidth;
        videoInfoBean.height = mVideoHeight;
        videoInfoBean.materialSize = mVideoDuration;
        videoInfoBean.materialType = "4";

        /**
         * 只要传入的视频地址的值不为空并且含http，代表肯定是草稿进入，并且视频url不会更改
         * 如果不包含http，那么必须预设地址objectVideoPath
         */
        if (mFronReeditPath != null && mFronReeditPath.contains("http")) {
            videoInfoBean.materialUrl = mFronReeditPath;
        } else {
            videoInfoBean.materialUrl = objectVideoPath;
        }
        videoInfoBean.materialCode = materialCode;

        List<VideoInfoBean> materialList = new ArrayList<>();
        materialList.add(videoInfoBean);
        publishVideoParams.materialList = materialList;

        /**
         * 只要coverList不为空，代表封面进行了切换，那么封面必然经过上传putImage() 我们自己的接口
         * 不为空并且包含http，只有一种情况，那就是草稿进入，封面没有切换
         * 不为空并且不包含http，那么必然经过了图片上传接口
         */
        if (coverList != null) {
            publishVideoParams.coverList = coverList;
        } else if (mCoverImagePath != null && mCoverImagePath.contains("http")) {
            List<String> mList = new ArrayList<>();
            mList.add(mCoverImagePath);
            publishVideoParams.coverList = mList;
        }

        /**
         * 标题，内容，类型，封面
         */
        publishVideoParams.etPublisTitle = etPublisTitle.getText().toString().trim();

        if (mMentionEditText.getFormatCharSequence() != null && mMentionEditText.getFormatCharSequence().length() > 0) {
            publishVideoParams.mMentionEditString = String.valueOf(mMentionEditText.getFormatCharSequence());
        }
        publishVideoParams.contentType = Constants.TYPE_SMALL_VIDEO;
        publishVideoParams.productCode = Constants.PRODUCTCODE;
        publishVideoParams.onePublish = Constants.PRODUCTCODE;
        publishVideoParams.releaseTime = System.currentTimeMillis();
        publishVideoParams.contentCode = contentCode;
        publishVideoParams.isPublish = false;
        /**
         * @ 联系人 和话题
         */
        Map<String, Object> insertDataListBean = mMentionEditText.getBean();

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
            publishVideoParams.atList = tagUserVideos;
        }

        if (insertDataListBean != null && insertDataListBean.containsKey(InsertData.TAGTOPIC_LIST)) {
            List<TagTopic> tagTopicList = insertDataListBean.get(InsertData.TAGTOPIC_LIST) == null ? null : (List<TagTopic>) insertDataListBean.get(InsertData.TAGTOPIC_LIST);
            List<TagTopicVideo> tagTopicVideos = new ArrayList<>();
            for (int i = 0; i < tagTopicList.size(); i++) {
                TagTopic tagTopic = tagTopicList.get(i);
                TagTopicVideo tagTopicVideo = new TagTopicVideo();
                tagTopicVideo.correlationCode = String.valueOf(tagTopic.getTagId());
                tagTopicVideo.contentType = Constants.TYPE_TOPIC;//张威-吕杰--这里将类型topic改成了CT006
                tagTopicVideo.title = String.valueOf(tagTopic.getTagLable());
                tagTopicVideos.add(tagTopicVideo);
            }
            publishVideoParams.articleList = tagTopicVideos;
        }

        /**
         * 圈子
         */
        if (cirCBean != null) {
            List<BaseCircleBean> mList = new ArrayList<>();
            BaseCircleBean baseCircleBean = new BaseCircleBean();
            baseCircleBean.setCircleId(cirCBean.getId());
            baseCircleBean.setCircleName(cirCBean.getCircleName());
            mList.add(baseCircleBean);
            publishVideoParams.circle = mList;
        }

        if (publishStatus == 3) {
            publishVideoParams.auditStatus = "AUDIT-03";
        }
        Location locations = UNBDLocationUtil.getInstance().getLocations(this);
        if (locations != null && isOpen) {
            publishVideoParams.longitude = locations.getLongitude();
            publishVideoParams.latitude = locations.getLatitude();
        }
        return publishVideoParams;
    }

    public void publishVideo(Map requestbody) {
        getPresenter().publishVideo(requestbody);
    }

    /**
     *
     *  图片的阿里Ali上传步骤
     *
     * 上传流程：
     * 1、通过表单获取调用接口获取凭证
     * 2、初始化并回调
     * // create VODUploadClient
     * final VODUploadClient uploader = new VODUploadClientImpl(getApplicationContext());
     * // setup callback
     * VODUploadCallback callback = new VODUploadCallback(){
     *     @Override
     *     public void onUploadSucceed(UploadFileInfo info) {
     *         OSSLog.logDebug("onsucceed ------------------" + info.getFilePath());
     *     }
     *
     *     @Override
     *     public void onUploadFailed(UploadFileInfo info, String code, String message) {
     *         OSSLog.logError("onfailed ------------------ " + info.getFilePath() + " " + code + " " + message);
     *     }
     *
     *     @Override
     *     public void onUploadProgress(UploadFileInfo info, long uploadedSize, long totalSize) {
     *         OSSLog.logDebug("onProgress ------------------ " + info.getFilePath() + " " + uploadedSize + " " + totalSize);
     *     }
     *
     *     @Override
     *     public void onUploadTokenExpired() {
     *         OSSLog.logError("onExpired ------------- ");
     *         //重新刷新上传凭证：RefreshUploadVideo。
     *         uploadAuth = "此处需要设置重新刷新凭证之后的值";
     *         uploader.resumeWithAuth(uploadAuth);
     *     }
     *
     *     @Override
     *     public void onUploadRetry(String code, String message) {
     *         OSSLog.logError("onUploadRetry ------------- ");
     *     }
     *
     *     @Override
     *     public void onUploadRetryResume() {
     *         OSSLog.logError("onUploadRetryResume ------------- ");
     *     }
     *
     *     @Override
     *     public void onUploadStarted(UploadFileInfo uploadFileInfo) {
     *         OSSLog.logError("onUploadStarted ------------- ");
     *         //uploadAuth及uploadAddress即为上传凭证和地址。
     *         uploader.setUploadAuthAndAddress(uploadFileInfo, uploadAuth, uploadAddress);
     *     }
     * };
     * //上传初始化
     * uploader.init(callback);
     *
     * 3、构造添加图片文件到上传列表的上传请求函数。
     * String filePath = “图片文件地址”;
     * VodInfo vodInfo = new VodInfo();
     * vodInfo.setTitle(“标题” + index);
     * vodInfo.setDesc(“描述.” + index);
     * vodInfo.cateId (19);
     * vodInfo.tags(“sports”);
     * uploader.addFile(filePath,vodInfo);
     *
     * 4、开始上传void start();
     *  uploader.start()
     */

    private final AliyunVodCompose.AliyunIVodUploadCallBack mUploadCallback = new AliyunVodCompose.AliyunIVodUploadCallBack() {

        @Override
        public void onUploadSucceed() {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    if (mComposeClient != null && mComposeClient.getState() == AliyunIVodCompose.AliyunComposeState.STATE_IMAGE_UPLOADING) {
                        if (mVideoPath != null) {
                            createObjectPath(null);
                            LogUtils.d("上传步骤2视频凭证");
                            getPresenter().getVideoAuthInfo(StringUtil.setStrText(etPublisTitle.getText().toString().trim()), objectVideoName, objectVideoPath, objectImagePath);
                        }
                        return;
                    }
                    LogUtils.d("上传步骤1图片凭证========视频上传加载框从这里开始进度条");
                    mProgressText.setCompoundDrawablesWithIntrinsicBounds(com.aliyun.svideo.editor.R.mipmap.aliyun_svideo_icon_composite_success,
                            0, 0, 0);
                    mProgressText.setText(R.string.upload_success);
                    mProgressText.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            mProgressText.setVisibility(View.GONE);
                            linsProgress.setVisibility(View.GONE);
                        }
                    }, 2000);

                    publishMyVideo();
                }
            });

        }

        @Override
        public void onUploadFailed(String code, String message) {
            Log.e(AliyunTag.TAG, "onUploadFailed, errorCode:" + code + ", msg:" + message);
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
//                    mProgress.setProgress(0);
                    mProgressText.setText(R.string.upload_failed);
                    mProgressText.postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            mProgressText.setVisibility(View.GONE);
                            linsProgress.setVisibility(View.GONE);
                        }
                    }, 2000);
                }
            });

        }

        @Override
        public void onUploadProgress(final long uploadedSize, final long totalSize) {

            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    int progress = 0;
                    if (mComposeClient.getState() == AliyunVodCompose.AliyunComposeState.STATE_IMAGE_UPLOADING) {
                        progress = (int) ((uploadedSize * 100) / (totalSize + videoSize));
                        mProgressText.setText("图片正在上传 aa" + progress + "%");
                    } else if (mComposeClient.getState() == AliyunVodCompose.AliyunComposeState.STATE_VIDEO_UPLOADING) {
                        progress = (int) (((uploadedSize + imageSize) * 100) / (totalSize + imageSize));
                        mProgressText.setText("视频正在上传 aa" + progress + "%");
                    }
                    LogUtils.d("上传步骤进度========progress==" + progress);
//                    mProgress.setProgress(progress);

                }
            });

        }

        @Override
        public void onUploadRetry(String code, String message) {

        }

        @Override
        public void onUploadRetryResume() {

        }

        @Override
        public void onUploadTokenExpired() {
            if (mComposeClient.getState() == AliyunIVodCompose.AliyunComposeState.STATE_IMAGE_UPLOADING) {
                if (videoAuthInfo != null && videoAuthInfo.getVideoId() != null) {
                    getPresenter().getImageAuthInfo(StringUtil.setStrText(etPublisTitle.getText().toString().trim()), StringUtil.getFileSuffix(mCoverImagePath), videoAuthInfo.getVideoId());
                }
            } else if (mComposeClient.getState() == AliyunIVodCompose.AliyunComposeState.STATE_VIDEO_UPLOADING) {
                if (videoAuthInfo != null && videoAuthInfo.getVideoId() != null){
                    getPresenter().refreshVideoUpload(videoAuthInfo.getVideoId());
                }
            }
        }
    };

    @Override
    public void getVideoAuthInfoSucc(ImageAuthInfo videoAuthInfo, Boolean isRefreash) {
        this.videoAuthInfo = videoAuthInfo;
        materialCode = videoAuthInfo.getVideoId();
        //实例化VODUploadClientImpl  视频凭证uploader才能用
        if (videoAuthInfo != null && mComposeClient != null) {
            int rv = 0;
            if (isRefreash) {
                rv = mComposeClient.refreshWithUploadAuth(videoAuthInfo.getUploadAuth());
            } else {
                rv = mComposeClient.uploadVideoWithVod(mVideoPath, videoAuthInfo.getUploadAddress(), videoAuthInfo.getUploadAuth(), mUploadCallback);
            }
            if (rv < 0) {
                ThreadUtils.runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        ToastUtil.showToast(PublishVideoActivity.this, "上传参数错误");
                    }
                });
            } else {
                mIsUpload = true;
            }
        }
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
            getPresenter().getAllCircle();
        }
    }

    @Override
    public void getAllCircleSucc(List<CircleBean> circleBean) {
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
        CircleBean circleBean1 = UserData.getCircleBean();
        addCircle(circleBean1);
        UserData.setCircleBean(null);
    }


    private void addCircle(CircleBean circleBean) {
        if (circleBean != null) {
            if (circleBeans != null && circleBeans.size() > 0) {
                cirCBean = circleBean;
                Boolean isAdd = false;
                for (int i = 0; i < circleBeans.size(); i++) {
                    if (StringUtil.setStrText(circleBean.getId()).equals(StringUtil.setStrText(circleBeans.get(i).getId()))) {
                        circleAdapter.setPosition(i);
                        myCircle.scrollToPosition(i);
                        isAdd = true;
                        break;
                    }
                }
                if (!isAdd) {
                    circleBeans.add(0, circleBean);
                    circleAdapter.setCircleBeanList(circleBeans);
                    circleAdapter.setPosition(0);
                    myCircle.scrollToPosition(0);
                }
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == Activity.RESULT_OK) {
            if (requestCode == CROP_IMAGE_REQUEST_CODE) {
                String thumbPath = data.getStringExtra(ALIConstants.VIDEO_RECORD_COVERPATH);
                if (!TextUtils.isEmpty(thumbPath)) {
                    RequestOptions options = new RequestOptions();
                    options = options.diskCacheStrategy(DiskCacheStrategy.NONE);
                    Glide.with(this).load(Uri.fromFile(new File(thumbPath))).apply(options).into(ivCover);
                    mCoverImagePath = thumbPath;
                }
            } else if (requestCode == HUATI) {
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
//        if (requestCode == ALL_PERMISSION_REQUEST_CODE && Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            if (Environment.isExternalStorageManager()) {
//                showDownloadDialog();
//            } else {
//                finish();
//                ToastUtil.showShort("存储权限获取失败");
//            }
//        }
    }


    /**
     * 显示进度条对话框
     *
     * @param isForce
     */
    private ProgressBar mprogress; // 下载进度条控件

    public void showDownloadDialog() {
        //android11 不再开放/Android/data/  访问权限，访问公共存储目录也需要权限-targetSdkVersion换成30趣视频闪退
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && !Environment.isExternalStorageManager()) {
//            Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
//            startActivityForResult(intent, ALL_PERMISSION_REQUEST_CODE);
//        } else {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("正在下载");
        final LayoutInflater inflater = LayoutInflater.from(this);
        View v = inflater.inflate(R.layout.softupdate_progress, null);
        mprogress = (ProgressBar) v.findViewById(R.id.update_progress);
        dialog.setView(v);
        alertDialog2 = dialog.create();
        alertDialog2.setCancelable(true);
        alertDialog2.show();

        // 下载视频
        downloadVideo();
//        }

    }

    /**
     * 下载视频
     */
    public void downloadVideo() {
        new Thread(new Runnable() {
            @Override
            public void run() {
                // TODO Auto-generated method stub
                try {
                    //下载地址
                    URL url = new URL(mVideoPath);

                    HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                    conn.connect();

                    int length = conn.getContentLength();
                    InputStream is = conn.getInputStream();

                    File file = new File(savePath);
                    if (!file.exists()) {
                        file.mkdir();
                    }

                    String videoFile = saveFileName;
                    File videoFiles = new File(videoFile);
                    FileOutputStream fos = new FileOutputStream(videoFiles);

                    int count = 0;
                    byte buf[] = new byte[1024];
                    do {
                        int numread = is.read(buf);
                        count += numread;
                        progress = (int) (((float) count / length) * 100);
                        // 更新进度
                        mHandler.sendEmptyMessage(DOWNLOADING);
                        if (numread <= 0) {
                            mHandler.sendEmptyMessage(DOWNLOADED);
                            break;
                        }
                        fos.write(buf, 0, numread);
                    } while (true);
                    fos.close();
                    is.close();
                } catch (Exception e) {
                    mHandler.sendEmptyMessage(DOWNLOAD_FAILED);
                    e.printStackTrace();
                }
            }
        }).start();
    }


    private void deleteVideoFile() {
        if (mVideoSource == ALIConstants.VIDEO_RECORD_TYPE_EDIT) {
            HttpUtils.deleteFile(mVideoPath);
            /**
             * 上传视频后，本地没有删掉---20210729
             *  UriUtils类   saveImgToMediaStore方法导致删除不干净--不删除了
             */
            ContentResolver resolver = getContentResolver();
            if (UriUtils.item != null) {
                resolver.delete(UriUtils.item, null, null);
                UriUtils.item = null;
            }
        }
    }


    @Override
    public void publishVideoSucc(VideoUploadBean videoUploadBean) {
        isClick = true;
        if (videoUploadBean != null) {
//            deleteVideoFile();
            if (publishStatus == 1) {
                ToastUtil.showShort("发布成功");
                /**
                 * 留着，暂时不用，这里因为传送给附近的视频不带封面的时候会异常，所以抓取异常，不做跳转附近
                 */
//                try {
//
//                    //6.0使用jumpType跳转
//                    BaseSearchBean baseSearchBean = new BaseSearchBean();
//                    /**
//                     * 媒体号
//                     */
//                    baseSearchBean.setMediaId(UserData.getUserInfo().getMediaId());
//                    baseSearchBean.setPgcId(UserData.getUserInfo().getMediaId());
//                    baseSearchBean.setMediaName(UserData.getUserInfo().getName());
//                    baseSearchBean.setMediaType(UserData.getUserInfo().getMediaType());
//                    baseSearchBean.setMediaIcon(UserData.getUserInfo().getIcon());
//                    baseSearchBean.setFollowType("0");
//                    /**
//                     * 内容图片
//                     */
//                    baseSearchBean.setId(videoUploadBean.getContentId());
//                    baseSearchBean.setTitle(videoUploadBean.getTitle());
//                    baseSearchBean.setContent(videoUploadBean.getSummary());
//                    baseSearchBean.setPlayCount("0");
//                    baseSearchBean.setAuditStatus(Constants.AuditStatus_WAIT);
//
//                    baseSearchBean.setCover(videoUploadBean.getCoverUrlList());
//
//                    Bundle bundle = new Bundle();
//                    bundle.putSerializable("baseSearchBean", baseSearchBean);
//                    TransitIntent.getInstance().intentMainActivity(Constants.JUMP_ROOT_VIDEO, Constants.JUMP_SMALL_VIDEO, bundle);
//
//                    ActivitiesAdd.finishAllActivity();
//                } catch (Exception e) {
//                    e.printStackTrace();
//                    ActivitiesAdd.finishAllActivity();
//                }
                ActivitiesAdd.finishAllActivity();
            } else {
                ToastUtil.showShort("保存草稿成功");
                ActivitiesAdd.finishAllActivity();
            }
            finish();
        }
    }

    @Override
    public void getImageAuthInfoSucc(ImageAuthInfo imageAuthInfo) {
        if (!TextUtils.isEmpty(mVideoPath)) {
            this.imageAuthInfo = imageAuthInfo;
            if (imageAuthInfo != null && mComposeClient != null) {
                int rv = mComposeClient.uploadImageWithVod(mCoverImagePath, imageAuthInfo.getUploadAddress(), imageAuthInfo.getUploadAuth(), mUploadCallback);
                if (rv < 0) {
                    ThreadUtils.runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            ToastUtil.showToast(PublishVideoActivity.this, "上传参数错误");
                        }
                    });
                } else {
                    mIsUpload = true;
                }
            }

        }
    }

    @Override
    public void getImgSucc(List<String> list) {
        this.coverList = list;
        publishToALI();
    }

    @Override
    public void getImageAuthInfoFail() {
        //只是为了上传失败后可以点击控件
        isClick = true;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了relatedNews
                addressSwitch.setOpened(true);
                isOpen = addressSwitch.isOpened();
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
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
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }


    private void printParms(Map<String, Object> params) {
        StringBuffer sb = new StringBuffer();
//        打印上传参数
        sb.append("------------------------start------------------------------\n");
        sb.append(params);
        sb.append("\n------------------------end------------------------------");
        try {
            long timestamp = System.currentTimeMillis();
            DateFormat formatter = new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss");
            String time = formatter.format(new Date());
            String fileName = "上传视频传参-" + time + "-" + timestamp + ".txt";
            if (Environment.getExternalStorageState().equals(Environment.MEDIA_MOUNTED)) {
                String path = Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "upload/";
                File dir = new File(path);
                if (!dir.exists()){
                    dir.mkdirs();
                }
                // 创建新的文件
                if (!dir.exists()){
                    dir.createNewFile();
                }

                FileOutputStream fos = new FileOutputStream(path + fileName);
                fos.write(sb.toString().getBytes());
                // 答出log日志到控制台
                LogcatCrashInfo(path + fileName);
                fos.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "saveCatchInfo2File() an error occured while writing file... Exception:");
        }

    }

    /**
     * 将捕获的导致崩溃的错误信息保存在sdcard 和输出到LogCat中
     *
     * @param fileName
     * @since V1.0
     */
    private void LogcatCrashInfo(String fileName) {
        if (!new File(fileName).exists()) {
            Log.e(TAG, "LogcatCrashInfo() 日志文件不存在");
            return;
        }
        FileInputStream fis = null;
        BufferedReader reader = null;
        String s = null;
        try {
            fis = new FileInputStream(fileName);
            reader = new BufferedReader(new InputStreamReader(fis, "GBK"));
            while (true) {
                s = reader.readLine();
                if (s == null)
                    break;
                Log.e(TAG, s);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally { // 关闭流
            try {
                reader.close();
                fis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.Publish_Progress) {
                int param3 = event.getParam3();
                if (param3 >= 1 && param3 <= 100) {
                    isPublishing = true;
                } else {
                    isPublishing = false;
                }
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            EventBus.getDefault().unregister(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void finish() {
        super.finish();
        this.overridePendingTransition(0, R.anim.bottom_end);
    }
}
