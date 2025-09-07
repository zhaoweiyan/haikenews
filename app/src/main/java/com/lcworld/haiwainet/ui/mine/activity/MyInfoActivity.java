package com.lcworld.haiwainet.ui.mine.activity;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.dialog.MyPopWindow;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.login.bean.AbroadStudyBean;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.mine.bean.QuestionClassBean;
import com.lcworld.haiwainet.ui.mine.model.UserDetailsModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.UserDetailsImpl;
import com.lcworld.haiwainet.ui.mine.presenter.UserDetailsPresenter;
import com.lcworld.haiwainet.ui.mine.view.UserDetailsView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.timepicker.OptionsPickerView;
import com.lcworld.haiwainet.ui.utils.timepicker.TimePickerView;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.widget.bottomsheetbehavior.Utils;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 作者 Wang
 * 日期 2017/6/17.
 * 描述 个人信息页面
 */

@Route(path = ConstantUtils.ACTIVITY_EDIT_INFO)
public class MyInfoActivity extends BaseActivity<UserDetailsModel, UserDetailsView, UserDetailsPresenter> implements UserDetailsView, View.OnClickListener {

    private CircleImageView ivAvatar;
    private RelativeLayout rel_header;
    private RelativeLayout rl_nickname;
    private TextView tv_audit;
    private TextView tv_nickname;
    private RelativeLayout rl_nicksex;
    private TextView tv_sex;
    private TextView tv_save;
    private RelativeLayout rl_birthday;
    private TextView tv_birthday;
    private RelativeLayout rl_address;
    private TextView tv_address_co;
    private LinearLayout ll_signature;
    private TextView tv_signature;
    private LinearLayout ll_sex;
    private int RequestCode = 2;
    private int RequestCode1 = 3;
    private MyPopWindow popWindow;

    private String countryName;
    private boolean flag = true;
    private String provinceName;
    private String cityName;
    private static final int REQUEST_COUNTRY = 0;
    private TextView tv_liuxue_status, tv_country, tv_school;
    private LinearLayout lins_status;
    private AbroadStudyBean abroadStudyBean;
    private String topAvatarUrl;
    private String countryId;

    private TimePickerView pvTime;
    private List<String> sexList;
    private OptionsPickerView pvOptions;
    private String birthday;
    private boolean isModifyNickname;
    private boolean isModifySignature;
    private boolean isModifySex;
    private boolean isModifyBirthday;
    private boolean isModifyAddress;
    private String strNickname;
    private String strSignature;
    private String strSex;
    private String strBirthday;
    private String strAddress;
    private Boolean isCompress = true;//选不选原图都压缩吧，不然裁切的时候闪退
    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_mine_myinfo);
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
        EventBus.getDefault().register(this);
        showMusicControl();
        ll_sex = findViewById(R.id.ll_sex);
        ivAvatar = findViewById(R.id.iv_avatar);

        rel_header = findViewById(R.id.rel_header);
        rel_header.setOnClickListener(this);
        rl_nickname = findViewById(R.id.rl_nickname);
        rl_nickname.setOnClickListener(this);
        tv_nickname = findViewById(R.id.tv_nickname);
        tv_audit = findViewById(R.id.tv_audit);

        rl_nicksex = findViewById(R.id.rl_nicksex);
        rl_nicksex.setOnClickListener(this);
        tv_sex = findViewById(R.id.tv_sex);

        rl_birthday = findViewById(R.id.rl_birthday);
        rl_birthday.setOnClickListener(this);
        tv_birthday = findViewById(R.id.tv_birthday);

        rl_address = findViewById(R.id.rl_address);
        rl_address.setOnClickListener(this);
        tv_address_co = findViewById(R.id.tv_address_co);

        rl_nicksex = findViewById(R.id.rl_nicksex);
        rl_nicksex.setOnClickListener(this);

        ll_signature = findViewById(R.id.ll_signature);
        ll_signature.setOnClickListener(this);
        tv_signature = findViewById(R.id.tv_signature);
        tv_signature.setOnClickListener(this);

        lins_status = findViewById(R.id.lins_status);
        tv_liuxue_status = findViewById(R.id.tv_liuxue_status);
        tv_country = findViewById(R.id.tv_country);
        tv_school = findViewById(R.id.tv_school);
        sexList = new ArrayList<>();
        sexList.add("男");
        sexList.add("女");
        TextView tvEdit = findViewById(R.id.tv_edit);
        StringUtil.setTypeFaceBold(tvEdit, this);
        findViewById(R.id.iv_back).setOnClickListener(this);
        tv_save = findViewById(R.id.tv_save);
        tv_save.setOnClickListener(this);
        findViewById(R.id.tv_edit_study).setOnClickListener(this);
        pvOptions = new OptionsPickerView.Builder(this, new OptionsPickerView.OnOptionsSelectListener() {
            @Override
            public void onOptionsSelect(int options1, int option2, int options3, View v) {
//               返回的分别是三个级别的选中位置
//              展示选中数据
                tv_sex.setText(sexList.get(options1));
                if ((TextUtils.isEmpty(strSex) && !TextUtils.isEmpty(sexList.get(options1))) || (!strSex.equals(sexList.get(options1)))) {
                    isModifySex = true;
                } else {
                    isModifySex = false;
                }
                setModify();
            }
        })
                .setSelectOptions(0)//设置选择第一个
                .setOutSideCancelable(false)
                .build();//创建
