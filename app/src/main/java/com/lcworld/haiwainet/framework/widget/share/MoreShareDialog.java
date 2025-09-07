package com.lcworld.haiwainet.framework.widget.share;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.HorizontalScrollView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
//import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.ReportDialog;
import com.lcworld.haiwainet.framework.widget.dialog.AlertsShareDailog;
import com.lcworld.haiwainet.framework.widget.dialog.HaibaoDailog;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.luck.picture.lib.tools.StringUtils;
import com.mob.MobSDK;

import org.xml.sax.XMLReader;

import java.util.HashMap;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import cn.sharesdk.framework.Platform;
import cn.sharesdk.framework.PlatformActionListener;
import cn.sharesdk.onekeyshare.OnekeyShare;
import cn.sharesdk.sina.weibo.SinaWeibo;
import cn.sharesdk.tencent.qq.QQ;
import cn.sharesdk.tencent.qzone.QZone;
import cn.sharesdk.wechat.friends.Wechat;
import cn.sharesdk.wechat.moments.WechatMoments;

/**
 * zhao
 * 作用：
 */
public class MoreShareDialog extends Dialog {
    @BindView(R.id.tv_haibao)
    TextView tv_haibao;
    @BindView(R.id.tv_refreash)
    TextView tv_refreash;
    @BindView(R.id.tv_comment)
    TextView tv_comment;
    @BindView(R.id.tv_like)
    TextView tv_like;
    @BindView(R.id.tv_collect)
    TextView tv_collect;
    @BindView(R.id.tv_report)
    TextView tv_report;
    @BindView(R.id.tv_un_interest)
    TextView tv_un_interest;
    @BindView(R.id.tv_black)
    TextView tv_black;
    @BindView(R.id.tv_delete)
    TextView tv_delete;
    @BindView(R.id.view_line)
    View view_line;
    @BindView(R.id.hs_top)
    HorizontalScrollView hscroll_view_Top;
    @BindView(R.id.tv_more_cancel)
    TextView tv_more_cancel;
    @BindView(R.id.hscroll_view)
    HorizontalScrollView hscroll_view_bottom;
    @BindView(R.id.tv_font)
    TextView tvFont;
    @BindView(R.id.tv_speed)
    TextView tvSpeed;
    @BindView(R.id.tv_audio)
    TextView tvAudio;

    @BindView(R.id.tv_wx)
    TextView tvWx;
    @BindView(R.id.tv_friend)
    TextView tvFriend;
    @BindView(R.id.tv_wb)
    TextView tvWb;
    @BindView(R.id.tv_qq)
    TextView tvQq;
    @BindView(R.id.tv_qq_zcon)
    TextView tvQqZcon;
    @BindView(R.id.tv_copy_link)
    TextView tvCopyLink;
    @BindView(R.id.tv_request)
    TextView tvRequest;

    private Context mContext;
//    private SensorsShareBean sensorsShareBean;
    private String shareWay;
    private boolean onlyShare;
    private BaseSearchBean baseSearchBean;
    private ShareClickListener shareClickListener;

    public static final String COMMENT = "comment";
    public static final String LIKE = "like";
    public static final String COLLECT = "collect";
    public static final String REPORT = "report";
    public static final String UNINTEREST = "unInterest";
    public static final String BLACKNAME = "blackName";
    public static final String DELETE = "delete";
    public static final String HAIBAO = "haibao";
    public static final String REFREASH = "refreash";

    public static final String FONT = "font";
    public static final String AUDIO = "audio";
    public static final String SPEED = "speed";
    public static final String COPY_URL = "copyUrl";

    public static final String REQUEST_DATA = "request";
    private ReportDialog reportDialog;
    private ContentServiceBusiness business;
    private String copyLinkUrl;

    /**
     * 发现带分享的都是详情，所以直接传BaseSearchBean
     *
     * @param context
     * @param themeResId
     */
    public MoreShareDialog(@NonNull Context context, int themeResId) {
        super(context, themeResId);
        this.mContext = context;
        initView();
    }

    public MoreShareDialog(@NonNull Context context) {
        super(context, R.style.dialog_style);
        this.mContext = context;
        initView();
    }


    private void initView() {
        View view = View.inflate(mContext, R.layout.share_dialog, null);
        StringUtil.setViewGray(view);

        ButterKnife.bind(this, view);
        setContentView(view);
        getWindow().setGravity(Gravity.BOTTOM);
        getWindow().setWindowAnimations(R.style.AnimBottom);
        setCanceledOnTouchOutside(true);// 设置点击屏幕Dialog不消失
//        setCancelable(false);
        WindowManager windowManager = ((Activity) mContext).getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams lp = getWindow().getAttributes();
        lp.width = display.getWidth(); //设置宽度
        getWindow().setAttributes(lp);
    }


