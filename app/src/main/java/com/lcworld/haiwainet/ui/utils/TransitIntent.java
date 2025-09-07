package com.lcworld.haiwainet.ui.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

import com.alibaba.android.arouter.launcher.ARouter;
import com.aliyun.svideo.editor.publish.ALIConstants;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.dialog.FirstLoginDialog;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagTopic;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.home.activity.AudioDetailActivity;
import com.lcworld.haiwainet.ui.home.activity.ScaleImageDetailAty;
import com.lcworld.haiwainet.ui.home.activity.VideoDetailActivity;
import com.lcworld.haiwainet.ui.home.bean.FirstTimeBean;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.home.bean.TemplateTypeBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.holder.ContentDetailsType;
import com.lcworld.haiwainet.ui.login.bean.AbroadStudyBean;
import com.lcworld.haiwainet.ui.main.activity.PublishActivity;
import com.lcworld.haiwainet.ui.main.activity.PublishVideoActivity;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.vote.VoteActivity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class TransitIntent {


    private static class SingleInstance {
        public static TransitIntent getTransitIntentInstance() {
            final TransitIntent transitIntent = new TransitIntent();
            return transitIntent;
        }
    }

    public static TransitIntent getInstance() {
        return SingleInstance.getTransitIntentInstance();
    }

    //首页
    public static void intentMainActivity(String rootType, String jumpType, Bundle bundle) {
        if (bundle != null) {
            bundle.putString("rootType", StringUtil.setStrText(rootType));
            bundle.putString("jumpType", StringUtil.setStrText(jumpType));
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_MAIN)
                    .with(bundle)
                    .navigation();
        } else {
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_MAIN)
                    .withString("rootType", StringUtil.setStrText(rootType))
                    .withString("jumpType", StringUtil.setStrText(jumpType))
                    .navigation();
        }

    }

    //新闻正文页---广告和启动页，待审核的是进不来的，所以不需要为了详情页的待审核状态去传mediaId mediaType
    public static void intentNewsDetailsActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_NEWSDETAILSACTIVITY)
                .with(bundle)
                .navigation();
    }

    //授权成功
    public static void intentAuthorizedLoginAty(String result) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_AUTHORIZEDLOGINATY)
                .withString("result", result)
                .navigation();

    }

    //授权失败
    public static void intentAuthorizedFailureAty(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_AUTHORIZEDFAILUREATY)
                .with(bundle)
                .navigation();
    }

    //授权管理员身份认证(运营者邀请)
    public static void intentAuthorizedInviteActivity(Object obj) {
        if (obj instanceof String) {
            String result = (String) obj;
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_HOME_AUTHORIZEDINVITEACTIVITY)
                    .withString("result", result)
                    .navigation();
        } else if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_HOME_AUTHORIZEDINVITEACTIVITY)
                    .with(bundle)
                    .navigation();
        }

    }

    //UGC正文页
    public static void intentUGCDetailsActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_UGCDETAILSACTIVITY)
                .with(bundle)
                .navigation();
    }


    public static void intentVideoDetailActivity(String contentCode, String contentType) {
        if (contentCode == null || contentType == null) return;
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_VIDEODETAILSACTIVITY)
                .withString(VideoDetailActivity.VIDEO_CONTENTCODE, contentCode)
                .withString(VideoDetailActivity.VIDEO_CONTENTTYPE, contentType)
                .navigation();
    }

    //音频正文页
    public static void intentAudioDetailsActivity(Serializable serializable) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_AUDIODETAILSACTIVITY)
                .withSerializable(AudioDetailActivity.EXTRA_BASESEARCHBEAN_LIST, serializable)
                .navigation();
    }

    //音频正文页
    public static void intentAudioDetailsActivity(Serializable serializable, int position) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_AUDIODETAILSACTIVITY)
                .withSerializable(AudioDetailActivity.EXTRA_BASESEARCHBEAN_LIST, serializable)
                .withInt(AudioDetailActivity.EXTRA_BASESEARCHBEAN_POSITION, position)
                .navigation();
    }

    //从挂件进入音频正文页
    public static void intentAudioDetailsActivity() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_AUDIODETAILSACTIVITY)
                .navigation();
    }

    //直播正文页
    public static void intentLiveDetailsActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_LIVEDETAILSACTIVITY)
                .with(bundle)
                .navigation();
    }

    //回复评论页
    public static void intentCommentReplyAty(Activity activity, Bundle bundle, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MINE_COMMENTREPLYATY)
                .with(bundle)
                .navigation(activity, requestCode);
    }

    //评论详情页
    public static void intentMoreCommentActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_ATTENTION_MORECOMMENTACTIVITY)
                .with(bundle)
                .navigation();
    }

    //第一时间
    public static void intentFirstTimeAty() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_FIRSTTIMEATY)
                .navigation();
    }

    //扫一扫
    public static void intentScanAty() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_QRCODE_SCANATY)
                .navigation();
    }

    //收到的赞页
    public static void intentReceivedPraiseAty(Activity activity, Bundle bundle, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MINE_RECEIVEDPRAISEATY)
                .with(bundle)
                .navigation(activity, requestCode);
    }

    //新增关注
    public static void intentNewFocusedAty(Activity activity, Bundle bundle, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MINE_NEWFOCUSEDATY)
                .with(bundle)
                .navigation(activity, requestCode);
    }

    //UGC点击轮播放大页
    public static void intentScaleImageDetailAty(Activity activity, ArrayList<String> imgList, int position) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_SCALEIMAGEDETAILATY)
                .withStringArrayList(ScaleImageDetailAty.EXTRA_IMAGE_URLS, imgList)
                .withStringArrayList(ScaleImageDetailAty.EXTRA_IMAGE_TYPES, imgList)
                .withInt(ScaleImageDetailAty.EXTRA_IMAGE_INDEX, position)
                .navigation(activity, 100);
    }

    //UGC点击轮播放大页
    public static void intentScaleImageDetailAty(Activity activity, ArrayList<String> imgList, int position, boolean isNoBackCurrentPosition) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_SCALEIMAGEDETAILATY)
                .withStringArrayList(ScaleImageDetailAty.EXTRA_IMAGE_URLS, imgList)
                .withStringArrayList(ScaleImageDetailAty.EXTRA_IMAGE_TYPES, imgList)
                .withInt(ScaleImageDetailAty.EXTRA_IMAGE_INDEX, position)
                .withBoolean("isNoBackCurrentPosition", isNoBackCurrentPosition)
                .navigation();
    }

    //发现详情页
    public static void intentDiscoverDetailsAty(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_DISCOVER_DISCOVERDETAILSATY)
                .with(bundle)
                .navigation();
    }

    //小视频详情页--还得显示个人主页，所以加了一些个人的信息
