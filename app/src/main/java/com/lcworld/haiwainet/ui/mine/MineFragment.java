package com.lcworld.haiwainet.ui.mine;

import android.Manifest;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.NotificationManagerCompat;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.widget.itface.IResult;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.manager.UIManager;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.dialog.AppealDailog;
import com.lcworld.haiwainet.jpush.JpushUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.login.activity.LoginRegisterActivity;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.mine.activity.MyMessageActivity;
import com.lcworld.haiwainet.ui.mine.activity.SettingActivity;
import com.lcworld.haiwainet.ui.mine.bean.MessageAllCountBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingBean;
import com.lcworld.haiwainet.ui.mine.bean.ThirdBindingListBean;
import com.lcworld.haiwainet.ui.mine.model.MyPersonalModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.MyPersonalimpl;
import com.lcworld.haiwainet.ui.mine.presenter.MyPersonalPresenter;
import com.lcworld.haiwainet.ui.mine.view.MyPersonalView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.framework.ShareSDK;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.wechat.friends.Wechat;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 个人中心
 */
public class MineFragment extends BaseFragment<MyPersonalModel, MyPersonalView, MyPersonalPresenter> implements MyPersonalView, View.OnClickListener {

    @BindView(R.id.view_bar)
    View viewBar;
    @BindView(R.id.tv_attention)
    TextView tvAttention;
    @BindView(R.id.iv_vip)
    ImageView ivVip;
    @BindView(R.id.tv_fans)
    TextView tvFans;
    @BindView(R.id.tv_fresh_news)
    TextView tvFreshNews;
    @BindView(R.id.tv_small_video)
    TextView tvSmallVideo;
    Unbinder unbinder;
    @BindView(R.id.ll_no_login)
    RelativeLayout llNoLogin;
    @BindView(R.id.ll_login_top)
    LinearLayout llLoginTop;
    @BindView(R.id.img_mine_iphone)
    ImageView imgMineIphone;
    @BindView(R.id.img_mine_wx)
    ImageView imgMineWx;
    @BindView(R.id.img_mine_sina)
    ImageView imgMineSina;
    @BindView(R.id.img_mine_qq)
    ImageView imgMineQq;
    @BindView(R.id.tv_login)
    TextView tvLogin;
    @BindView(R.id.iv_avatar)
    CircleImageView ivAvatar;
    @BindView(R.id.tv_name)
    TextView tvName;
    @BindView(R.id.iv_sex)
    ImageView ivSex;
    @BindView(R.id.tv_signature)
    TextView tvSignature;
    @BindView(R.id.iv_sgin)
    ImageView ivSgin;
    @BindView(R.id.ll_info)
    LinearLayout llInfo;
    @BindView(R.id.ll_attention)
    LinearLayout llAttention;
    @BindView(R.id.ll_fans)
    LinearLayout llFans;
    @BindView(R.id.ll_fresh_news)
    LinearLayout llFreshNews;
    @BindView(R.id.ll_small_video)
    LinearLayout llSmallVideo;
    @BindView(R.id.img_mine_message)
    ImageView imgMineMessage;
    @BindView(R.id.item_tips)
    View itemTips;
    @BindView(R.id.ll_mine_message)
    LinearLayout llMineMessage;
    @BindView(R.id.tv_mine_collect)
    TextView tvMineCollect;
    @BindView(R.id.tv_mine_history)
    TextView tvMineHistory;
    @BindView(R.id.tv_mine_activity)
    TextView tvMineActivity;
    @BindView(R.id.ll_switch_account)
    LinearLayout llSwitchAccount;
    @BindView(R.id.tv_mine_feed_back)
    TextView tvMineFeedBack;
    @BindView(R.id.tv_mine_set)
    TextView tvMineSet;
    @BindView(R.id.ll_all)
    ScrollView llAll;
    private HashMap<String, String> thirdpartmap;
    private static final int PERMISSION_REQUEST_CODE_CODE = 0x1001;
    private static final int SHOW_MESSAGE_NOTIFICATION_DIALOG = 1024;
    /**
     * 系统授权设置的弹框
     */
    AlertDialog openAppDetDialog;
    private boolean isThirdPatyLogin = false;
    public Handler mHandler = new Handler() {

        @Override
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case SHOW_MESSAGE_NOTIFICATION_DIALOG:
                    showMessageNotificationDialog(getActivity());
                    break;
                case Constants.MSG_QQ_LOGIN_SUCCESS:
                    showToast(getString(R.string.qqauthorizsuccess));
                    if (msg != null && msg.obj != null) {
                        Platform plat = (Platform) msg.obj;
                        thirdpartmap = new HashMap<>();
                        thirdpartmap.put("nickName", plat.getDb().getUserName());
                        thirdpartmap.put("avatar", plat.getDb().getUserIcon());
                        thirdpartmap.put("gender", plat.getDb().getUserGender());
                        getPresenter().thirdpartlogin(Constants.Login_QQ, null, plat.getDb().getToken());
                    }
                    break;
                case Constants.MSG_SINA_LOGIN_SUCCESS:
                    showToast(getString(R.string.weiboauthorizsuccess));
                    if (msg != null && msg.obj != null) {
                        Platform plat = (Platform) msg.obj;
                        thirdpartmap = new HashMap<>();
                        thirdpartmap.put("nickName", plat.getDb().getUserName());
                        thirdpartmap.put("avatar", plat.getDb().getUserIcon());
                        thirdpartmap.put("gender", plat.getDb().getUserGender());
                        getPresenter().thirdpartlogin(Constants.Login_WeiBo, plat.getDb().getUserId(), plat.getDb().getToken());
                    }
                    break;
                case Constants.MSG_WEIXIN_LOGIN_SUCCESS:
                    showToast(getString(R.string.wechatauthorizsuccess));
                    if (msg != null && msg.obj != null) {
                        Platform plat = (Platform) msg.obj;
                        thirdpartmap = new HashMap<>();
                        thirdpartmap.put("nickName", plat.getDb().getUserName());
                        thirdpartmap.put("avatar", plat.getDb().getUserIcon());
                        thirdpartmap.put("gender", plat.getDb().getUserGender());
                    }
                    break;
                case Constants.MSG_SHARE_CANCLE:
                    showToast(getResources().getString(R.string.login_cancle));
                    if (msg != null && msg.obj != null) {
                        showToast(getResources().getString(R.string.login_cancle));
                    }
                    break;
                case Constants.MSG_WEIXIN_LOGIN_FAIL:
                    if (Constants.NO_CLIENT) {
                        Constants.NO_CLIENT = false;
                        showToast(getResources().getString(R.string.no_wechat_client));
                    } else {
                        showToast(getResources().getString(R.string.login_error));
                    }
                    break;
                case Constants.MSG_QQ_LOGIN_FAIL:
                    if (Constants.NO_CLIENT) {
                        Constants.NO_CLIENT = false;
                        showToast(getResources().getString(R.string.no_qq_client));
                    } else {
                        showToast(getResources().getString(R.string.login_error));
                    }
                    break;
                case Constants.MSG_SINA_LOGIN_FAIL:
                    if (Constants.NO_CLIENT) {
                        Constants.NO_CLIENT = false;
                        showToast(getResources().getString(R.string.no_weibo_client));
                    } else {
                        showToast(getResources().getString(R.string.login_error));
                    }
                    break;
                default:
                    break;
            }
        }
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_mine, container, false);
        unbinder = ButterKnife.bind(this, mView);
        return mView;
    }

    @Override
    public void onResume() {
        setView();
        super.onResume();
    }

    @Override
    public MyPersonalPresenter createPresenter() {
        return new MyPersonalPresenter();
    }

    @Override
    public MyPersonalModel createModel() {
        return new MyPersonalimpl();
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        View viewBar = view.findViewById(R.id.view_bar);
        if (Build.VERSION.SDK_INT >= 19) {
            viewBar.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(mActivity)));
        }

        StringUtil.setTypeNumberBold(tvAttention, mActivity);
        StringUtil.setTypeNumberBold(tvFans, mActivity);
        StringUtil.setTypeNumberBold(tvFreshNews, mActivity);
        StringUtil.setTypeNumberBold(tvSmallVideo, mActivity);
        StringUtil.setTypeFaceBold(tvName, mActivity);
        llInfo.setOnClickListener(this);
    }

    private void getData() {
        if(UserData.getUserInfo()!=null){
            //登陆 再请求数据
            getPresenter().getUserInfo(StringUtil.setStrText(UserData.getUserInfo().getMediaType()), StringUtil.setStrText(UserData.getUserInfo().getMediaId()));
            getPresenter().message();
        }
    }

    private void setView() {
        if (UserData.getNowToken() != null) {//已登陆
            if (!SharedPrefHelper.getInstance(getActivity()).getNotificationOpen()) {
                SharedPrefHelper.getInstance(getActivity()).saveNotificationOpen(true);
                if (!JpushUtil.isNotificationEnabled(getActivity())) {
                    Message msg = Message.obtain();
                    msg.what = SHOW_MESSAGE_NOTIFICATION_DIALOG;
                    mHandler.sendMessageDelayed(msg, 700);
                }
            }
            getData();
        } else {//未登录
            llLoginTop.setVisibility(View.GONE);
//            viewBar.setVisibility(View.GONE);
            llNoLogin.setVisibility(View.VISIBLE);
        }
    }


    @Override
    public void dealLogicAfterInits() {
        //4.0签到的水平listviewe,新版本已经去掉
        //  initViewpage();
    }


    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_) {
                if (UserData.getNowToken() != null) {
                    getData();
                } else {
//                    tv_num_message.setVisibility(View.GONE);
                }
            } else if (event.getCode() == MessageEvent.DELETE_TOPIC) {
                if (UserData.getNowToken() != null) {
                    getData();
                }
            } else if (event.getCode() == MessageEvent.LOGIN_WECHAT) {
                if (event.getData() instanceof LoginBean) {
                    LoginBean loginBean = (LoginBean) event.getData();
                    if (loginBean != null) {
                        setNext(loginBean);
                    }
                } else {
//                    String message = event.getParam1();
//                    if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
//                        showAppealDialog(message.split("@#%ABC")[1]);
//                    } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
//                        ToastUtil.showShort(message.split("@#%ABC")[1]);
//                    }
                }

            }
        }
    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
        mHandler.removeCallbacksAndMessages(null);
        unbinder.unbind();
    }

    @Override
    public void getthirdpartSucc(String weChatUuid, String weiBoUuid, String qqUuid) {

    }

    @Override
    public void unbindThirdPartSuccess(String platname) {

    }

    @Override
    public void message(@NotNull MessageAllCountBean allCountBean) {
        if (allCountBean.getData() > 0) {
            itemTips.setVisibility(View.VISIBLE);
        } else {
            itemTips.setVisibility(View.GONE);
        }
    }

    @Override
    public void loginError(String message) {
        if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            showAppealDialog(message.split("@#%ABC")[1]);
        } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC")[1]);
        }
    }

    @Override
    public void thirdpartloginSucc(LoginBean loginBean) {
        setNext(loginBean);
    }

    @Override
    public void thirdBindingSucc(ThirdBindingBean bean) {

    }

    @Override
    public void thirdUnbindingSucc(BaseResponse bean, String loginType) {

    }


    @Override
    public void thirdBindingListSucc(ThirdBindingListBean bindingListBean) {

    }


    /**
     * 这里注释掉，现在改成了，需要审核通过再显示信息
     */
    @Override
    public void getUserInfoSucc(List<UserBean> mList) {
        if (mList == null || mList.size() < 0) {
            return;
        }
        UserBean userBean = mList.get(0);

        if (userBean == null) {
            return;
        }
        UserData.setUserInfo(userBean);
        llLoginTop.setVisibility(View.VISIBLE);
//        viewBar.setVisibility(View.VISIBLE);
        llNoLogin.setVisibility(View.GONE);
        tvName.setText(StringUtil.setStrText(userBean.getName()));

        if ("ugc".equals(StringUtil.setStrText(userBean.getMediaType()))) {
            ivSex.setVisibility(View.VISIBLE);
            if ("f".equals(userBean.getGender())) {
                ivSex.setImageResource(R.mipmap.woman);
            } else {
                ivSex.setImageResource(R.mipmap.icon_man);
            }
        } else {
            ivSex.setVisibility(View.GONE);
        }


        if ("pgc".equals(StringUtil.setStrText(userBean.getMediaType())) && "1".equals(StringUtil.setStrText(userBean.getIsIdentification()))) {
            ivVip.setVisibility(View.VISIBLE);
        } else {
            ivVip.setVisibility(View.GONE);
        }

        tvAttention.setText(userBean.getFollowCount());
        tvFans.setText(userBean.getBeFollowedCount());
        tvFreshNews.setText(userBean.getFreshCount());
        tvSmallVideo.setText(userBean.getSmallvideoCount());

        String signature = userBean.getSignature();
        if (TextUtils.isEmpty(signature)) {
            tvSignature.setText("还没有添加签名哦");
        } else {
            tvSignature.setText(signature);
        }
        GlideUtil.showHkCircleImage(userBean.getIcon(), ivAvatar);
        /**
         * 更改本地存储为审核通过的这几个，为了切换账户的头像使用
         */
        if (UserData.getUserInfo()!=null&&StringUtil.setStrText(UserData.getUserInfo().getMediaType()).equals("ugc")) {
            LoginBean bean = UserData.getUgcLoginInfo();
            bean.setIcon(StringUtil.setStrText(UserData.getUserInfo().getIcon()));
            bean.setMediaName(StringUtil.setStrText(UserData.getUserInfo().getName()));
            bean.setAboutAuthor(StringUtil.setStrText(UserData.getUserInfo().getSignature()));
            UserData.setUgcLoginInfo(bean);
        }

    }

    private void setNext(LoginBean loginBean) {
        if (loginBean != null && loginBean.getIsGrant() != null && loginBean.getIsGrant().equals("0")) {
            //走注册流程
            UserData.setUgcLoginInfo(loginBean);//用于pgc列表的add（0）
//            TransitIntent.getInstance().intentVerifyPhone(Constants.Verify_Register);
            TransitIntent.intentLoginRegister(2, Constants.Verify_Register, "");
        } else {
            UserData.setUgcLoginInfo(loginBean);//用于pgc列表的add（0）
            UserData.setUgcToken(loginBean.getTokenInfo());//用于pgc列表的获取
            UserData.setNowToken(loginBean.getTokenInfo());//用于token头文件
            getPresenter().getUserInfo(StringUtil.setStrText(loginBean.getMediaType()), StringUtil.setStrText(loginBean.getMediaId()));//用于用户信息的存储
        }
    }

    @Override
    public void thirdpartloginFail() {
        showToast(getString(R.string.login_error));
    }

    @Override
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (!hidden) {
            if (UserData.getNowToken() != null) {
                getData();
            }
        }
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

    }

    @OnClick({R.id.ll_info, R.id.ll_attention, R.id.ll_fans, R.id.ll_fresh_news, R.id.ll_small_video, R.id.img_mine_iphone, R.id.img_mine_wx, R.id.img_mine_sina, R.id.img_mine_qq, R.id.tv_login, R.id.ll_mine_message, R.id.tv_mine_collect, R.id.tv_mine_history, R.id.tv_mine_activity, R.id.ll_switch_account, R.id.tv_scan, R.id.tv_mine_set, R.id.tv_mine_feed_back})
    public void onClick(View v) {
        boolean isLogin = UserData.getNowToken() != null;
        switch (v.getId()) {
            case R.id.ll_info:
                if (StringUtil.canJumpPersonal(UserData.getUserInfo())) {
                    TransitIntent.intentPersonalActivity(false,UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaType());
                }
                break;
            case R.id.img_mine_iphone:
                isThirdPatyLogin = false;
                UIManager.turnToAct(mActivity, LoginRegisterActivity.class);
                break;
            case R.id.ll_attention:
                if (isLogin) {
                    TransitIntent.intentSearchAttentionActivtiy(mActivity, 0, true, UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaType());
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.ll_fans:
                if (isLogin&&UserData.getUserInfo()!=null) {
                    TransitIntent.intentFansActivity(UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaType());
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.ll_fresh_news:
                if(UserData.getUserInfo()!=null){
                    TransitIntent.intentPersonalActivity(false,UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaId(), UserData.getUserInfo().getMediaType());
                }
                break;
            case R.id.ll_small_video:
                if (StringUtil.canJumpPersonal(UserData.getUserInfo())) {
                    Bundle bundle = new Bundle();
                    BaseSearchBean baseSearchBean = new BaseSearchBean();
                    baseSearchBean.setMediaId(UserData.getUserInfo().getMediaId());
                    baseSearchBean.setPgcId(UserData.getUserInfo().getMediaId());
                    baseSearchBean.setMediaType(UserData.getUserInfo().getMediaType());
                    bundle.putSerializable("baseSearchBean", baseSearchBean);
                    TransitIntent.intentPersonalActivity(bundle);
                }
                break;

            case R.id.img_mine_wx:
                isThirdPatyLogin = true;
                Constants.isThirdPatyLogin = true;
//                Platform wechat = ShareSDK.getPlatform(Wechat.NAME);
//                authorize(wechat);
                IWXAPI api = WXAPIFactory.createWXAPI(getActivity(), Constants.WECHAT_APP_ID, false);
                if (api.isWXAppInstalled()) {
                    final SendAuth.Req req = new SendAuth.Req();
                    req.scope = "snsapi_userinfo";
                    req.state = "carjob_wx_login";
                    api.sendReq(req);
                } else {
                    ToastUtil.showShort("没有安装微信应用!");
                }
                break;
            case R.id.img_mine_sina:
                isThirdPatyLogin = true;
                Constants.isThirdPatyLogin = true;
                Platform sina = ShareSDK.getPlatform(SinaWeibo.NAME);
                authorize(sina);
                break;
            case R.id.img_mine_qq:
                isThirdPatyLogin = true;
                Constants.isThirdPatyLogin = true;
                Platform qzone = ShareSDK.getPlatform(QQ.NAME);
//                if (isAvilible("com.tencent.mobileqq")) {
                authorize(qzone);
//                } else {
//                    showToast(getResources().getString(R.string.no_qq_client));
//                }
                break;
            case R.id.tv_login:
                isThirdPatyLogin = false;
                TransitIntent.intentLoginActivity(mActivity, null);
                break;
            case R.id.ll_mine_message:
                if (isLogin) {
                    UIManager.turnToAct(mActivity, MyMessageActivity.class);
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.tv_mine_collect:
                if (UserData.getNowToken() != null) {
                    TransitIntent.intentCollectActivity();
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.tv_mine_history:
                if (UserData.getNowToken() != null) {
                    TransitIntent.intentHistorytActivity();
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.ll_switch_account:
                if (UserData.getNowToken() != null) {
                    TransitIntent.intentChangeAccountActivity();
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.tv_mine_activity:
                break;
            case R.id.tv_mine_feed_back:
                if (UserData.getNowToken() != null) {
                    TransitIntent.intentFeedBack();
                } else {
                    TransitIntent.intentLoginActivity(mActivity, null);
                }
                break;
            case R.id.tv_scan:
                checkPermission();
                break;
            case R.id.tv_mine_set:
                UIManager.turnToAct(mActivity, SettingActivity.class);
                break;
        }
    }

    public class MyPlatformActionListener implements PlatformActionListener {

        @Override
        public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
            String thirdPartyType = platform.getName();
            Message msg = new Message();
            LogUtils.d("i==" + i + "  thirdPartyType==" + thirdPartyType);
            if (i == Platform.ACTION_USER_INFOR) {
                if (thirdPartyType.equals(Constants.LOGIN_DWECHAT)) {
                    msg.what = Constants.MSG_WEIXIN_LOGIN_SUCCESS;
                    msg.obj = platform;
                } else if (thirdPartyType.equals(Constants.LOGIN_QQ)) {
                    msg.what = Constants.MSG_QQ_LOGIN_SUCCESS;
                    msg.obj = platform;
                    Bundle b = new Bundle();
                    b.putSerializable("map", hashMap);
                    msg.setData(b);
                } else {
                    msg.what = Constants.MSG_SINA_LOGIN_SUCCESS;
                    msg.obj = platform;
                }
                mHandler.sendMessage(msg);
            }
        }

        @Override
        public void onError(Platform platform, int i, Throwable throwable) {
            // TODO Auto-generated method stub
            if (platform.getName().equals(Wechat.NAME)) {
                if (!platform.isClientValid()) {
                    Constants.NO_CLIENT = true;
                }
            }
            LogUtils.d("i=error=" + i + "  thirdPartyType==" + platform.getName());
            Message msg = new Message();

            // TODO Auto-generated method stub
            if (platform.getName().equals(Wechat.NAME)) {
                if (!platform.isClientValid()) {
                    Constants.NO_CLIENT = true;
                    msg.what = Constants.MSG_WEIXIN_LOGIN_FAIL;
                }
            }

            // TODO Auto-generated method stub
            if (platform.getName().equals(QQ.NAME)) {
                if (!platform.isClientValid()) {
                    Constants.NO_CLIENT = true;
                    msg.what = Constants.MSG_QQ_LOGIN_FAIL;
                }
            }
            if (platform.getName().equals(SinaWeibo.NAME)) {
                if (!platform.isClientValid()) {
                    Constants.NO_CLIENT = true;
                    msg.what = Constants.MSG_SINA_LOGIN_FAIL;
                }
            }

            mHandler.sendMessage(msg);
        }

        @Override
        public void onCancel(Platform platform, int i) {
            Message msg = new Message();
            msg.what = Constants.MSG_SHARE_CANCLE;
            mHandler.sendMessage(msg);
        }

    }

    private void authorize(Platform plat) {
        if (plat == null) {
            return;
        }
        plat.removeAccount(true);
        //SSO授权，传false默认是客户端授权
        plat.SSOSetting(false);
        plat.setPlatformActionListener(new MyPlatformActionListener());
        plat.showUser(null);
    }
//
//    private boolean isAvilible(String packageName) {
//        PackageManager packageManager = getActivity().getPackageManager();
//        //获取手机系统的所有APP包名，然后进行一一比较
//        List<PackageInfo> pinfo = packageManager.getInstalledPackages(0);
//        for (int i = 0; i < pinfo.size(); i++) {
//            if (pinfo.get(i).packageName
//                    .equalsIgnoreCase(packageName)) {
//                return true;
//            }
//        }
//        return false;
//    }

    /**
     * 检查权限
     */
    private void checkPermission() {
        if (PermissionUtils.checkPermissionCamera(getActivity(), PERMISSION_REQUEST_CODE_CODE)) {
            TransitIntent.getInstance().intentScanAty();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_CODE_CODE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                //Toast.makeText(this, "get All Permisison", Toast.LENGTH_SHORT).show();
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog();
            }
        }
    }

    private void showPermissionDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name)
                + "需要访问 \"相机以及外部存储器读写权限\",否则会影响扫码的功能使用, 请到 \"应用信息 -> 权限\" 中设置！");
        builder.setPositiveButton("去设置", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                intent.addCategory(Intent.CATEGORY_DEFAULT);
                intent.setData(Uri.parse("package:" + getActivity().getPackageName()));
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
            }
        });
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create();
        }
        if (null != openAppDetDialog && !openAppDetDialog.isShowing()) {
            openAppDetDialog.show();
        }
    }

    private void showAppealDialog(String message) {
        AppealDailog appealDailog = new AppealDailog(mActivity, message, true);
        appealDailog.show();  //先留着，万一默认弹框UI不认可呢
        appealDailog.setOnResult(new IResult() {
            @Override
            public void sucess() {

            }

            @Override
            public void fail() {

            }
        });
//        StringUtil.setAlertDialog(getActivity(), message, new IResult() {
//            @Override
//            public void sucess() {
//                TransitIntent.intentAppeal(true);
//            }
//
//            @Override
//            public void fail() {
//            }
//        });
    }

    //消息提醒
    private void showMessageNotificationDialog(final Context context) {
        String umeng_channel = StringUtil.getChannelName(context);
        final Dialog dialog = new Dialog(getActivity(), R.style.dialog_update);
        LayoutInflater inflater = (LayoutInflater) getActivity().getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View diaView = inflater.inflate(R.layout.dialog_message_notification, null);
        StringUtil.setViewGray(diaView);
        TextView tvOpen = diaView.findViewById(R.id.tv_open);
        ImageView ivCancel = diaView.findViewById(R.id.iv_cancel);
        dialog.setContentView(diaView);
        dialog.setCanceledOnTouchOutside(false);// 设置点击屏幕Dialog不消失
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        window.setGravity(Gravity.TOP);
        int matchParent = ViewGroup.LayoutParams.MATCH_PARENT;//父布局的宽度
        Window dialogWindow = dialog.getWindow();
        dialogWindow.setGravity(Gravity.CENTER);
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = matchParent;
        lp.height = matchParent;
        lp.x = matchParent;
        window.setAttributes(lp);
        window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        dialog.show();
        tvOpen.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gotoSet();
                dialog.dismiss();
            }
        });
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

    }


    private void gotoSet() {
        Intent intent = new Intent();
        if (Build.VERSION.SDK_INT >= 26) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", getActivity().getPackageName());
        } else if (Build.VERSION.SDK_INT >= 21) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", getActivity().getPackageName());
            intent.putExtra("app_uid", getActivity().getApplicationInfo().uid);
        } else {
            // 其他
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", getActivity().getPackageName(), null));
        }
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
    }
}