    public void setOnlyTop(boolean onlyTop) {
        hscroll_view_Top.setVisibility(View.VISIBLE);
        hscroll_view_bottom.setVisibility(!onlyTop ? View.VISIBLE : View.GONE);
        view_line.setVisibility(!onlyTop ? View.VISIBLE : View.GONE);
    }

    public void setOnlyBottom(boolean onlyBottom) {
        hscroll_view_Top.setVisibility(!onlyBottom ? View.VISIBLE : View.GONE);
        hscroll_view_bottom.setVisibility(View.VISIBLE);
        view_line.setVisibility(!onlyBottom ? View.VISIBLE : View.GONE);
    }

    public void showHaibao(BaseSearchBean baseSearchBean) {
        AlertsShareDailog haibaoDailog = new AlertsShareDailog(mContext);
        if (baseSearchBean != null) {
            copyLinkUrl = baseSearchBean.getShareUrl();
        }
        if (baseSearchBean != null) {
            haibaoDailog.show(baseSearchBean.getPosterUrl(), copyLinkUrl);
            if (TextUtils.isEmpty(baseSearchBean.getPosterUrl())) {
                ToastUtil.showShort("海报地址为空");
            }
            setOnlyTop(true);
            dismiss();
        }
    }

    @OnClick({R.id.tv_more_cancel, R.id.tv_wb, R.id.tv_wx, R.id.tv_qq, R.id.tv_qq_zcon, R.id.tv_friend,
            R.id.tv_like, R.id.tv_comment, R.id.tv_collect, R.id.tv_report, R.id.tv_haibao, R.id.tv_refreash,
            R.id.tv_font, R.id.tv_delete, R.id.tv_copy_link, R.id.tv_speed, R.id.tv_audio, R.id.tv_request})
    public void click(View v) {
        switch (v.getId()) {
            case R.id.tv_wb:
                if (baseSearchBean != null) {
//                    SensorsUtils.shareMethod(sensorsShareBean, "新浪微博");
                    shareWay = "新浪微博";
                    doshare(baseSearchBean, SinaWeibo.NAME);
                    dismiss();
                }
                break;
            case R.id.tv_wx:
//                SensorsUtils.shareMethod(sensorsShareBean, "微信好友");
                shareWay = "微信好友";
                doshare(baseSearchBean, Wechat.NAME);
                dismiss();
                break;
            case R.id.tv_qq:
//                SensorsUtils.shareMethod(sensorsShareBean, "QQ好友");
                shareWay = "QQ好友";
                doshare(baseSearchBean, QQ.NAME);
                dismiss();
                break;
            case R.id.tv_qq_zcon:
//                SensorsUtils.shareMethod(sensorsShareBean, "QQ空间");
                shareWay = "QQ空间";
                doshare(baseSearchBean, QZone.NAME);
                break;
            case R.id.tv_friend:
//                SensorsUtils.shareMethod(sensorsShareBean, "微信朋友圈");
                shareWay = "微信朋友圈";
                doshare(baseSearchBean, WechatMoments.NAME);
                dismiss();
                break;
            case R.id.tv_haibao://海报
                HaibaoDailog haibaoDailog = new HaibaoDailog(mContext);
                if (baseSearchBean != null && StringUtil.isNotNull(baseSearchBean.getPosterUrl())) {
                    haibaoDailog.show(baseSearchBean.getPosterUrl());
                    setOnlyTop(true);
                    dismiss();
                } else {
                    ToastUtil.showShort("海报地址为空");
                }
                break;
            case R.id.tv_refreash://转发新鲜事
                shareClickListener.shareClick(REFREASH);
                dismiss();
                break;
            case R.id.tv_font://字体设置
                shareClickListener.shareClick(FONT);
                dismiss();
                break;

            case R.id.tv_audio://倍数播放
                shareClickListener.shareClick(AUDIO);
                dismiss();
            case R.id.tv_speed://倍数播放
                shareClickListener.shareClick(SPEED);
                dismiss();
                break;
            case R.id.tv_like://点赞
                shareClickListener.shareClick(LIKE);
                dismiss();
                break;
            case R.id.tv_comment://评论
                dismiss();
                shareClickListener.shareClick(COMMENT);
                break;
            case R.id.tv_collect://收藏
                shareClickListener.shareClick(COLLECT);
                dismiss();
                break;
            case R.id.tv_report://举报
                if (UserData.getNowToken() != null) {
                    if (reportDialog == null) {
                        reportDialog = new ReportDialog(mContext);
                    }
                    if (baseSearchBean != null && business != null) {
                        ReportRequestBean reportRequestBean = ReportRequestBean.getInstance();
                        reportRequestBean.setContentId(baseSearchBean.getId());
                        reportRequestBean.setContentType(baseSearchBean.getContentType());
                        reportRequestBean.setReportedMediaId(baseSearchBean.getMediaId());
                        reportRequestBean.setReportedPgcId(baseSearchBean.getPgcId());
                        reportRequestBean.setReportedMediaType(baseSearchBean.getMediaType());
                        reportDialog.show(reportRequestBean);
                    }
                    dismiss();
                } else {
                    if (baseSearchBean != null && baseSearchBean.getContentType() != null) {
                        TransitIntent.intentLoginActivity(mContext, baseSearchBean.getContentType());
                    } else {
                        TransitIntent.intentLoginActivity(mContext, null);
                    }
                }

                break;
            case R.id.tv_delete://删除
                shareClickListener.shareClick(DELETE);
                dismiss();
                break;
            case R.id.tv_copy_link:
                if (baseSearchBean == null) return;
                copyLinkUrl = baseSearchBean.shareUrl;
                if (copyLinkUrl != null) {
                    //获取剪贴板管理器：
                    ClipboardManager cm = (ClipboardManager) mContext.getSystemService(Context.CLIPBOARD_SERVICE);
                    // 创建普通字符型ClipData
                    ClipData mClipData = ClipData.newPlainText("Label", copyLinkUrl);
                    // 将ClipData内容放到系统剪贴板里。
                    cm.setPrimaryClip(mClipData);
                    ToastUtil.showShort("复制成功");
                    dismiss();
                } else {
                    ToastUtil.showShort("链接地址为空");
                    dismiss();
                }
                break;
            case R.id.tv_request:
                shareClickListener.shareClick(REQUEST_DATA);
                dismiss();
                break;
            case R.id.tv_more_cancel:
                dismiss();
                break;
        }

    }