//           .withString("mid", StringUtil.setStrText(mid))
//            .withString("mediaId", StringUtil.setStrText(mediaId))
//            .withString("pgcId", StringUtil.setStrText(pgcId))
//            .withString("mediaType", StringUtil.setStrText(mediaType))
    public static void intentSmallVideoActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_VIDEO_SMALLVIDEOACTIVITY)
                .with(bundle)
                .navigation();
    }


    /**
     * 个人主页的跳转，有判断是否拉黑的字段则判断，没有则默认没拉黑
     *
     * @param isBlack
     * @param pgcId
     * @param mediaId
     * @param mediaType
     */

    public static void intentPersonalActivity(boolean isBlack, String pgcId, String mediaId, String mediaType) {
        if (mediaType == null || "sgc".equals(mediaType)) {
            return;
        }
        if (isBlack) {
            ToastUtil.showShort("拉黑用户无法访问");
            return;
        }

        Bundle bundle = new Bundle();
        bundle.putString("mediaId", StringUtil.setStrText(mediaId));
        bundle.putString("pgcId", StringUtil.setStrText(pgcId));
        bundle.putString("mediaType", StringUtil.setStrText(mediaType));
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PERSONAL)
                .with(bundle)
                .navigation();
    }


    public static void intentPersonalActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PERSONAL)
                .with(bundle)
                .navigation();
    }

    //话题详情
    public static void intentHuatiDetailActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HUATI_DETAIL)
                .with(bundle)
                .navigation();
    }

    //切换账号
    public static void intentChangeAccountActivity() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_CHANGE_ACCOUNT)
                .navigation();
    }

    /**
     * 手机验证页-滑块
     *
     * @param verifyType
     */
    public void intentVerifyPhone(String verifyType) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_VERIFY_PHONE)
                .withString("verifyType", verifyType)
                .navigation();
    }

    public void intentPasswordLogin(String phoneNum) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PASSWORD_LOGIN)
                .withString("phoneNum", phoneNum)
                .navigation();
    }

    /**
     * 密码登录
     */
    public void intentPasswordLogin(int fromPage, String verifyType, String countryCode, String phoneNum, boolean agreement) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PASSWORD_LOGIN)
                .withInt("fromPage", fromPage)
                .withString("verifyType", verifyType)
                .withString("countryCode", countryCode)
                .withString("phoneNum", phoneNum)
                .withBoolean("agreement", agreement)
                .navigation();
    }

    public static void intentLoginRegister(int fromPage, String verifyType, String countryCode, String phoneNum, boolean agreement) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_LOGIN_REGISTER)
                .withInt("fromPage", fromPage)
                .withString("verifyType", verifyType)
                .withString("countryCode", countryCode)
                .withString("phoneNum", phoneNum)
                .withBoolean("agreement", agreement)
                .navigation();
    }

    /**
     * 获取验证码
     * fromPage
     * -1代表正常的登录注册
     * 1代表修改账号需要设置旧手机号
     * 2代表是未绑定手机号需要新绑定手机号
     * 3代表输入修改手机号输入旧手机号验证之后需要输入修改的新手机号
     * 不管重置还是修改，都用重置密码的类型
     * 4 忘记密码、重置密码  Constants.Verify_Find_Pwd Constants.Verify_Modify_Pwd
     * 5、修改密码--更改手机号，没有旧手机号的情况
     */
    public void intentVerificationCode(String phoneNum, String countryCode, String verifyType, int fromPage) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_VERIFICATION_CODE)
                .withString("phoneNum", phoneNum)
                .withString("countryCode", countryCode)
                .withString("verifyType", verifyType)
                .withInt("fromPage", fromPage)
                .navigation();
    }

    /**
     * fromPage
     * 6、注销账号的校验，单独类 InputCodeWithdrawActivity
     *
     * @param phoneNum
     * @param countryCode
     * @param verifyType
     * @param fromPage
     */
    public void intentWithdrawCode(String phoneNum, String countryCode, String verifyType, int fromPage) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_WITHDRAW_CODE)
                .withString("phoneNum", phoneNum)
                .withString("countryCode", countryCode)
                .withString("verifyType", verifyType)
                .withInt("fromPage", fromPage)
                .navigation();
    }

    public void intentWithdrawPhone() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_WITHDRAW_INPUTPHONE)
                .navigation();
    }

    /**
     * 修改手机号页
     */
    public void intentChangePhone(int fromPage) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_CHANGE_PHONE)
                .withInt("fromPage", fromPage)
                .navigation();
    }

    /**
     * 找到密码-修改密码
     *
     * @param verifyType
     * @param phoneNo
     * @param countryId
     * @param phoneCode
     */
    public void intentFindPwd(String verifyType, String phoneNo, String countryId, String phoneCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_FIND_PWD)
                .withString("verifyType", StringUtil.setStrText(verifyType))
                .withString("phoneNo", StringUtil.setStrText(phoneNo))
                .withString("countryId", StringUtil.setStrText(countryId))
                .withString("phoneCode", StringUtil.setStrText(phoneCode))
                .navigation();
    }

    public void intentSettingPwd(String verifyType, String phoneNo, String verCode, String phoneCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_SETTING_PWD)
                .withString("verifyType", StringUtil.setStrText(verifyType))
                .withString("phoneNo", StringUtil.setStrText(phoneNo))
                .withString("verCode", StringUtil.setStrText(verCode))
                .withString("phoneCode", StringUtil.setStrText(phoneCode))
                .navigation();
    }

    /**
     * 注册页面
     *
     * @param verifyType
     * @param phoneNo
     * @param countryId
     * @param phoneCode
     * @param countryName
     */
    public void intentRegister(String verifyType, String phoneNo, String countryId, String phoneCode, String countryName) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_REGISTER)
                .withString("verifyType", StringUtil.setStrText(verifyType))
                .withString("phoneNo", StringUtil.setStrText(phoneNo))
                .withString("countryId", StringUtil.setStrText(countryId))
                .withString("phoneCode", StringUtil.setStrText(phoneCode))
                .withString("countryName", StringUtil.setStrText(countryName))
                .navigation();

    }

    //登录页面
    public static void intentLoginActivity(String code, String message) {
        if (code != null) {
            Bundle bundle = new Bundle();
            bundle.putString("code", StringUtil.setStrText(code));
            bundle.putString("message", StringUtil.setStrText(message));
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_LOGIN_REGISTER)
                    .with(bundle)
                    .navigation();
        }
    }

    public static void intentLoginActivity(Context mContext, String contentType) {
        if (UserData.getUgcLoginInfo() != null && UserData.getUgcLoginInfo().getTokenInfo() != null) {
            FirstLoginDialog firstLoginDialog = new FirstLoginDialog(mContext, contentType);
            firstLoginDialog.show();
        } else {
            intentLoginRegister(-1);
        }
    }

    /**
     * 登录注册
     */
    public static void intentLoginRegister(int fromPage) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_LOGIN_REGISTER)
                .withInt("fromPage", fromPage)
                .navigation();
    }

    /**
     * 登录注册
     */
    public static void intentLoginRegister(int fromPage, String phoneNum) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_LOGIN_REGISTER)
                .withInt("fromPage", fromPage)
                .withString("phoneNum", phoneNum)
                .navigation();
    }

    public static void intentLoginRegister(int fromPage, String verifyType, String countryCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_LOGIN_REGISTER)
                .withInt("fromPage", fromPage)
                .withString("verifyType", verifyType)
                .withString("countryCode", countryCode)
                .navigation();
    }

    public static void intentFinePwdInputPhone() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_FINDPWD_INPUTPHONE)
                .navigation();
    }

    public static void intentAccountActivity() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_ACCOUNT_SECEURITY)
                .navigation();
    }

    //字号页面
    public static void intentFontSeetingActivity(Activity activity, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MINE_FONTSEETINGACTIVITY)
                .navigation(activity, requestCode);
        ;
    }

    //协议页面
    public static void intentProtocolActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_LOGIN_PROTOCOLACTIVITY)
                .with(bundle)
                .navigation();
    }

    //编辑资料
    public static void intentEditInfoActivity() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_EDIT_INFO)
                .navigation();
