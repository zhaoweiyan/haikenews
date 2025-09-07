package com.lcworld.haiwainet.ui.home.adapter;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.airbnb.lottie.LottieAnimationView;
import com.allure.lbanners.utils.ScreenUtils;
import com.lcworld.hai.HaiCircleMyLikeHolder;
import com.lcworld.haiwainet.ui.home.activity.VideoDetailActivity;
import com.lcworld.haiwainet.ui.home.holder.RecommendAdAliHolder;
import com.lcworld.haiwainet.ui.home.holder.SpecialVideoHolder;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.gaosiutil.UtilScreenCapture;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.circle.adapter.BaseAllCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.BaseCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.LikeCircleAdapter;
import com.lcworld.haiwainet.ui.home.activity.NewsPaperListActivity;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent;
import com.lcworld.haiwainet.ui.home.holder.AbroadHolder;
import com.lcworld.haiwainet.ui.home.holder.AtlasHolder;
import com.lcworld.haiwainet.ui.home.holder.BannerAndHotHolder;
import com.lcworld.haiwainet.ui.home.holder.BaseViewHolder;
import com.lcworld.haiwainet.ui.home.holder.CommonHolder;
import com.lcworld.haiwainet.ui.home.holder.ConsulSafetyReminderHolder;
import com.lcworld.haiwainet.ui.home.holder.ContentDetailsType;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.home.holder.DiscoverBannerHolder;
import com.lcworld.haiwainet.ui.home.holder.FirstTimeHomeHolder;
import com.lcworld.haiwainet.ui.home.holder.HistoryHolder;
import com.lcworld.haiwainet.ui.home.holder.HorRecommendHodler;
import com.lcworld.haiwainet.ui.home.holder.Img1Holder;
import com.lcworld.haiwainet.ui.home.holder.Img3Holder;
import com.lcworld.haiwainet.ui.home.holder.LiveVideoHolder;
import com.lcworld.haiwainet.ui.home.holder.RecommendAdHolder;
import com.lcworld.haiwainet.ui.home.holder.RecommendVideoTopHolder;
import com.lcworld.haiwainet.ui.home.holder.RelatedNewsHolder;
import com.lcworld.haiwainet.ui.home.holder.SearchHaiKeHaoHolder;
import com.lcworld.haiwainet.ui.home.holder.SearchTopicHolder;
import com.lcworld.haiwainet.ui.home.holder.SpecialImageNoHolder;
import com.lcworld.haiwainet.ui.home.holder.SpecialImg1Holder;
import com.lcworld.haiwainet.ui.home.holder.SpecialImgBigHolder;
import com.lcworld.haiwainet.ui.home.holder.SpecialImgMultipleHolder;
import com.lcworld.haiwainet.ui.home.holder.StudyAbroadBannerHolder;
import com.lcworld.haiwainet.ui.home.holder.StudyAbroadMoocsHolder;
import com.lcworld.haiwainet.ui.home.holder.StudyAbroadPlateHolder;
import com.lcworld.haiwainet.ui.home.holder.UgcCommonHolder;
import com.lcworld.haiwainet.ui.home.holder.VideoHolder;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.greenrobot.eventbus.EventBus;

import java.util.List;
import java.util.ListIterator;

import mvp.cn.common.MvpView;

/**
 * 所有列表adapter的基类，每增加一种类型，在这个类中添加，具体的数据填充交给holder
 */