    public void setShareVisible(List<String> mShareList) {
        for (int i = 0; i < mShareList.size(); i++) {
            switch (mShareList.get(i)) {
                case HAIBAO:
                    tv_haibao.setVisibility(View.VISIBLE);
                    break;
                case REFREASH:
                    tv_refreash.setVisibility(View.VISIBLE);
                    break;
                case COMMENT:
                    tv_comment.setVisibility(View.VISIBLE);
                    break;
                case LIKE:
                    tv_like.setVisibility(View.VISIBLE);
                    break;
                case COLLECT:
                    tv_collect.setVisibility(View.VISIBLE);
                    break;
                case REPORT:
                    tv_report.setVisibility(View.VISIBLE);
                    break;
                case UNINTEREST:
                    tv_un_interest.setVisibility(View.VISIBLE);
                    break;
                case BLACKNAME:
                    tv_black.setVisibility(View.VISIBLE);
                    break;
                case DELETE:
                    tv_delete.setVisibility(View.VISIBLE);
                    break;
                case FONT:
                    tvFont.setVisibility(View.VISIBLE);
                    break;
                case AUDIO:
                    tvAudio.setVisibility(View.VISIBLE);
                    break;
                case SPEED:
                    tvSpeed.setVisibility(View.VISIBLE);
                    break;
                case COPY_URL:
                    tvCopyLink.setVisibility(View.VISIBLE);
                    break;
                case REQUEST_DATA:
                    tvRequest.setVisibility(View.VISIBLE);
                    break;

            }
        }
    }