//        ARouter.getInstance()
//                .build(ConstantUtils.ACTIVITY_SETTING_PWD)
//                .navigation();
    }

    //收藏
    public static void intentCollectActivity() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MY_COLLECT)
                .navigation();
    }

    //历史
    public static void intentHistorytActivity() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MY_HISTORY)
                .navigation();
    }

    /**
     * 需要底部弹出Activity，所以不使用路由
     *
     * @param activity
     * @param bundle
     */
    //跳转发布新鲜事
    public static void intentRefreshActivity(Activity activity, Bundle bundle) {
        Intent intent = new Intent(activity, PublishActivity.class);
        intent.putExtras(bundle);
        activity.startActivity(intent);
        activity.overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
    }

    public static void intentRefreshResultActivity(Activity activity, TagTopic tagTopic, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PUBLISH_REFREASH)
                .withSerializable("tagTopic", tagTopic)
                .navigation(activity, requestCode);
    }

    public static void intentRefreshResultActivity(TagTopic tagTopic) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PUBLISH_REFREASH)
                .withSerializable("tagTopic", tagTopic)
                .navigation();
    }

    //发布新鲜事时选择话题
    public static void intentHuatiActivtiy(Activity activity, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HUATI)
                .navigation(activity, requestCode);
    }

    //发布新鲜事时选择话题
    public static void SearchActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_SEARCH_SEARCHACTIVITY)
                .with(bundle)
                .navigation();
    }

    //发布新鲜事时选择联系人--关注列表
    public static void intentSearchAttentionActivtiy(Activity activity, int requestCode, Boolean isAttOnly, String pgcId, String mediaId, String mediaType) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_SEARCH_ATTENTION)
                .withBoolean("isAttOnly", isAttOnly)
                .withString("mediaId", StringUtil.setStrText(mediaId))
                .withString("pgcId", StringUtil.setStrText(pgcId))
                .withString("mediaType", StringUtil.setStrText(mediaType))
                .navigation(activity, requestCode);
    }

    //粉丝列表
    public static void intentFansActivity(String pgcId, String mediaId, String mediaType) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_FANS)
                .withString("mediaId", StringUtil.setStrText(mediaId))
                .withString("pgcId", StringUtil.setStrText(pgcId))
                .withString("mediaType", StringUtil.setStrText(mediaType))
                .navigation();
    }

    //增加关注
    public static void intentAddAttentionActivtiy(Activity activity, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_ADD_ATTENTION)
                .navigation(activity, requestCode);
    }

    //跳转发现圈子
    public static void intentFindCircleActivtiy(Activity activity, String circleId, int requestCode, Boolean needBack) {
        if (activity != null) {
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_FIND_CIRCLE)
                    .withString(CircleDetailActivity.CIRCLE_ID, circleId)
                    .withBoolean("needBack", needBack)
                    .navigation(activity, requestCode);
        } else {
            ARouter.getInstance()
                    .build(ConstantUtils.ACTIVITY_FIND_CIRCLE)
                    .withString(CircleDetailActivity.CIRCLE_ID, circleId)
                    .navigation();
        }
    }

    //跳转圈子详情
    public static void intentCircleDetailActivtiy(String circleId) {
        Bundle bundle = new Bundle();
        bundle.putString(CircleDetailActivity.CIRCLE_ID, circleId);
        intentCircleDetailActivtiy(bundle);
    }

    public static void intentCircleDetailActivtiy(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_CIRCLE_DETAIL)
                .with(bundle)
                .navigation();
    }

    //跳转活动页第一页
    public static void intentActActivtiy() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_ACT)
                .navigation();
    }


    //跳转到图集
    public static void intentAlias(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_ATLAS)
                .with(bundle)
                .navigation();
    }

    //跳转到专题
    public static void intentSpecial(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_SPECIAL)
                .with(bundle)
                .navigation();
    }

    /**
     * 跳转投票
     *
     * @param accessUrl
     */
    public static void intentVote(String accessUrl) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_URL_VOTE)
                .withString(VoteActivity.VOTE_URL, accessUrl)
                .navigation();
    }

    //跳转到专题外链
    public static void intentH5SpecialActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_H5SPECIALACTIVITY)
                .with(bundle)
                .navigation();
    }

    //跳转首页外链
    public static void intentH5Activity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_ACTIVITY)
                .with(bundle)
                .navigation();
    }

    public static void intentConsulWebViewActivity(Bundle bundle) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_HOME_CONSULWEBVIEWACTIVITY)
                .with(bundle)
                .navigation();
    }

    //跳转到pgc登录
    public static void intentPgcLogin(Activity activity, Bundle bundle, int requestCode) {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_PGC_LOGIN)
                .with(bundle)
                .navigation(activity, requestCode);
    }

    //跳转到意见反馈
    public static void intentFeedBack() {
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_FEEDBACK)
                .navigation();
    }

    //跳转到申诉界面
    public static void intentAppeal(Boolean isUgc) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isUgc", isUgc);
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_APPEAL)
                .with(bundle)
                .navigation();
    }

    //跳转到留学阶段
    public static void intentAbroadStuddy(AbroadStudyBean abroadStudyBean) {
        if (abroadStudyBean == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("school", abroadStudyBean);
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MY_ABROAD)
                .with(bundle)
                .navigation();
    }

    //跳转到国家阶段
    public static void intentAbroadCountry(AbroadStudyBean abroadStudyBean) {
        if (abroadStudyBean == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("school", abroadStudyBean);
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MY_COUNTRY)
                .with(bundle)
                .navigation();
    }

    public static void intentWithDrawExplain() {
        ARouter.getInstance().build(ConstantUtils.ACTIVITY_ACCOUNT_WITHDRAW).navigation();
    }


    //跳转到学校阶段
    public static void intentAbroadSchool(AbroadStudyBean abroadStudyBean) {
        if (abroadStudyBean == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("school", abroadStudyBean);
        ARouter.getInstance()
                .build(ConstantUtils.ACTIVITY_MY_SCHOOL)
                .with(bundle)
                .navigation();
    }

    //跳转到各种详情
    public static void intentTemplteTypeDetail(TemplateTypeBean templateTypeBean) {
        if (templateTypeBean == null) {
            return;
        }
        String templateType = StringUtil.setStrText(templateTypeBean.getTemplateType());
        String id = StringUtil.setStrText(templateTypeBean.getId());
        Bundle bundle = new Bundle();
        switch (templateType) {
            case Constants.JUMP_TOPIC:
                bundle.putString("topicId", id);
                intentHuatiDetailActivity(bundle);
                break;
            case Constants.JUMP_SPICAL:
                if (StringUtil.setStrText(templateTypeBean.getIsH5()).equals("1")) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(templateTypeBean.getUrl()));
                    TransitIntent.intentH5SpecialActivity(bundle);
                } else {
                    bundle.putString("specialId", StringUtil.setStrText(templateTypeBean.getId()));
                    TransitIntent.intentSpecial(bundle);
                }
                break;
            case Constants.JUMP_CIRCLE_DETAIL:
                intentCircleDetailActivtiy(StringUtil.setStrText(templateTypeBean.getId()));
                break;
            case Constants.JUMP_FIND_CIRCLE:
                intentFindCircleActivtiy(null, null, 0, false);
                break;
            case Constants.JUMP_H5:
                bundle.putString("outLinkUrl", StringUtil.setStrText(templateTypeBean.getUrl()));
                bundle.putString("title", StringUtil.setStrText(templateTypeBean.getTitle()));
                bundle.putString("describe", StringUtil.setStrText(templateTypeBean.getSummary()));
                bundle.putString("icon", StringUtil.setStrText(templateTypeBean.getIcon()));
                LogUtils.d("startActivity9");
                intentH5Activity(bundle);
                break;
        }
    }

    //跳转到小视频编辑
    public static void intentVideoEdit(Activity activity, BaseSearchBean baseSearchBean) {
        if (baseSearchBean != null && baseSearchBean.getVideo() != null && baseSearchBean.getVideo().size() > 0 && baseSearchBean.getVideo().get(0) != null) {
            Bundle bundle = new Bundle();
            VideoBean videoBean = baseSearchBean.getVideo().get(0);
            bundle.putInt(ALIConstants.VIDEO_RECORD_TYPE, ALIConstants.VIDEO_RECORD_TYPE_EDIT);
            bundle.putString(ALIConstants.VIDEO_RECORD_VIDEPATH, StringUtil.setStrText(videoBean.getUrl()));
            bundle.putString(ALIConstants.VIDEO_RECORD_COVERPATH, baseSearchBean.getCover() != null ? StringUtil.setStrText(baseSearchBean.getCover().get(0)) : "");
            String strText = StringUtil.setStrText(videoBean.getLength(), "0");
            if (strText.contains(".")) {
                strText = strText.substring(0, strText.indexOf("."));
            }
            bundle.putLong(ALIConstants.VIDEO_RECORD_DURATION, Long.parseLong(strText) * 1000);

            bundle.putInt("width", Integer.parseInt(StringUtil.setIntText(videoBean.getWidth())));
            bundle.putInt("height", Integer.parseInt(StringUtil.setIntText(videoBean.getHeight())));
            bundle.putString("contentCode", StringUtil.setStrText(baseSearchBean.getId()));
            bundle.putString("materialCode", StringUtil.setStrText(videoBean.getMaterialCode()));

            bundle.putString("title", StringUtil.setStrText(baseSearchBean.getTitle()));
            bundle.putString("content", StringUtil.setStrText(baseSearchBean.getSummary()));

//            ARouter.getInstance()
//                    .build(ConstantUtils.ACTIVITY_PUBLISH_VIDEO)
//                    .with(bundle)
//                    .navigation();
            Intent intent = new Intent(activity, PublishVideoActivity.class);
            intent.putExtras(bundle);
            activity.startActivity(intent);
            activity.overridePendingTransition(R.anim.bottom_open, R.anim.bottom_open_in);
        }

    }

    public static void intentDetailsActivity(String contentType, String id, Object obj) {
        if (TextUtils.isEmpty(contentType)) {
            return;
        }
        Bundle bundle = new Bundle();
        if (contentType.equals(Constants.TYPE_TOPIC)) {
            bundle.putString("topicId", id);
        } else if (contentType.equals(Constants.TYPE_SMALL_VIDEO)) {
            bundle.putString("mid", id);
        } else if (contentType.equals(Constants.TYPE_SPECIAL)) {
            bundle.putString("specialId", id);
        } else if (contentType.equals(Constants.TYPE_CIRCLE)) {
            bundle.putString(CircleDetailActivity.CIRCLE_ID, id);
        } else if (contentType.equals(Constants.TYPE_LIVE)) {
            bundle.putString("contentCode", id);
            bundle.putString("contentType", contentType);
        } else {
            bundle.putString("id", id);
        }
        if (obj != null && (contentType.equals(Constants.TYPE_OUTLINK) || contentType.equals(Constants.TYPE_SPECIAL))) {
            String outLinkUrl = "", title = "", describe = "", icon = "", isH5 = "0";
            if (obj instanceof FirstTimeBean.DataBean) {
                FirstTimeBean.DataBean dataBean = (FirstTimeBean.DataBean) obj;
                outLinkUrl = dataBean.getLinkUrl();
                title = dataBean.getTitle();
                describe = dataBean.getContent();
                icon = dataBean.getMaterial_Url();
                isH5 = dataBean.getIsH5();
            } else if (obj instanceof BaseSearchBean) {
                BaseSearchBean dataBean = (BaseSearchBean) obj;
                outLinkUrl = dataBean.getOutlink();
                title = dataBean.getTitle();
                describe = dataBean.getSummary();
                icon = (dataBean.getCover() != null && dataBean.getCover().size() > 0) ? dataBean.getCover().get(0) : "";
                isH5 = dataBean.getIsH5();
            } else if (obj instanceof PushData) {
                PushData dataBean = (PushData) obj;
                outLinkUrl = dataBean.getLinkUrl();
                title = dataBean.getTitle();
                describe = dataBean.getContent();
                icon = dataBean.getMaterialUrl();
                isH5 = dataBean.getIsH5();
            }
            /**
             * 下面是实质的跳转
             */
            if (contentType.equals(Constants.TYPE_OUTLINK)) {
                bundle.putString("outLinkUrl", outLinkUrl);
                bundle.putString("title", title);
                bundle.putString("describe", describe);
                bundle.putString("icon", icon);
                intentH5Activity(bundle);
            } else if (contentType.equals(Constants.TYPE_SPECIAL)) {
                if (isH5.equals("1")) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(outLinkUrl));
                    TransitIntent.intentH5SpecialActivity(bundle);
                } else {
                    intentSpecial(bundle);
                }
            }
        } else {
            /**
             * 明显这个无法跳转外链，之前的不改，用intentDetails去跳详情
             */
            intentDetails2(contentType, bundle);
        }

    }

    public static void intentDetails(String contentType, Bundle bundle) {
        if (TextUtils.isEmpty(contentType)) {
            return;
        }
        if (contentType.equals(Constants.TYPE_TOPIC)) {
            bundle.putString("topicId", bundle.getString("id"));
        } else if (contentType.equals(Constants.TYPE_SMALL_VIDEO)) {
            bundle.putString("mid", bundle.getString("id"));
        } else if (contentType.equals(Constants.TYPE_SPECIAL)) {
            bundle.putString("specialId", bundle.getString("id"));
        } else if (contentType.equals(Constants.TYPE_CIRCLE)) {
            bundle.putString(CircleDetailActivity.CIRCLE_ID, bundle.getString("id"));
        }
        switch (contentType) {
            case Constants.TYPE_ARTICLE:
                intentNewsDetailsActivity(bundle);
                break;
            case Constants.TYPE_ALTAS:
                intentAlias(bundle);
                break;
            case Constants.TYPE_VIDEO:
                intentVideoDetailActivity(bundle.getString("id"), contentType);
                break;
            case Constants.TYPE_TOPIC:
                intentHuatiDetailActivity(bundle);
                break;
            case Constants.TYPE_FREASH:
                intentUGCDetailsActivity(bundle);
                break;
            case Constants.TYPE_SMALL_VIDEO:
                intentSmallVideoActivity(bundle);
                break;
            case Constants.TYPE_CIRCLE:
                intentCircleDetailActivtiy(bundle);
                break;
            case Constants.TYPE_SPECIAL:
                String scan = bundle.getString("scan");
                if (!TextUtils.isEmpty(scan)) {
                    TransitIntent.intentH5Activity(bundle);
                } else {
                    String isH5 = bundle.getString("isH5");
                    if (!TextUtils.isEmpty(isH5) && isH5.equals("1")) {
                        TransitIntent.intentH5SpecialActivity(bundle);
                    } else {
                        intentSpecial(bundle);
                    }
                }
                break;
            case Constants.TYPE_LIVE:
                bundle.putString("contentCode", bundle.getString("id"));
                bundle.putString("contentType", Constants.TYPE_LIVE);
                intentLiveDetailsActivity(bundle);
                break;
            case Constants.TYPE_OUTLINK:
                intentH5Activity(bundle);
                break;
            default:

                break;
        }
    }

    public static void intentDetails2(String contentType, Bundle bundle) {
        if (TextUtils.isEmpty(contentType)) {
            return;
        }
        switch (contentType) {
            case Constants.TYPE_ARTICLE:
                intentNewsDetailsActivity(bundle);
                break;
            case Constants.TYPE_ALTAS:
                intentAlias(bundle);
                break;
            case Constants.TYPE_VIDEO:
                intentVideoDetailActivity(bundle.getString("id"), contentType);
                break;
            case Constants.TYPE_LIVE:
                intentLiveDetailsActivity(bundle);
                break;
            case Constants.TYPE_TOPIC:
                intentHuatiDetailActivity(bundle);
                break;
            case Constants.TYPE_FREASH:
                intentUGCDetailsActivity(bundle);
                break;
            case Constants.TYPE_SMALL_VIDEO:
                intentSmallVideoActivity(bundle);
                break;
            case Constants.TYPE_CIRCLE:
                intentCircleDetailActivtiy(bundle);
                break;
            case Constants.TYPE_OUTLINK:
                intentH5Activity(bundle);
                break;
            case Constants.TYPE_SPECIAL:
                String scan = bundle.getString("scan");
                if (!TextUtils.isEmpty(scan)) {
                    TransitIntent.intentH5Activity(bundle);
                } else {
                    String isH5 = bundle.getString("isH5");
                    if (!TextUtils.isEmpty(isH5) && isH5.equals("1")) {
                        TransitIntent.intentH5SpecialActivity(bundle);
                    } else {
                        intentSpecial(bundle);
                    }
                }
                break;
        }
    }

    /**
     * 推荐位/广告位--进入详情页
     */
    public static void intoDetailPage(Context context, AdBean adBean) {
        if (adBean == null) {
            return;
        }
        if (adBean != null && "advert".equals(StringUtil.setStrText(adBean.getMaterialType()))) {
            RetrofitUtils.getAdStatisticsInstance().advertStatisticsClick(adBean.getId(), adBean.getOrderId(), adBean.getMaterialId()).subscribe();
        }
        Bundle bundle = new Bundle();
        //这里的AdBean没给  用户信息，无法传mediaId，所以进详情，默认审核通过
        switch (adBean.getContentDetailsType()) {
            case ContentDetailsType.ATLAS:
                bundle.putString("id", adBean.getFileCode());
                TransitIntent.intentAlias(bundle);
                break;
            case ContentDetailsType.OUT_LINK:
                bundle.putString("outLinkUrl", adBean.getAccessUrl());
                bundle.putString("title", StringUtil.setStrText(adBean.getTitle()));
                bundle.putString("describe", StringUtil.setStrText(adBean.getAdvertText()));
                bundle.putString("icon", StringUtil.setStrText(adBean.getHorizontal()));
                List<String> listId = new ArrayList<>();
                if (adBean.getChannelList() != null && adBean.getChannelList().size() > 0) {
                    int size = adBean.getChannelList().size();
                    for (int i = 0; i < size; i++) {
                        listId.add(adBean.getChannelList().get(i).getChannelId());
                    }
                }
                List<String> list = new ArrayList<>();
                if (adBean.getChannelList() != null && adBean.getChannelList().size() > 0) {
                    int size = adBean.getChannelList().size();
                    for (int i = 0; i < size; i++) {
                        list.add(adBean.getChannelList().get(i).getChannelName());
                    }
                }
                SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(adBean.getContentCode(), adBean.getTitle(), null, listId, list,
                        adBean.getContentType(), String.valueOf(adBean.getPublishTime()), null, null, null, null
                );
                /**
                 * 广告跳外置浏览器
                 *
                 */
                if (adBean.getAccessUrl() != null && "1".equals(StringUtil.setStrText(adBean.getOpenType()))) {
                    Intent intent = new Intent();
                    intent.setAction(Intent.ACTION_VIEW);
                    intent.setData(Uri.parse(adBean.getAccessUrl()));
                    context.startActivity(intent);
                } else {
                    TransitIntent.intentH5Activity(bundle);
                }
                break;
            case ContentDetailsType.VIDEO:
                intentVideoDetailActivity(adBean.getFileCode(), Constants.TYPE_VIDEO);
                break;
            case ContentDetailsType.SPECIAL:
                if (StringUtil.setStrText(adBean.getIsH5()).equals("1")) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(adBean.getAccessUrl()));
                    TransitIntent.intentH5SpecialActivity(bundle);
                } else {
                    bundle.putString("specialId", adBean.getFileCode());
                    TransitIntent.intentSpecial(bundle);
                }

                break;
            case ContentDetailsType.UGC:
                bundle.putString("id", adBean.getFileCode());
                TransitIntent.intentUGCDetailsActivity(bundle);
                break;
            case ContentDetailsType.SMALL_VIDEO:
                bundle.putString("mid", adBean.getFileCode());
                TransitIntent.intentSmallVideoActivity(bundle);
                break;
            case ContentDetailsType.NEWS:
                bundle.putString("id", adBean.getFileCode());
                TransitIntent.intentNewsDetailsActivity(bundle);
                break;
            case ContentDetailsType.CIRCLE:
                bundle.putString(CircleDetailActivity.CIRCLE_ID, adBean.getFileCode());
                TransitIntent.intentCircleDetailActivtiy(bundle);
                break;
            case ContentDetailsType.TOPIC:
                bundle.putString("topicId", adBean.getFileCode());
                TransitIntent.intentHuatiDetailActivity(bundle);
                break;
            case ContentDetailsType.LIVE:
                bundle.putString("contentCode", adBean.getFileCode());
                bundle.putString("contentType", adBean.getContentType());
                TransitIntent.intentLiveDetailsActivity(bundle);
                break;
            case ContentDetailsType.VOTE:
                TransitIntent.intentVote(adBean.getAccessUrl());
                break;
            default:
                break;
        }
    }
