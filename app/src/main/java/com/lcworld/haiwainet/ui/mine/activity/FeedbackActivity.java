package com.lcworld.haiwainet.ui.mine.activity;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.ActivityCompat;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.ShowGridView;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.main.adapter.PublishPicAdapter;
import com.lcworld.haiwainet.ui.mine.adapter.GrideQuestionAdapter;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassBean;
import com.lcworld.haiwainet.ui.mine.model.UserDetailsModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.UserDetailsImpl;
import com.lcworld.haiwainet.ui.mine.presenter.UserDetailsPresenter;
import com.lcworld.haiwainet.ui.mine.view.UserDetailsView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.bottomsheetbehavior.Utils;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * 意见反馈
 */
@Route(path = ConstantUtils.ACTIVITY_FEEDBACK)
public class FeedbackActivity extends BaseActivity<UserDetailsModel, UserDetailsView, UserDetailsPresenter> implements UserDetailsView, View.OnClickListener {

    @BindView(R.id.et_suggestion)
    EditText etSuggestion;
    @BindView(R.id.tv_suggestion_num)
    TextView tvSuggestionNum;
    @BindView(R.id.et_phone)
    EditText etPhone;
    @BindView(R.id.gride_question)
    ShowGridView grideQuestion;
    @BindView(R.id.grid_pic)
    ShowGridView gridPic;
    @BindView(R.id.tv_pic_num)
    TextView tvPicNum;
    @BindView(R.id.tv_next)
    TextView tvNext;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.tv_question)
    TextView tvQuestion;
    @BindView(R.id.tv_desc)
    TextView tvDesc;
    @BindView(R.id.tv_phone)
    TextView tvPhone;

    private GrideQuestionAdapter grideQuestionadapter;
    private PublishPicAdapter adapter;
    private List<LocalMedia> mList;
    private List<String> imageList = new ArrayList<>();
    private QuestionClassBean questionBean;

    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;

    private Boolean isCompress = true;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_mine_feedback);
        showMusicControl();
    }

    @Override
    public UserDetailsModel createModel() {
        return new UserDetailsImpl();
    }

    @Override
    public UserDetailsPresenter createPresenter() {
        return new UserDetailsPresenter();
    }

    @Override
    public void initView() {
        setFont();
        initPicAdapter();
        initLisnter();
    }

    private void setFont() {
        StringUtil.setTypeFaceBold(tvTitle, this);
        StringUtil.setTypeFaceBold(tvQuestion, this);
        StringUtil.setTypeFaceBold(tvDesc, this);
        StringUtil.setTypeFaceBold(tvPicNum, this);
        StringUtil.setTypeFaceBold(tvPhone, this);

    }

    @Override
    public void dealLogicAfterInits() {
        getPresenter().getQuestion("feedbackType", 1);
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    @OnClick({R.id.tv_next, R.id.iv_back})
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_next:
                submit();
                break;
            case R.id.iv_back:
                finish();
                break;
        }
    }

    private void initPicAdapter() {
        LogUtils.d("mList init");
        mList = new ArrayList<>();
        adapter = new PublishPicAdapter(this, mList, 4, 4);
        gridPic.setAdapter(adapter);
        adapter.setMyCallback(new PublishPicAdapter.MyCallback() {
            @Override
            public void del(int pos, String path) {
                mList.remove(pos);
                LogUtils.d("mList remove");
                canPushUp();
                adapter.notifyDataSetChanged();
                tvPicNum.setText("上传图片（" + mList.size() + "/4）");
            }

            @Override
            public void add() {

                getpicture();

            }
        });
    }

    private void getpicture() {
            if(PermissionUtils.checkPermissionImage(this,PERMISSION_REQUEST_CODE)){
                if (mPreference != null && mPreference.getDayNightMode() == 1) {
                    Utils.setDayNight(true);
                } else {
                    Utils.setDayNight(false);
                }
                PictureSelector.create(FeedbackActivity.this)
                        .openGallery(PictureMimeType.ofImage())
                        .maxSelectNum(4 - mList.size())
                        .imageSpanCount(4)
                        .compress(true)
                        .selectionMode(PictureConfig.MULTIPLE)
                        .theme(R.style.picture_white_style)
                        .forResult(PictureConfig.CHOOSE_REQUEST);
            }
//        }

    }

    private void canPushUp() {
        if (questionBean != null && !etSuggestion.getText().toString().isEmpty() && !etPhone.getText().toString().isEmpty()) {
            tvNext.setEnabled(true);
            tvNext.setBackground(this.getResources().getDrawable(R.drawable.first_time_tag_bg));
        } else {
            tvNext.setEnabled(false);
            tvNext.setBackground(this.getResources().getDrawable(R.drawable.shape2_d8d8d8));
        }
    }


    private void initLisnter() {
        etSuggestion.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                String toString = editable.toString();
                if (toString != null) {
                    tvSuggestionNum.setText(toString.length() + "");
                } else {
                    tvSuggestionNum.setText("0");
                }
                canPushUp();
            }
        });
        etPhone.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                canPushUp();
            }
        });
    }

    private void submit() {
        tvNext.setEnabled(false);
        if (mList != null && mList.size() > 0) {
            //有图片的时候先获取图片的信息;
            getPresenter().putImage(imgToString(), isCompress);
        } else {
            createPublish();
        }

    }

    public String[] imgToString() {
        String[] s = new String[mList.size()];
        for (int i = 0; i < mList.size(); i++) {
            s[i] = mList.get(i).getPath();
        }
        return s;
    }

    private void createPublish() {
        if (questionBean == null) {
            return;
        }
        // validate
        String suggestion = etSuggestion.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        //提交
        getPresenter().getCoupleBack(suggestion, phone, imageList, questionBean.getDicKey(), questionBean.getDicValue());
    }

    @Override
    public void getSucc(LoginBean bean) {

    }

    @Override
    public void modifySucc(LoginBean bean) {

    }

    @Override//意见反馈
    public void getSucce(BaseResponse coupleBackResponse) {
        ToastUtil.showLong("反馈已提交成功");
        finish();
    }

    @Override
    public void getImgSucc(List<String> list) {
        imageList.clear();
        imageList.addAll(list);
        createPublish();
    }

    @Override
    public void getQuestion(List<QuestionClassBean> baseResponse) {
        initQuestionAdapter(baseResponse);
    }

    private void initQuestionAdapter(List<QuestionClassBean> baseResponse) {
        grideQuestionadapter = new GrideQuestionAdapter(this, baseResponse);
        grideQuestion.setAdapter(grideQuestionadapter);
        grideQuestion.setOnItemClickListener(new AdapterView.OnItemClickListener() {

            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                QuestionClassBean questionClassBean = baseResponse.get(position);
                questionBean = questionClassBean;
                grideQuestionadapter.setPosition(position);
                canPushUp();
            }
        });
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults); PermissonDialog.releaseInstance();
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
                getpicture();
            }
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        LogUtils.d("mList=回调=" + mList.size());
        if (requestCode == PictureConfig.CHOOSE_REQUEST && data != null) {
            isCompress = data.getBooleanExtra("pictureTvImgNum_IsSelected", true);
            // 图片选择结果回调
            List<LocalMedia> selectList = PictureSelector.obtainMultipleResult(data);
            // 例如 LocalMedia 里面返回三种path
            // 1.media.getPath(); 为原图path
            // 2.media.getCutPath();为裁剪后path，需判断media.isCut();是否为true
            // 3.media.getCompressPath();为压缩后path，需判断media.isCompressed();是否为true
            // 如果裁剪并压缩了，以取压缩路径为准，因为是先裁剪后压缩的
            //部分机型出现旋转的额问题,需处理
            resolveRotate(selectList);
        }
        if (requestCode == ALL_PERMISSION_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            getpicture();
        }
    }

    /**
     * 处理图片旋转的问题
     *
     * @param selectList
     */
    private void resolveRotate(final List<LocalMedia> selectList) {
        new Thread(new Runnable() {
            @Override
            public void run() {
                if (selectList != null && selectList.size() > 0) {
                    for (LocalMedia media : selectList) {
                        int degree = ImageUtils.readPictureDegree(media.getPath());
                        if (degree != 0) {
                            String path = Environment.getExternalStorageDirectory() + "/haike";
                            File file = new File(path);
                            if (!file.exists()) {
                                file.mkdirs();
                            }
                            String outPath = ImageUtils.rotaingImageView(degree, media.getPath(), path);
                            media.setPath(outPath);
                        }
                    }
                    mList.addAll(selectList);
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            canPushUp();
                            tvPicNum.setText("上传图片（" + mList.size() + "/4）");
//                            isImageOrEditNotNUll(String.valueOf(mMentionedittext.getFormatCharSequence()));
                            adapter.notifyDataSetChanged();
                        }
                    });
                }

            }
        }).start();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Utils.setIsOrigin(false);
    }
}