    public void doshare(BaseSearchBean baseSearchBean, String platform) {
        if (baseSearchBean == null) {
            ToastUtil.showShort("分享数据为空");
            return;
        }
        String auditStatus = StringUtil.setStrText(baseSearchBean.getAuditStatus());
        String isMod = baseSearchBean.getIsMod() == null ? "0" : baseSearchBean.getIsMod();
        if (auditStatus.equals(Constants.AuditStatus_WAIT) && "0".equals(isMod)) {
            ToastUtil.showShort("信息待审核，无法分享");
            return;
        }
        if (auditStatus.equals(Constants.AuditStatus_NOPASS) && "0".equals(isMod)) {
            ToastUtil.showShort("信息未通过，无法分享");
            return;
        }
        final OnekeyShare oks = new OnekeyShare();
        String title;
        if (!TextUtils.isEmpty(baseSearchBean.getTitle())) {
            title = baseSearchBean.getTitle();
        } else {
            title = baseSearchBean.getContent();
        }
        if (!TextUtils.isEmpty(title)) {
            final int[] start = new int[1];
            final Tag[] myTag = new Tag[1];
            if (title.length() > 101) {
                title = title.substring(0, 100);
            }
            SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + title + "</html>", null, new Html.TagHandler() {
                @Override
                public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
                    if (tag.toLowerCase().startsWith("tag")) {
                        if (opening) {
                            myTag[0] = XmlParseUtil.parseStart(xmlReader);
                            start[0] = output.length();
                        } else {
                            final Tag t = myTag[0];
                            output.setSpan(new ClickableSpan() {
                                @Override
                                public void onClick(@NonNull View widget) {
                                    if ("media".equals(t.getData_type())) {
                                        TransitIntent.intentPersonalActivity(false,t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
                                    } else if ("topic".equals(t.getData_type())) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("topicId", t.getData_id());
                                        TransitIntent.intentHuatiDetailActivity(bundle);
                                    }
                                }

                                @Override
                                public void updateDrawState(@NonNull TextPaint ds) {
                                    super.updateDrawState(ds);
                                    ds.setUnderlineText(false);
                                    ds.setColor(Color.parseColor("#4A7EB0"));
                                }
                            }, start[0], output.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                        }
                    }
                }
            });
            title = spanned.toString();
        } else {
            title = StringUtil.setStrText(baseSearchBean.getMediaName());
        }

        String titleUrl = baseSearchBean.getShareUrl();
        String imageUrl = "";
        //cms白名单的分享只分享logo
        if (baseSearchBean.getCover() != null && baseSearchBean.getCover().size() > 0 && StringUtil.isNotNull(baseSearchBean.getCover().get(0))) {
            if (isVideoArticle(baseSearchBean)) {
                if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
//                    imageUrl =Constants.WX_SHARE_URL;
                } else {
                    imageUrl = baseSearchBean.getCover().get(0);
                }
            } else {
                imageUrl = baseSearchBean.getCover().get(0);
            }

        } else {
            //没有封面的情况待定
//            imageUrl = Constants.WX_SHARE_URL;
        }
        String describe = null;//简介这里更换了需求，图文图集大视频只展示来源，区分cms和海客号
        if (!baseSearchBean.getIsShareContent() && isVideoArticle(baseSearchBean)) {
            if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
                describe = "发现更多精彩";
            } else {
                describe = "海客号——汇聚华人声音";
            }
        } else {
            if (StringUtil.isNotNull(baseSearchBean.getSummary())) {
                final int[] start = new int[1];
                final Tag[] myTag = new Tag[1];
                String summary = baseSearchBean.getSummary();
                if (summary.length() > 101) {
                    summary = summary.substring(0, 100);
                }

                SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + summary + "</html>", null, new Html.TagHandler() {
                    @Override
                    public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
                        if (tag.toLowerCase().startsWith("tag")) {
                            if (opening) {
                                myTag[0] = XmlParseUtil.parseStart(xmlReader);
                                start[0] = output.length();
                            } else {
                                final Tag t = myTag[0];
                                output.setSpan(new ClickableSpan() {
                                    @Override
                                    public void onClick(@NonNull View widget) {
                                        if ("media".equals(t.getData_type())) {
                                            TransitIntent.intentPersonalActivity(false,t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
                                        } else if ("topic".equals(t.getData_type())) {
                                            Bundle bundle = new Bundle();
                                            bundle.putString("topicId", t.getData_id());
                                            TransitIntent.intentHuatiDetailActivity(bundle);
                                        }
                                    }

                                    @Override
                                    public void updateDrawState(@NonNull TextPaint ds) {
                                        super.updateDrawState(ds);
                                        ds.setUnderlineText(false);
                                        ds.setColor(Color.parseColor("#4A7EB0"));
                                    }
                                }, start[0], output.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                            }
                        }
                    }
                });
                describe = spanned.toString();//摘要
            } else {
                describe = "发现更多精彩";
            }
        }
        //指定分享的平台，如果为空，还是会调用九宫格的平台列表界面
        if (platform != null) {
            oks.setPlatform(platform);
        }
        //关闭sso授权
        oks.disableSSOWhenAuthorize();
        if ("SinaWeibo".equals(platform)) {
            oks.setText(title + titleUrl);
        } else {
            oks.setText(describe);
            oks.setUrl(titleUrl);
            oks.setSiteUrl(titleUrl);
            oks.setTitleUrl(titleUrl);
            oks.setTitle(title);
        }