//
//    /**
//     * 单独广告位--进入详情页
//     */
//    public static void intoDetailPage(Context context, AdVertBean adVertBean) {
//        if (adVertBean == null) {
//            return;
//        }
//        Bundle bundle = new Bundle();
//        //这里的AdBean没给  用户信息，无法传mediaId，所以进详情，默认审核通过
//        switch (adBean.getContentDetailsType()) {
//            case ContentDetailsType.ATLAS:
//                bundle.putString("id", adBean.getFileCode());
//                TransitIntent.intentAlias(bundle);
//                break;
//            case ContentDetailsType.OUT_LINK:
//                bundle.putString("outLinkUrl", adBean.getAccessUrl());
//                bundle.putString("title", StringUtil.setStrText(adBean.getTitle()));
//                bundle.putString("describe", StringUtil.setStrText(adBean.getAdvertText()));
//                bundle.putString("icon", StringUtil.setStrText(adBean.getHorizontal()));
//                List<String> listId = new ArrayList<>();
//                if (adBean.getChannelList() != null && adBean.getChannelList().size() > 0) {
//                    int size = adBean.getChannelList().size();
//                    for (int i = 0; i < size; i++) {
//                        listId.add(adBean.getChannelList().get(i).getChannelId());
//                    }
//                }
//                List<String> list = new ArrayList<>();
//                if (adBean.getChannelList() != null && adBean.getChannelList().size() > 0) {
//                    int size = adBean.getChannelList().size();
//                    for (int i = 0; i < size; i++) {
//                        list.add(adBean.getChannelList().get(i).getChannelName());
//                    }
//                }
//                SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(adBean.getContentCode(), adBean.getTitle(), null, listId, list,
//                        adBean.getContentType(), String.valueOf(adBean.getPublishTime()), null, null, null, null
//                );
//                /**
//                 * 广告跳外置浏览器
//                 *
//                 */
//                if (adBean.getAccessUrl() != null && "1".equals(StringUtil.setStrText(adBean.getOpenType()))) {
//                    Intent intent = new Intent();
//                    intent.setAction(Intent.ACTION_VIEW);
//                    intent.setData(Uri.parse(adBean.getAccessUrl()));
//                    context.startActivity(intent);
//                } else {
//                    TransitIntent.intentH5Activity(bundle);
//                }
//                break;
//            case ContentDetailsType.VIDEO:
//                intentVideoDetailActivity(adBean.getFileCode(), Constants.TYPE_VIDEO);
//                break;
//            case ContentDetailsType.SPECIAL:
//                if (StringUtil.setStrText(adBean.getIsH5()).equals("1")) {
//                    bundle.putString("outLinkUrl", StringUtil.setStrText(adBean.getAccessUrl()));
//                    TransitIntent.intentH5SpecialActivity(bundle);
//                } else {
//                    bundle.putString("specialId", adBean.getFileCode());
//                    TransitIntent.intentSpecial(bundle);
//                }
//
//                break;
//            case ContentDetailsType.UGC:
//                bundle.putString("id", adBean.getFileCode());
//                TransitIntent.intentUGCDetailsActivity(bundle);
//                break;
//            case ContentDetailsType.SMALL_VIDEO:
//                bundle.putString("mid", adBean.getFileCode());
//                TransitIntent.intentSmallVideoActivity(bundle);
//                break;
//            case ContentDetailsType.NEWS:
//                bundle.putString("id", adBean.getFileCode());
//                TransitIntent.intentNewsDetailsActivity(bundle);
//                break;
//            case ContentDetailsType.CIRCLE:
//                bundle.putString(CircleDetailActivity.CIRCLE_ID, adBean.getFileCode());
//                TransitIntent.intentCircleDetailActivtiy(bundle);
//                break;
//            case ContentDetailsType.TOPIC:
//                bundle.putString("topicId", adBean.getFileCode());
//                TransitIntent.intentHuatiDetailActivity(bundle);
//                break;
//            case ContentDetailsType.LIVE:
//                bundle.putString("contentCode", adBean.getFileCode());
//                bundle.putString("contentType", adBean.getContentType());
//                TransitIntent.intentLiveDetailsActivity(bundle);
//                break;
//            case ContentDetailsType.VOTE:
//                TransitIntent.intentVote(adBean.getAccessUrl());
//                break;
//            default:
//                break;
//        }
//    }

}
