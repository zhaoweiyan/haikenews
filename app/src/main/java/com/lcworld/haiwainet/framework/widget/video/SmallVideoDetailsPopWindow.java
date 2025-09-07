package com.lcworld.haiwainet.framework.widget.video;

import static android.view.View.GONE;
import static android.view.View.VISIBLE;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.BottomCommentView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.TextViewTouchListener;
import com.lcworld.haiwainet.framework.widget.mediainfoview.MediaInfoView;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.home.activity.VideoDetailsActivity;
import com.lcworld.haiwainet.ui.home.bean.NewsFlashBean;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.inteface.ISelectHuatiListner;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagAdapter;
import com.zhy.view.flowlayout.TagFlowLayout;

import org.jetbrains.annotations.NotNull;
import org.xml.sax.XMLReader;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import cn.qqtheme.framework.util.ScreenUtils;

public class SmallVideoDetailsPopWindow extends PopupWindow {
    private AppCompatActivity mContext;
    private View mView;

    @BindView(R.id.tv_detail)
    TextView tv_detail;
    @BindView(R.id.tv_title)
    TextView tvTitle;
    @BindView(R.id.tv_des)
    TextView tvDes;

    @BindView(R.id.tv_create_time)
    TextView tvCreateTime;
    @BindView(R.id.tv_yuanchuang)
    TextView tvYuanchuang;
    @BindView(R.id.tv_author)
    TextView tvAuthor;

    @BindView(R.id.lins_circle)
    LinearLayout linsCircle;
    @BindView(R.id.circle_cover)
    RoundAngleImageView circleCover;
    @BindView(R.id.circle_name)
    TextView circleName;
    @BindView(R.id.id_flowlayout)
    TagFlowLayout idFlowlayout;

    @BindView(R.id.media_view)
    MediaInfoView media_view;
    @BindView(R.id.rl_bottom)
    BottomCommentView rlBottom;
    @BindView(R.id.lins_root)
    LinearLayout linsRoot;

    @BindView(R.id.tv_source)
    TextView tvSource;
    private AttentionListener attentionListener;
    private ISelectHuatiListner iSelectHuatiListner;
    private ContentServiceBusiness business;
    private String originMediaName;
    private EditTextDialog mEditTextDialog;
    private List<NewsFlashBean> flashBeans;


    public SmallVideoDetailsPopWindow(AppCompatActivity context) {
        super(context);
        this.mContext = context;
        mView = LayoutInflater.from(context).inflate(R.layout.popup_small_video_details, null);
        ButterKnife.bind(this, mView);
        this.setAnimationStyle(R.style.PopupAnimation);
        this.setContentView(mView);
        this.setWidth(LayoutParams.MATCH_PARENT);
        this.setHeight((ScreenUtils.heightPixels(mContext)) - AppUtils.getStatusBarHeight(mContext) - AppUtils.getScreenWidth(mContext) * 9 / 16);
        this.setFocusable(true);
        ColorDrawable dw = new ColorDrawable(mContext.getResources().getColor(R.color.transparent));
        this.setBackgroundDrawable(dw);
        StringUtil.setTypeFaceBold(tvTitle, context);
        StringUtil.setTypeFaceBold(tv_detail, context);
        setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        initPopu();
        setOnDismissListener(new OnDismissListener() {
            @Override
            public void onDismiss() {
                setBackgroundAlpha(1.0f);
            }
        });
        mView.findViewById(R.id.iv_small_video_details_close).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });
//        setAnimationStyle(R.style.PopupAnimation);
    }

    private void initPopu() {
        mEditTextDialog = EditTextDialog.getEditTextDialogInstance()
                .initView(mContext, linsRoot, null, null, true).setMyOnClickListener(new EditTextDialog.MyOnClickListener() {
                    @Override
                    public void onClick(String text, boolean isHasChild, Object replyObject, Object replyCommentObject, int position) {
                        rlBottom.addComment(text, Constants.COMMENT_TYPE_NORMAL);
                    }
                });
    }

    private void setBackgroundAlpha(float backgroundAlpha) {
        WindowManager.LayoutParams lp = mContext.getWindow().getAttributes();
        lp.alpha = backgroundAlpha;
        mContext.getWindow().setAttributes(lp);
    }

    public void show(View view) {
        show(view, 0.6f);
    }

    public void show(View view, Float aplpa) {
        setBackgroundAlpha(aplpa);
        showAtLocation(view, Gravity.BOTTOM, 0, 0);
    }

    public void setData(BaseSearchBean baseSearchBean, int position) {
        if (baseSearchBean == null) {
            return;
        }
        rlBottom.initBottomComment(baseSearchBean, business, position, mEditTextDialog, null, this);
        tvTitle.setText(StringUtil.setStrText(baseSearchBean.getTitle()));
        String content = baseSearchBean.getSummary();

        if (TextUtils.isEmpty(content)) {
            tvDes.setVisibility(View.GONE);
        } else {
            content = content.replaceAll("\\n", "<br>");
            tvDes.setVisibility(VISIBLE);
            final int[] start = new int[1];
            final Tag[] myTag = new Tag[1];
            final Editable[] op = new Editable[1];
            SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + content + "</html>", null, new Html.TagHandler() {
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
                                        TransitIntent.intentPersonalActivity(false, t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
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
            tvDes.setText(spanned);
//            tvContent.setMovementMethod(LinkMovementMethod.getInstance());
            tvDes.setOnTouchListener(new TextViewTouchListener(spanned));
        }

        if ("0".equals(StringUtil.setStrText(baseSearchBean.getIsOriginal()))) {
            tvYuanchuang.setVisibility(VISIBLE);
            tvYuanchuang.setText("原创");
        } else {
            tvYuanchuang.setVisibility(GONE);
        }

        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(baseSearchBean.getReleaseTime())) {
            sb.append(DateUtil.getStandardDetailDate(baseSearchBean.getReleaseTime()));
        }
        String playCount = null;
        /**
         * 数值超出整型太多，出现不显示状况，可以理解（已和岳岳沟通）
         * 20250521 xu让去掉播放量
         */
//        long playCountI = 0L;
//        if (!TextUtils.isEmpty(baseSearchBean.getPlayCount())) {
//            playCountI = Long.parseLong(baseSearchBean.getPlayCount());
//            playCount = StringUtil.getPlayCount(playCountI, false);
//        }
//        if (playCountI >= 50) {  做了评论促活，所以全部显示  20250521 xu让去掉播放量
//        if (!TextUtils.isEmpty(playCount)) {
//            if (sb.length() > 0) {
//                sb.append(" · ");
//            }
//            sb.append(playCount);
//        }
//        }
        if (sb.length() > 0) {
            tvCreateTime.setText(sb.toString());
        }

        if (baseSearchBean.getOrigin() != null && baseSearchBean.getPgcId() != null) {
            originMediaName = StringUtil.setStrText(baseSearchBean.getOrigin().getMediaName());
        }
        if (baseSearchBean.getOrigin() != null && baseSearchBean.getPgcId() != null && !TextUtils.isEmpty(originMediaName)) {
            tvSource.setText(originMediaName);
            tvCreateTime.setVisibility(VISIBLE);
            media_view.setVisibility(GONE);
        } else {
            if (sb.length() > 0) {
                tvSource.setVisibility(VISIBLE);
                tvSource.setText(sb.toString());
            } else {
                tvSource.setVisibility(GONE);
            }
            tvCreateTime.setVisibility(GONE);
            media_view.setVisibility(VISIBLE);
        }


        /**
         * 20231026 更改责编来源为创建人、审核人
         */
        String executiveEditor = baseSearchBean.getExecutiveEditor();
        if (baseSearchBean.getProductCode() != null && baseSearchBean.getProductCode().size() > 0 && !"PRD008".equals(baseSearchBean.getProductCode().get(0))) {
            if (StringUtil.setStrText(baseSearchBean.getContentType()).equals(Constants.TYPE_SMALL_VIDEO)) {
                tvAuthor.setVisibility(GONE);
            } else {
                tvAuthor.setVisibility(VISIBLE);
            }

            if (StringUtil.isNullOrEmpty(executiveEditor)) {
                tvAuthor.setText("责任编辑:" + StringUtil.setStrText(baseSearchBean.getAuthor()));
            } else {
                tvAuthor.setText("责任编辑:" + executiveEditor);
            }
        } else {
            tvAuthor.setVisibility(GONE);
        }
        media_view.setMedia(baseSearchBean);
        media_view.setKeyWord("", position, "");


        media_view.setAttentionListner(new com.lcworld.haiwainet.ui.video.inteface.AttentionListener() {
            @Override
            public void attention(int position, String type) {
                attentionListener.attention(position, type);
            }
        });
        setTagWord(baseSearchBean);
        setCircle(baseSearchBean);
    }

    private void setTagWord(BaseSearchBean baseSearchBean) {
        List<String> wordList = baseSearchBean.getTag();
        if (wordList == null || wordList.size() == 0) {
            idFlowlayout.setVisibility(GONE);
        } else {
            idFlowlayout.setVisibility(GONE);
            idFlowlayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() {
                @Override
                public boolean onTagClick(View view, int position, FlowLayout parent) {
                    Bundle bundle = new Bundle();
                    bundle.putString("keyword", wordList.get(position));
                    TransitIntent.SearchActivity(bundle);
                    return false;
                }
            });
            idFlowlayout.setAdapter(new TagAdapter<String>(wordList) {
                @Override
                public View getView(FlowLayout parent, int position, String s) {
                    TextView tv = (TextView) LayoutInflater.from(mContext).inflate(R.layout.item_news_keyword,
                            idFlowlayout, false);
                    tv.setText(s);
                    return tv;
                }
            });
        }

    }

    private void setCircle(BaseSearchBean baseSearchBean) {
        if (baseSearchBean.getRelatedCircle() != null && baseSearchBean.getRelatedCircle().size() > 0 && baseSearchBean.getRelatedCircle().get(0) != null) {
            BaseSearchBean.RelatedCircleBean relatedCircleBean = baseSearchBean.getRelatedCircle().get(0);
            linsCircle.setVisibility(VISIBLE);
            GlideUtil.showHkImage(StringUtil.setStrText(relatedCircleBean.getCover()), circleCover);
            circleName.setText(StringUtil.setStrText(relatedCircleBean.getTitle()));
            linsCircle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (baseSearchBean != null && baseSearchBean.getRelatedCircle() != null && baseSearchBean.getRelatedCircle().size() > 0 && baseSearchBean.getRelatedCircle().get(0) != null) {

                        TransitIntent.intentCircleDetailActivtiy(StringUtil.setIntText(baseSearchBean.getRelatedCircle().get(0).getId()));
                    }
                }
            });
        } else {
            linsCircle.setVisibility(GONE);
        }
    }

    public void setAttentionListner(AttentionListener attentionListner) {
        this.attentionListener = attentionListner;
    }

    public void onSelectHuati(BaseSearchBean searchBean) {
        if (iSelectHuatiListner != null) iSelectHuatiListner.onSelectHuati(searchBean);
    }

    public void onSelectHuati(int position) {
        if (iSelectHuatiListner != null) iSelectHuatiListner.onSelectHuati(position);
    }

    @Override
    public void dismiss() {
        super.dismiss();
    }

    public void setBussniss(ContentServiceBusiness business) {
        this.business = business;
        media_view.setBusiness(business, null);

    }


    public void commentSuccess(BaseSearchBean baseSearchBean) {
        int commentCount = Integer.valueOf(StringUtil.setIntText(baseSearchBean.getCommentCount()));
        baseSearchBean.setCommentCount((++commentCount) + "");
        if (rlBottom != null) rlBottom.setCommentNum(baseSearchBean);
        if (iSelectHuatiListner != null) iSelectHuatiListner.onSelectHuati(baseSearchBean);
    }

    public void setOnSelectHuati(ISelectHuatiListner iSelectHuatiListner) {
        this.iSelectHuatiListner = iSelectHuatiListner;
    }
    public void  setFlashComment(List<NewsFlashBean> flashBeans) {
        rlBottom.setFlashComment(mContext,flashBeans);
    }
}