//        oks.setText(text);
        if (StringUtil.isNotNull(imageUrl)) {
            oks.setImageUrl(imageUrl);
        } else {
            oks.setImageData(BitmapFactory.decodeResource(mContext.getResources(), R.drawable.wx_share_logo));
        }
        LogUtils.d("title=1=" + title + "  shareUrl==" + titleUrl + "   summary==" + describe + "  imageUrl==" + imageUrl);
        oks.setSite(mContext.getString(R.string.app_name));


        oks.setCallback(new PlatformActionListener() {
            @Override
            public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
//                ToastUtil.showShort("分享成功");注释掉，微信LI取消分享也跳到了这里
//                SensorsUtils.shareSuccess(sensorsShareBean, shareWay, true, "分享成功");
            }

            @Override
            public void onError(Platform platform, int i, Throwable throwable) {
                ToastUtil.showShort("分享失败");
//                SensorsUtils.shareSuccess(sensorsShareBean, shareWay, false, throwable.getMessage());
            }

            //
            @Override
            public void onCancel(Platform platform, int i) {
                ToastUtil.showShort("取消分享");
            }
        });

        oks.setCallback(new PlatformActionListener() {
            @Override
            public void onComplete(Platform platform, int i, HashMap<String, Object> hashMap) {
                LogUtils.d("platform=分享成功");
                SoftApplication.shareSuccess = true;
            }

            @Override
            public void onError(Platform platform, int i, Throwable throwable) {
                LogUtils.d("platform=分享失败==" + "  " + throwable.toString() + "   i==" + i);
            }

            @Override
            public void onCancel(Platform platform, int i) {
                LogUtils.d("platform=分享取消=i=" + i);
            }
        });
        //启动分享
        oks.show(MobSDK.getContext());
    }


    private Boolean isVideoArticle(BaseSearchBean baseSearchBean) {
        return Constants.TYPE_ARTICLE.equals(StringUtil.setStrText(baseSearchBean.getContentType())) ||
                Constants.TYPE_ALTAS.equals(StringUtil.setStrText(baseSearchBean.getContentType())) ||
                Constants.TYPE_VIDEO.equals(StringUtil.setStrText(baseSearchBean.getContentType()));
    }

    public void setShareContent(BaseSearchBean baseSearchBean, ContentServiceBusiness business) {
        this.baseSearchBean = baseSearchBean;
        long publishTime;
        if (TextUtils.isEmpty(baseSearchBean.getCreateTimeStamp())) {
            publishTime = 0;
        } else {
            publishTime = Long.parseLong(baseSearchBean.getCreateTimeStamp());
        }

//        this.sensorsShareBean = SensorsUtils.getShareBean(baseSearchBean.getCreateTime(), publishTime, baseSearchBean.getId(), baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory());
//        sensorsShareBean.setAuthor_mediaId(baseSearchBean.getMediaId());
//        sensorsShareBean.setAuthor_type(baseSearchBean.getMediaType());
//        sensorsShareBean.setAuthor_pgcId(baseSearchBean.getPgcId());
//        sensorsShareBean.setAuthor_medianame(baseSearchBean.getMediaName());

        this.business = business;
        if (baseSearchBean != null) {
            if (baseSearchBean.isCollect != null && baseSearchBean.isCollect) {
                StringUtils.modifyTextViewDrawable(tv_collect, mContext.getResources().getDrawable(R.mipmap.icon_fx_shc_c), 1);
            } else {
                StringUtils.modifyTextViewDrawable(tv_collect, mContext.getResources().getDrawable(R.mipmap.icon_fx_shc), 1);
            }
            if (baseSearchBean.getUpSwitch() != null && baseSearchBean.getUpSwitch().equals("0")) {
                tv_like.setVisibility(View.GONE);
            } else {
                tv_like.setVisibility(View.VISIBLE);
                if (baseSearchBean.isUp != null && baseSearchBean.isUp) {
                    StringUtils.modifyTextViewDrawable(tv_like, mContext.getResources().getDrawable(R.mipmap.icon_fx_z_c), 1);
                } else {
                    StringUtils.modifyTextViewDrawable(tv_like, mContext.getResources().getDrawable(R.mipmap.icon_fx_z), 1);
                }
            }

        }
    }

    /**
     * 分享点击回调
     */
    public void setShareClickListener(ShareClickListener shareClickListener) {
        this.shareClickListener = shareClickListener;
    }

    public interface ShareClickListener {
        void shareClick(String shareWay);
    }

}