public abstract class BaseViewAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    public Context context;
    private long currentPositionWhenPlaying;
    private String searchText = "";
    private String channelId;
    private ContentServiceBusiness business;
    private boolean showTopAndBottom;
    private boolean showVideoBottom;
    private boolean relateBottom = false;
    private Boolean boldOrThin;
    private boolean commentWhere;
    private onCheckedListener onCheckedListener;
    private boolean isShowCheckBox;
    private boolean isShowAttentionButton = true;
    private boolean isPersonal;
    private int playCompletionTimes;
    private String searchType;
    private onSearchHaikeListener onSearchHaikeListener;


    public BaseViewAdapter(Context context, String channelId, MvpView mvpView) {
        this.context = context;
        this.channelId = channelId;
        if (business == null) {
            business = new ContentServiceBusiness(context, mvpView);
        }
    }

    public int getPlayCompletionTimes() {
        return playCompletionTimes;
    }

    public void setPlayCompletionTimes(int playCompletionTimes) {
        this.playCompletionTimes = playCompletionTimes;
    }

    public ContentServiceBusiness getBusiness() {
        return business;
    }

    public void setCurrentPositionWhenPlaying(long currentPositionWhenPlaying) {
        this.currentPositionWhenPlaying = currentPositionWhenPlaying;
    }


    /**
     * 是否显示关注按钮，默认为显示
     *
     * @return
     */
    public boolean isShowAttentionButton() {
        return isShowAttentionButton;
    }

    public void setShowAttentionButton(boolean showAttentionButton) {
        isShowAttentionButton = showAttentionButton;
    }

    /**
     * 显示顶部和底部
     *
     * @param showTopAndBottom
     */
    public void showTopAndBottom(boolean showTopAndBottom, boolean isPersonal) {
        this.showTopAndBottom = showTopAndBottom;
        this.isPersonal = isPersonal;
    }

    public void setSearchType(String searchType) {
        this.searchType = searchType;
    }

    /**
     * 设置评论按钮点击时去哪，true：进新鲜事详情页 false：弹出评论窗口
     *
     * @param commentWhere
     */
    public void setCommentWhere(boolean commentWhere) {
        this.commentWhere = commentWhere;
    }

    public boolean isCommentWhere() {
        return commentWhere;
    }

    public boolean getShowTopAndBottom() {
        return showTopAndBottom;
    }

    public boolean getIsPersonal() {
        return isPersonal;
    }

    public boolean isShowCheckBox() {
        return isShowCheckBox;
    }

    /**
     * 设置是否显示选择按钮
     *
     * @param showCheckBox
     */
    public void setShowCheckBox(boolean showCheckBox) {
        isShowCheckBox = showCheckBox;
    }

    /**
     * 分割线只显示粗线或细线
     *
     * @param boldOrThin null:根据类型自动设置 true：粗 false：细
     */
    public void showOnlyBoldOrThinDivide(Boolean boldOrThin) {
        this.boldOrThin = boldOrThin;
    }

    /**
     * 显示视频模块独立样式的底部
     *
     * @param showVideoBottom
     */
    public void showVideoBottom(boolean showVideoBottom) {
        this.showVideoBottom = showVideoBottom;
    }

    public boolean getVideoBottom() {
        return showVideoBottom;
    }


    @Override
    public int getItemCount() {
        return getCount();
    }

    /**
     * 数量
     *
     * @return
     */
    protected abstract int getCount();

    @Override
    public int getItemViewType(int position) {
        return getItemType(position);
    }

    /**
     * 条目类型
     *
     * @param position
     * @return
     */
    protected abstract int getItemType(int position);