//      把数据绑定到控件上面
        pvOptions.setPicker(sexList);
    }

    @Override
    public void dealLogicAfterInits() {
        getPresenter().getUserDetails(UserData.getUserInfo() != null ? UserData.getUserInfo().getMediaId() : "");
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.rel_header:
                if (flag) {
                    getpicture();
                }
                break;
            case R.id.rl_nickname:
                if (flag) {
                    String nickname = tv_nickname.getText().toString();
                    Intent intent1 = new Intent(this, PetNameActivity.class);
                    intent1.putExtra("name", nickname);
                    startActivityForResult(intent1, RequestCode1);
                }
                break;
            case R.id.rl_nicksex:

                if (flag) {
                    String sex = tv_sex.getText().toString().trim();
                    if (sex.equals("待完善")) {
                        pvOptions.setEmpty(true);
                    } else {
                        pvOptions.setEmpty(false);
                    }
                    pvOptions.setSelectOptions(sexList.indexOf(sex));
                    pvOptions.show();
                }

                break;
            case R.id.rl_birthday:
                if (flag) {
                    if (pvTime == null) {
                        initTimePicker();
                    }
                    String birthday = tv_birthday.getText().toString();
                    if (TextUtils.isEmpty(birthday)) {
                        pvTime.setEmpty(true);
                    } else {
                        pvTime.setEmpty(false);
                        String[] split = birthday.split("\\.");
                        if (split.length > 0) {
                            int year = Integer.valueOf(split[0]);
                            int month = (Integer.valueOf(split[1]) - 1) % 12;
                            int day = Integer.valueOf(split[2]);
                            pvTime.setSelectDate(year, month, day);
                        }
                    }
                    pvTime.show();//显示时间选择器
                }
                break;
            case R.id.rl_address:
                if (flag) {
                    //跳转到国家选择列表
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("is_from_recommend", false);
                    bundle.putBoolean("is_location", true);
                    UIManager.turnToActForresult(this, CountryActivity.class, REQUEST_COUNTRY, bundle);
                }
                break;
            case R.id.tv_signature:
            case R.id.ll_signature:
                if (flag) {
                    String signature = tv_signature.getText().toString();
                    Intent intent = new Intent(this, SignatureActivity.class);
                    intent.putExtra("signature", signature);
                    startActivityForResult(intent, RequestCode);
                }
                break;
            case R.id.tv_save:
                getPresenter().updateUserInfo(getLoginBean(tv_nickname.getText().toString(),
                        tv_sex.getText().toString(), topAvatarUrl, tv_address_co.getText().toString(), tv_signature.getText().toString(), birthday));
                break;
            case R.id.iv_back:
                finish();
                break;
            case R.id.tv_edit_study:
                if (abroadStudyBean == null) {
                    abroadStudyBean = new AbroadStudyBean();
                }
                TransitIntent.intentAbroadStuddy(abroadStudyBean);
                break;
        }
    }

    private void getpicture() {
        if (PermissionUtils.checkPermissionImage(this, PERMISSION_REQUEST_CODE)) {
            if (mPreference != null && mPreference.getDayNightMode() == 1) {
                Utils.setDayNight(true);
            } else {
                Utils.setDayNight(false);
            }
            PictureSelector.create(MyInfoActivity.this)
                    .openGallery(PictureMimeType.ofImage())
                    .maxSelectNum(1)   //最大图片选择数量 int
                    .imageSpanCount(4) // 每行显示个数 int)
                    .enableCrop(true)
                    .compress(true)
                    .circleDimmedLayer(true)
                    .withAspectRatio(1, 1)
                    .freeStyleCropEnabled(true)
                    .showCropFrame(false)// 是否显示裁剪矩形边框 圆形裁剪时建议设为false   true or false
                    .showCropGrid(false)
                    .rotateEnabled(true) // 裁剪是否可旋转图片 true or false
                    .scaleEnabled(true)
                    .selectionMode(PictureConfig.SINGLE)  //多选 or 单选 PictureConfig.MULTIPLE or PictureConfig.SINGLE
                    .theme(R.style.picture_white_style)//主题样式(不设置为默认样式) 也可参考demo values/styles下 例如：R.style.picture.white.style
                    .forResult(PictureConfig.CHOOSE_REQUEST);
        }

    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            switch (requestCode) {
                case PictureConfig.CHOOSE_REQUEST:
                    isCompress = data.getBooleanExtra("pictureTvImgNum_IsSelected", true);
                    // 图片选择结果回调
                    List<LocalMedia> selectList = PictureSelector.obtainMultipleResult(data);
                    // 例如 LocalMedia 里面返回三种path
                    // 1.media.getPath(); 为原图path
                    // 2.media.getCutPath();为裁剪后path，需判断media.isCut();是否为true
                    // 3.media.getCompressPath();为压缩后path，需判断media.isCompressed();是否为true
                    // 如果裁剪并压缩了，以取压缩路径为准，因为是先裁剪后压缩的
                    if (selectList != null && selectList.size() > 0) {
                        Glide.with(MyInfoActivity.this)
                                .load("file://" + selectList.get(0).getCompressPath())
                                .into(ivAvatar);
                        if (selectList.get(0) != null) {
                            if (selectList.get(0).isCut()) {
                                GlideUtil.showSdImage(selectList.get(0).getCutPath(), ivAvatar);//本地图片
                                //获取返回的头像地址  上传
                                String[] im = {selectList.get(0).getCompressPath()};
                                getPresenter().putImage(im, true);
                            }
                        }
                    }
                    break;
                case REQUEST_COUNTRY:
                    if (data != null && data.getStringExtra("provinceName") != null) {
                        provinceName = data.getStringExtra("provinceName");
                        if (TextUtils.isEmpty(data.getStringExtra("cityName"))) {
                            tv_address_co.setText(provinceName);
                        } else {
                            tv_address_co.setText(provinceName + "·" + data.getStringExtra("cityName"));
                        }
                    } else if (data != null && data.getStringExtra("countryName") != null) {
                        countryName = TextUtils.isEmpty(data.getStringExtra("countryName")) ? "" : data.getStringExtra("countryName");
                        tv_address_co.setText(countryName);
                    }
                    String address = tv_address_co.getText().toString().trim();
                    if ((TextUtils.isEmpty(strAddress) && !TextUtils.isEmpty(address)) || (!TextUtils.isEmpty(strAddress) && !strAddress.equals(address))) {
                        isModifyAddress = true;
                    } else {
                        isModifyAddress = false;
                    }
                    setModify();
//                    countryId = TextUtils.isEmpty(data.getStringExtra("countryId")) ? "" : data.getStringExtra("countryId");
                    break;
                case ALL_PERMISSION_REQUEST_CODE:
                    getpicture();
                    break;
            }
        }
        if (requestCode == RequestCode && resultCode == 200) {
            String result = (String) data.getExtras().get("result");
            if ((TextUtils.isEmpty(strSignature) && !TextUtils.isEmpty(result)) || (!TextUtils.isEmpty(strSignature) && !strSignature.equals(result))) {
                isModifySignature = true;
            } else {
                isModifySignature = false;
            }
            setModify();
            setSignature(result);
        }
        if (requestCode == RequestCode1 && resultCode == 202) {
            String pet_name = (String) data.getExtras().get("pet_name");
            if ((TextUtils.isEmpty(strNickname) && !TextUtils.isEmpty(pet_name)) || (!TextUtils.isEmpty(strNickname) && !strNickname.equals(pet_name))) {
                isModifyNickname = true;
            } else {
                isModifyNickname = false;
            }
            setModify();
            tv_nickname.setText(pet_name);
        }
    }

    private void setSignature(String result) {
        String brief = StringUtil.setStrText(result);
        SpannableStringBuilder spanned = new SpannableStringBuilder(brief);
        StaticLayout staticLayout = new StaticLayout(spanned.toString(), tv_signature.getPaint(), ScreenUtil.getScreenWidth(this) - ScreenUtil.dip2px(this, 90), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0f, true);
        if (staticLayout.getLineCount() > 1) {
            tv_signature.setGravity(Gravity.LEFT);
        } else {
            tv_signature.setGravity(Gravity.RIGHT);
        }
        if (!TextUtils.isEmpty(result)) {
            tv_signature.setText(result);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.COUNTRY_FINISH) {
                getPresenter().getUserDetails(UserData.getUserInfo() != null ? UserData.getUserInfo().getMediaId() : "");
            } else if (event.getCode() == MessageEvent.SCHOOLBEAN) {
                AbroadStudyBean abroadStudyBean = (AbroadStudyBean) event.getData();
                setAbroadStudyStatus(abroadStudyBean);
            }
        }
    }

    @Override
    protected void onDestroy() {
        EventBus.getDefault().unregister(this);
        super.onDestroy();
    }

    /**
     * 基本信息
     */
    @Override
    public void getSucc(LoginBean bean) {
        if (bean != null) {
            if (!TextUtils.isEmpty(bean.getIsModIcon()) && bean.getIsModIcon().equals("1")) {
                tv_audit.setVisibility(View.VISIBLE);
                tv_audit.setText("待审核");
            }
            if (!TextUtils.isEmpty(bean.getIcon())) {
                GlideUtil.showHkImage(bean.getIcon(), ivAvatar);
                topAvatarUrl = bean.getIcon();
            }
            if (!TextUtils.isEmpty(bean.getMediaName())) {
                strNickname = bean.getMediaName();
                tv_nickname.setText(strNickname);
            }

            if (!TextUtils.isEmpty(bean.getGender())) {
                if ("f".equals(bean.getGender())) {
                    tv_sex.setText("女");
                } else {
                    tv_sex.setText("男");
                }
            } else {
                tv_sex.setText("男");
            }
            strSex = tv_sex.getText().toString().trim();
            String address = "";
            if (!TextUtils.isEmpty(bean.getAddress())) {
                address += bean.getAddress();
            }
            strAddress = address;
            tv_address_co.setText(address);
            if (!TextUtils.isEmpty(bean.getBirthday())) {
                long birthday = Long.parseLong(bean.getBirthday());
                tv_birthday.setText(getDateToString(birthday));
            }
            strBirthday = tv_birthday.getText().toString().trim();
            strSignature = bean.getAboutAuthor();
            setSignature(strSignature);
            setAbroadStudyStatus(bean.getSchool());
        }
    }

    private void setAbroadStudyStatus(AbroadStudyBean abroadStudyBean) {
        if (abroadStudyBean != null && StringUtil.isNotNull(abroadStudyBean.getStageCode())) {
            this.abroadStudyBean = abroadStudyBean;
            lins_status.setVisibility(View.VISIBLE);
            if (abroadStudyBean != null) {
                tv_liuxue_status.setText(StringUtil.setStrText(abroadStudyBean.getStageName()));
                tv_country.setText(StringUtil.setStrText(abroadStudyBean.getCountryName()));
                tv_school.setText(StringUtil.setStrText(abroadStudyBean.getSchoolName()));
            }
        } else {
            lins_status.setVisibility(View.GONE);
        }
    }

    /**
     * 修改成功
     */
    @Override
    public void modifySucc(LoginBean bean) {
        if(UserData.getUserInfo()!=null){
            bean.setIcon(StringUtil.setStrText(UserData.getUserInfo().getIcon()));
            bean.setMediaName(StringUtil.setStrText(UserData.getUserInfo().getName()));
            bean.setAboutAuthor(StringUtil.setStrText(UserData.getUserInfo().getSignature()));
            /**
             * 这里得把token放进去，不然，修改完资料，本地是没有token的了
             */
            if (UserData.getUgcLoginInfo().getTokenInfo() != null) {
                bean.setTokenInfo(UserData.getUgcLoginInfo().getTokenInfo());
            }
            UserData.setUgcLoginInfo(bean);
            ToastUtil.showShort("提交成功，等待审核");
            finish();
        }
    }

    @Override
    public void getSucce(BaseResponse coupleBackResponse) {

    }

    @Override
    public void getImgSucc(List<String> list) {
        this.topAvatarUrl = list.get(0);
        tv_audit.setVisibility(View.VISIBLE);
        tv_audit.setText("待审核");
        tv_save.setBackground(getResources().getDrawable(R.drawable.bg_save_gr));
        tv_save.setClickable(true);
    }

    @Override
    public void getQuestion(List<QuestionClassBean> baseResponse) {

    }


    private LoginBean getLoginBean(String nickName, String gender, String icon, String address, String aboutAuthor, String birthday) {
        LoginBean loginBean = new LoginBean();
        if (!TextUtils.isEmpty(nickName)) {
            loginBean.setMediaName(nickName);
        }
        if (!TextUtils.isEmpty(aboutAuthor)) {
            loginBean.setAboutAuthor(aboutAuthor);
        }

        if (!TextUtils.isEmpty(gender)) {
            if (gender.equals("女")) {
                loginBean.setGender("f");
            } else {
                loginBean.setGender("m");
            }
        }
        if (!TextUtils.isEmpty(icon)) {
            loginBean.setIcon(icon);
        }

        if (!TextUtils.isEmpty(address)) {
            loginBean.setAddress(address);
        }
        if (!TextUtils.isEmpty(birthday)) {
            loginBean.setBirthday(birthday);
        }
        UNBDLocationUtil locationUtil = UNBDLocationUtil.getInstance();
        Location locations = locationUtil.getLocations(this);
        if (locations != null) {
            loginBean.setLongitude(String.valueOf(locations.getLongitude()));
            loginBean.setLatitude(String.valueOf(locations.getLatitude()));
        }

        if (abroadStudyBean != null) {
            loginBean.setSchool(abroadStudyBean);
        }
        return loginBean;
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

    private void initTimePicker() {
        Calendar selectedDate = Calendar.getInstance();
        Calendar startDate = Calendar.getInstance();
        Calendar endDate = Calendar.getInstance();
        int year = endDate.get(Calendar.YEAR);
        int month = endDate.get(Calendar.MONTH);
        int day = endDate.get(Calendar.DAY_OF_MONTH);
        startDate.set(year - 100, 1, 1);//起始时间
        endDate.set(year, 11, 31);//结束时间
        pvTime = new TimePickerView.Builder(this,
                new TimePickerView.OnTimeSelectListener() {
                    @Override
                    public void onTimeSelect(Date date, View v) {
                        tv_birthday.setText(getTimes(date));
                        if ((TextUtils.isEmpty(strBirthday) && !TextUtils.isEmpty(getTimes(date))) || !TextUtils.isEmpty(strBirthday) && !strBirthday.equals(getTimes(date))) {
                            isModifyBirthday = true;
                        } else {
                            isModifyBirthday = false;
                        }
                        setModify();
                    }
                })
                //年月日时分秒 的显示与否，不设置则默认全部显示
                .setType(new boolean[]{true, true, true, false, false, false})
                .setLabel("年", "月", "日", "时", "", "")
                .isCenterLabel(true)
                .setDividerColor(Color.DKGRAY)
                .setContentSize(19)
                .setOutSideCancelable(false)
                .setDate(selectedDate)
                .setRangDate(startDate, endDate)
                .setDecorView(null)
                .build();
    }

    //格式化时间
    private String getTimes(Date date) {
        birthday = String.valueOf(date.getTime());
        SimpleDateFormat format = new SimpleDateFormat("yyyy.MM.dd");
        return format.format(date);
    }

    public static String getDateToString(long milSecond) {
        Date date = new Date(milSecond);
        SimpleDateFormat format = new SimpleDateFormat("yyyy.MM.dd");
        return format.format(date);
    }

    private void setModify() {
        if (isModifyNickname || isModifySignature || isModifySex || isModifyBirthday || isModifyAddress) {
            tv_save.setBackground(getResources().getDrawable(R.drawable.bg_save_gr));
            tv_save.setClickable(true);
        } else {
            tv_save.setBackground(getResources().getDrawable(R.drawable.bg_save_back));
            tv_save.setClickable(false);
        }
    }
}