//    private NewsStoryViewModel viewModel;
//   public void setModel(NewsStoryViewModel newsStoryViewModel){
//        this.viewModel=newsStoryViewModel;
//    }

    @NonNull
    @Override
    public BaseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        BaseViewHolder bvh;
        /**
         * 20221021  首页推荐和其他地方都没有显示直播的需求，所以这里只在直播的adapter使用
         * 等待推荐页有直播的新需求再放开
         */
        if (viewType == ContentType.LIVE && this instanceof LiveAdapter) {
            return new LiveVideoHolder(LayoutInflater.from(context).inflate(R.layout.item_home_news_live, parent, false), context, this);
        }
        switch (viewType) {
            case ContentType.IMG1:
                bvh = new Img1Holder(LayoutInflater.from(context).inflate(R.layout.item_home_news_image1_text, parent, false), context, this);
                break;
            case ContentType.SPECIAL_IMG_SMALL:
                bvh = new SpecialImg1Holder(LayoutInflater.from(context).inflate(R.layout.item_home_news_image1_text, parent, false), context, this);
                break;
            case ContentType.SPECIAL_IMG_NO:
                bvh = new SpecialImageNoHolder(LayoutInflater.from(context).inflate(R.layout.item_home_news_image_no, parent, false), context, this);
                break;
            case ContentType.IMG3:
                bvh = new Img3Holder(LayoutInflater.from(context).inflate(R.layout.item_home_news_image3_text, parent, false), context, this);
                break;
            case ContentType.VIDEO:
                if (this instanceof SearchNewsInfoAdapter) {
                    bvh = new Img1Holder(LayoutInflater.from(context).inflate(R.layout.item_home_news_image1_text, parent, false), context, this);
                } else {
                    /**
                     * 20240723  让所有的视频页面都放左下角
                     */
//                    if (this instanceof RecommendVideoAdapter) {
                    bvh = new VideoHolder(LayoutInflater.from(context).inflate(R.layout.item_list_video, parent, false), context, this);
//                    } else {
//                        bvh = new VideoHolder(LayoutInflater.from(context).inflate(R.layout.item_home_news_video, parent, false), context, this);
//                    }
                }
                break;
            /**
             * 20221021  首页推荐和其他地方都没有显示直播的需求，所以这里只在直播的adapter使用
             * 等待推荐页有直播的新需求再放开
             */
//            case ContentType.LIVE:
//                    bvh = new LiveVideoHolder(LayoutInflater.from(context).inflate(R.layout.item_home_news_live, parent, false), context, this);
//                break;

            case ContentType.ATLAS:
                bvh = new AtlasHolder(LayoutInflater.from(context).inflate(R.layout.item_home_news_atlas, parent, false), context, this);
                break;
            case ContentType.BANNER_AND_HOT:
            case ContentType.BANNER_LIVE:
                bvh = new BannerAndHotHolder(LayoutInflater.from(context).inflate(R.layout.fra_home_recommend_header, parent, false), context);
                break;
            case ContentType.UGC:
            case ContentType.SMALL_VIDEO:
//            case ContentType.POPULAR_CIRCLE_UGC:
//                if (this instanceof RecommendVideoAdapter) {
                bvh = new UgcCommonHolder(LayoutInflater.from(context).inflate(R.layout.item_mine_dynamic_new_card, parent, false), context, this, business, channelId);
//                } else {
//                    bvh = new UgcCommonHolder(LayoutInflater.from(context).inflate(R.layout.item_mine_dynamic_new, parent, false), context, this, business, channelId);
//                }
                break;
            case ContentType.HISTORY:
                bvh = new HistoryHolder(LayoutInflater.from(context).inflate(R.layout.item_refresh, parent, false), context, this);
                break;
            case ContentType.BANNER_AND_TOPIC:
                bvh = new AbroadHolder(LayoutInflater.from(context).inflate(R.layout.item_haike_media_abroad, parent, false), context);
                break;
            case ContentType.SPECIAL_IMG_BIG:
                bvh = new SpecialImgBigHolder(LayoutInflater.from(context).inflate(R.layout.item_special_image_big, parent, false), context, this);
                break;

////            case ContentType.SPECIAL_IMG_SIGNAL:
//                bvh = new SpecialImgSignalHolder(LayoutInflater.from(context).inflate(R.layout.item_special_image_big, parent, false), context, this);
////                break;
            case ContentType.RECOMMEND_VIDEO_TOP:
                bvh = new RecommendVideoTopHolder(LayoutInflater.from(context).inflate(R.layout.item_recommend_top, parent, false), context, this);
                break;
            case ContentType.SPECIAL_IMG_MULTIPLE:
                bvh = new SpecialImgMultipleHolder(LayoutInflater.from(context).inflate(R.layout.item_special_image_multiple, parent, false), context, this);
                break;
            case ContentType.HOR_CARD:
                bvh = new HorRecommendHodler(LayoutInflater.from(context).inflate(R.layout.item_recommend_multiple, parent, false), context, this);
                break;
            case ContentType.FIRST_TIME:
                bvh = new FirstTimeHomeHolder(LayoutInflater.from(context).inflate(R.layout.item_home_first_time, parent, false), context);
                break;
            case ContentType.STUDY_ABROAD_BANNER:
                bvh = new StudyAbroadBannerHolder(LayoutInflater.from(context).inflate(R.layout.item_study_abroad_banner, parent, false), context);
                break;
            case ContentType.STUDY_ABROAD_PLATE:
                bvh = new StudyAbroadPlateHolder(LayoutInflater.from(context).inflate(R.layout.item_study_abroad_plate, parent, false), context);
                break;
            case ContentType.SAFETY_REMINDER_LIST:
                bvh = new ConsulSafetyReminderHolder(LayoutInflater.from(context).inflate(R.layout.fra_consul_safety_reminder_list, parent, false), context);
                break;
            case ContentType.STUDY_ABROAD_MOOCS:
                bvh = new StudyAbroadMoocsHolder(LayoutInflater.from(context).inflate(R.layout.item_study_abroad_moocs, parent, false), context, business);
                break;
            case ContentType.DISCOVER_BANNER:
                bvh = new DiscoverBannerHolder(LayoutInflater.from(context).inflate(R.layout.fra_discover_header, parent, false), context);
                break;
//            case ContentType.POPULAR_CIRCLE:
//                bvh = new DiscoverPopularCircleHolder(LayoutInflater.from(context).inflate(R.layout.item_popular_circle, parent, false), context);
//                break;
            case ContentType.RECOMMEND_RELATED_NEWS:
                bvh = new RelatedNewsHolder(LayoutInflater.from(context).inflate(R.layout.item_details_related_news, parent, false), context);
                break;
            case ContentType.SEARCH_TOPIC:
                bvh = new SearchTopicHolder(LayoutInflater.from(context).inflate(R.layout.item_huati, parent, false), context, this);
                break;
            case ContentType.SEARCH_HAIKEHAO:
                bvh = new SearchHaiKeHaoHolder(LayoutInflater.from(context).inflate(R.layout.item_search_haikehao, parent, false), context, this);
                break;
            case ContentType.RECOMMEND_AD:
                bvh = new RecommendAdHolder(LayoutInflater.from(context).inflate(R.layout.item_home_recommend_ad, parent, false), context, this);
                break;
            case ContentType.RECOMMEND_AD_ALI:
                bvh = new RecommendAdAliHolder(LayoutInflater.from(context).inflate(R.layout.item_home_ad_ali, parent, false), context, this);
                break;
            case ContentType.HAICIRCLE_MYLIKE:
                bvh = new HaiCircleMyLikeHolder(LayoutInflater.from(context).inflate(R.layout.item_haicircle_mylike, parent, false), context, this);
                break;
            case ContentType.SPEICAL_VIDEO:
                bvh = new SpecialVideoHolder(LayoutInflater.from(context).inflate(R.layout.item_special_video, parent, false), context, this);
                break;
            default:
                bvh = new CommonHolder(LayoutInflater.from(context).inflate(R.layout.item_home_news_text, parent, false), context, this);
                break;
        }
        return bvh;
    }

    /**
     * notifyItemChanged(int position, @Nullable Object payload)
     * <p>
     * adapter的刷新方法里，有个payload，可以帮助只刷新当前数据
     */
    @Override
    public void onBindViewHolder(@NonNull BaseViewHolder viewHolder, int position, @NonNull List<Object> payloads) {
        super.onBindViewHolder(viewHolder, position, payloads);
        if (payloads.isEmpty()) {
            super.onBindViewHolder(viewHolder, position, payloads);
        } else {
            viewHolder.setData(payloads);
        }
    }


    @Override
    public void onBindViewHolder(@NonNull BaseViewHolder holder, int position) {
        bindData(holder, position);
    }

    /**
     * 绑定数据
     *
     * @param holder
     * @param position
     */
    protected void bindData(BaseViewHolder holder, int position) {
        holder.setData(getData(position), position);
    }

    /**
     * 获取包装数据
     *
     * @param position
     * @return
     */
    protected abstract WrapContent getData(int position);

    /**
     * 设置来源和时间
     * 银铃--王勇--付轩-威岩
     *
     * @param tvOrigin
     */
    public void setOrigin(TextView tvNear, TextView tvJust, TextView tvOrigin, BaseSearchBean newsInfoBean) {
        if (tvOrigin.getVisibility() != View.VISIBLE) {
            tvOrigin.setVisibility(View.VISIBLE);
        }
        BaseSearchBean.Origin origin = newsInfoBean.getOrigin();
        String originName = "";
        if (origin != null) {
            originName = StringUtil.setStrText(origin.getMediaName());
        } else {
            originName = StringUtil.setStrText(newsInfoBean.getMediaName());
        }

        if (tvNear.getVisibility() == View.VISIBLE && tvJust.getVisibility() == View.VISIBLE) {
            tvOrigin.setText("·" + originName + "·");
        } else if (tvNear.getVisibility() == View.VISIBLE && tvJust.getVisibility() == View.GONE) {
            tvOrigin.setText("·" + originName);
        } else if (tvNear.getVisibility() == View.GONE && tvJust.getVisibility() == View.VISIBLE) {
            tvOrigin.setText(originName + "·");
        } else {
            tvOrigin.setText(originName);
        }
    }

    /**
     * 设置专题
     *
     * @param specialName
     * @param newsInfoBean
     * @param position
     */
    public void setSpecialStyle(TextView specialName,
                                final BaseSearchBean newsInfoBean, final int position, Boolean isBig) {
        StringUtil.setTypeFaceBold(specialName, context);
        if (newsInfoBean.isSpecial()) {
            if (specialName.getVisibility() != View.VISIBLE) {
                specialName.setVisibility(View.VISIBLE);
            }
            if (this instanceof RecommendAdapter && isBig) {
                specialName.setVisibility(View.GONE);//临时方案
            } else {
                SpannableString spannableString = new SpannableString(" 专题     " + newsInfoBean.getTitle());
                BackgroundSpan backgroundSpan = new BackgroundSpan();
                StyleSpan styleSpan1 = new StyleSpan(Typeface.NORMAL);
                RelativeSizeSpan textSize = new RelativeSizeSpan(0.7f);
                spannableString.setSpan(backgroundSpan, 0, 3, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                spannableString.setSpan(textSize, 0, 3, Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                spannableString.setSpan(styleSpan1, 4, spannableString.length(), Spanned.SPAN_INCLUSIVE_EXCLUSIVE);
                specialName.setText(spannableString);
                if (specialName.getVisibility() != View.VISIBLE) {
                    specialName.setVisibility(View.VISIBLE);
                }
            }

        } else {
            if (specialName.getVisibility() != View.GONE) {
                specialName.setVisibility(View.GONE);
            }
        }
    }

    /**
     * 设置媒体号
     *
     * @param newsInfoBean
     * @param position
     */
    public void setMedia(BaseSearchBean newsInfoBean, int position) {

    }

    /**
     * 进入详情页
     */
    public void intoDetailPage(BaseSearchBean newsInfoBean, TextView tvTitle, int position) {
        if (newsInfoBean == null) {
            ToastUtil.showShort("内容为空");
            return;
        }
        /**
         *   是作者但是每个返回状也会return，属于后端错误
         */
        if (StringUtil.isUser(newsInfoBean)) {
            String auditStatus = StringUtil.setStrText(newsInfoBean.getAuditStatus());
            String isMod = newsInfoBean.getIsMod() == null ? "0" : newsInfoBean.getIsMod();
            if (StringUtil.isNotNull(auditStatus) && auditStatus.equals(Constants.AuditStatus_NOPASS) && "0".equals(isMod)) {
                ToastUtil.showShort("该内容未审核通过，不支持浏览");
                return;
            } else if (StringUtil.isNotNull(auditStatus) && auditStatus.equals(Constants.AuditStatus_WAIT) && "0".equals(isMod)) {
                ToastUtil.showShort("该内容待审核，不支持浏览");
                return;
            }
        }

        newsInfoBean.setWatch(true);
        if (tvTitle != null) {
            tvTitle.setTextColor(context.getResources().getColor(R.color.text_color_v1));
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", newsInfoBean.getId());
        bundle.putString("mediaId", newsInfoBean.getMediaId());
        bundle.putString("pgcId", newsInfoBean.getPgcId());
        bundle.putString("mediaType", newsInfoBean.getMediaType());
        switch (newsInfoBean.getContentDetailsType()) {
            case ContentDetailsType.NEWS:
//                SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);
                TransitIntent.intentNewsDetailsActivity(bundle);
//                Intent intent = new Intent();
//                bundle.putString("outLinkUrl","http://hhds.haiwainet.cn/activity202401/login.html?v="+new Random().nextInt(1000));
//                bundle.putString("title", "测试");
//                bundle.putString("describe", "测试");
//                intent.setClass(context, WebViewActivity.class);
//                intent.putExtras(bundle);
//                context.startActivity(intent);
                break;
            case ContentDetailsType.ATLAS://图集
//                SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);

                TransitIntent.intentAlias(bundle);
                break;
            case ContentDetailsType.OUT_LINK://外链
                if (newsInfoBean.getOutlink() == null) {
                    ToastUtil.showShort("跳转链接为空");
                    return;
                }
                String outLink = newsInfoBean.getOutlink();
                /**
                 * outLink = "https://com.haiwainet.haikelink?contentType=CT021&paperName=rmrbhwb&date=20230302&pageNum=3";
                 */
                int index = outLink.indexOf("?");
                String preUrl = null;
                if (index > 0) {
                    preUrl = outLink.substring(0, index);
                }
                if (preUrl != null && preUrl.equals("https://com.haiwainet.haikelink")) {
                    intentPaper(outLink);
                } else {
//                    SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);
                    bundle.putString("outLinkUrl", outLink);
                    bundle.putString("title", StringUtil.setStrText(newsInfoBean.getTitle()));
                    bundle.putString("describe", StringUtil.setStrText(newsInfoBean.getSummary()));
                    bundle.putString("icon", StringUtil.setStrText((newsInfoBean.getCover() != null && newsInfoBean.getCover().size() > 0) ? newsInfoBean.getCover().get(0) : ""));
                    SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(newsInfoBean);
                    TransitIntent.intentH5Activity(bundle);
                }

                break;
            case ContentDetailsType.VIDEO://视频
//                SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);
                bundle.putLong("videoPlayPosition", currentPositionWhenPlaying);
                TransitIntent.intentVideoDetailActivity(newsInfoBean.getId(), newsInfoBean.getContentType());
                break;
            case ContentDetailsType.LIVE://直播
//                SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);
                bundle.putString("contentCode", newsInfoBean.getId());
                bundle.putString("contentType", newsInfoBean.getContentType());
                TransitIntent.intentLiveDetailsActivity(bundle);
                break;
            case ContentDetailsType.SPECIAL://专题
//                SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);
                intoSpecial(newsInfoBean);
                break;
            default:
//                SensorsUtils.searchResultClick(searchText, position, newsInfoBean.getId(), newsInfoBean.getTitle(), searchType);
                TransitIntent.intentNewsDetailsActivity(bundle);
                break;
        }
        contentClickEvent(position, channelId);
    }

    private void intentPaper(String outLink) {
        /**
         *    https://com.haiwainet.haikelink?contentType=CT021&paperName=rmrbhwb&date=20230304&pageNum=3
         */
        Uri uri = Uri.parse(outLink);
        String contentType = uri.getQueryParameter("contentType");
        ;
        String paperName = uri.getQueryParameter("paperName");
        String date = uri.getQueryParameter("date");
        String pageNum = uri.getQueryParameter("pageNum");
        LogUtils.d("pagenum home==" + date + " " + date + " " + pageNum);

        Bitmap bitmap = null;
        if (context instanceof Activity) {
            bitmap = ImageUtils.setFilterBlur(UtilScreenCapture.getDrawing((Activity) context));
        }
        Intent intent = new Intent(context, NewsPaperListActivity.class);
        intent.putExtra("isHw", "rmrbhwb".equals(StringUtil.setStrText(paperName)) ? true : false);
        intent.putExtra("date", date);
        intent.putExtra("pageNum", pageNum);
        context.startActivity(intent);
        EventBus.getDefault().postSticky(new MessageEvent(MessageEvent.Bitmap_SUCC, bitmap));
    }

    /**
     * 进入专题
     *
     * @param newsInfoBean
     */
    public void intoSpecial(BaseSearchBean newsInfoBean) {
        if (StringUtil.isNotNull(newsInfoBean.getIsH5()) && "1".equals(newsInfoBean.getIsH5())) {
            Bundle bundle = new Bundle();
            bundle.putString("outLinkUrl", StringUtil.setStrText(newsInfoBean.getShareUrl()));
            bundle.putString("title", StringUtil.setStrText(newsInfoBean.getTitle()));
            bundle.putString("describe", StringUtil.setStrText(newsInfoBean.getSummary()));
            if (newsInfoBean.getCover() != null && newsInfoBean.getCover().size() > 0) {
                bundle.putString("icon", StringUtil.setStrText(newsInfoBean.getCover().get(0)));
            }
            TransitIntent.intentH5SpecialActivity(bundle);
        } else {
            UserData.putMyHistory(newsInfoBean);
            Bundle bundle = new Bundle();
            bundle.putString("specialId", newsInfoBean.getId());
            TransitIntent.intentSpecial(bundle);
        }
    }

    public void intoTopic(BaseSearchBean newsInfoBean) {
        Bundle bundle = new Bundle();
        bundle.putString("topicId", newsInfoBean.getId());
        TransitIntent.intentHuatiDetailActivity(bundle);
    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    public String getSearchText() {
        return searchText;
    }

    public void setSearchTextLight(TextView tvTitle, String title) {
        if (TextUtils.isEmpty(searchText)) {
            tvTitle.setText(title);
        } else {
            tvTitle.setText(StringUtil.setTextColor(title, "#1E87FF", searchText));
        }
    }

    /**
     * 新闻内容点击埋点
     *
     * @param position
     */
    protected void contentClickEvent(int position, String channelId) {
        BaseSearchBean sensorData = (BaseSearchBean) getData(position);
//        SensorContentClickEvent.getInstance().otherChannelEvent(sensorData);
    }

    public void setShowOriginType(int i) {

    }

    /**
     * 设置分割线
     */
    public void setDivide(int position, View thinLine, View boldLine, View view, BaseViewHolder holder) {
        //为了banner阴影留位置---20220803放开位置，轮播图重新UI，不再有阴影
//        if (view != null && this instanceof RecommendAdapter && !(this instanceof RecommendVideoAdapter)) {
//            if (position == 2) {
//                ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
//                if (holder instanceof AtlasHolder || holder instanceof Img1Holder) {
//                    lp.topMargin = -DensityUtils.dip2px(context, 12);
//                } else if (holder instanceof CommonHolder || holder instanceof Img3Holder) {
//                    lp.topMargin = -DensityUtils.dip2px(context, 8);
//                } else if (holder instanceof VideoHolder || holder instanceof UgcCommonHolder) {
//                    lp.topMargin = -DensityUtils.dip2px(context, 11);
//                } else if (holder instanceof SpecialImgBigHolder || holder instanceof SpecialImg1Holder || holder instanceof SpecialImgMultipleHolder) {
//                    lp.topMargin = -DensityUtils.dip2px(context, 15);
//                }
//                view.setLayoutParams(lp);
//            } else {
//                ViewGroup.MarginLayoutParams lp = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
//                if (lp.topMargin < 0) {
//                    lp.topMargin = 0;
//                    view.setLayoutParams(lp);
//                }
//            }
//        }
        if (thinLine == null || boldLine == null) {
            return;
        }
        if (position == 0) {
            if (thinLine.getVisibility() != View.GONE) {
                thinLine.setVisibility(View.GONE);
            }
            if (boldLine.getVisibility() != View.GONE) {
                boldLine.setVisibility(View.GONE);
            }
            return;
        }
        if (this instanceof RecommendAdapter && position == 1) {
            if (thinLine.getVisibility() != View.GONE) {
                thinLine.setVisibility(View.GONE);
            }
            if (boldLine.getVisibility() != View.GONE) {
                boldLine.setVisibility(View.GONE);
            }
            return;
        }
        if (this instanceof RecommendAdapter && position == 2) {
            if (thinLine.getVisibility() != View.GONE) {
                thinLine.setVisibility(View.GONE);
            }
            if (boldLine.getVisibility() != View.GONE) {
                boldLine.setVisibility(View.GONE);
            }
            return;
        }
        if (this instanceof RecommendVideoAdapter) {
            if (position == 3) {
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
            } else if (position > 3) {
                if (thinLine.getVisibility() != View.VISIBLE) {
                    thinLine.setVisibility(View.VISIBLE);
                }
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
            }

            return;
        }
        if (this instanceof LikeCircleAdapter) {
            if (position == 1) {
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
                if (boldLine.getVisibility() != View.VISIBLE) {
                    WrapContent wrapContent = getData(0);
                    if (wrapContent instanceof BaseSearchBean && ((BaseSearchBean) wrapContent).getTopCircleCardBean() != null
                            && ((BaseSearchBean) wrapContent).getTopCircleCardBean().getLikeCircle() != null) {
                        boldLine.setVisibility(View.VISIBLE);
                        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) boldLine.getLayoutParams();
                        params.topMargin = ScreenUtils.dip2px(context, 16);
                        boldLine.setLayoutParams(params);
                    } else {
                        boldLine.setVisibility(View.GONE);
                    }
                }
            } else if (position > 1) {
                if (thinLine.getVisibility() != View.VISIBLE) {
                    thinLine.setVisibility(View.VISIBLE);
                }
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
            }

            return;
        }
        if (this instanceof BaseAllCircleAdapter || this instanceof BaseCircleAdapter) {
            if (thinLine.getVisibility() != View.GONE) {
                thinLine.setVisibility(View.GONE);
            }

            if (position == 0) {
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
            } else if (position > 0) {
                if (boldLine.getVisibility() != View.VISIBLE) {
                    boldLine.setVisibility(View.VISIBLE);
                }
            }

            return;
        }
        /**
         * //这个只在只显示粗线的时候用过，所以，细线时不做是新鲜事就粗线分割的处理了--威岩
         * 20220906  慧姐让把粗线去掉
         */
        if (boldOrThin != null) {
            if (boldOrThin) {
                if (boldLine.getVisibility() != View.VISIBLE) {
                    boldLine.setVisibility(View.GONE);
                }
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
            } else {
                if (thinLine.getVisibility() != View.VISIBLE) {
                    thinLine.setVisibility(View.VISIBLE);
                }
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
            }
        } else {
            boolean isSame = false;
            WrapContent data1 = getData(position);
            WrapContent data2 = getData(position - 1);
            if (data2 instanceof BaseSearchBean && ((BaseSearchBean) data2).getDivideType() == ContentType.HISTORY) {   //ContentType.HISTORY  好像是没有这个类型了
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
                return;
            } else if (data1 instanceof BaseSearchBean && ((BaseSearchBean) data1).getDivideType() == ContentType.UGC) {
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
                if (boldLine.getVisibility() != View.VISIBLE) {
                    boldLine.setVisibility(View.GONE);
                }
                return;
            } else if (data2 instanceof BaseSearchBean && ((BaseSearchBean) data2).getDivideType() == ContentType.UGC) {
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
                if (boldLine.getVisibility() != View.VISIBLE) {
                    boldLine.setVisibility(View.GONE);
                }
                return;
            }

            if (data1 instanceof BaseSearchBean && data2 instanceof BaseSearchBean && ((BaseSearchBean) data1).getDivideType() == ((BaseSearchBean) data2).getDivideType()) {
                isSame = true;
            }
            if (!isSame) {
                if (boldLine.getVisibility() != View.VISIBLE) {
                    boldLine.setVisibility(View.GONE);
                }
                if (thinLine.getVisibility() != View.GONE) {
                    thinLine.setVisibility(View.GONE);
                }
            } else {
                if (boldLine.getVisibility() != View.GONE) {
                    boldLine.setVisibility(View.GONE);
                }
                if (thinLine.getVisibility() != View.VISIBLE) {
                    thinLine.setVisibility(View.VISIBLE);
                }
            }
        }
    }

    /**
     * 设置显示图片数量
     */
    public void setImgCount(TextView tvImgCount, BaseSearchBean newsInfo) {
        if (newsInfo != null && newsInfo.getContentDetailsType() == ContentType.ATLAS) {
            if (tvImgCount.getVisibility() != View.VISIBLE) {
                tvImgCount.setVisibility(View.VISIBLE);
            }
            if (newsInfo.getImgList() != null && newsInfo.getImgList().size() > 0) {
                tvImgCount.setText("共" + newsInfo.getImgList().size() + "张");
            } else {
                tvImgCount.setText("共0张");
            }
        } else {
            if (tvImgCount.getVisibility() != View.GONE) {
                tvImgCount.setVisibility(View.GONE);
            }
        }
    }

    /**
     * 删除条目，由子类重写实现
     *
     * @param position
     */
    public void remove(int position) {
        if (getWrapContent() != null && getWrapContent().size() > position) {
            getWrapContent().remove(position);
            notifyItemRemoved(position);
            notifyItemRangeRemoved(position, getWrapContent().size() - position);
        }
    }

    public void notify(int position) {
        if (getWrapContent() != null && getWrapContent().size() > position) {
            List<? extends WrapContent> wrapContent = getWrapContent();
            WrapContent wrapContent1 = wrapContent.get(position);
            if (wrapContent1 instanceof BaseSearchBean) {
                BaseSearchBean baseSearchBeanPosition = (BaseSearchBean) wrapContent1;
                String followType = StringUtil.setStrText(baseSearchBeanPosition.getFollowType());
                ListIterator iterator = wrapContent.listIterator();
                while (iterator.hasNext()) {
                    /**
                     * 确保在next()方法前调用nextIndex
                     */
//                    int index = iterator.nextIndex();
                    Object obj = iterator.next();
                    if (obj instanceof BaseSearchBean) {
                        BaseSearchBean baseSearchIndex = (BaseSearchBean) obj;
                        if (StringUtil.isSame(baseSearchIndex, baseSearchBeanPosition)) {
                            baseSearchIndex.setFollowType(followType);
                            iterator.set(baseSearchIndex);
                        }

                    }
                }
                notifyDataSetChanged();
            }

        }
    }

    public void setBigLikeAnimation(View rootView) {
        LottieAnimationView ivBigLike = rootView.findViewById(R.id.iv_big_like);
        int ivBigLikeMaxHeight = ScreenUtil.dip2px(context, 136);
        int rootViewHeight = rootView.getHeight();
        if (ivBigLike == null) {
            LinearLayout.LayoutParams layoutParams;
            if (rootViewHeight >= ivBigLikeMaxHeight) {
                layoutParams = new LinearLayout.LayoutParams(ivBigLikeMaxHeight, ivBigLikeMaxHeight);
                layoutParams.topMargin = -(rootViewHeight + ivBigLikeMaxHeight) / 2;
            } else {
                layoutParams = new LinearLayout.LayoutParams(rootViewHeight, rootViewHeight);
                layoutParams.topMargin = -rootViewHeight;
            }
            ivBigLike = new LottieAnimationView(context);
            ivBigLike.setId(R.id.iv_big_like);
            ivBigLike.setAnimation("double_like.json");
            ivBigLike.setImageAssetsFolder("images");
            if (rootView instanceof LinearLayout) {
                ((LinearLayout) rootView).addView(ivBigLike, layoutParams);
            } else {
                return;
            }
        } else {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ivBigLike.getLayoutParams();
            if (rootViewHeight >= ivBigLikeMaxHeight) {
                layoutParams.width = ivBigLikeMaxHeight;
                layoutParams.height = ivBigLikeMaxHeight;
                layoutParams.topMargin = -(rootViewHeight + ivBigLikeMaxHeight) / 2;
            } else {
                layoutParams.width = rootViewHeight;
                layoutParams.height = rootViewHeight;
                layoutParams.topMargin = -rootViewHeight;
            }
            ivBigLike.setLayoutParams(layoutParams);
        }
        LottieAnimationView finalIvBigLike = ivBigLike;
        ivBigLike.addAnimatorListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationCancel(Animator animation) {
                finalIvBigLike.setVisibility(View.GONE);
            }

        });
        if (ivBigLike.getVisibility() != View.VISIBLE) {
            ivBigLike.setVisibility(View.VISIBLE);
        }
        ivBigLike.playAnimation();
    }

    protected abstract List<? extends WrapContent> getWrapContent();

    public void setVideoLenght(LinearLayout linsPlayLenght, TextView tvPlayLenght, BaseSearchBean newsInfo) {
        if (newsInfo != null && newsInfo.getContentDetailsType() == ContentType.VIDEO) {
            if (newsInfo.getVideo() != null && newsInfo.getVideo().get(0) != null) {
                if (linsPlayLenght.getVisibility() != View.VISIBLE) {
                    linsPlayLenght.setVisibility(View.VISIBLE);
                }
                tvPlayLenght.setText(StringUtil.getPlayTimeLength(newsInfo.getVideo().get(0).getLength()));
            }
        } else {
            if (linsPlayLenght.getVisibility() != View.GONE) {
                linsPlayLenght.setVisibility(View.GONE);
            }
        }
    }

    public void showRelateBottom(boolean relateBottom) {
        this.relateBottom = relateBottom;
    }


    public Boolean getRelateBottom() {
        return relateBottom;
    }

    public BaseViewAdapter.onCheckedListener getOnCheckedListener() {
        return onCheckedListener;
    }

    public void setOnCheckedListener(BaseViewAdapter.onCheckedListener onCheckedListener) {
        this.onCheckedListener = onCheckedListener;
    }

    public BaseViewAdapter.onSearchHaikeListener getOnSearchHaikeListener() {
        return onSearchHaikeListener;
    }

    public void setonSearchHaikeListener(BaseViewAdapter.onSearchHaikeListener onSearchHaikeListener) {
        this.onSearchHaikeListener = onSearchHaikeListener;
    }

    public interface onCheckedListener {
        void onChecked(boolean isCheck, int position);
    }

    public interface onSearchHaikeListener {
        void onSearchHaike();
    }


}
