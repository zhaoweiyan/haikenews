package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.graphics.Color;
import android.location.Location;
import android.os.Bundle;
import android.text.Editable;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ThemeConfig;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.ui.home.bean.Tag;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.holder.ContentType;
import com.lcworld.haiwainet.ui.home.holder.RelationRefreshHolder;
import com.lcworld.haiwainet.ui.home.view.RecommendView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.utils.XmlParseUtil;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import org.xml.sax.XMLReader;

import java.util.List;

import mvp.cn.common.MvpView;

public class RecommendAdapter extends BaseViewAdapter {
    private List<BaseSearchBean> lists;
    private Context context;
    private MvpView mvpView;
    private RecyclerView recyclerView;

    public RecommendAdapter(Context context, List<BaseSearchBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        super(context, null, mvpView);
        init(context, lists, recyclerView, mvpView);
    }

    public RecommendAdapter(Context context, List<BaseSearchBean> lists, RecyclerView recyclerView, MvpView mvpView, String channelId, boolean showHaikeIcon) {
        super(context, channelId, mvpView);
        init(context, lists, recyclerView, mvpView);
    }

    private void init(Context context, List<BaseSearchBean> lists, RecyclerView recyclerView, MvpView mvpView) {
        this.context = context;
        this.lists = lists;
        this.mvpView = mvpView;
        this.recyclerView = recyclerView;
    }

    @Override
    protected int getCount() {
        if (lists == null) {
            return 0;
        }
        return lists.size();
    }

    @Override
    protected int getItemType(int position) {
        if (lists == null) {
            return ContentType.COMMON;
        }
        return lists.get(position).getItemType();
    }

    @Override
    protected WrapContent getData(int position) {
        if (lists == null) {
            return null;
        }
        return lists.get(position);
    }

    /**
     * 设置新闻关联的爆料
     */
    public void setRelationRefresh(RelationRefreshHolder relationRefreshHolder, BaseSearchBean newsInfo) {
        if (newsInfo == null) {
            return;
        }
        List<BaseSearchBean> breakingList = newsInfo.getBreakingList();
        if (breakingList != null && breakingList.size() > 0) {
            BaseSearchBean relationBean = breakingList.get(0);
            /**
             * 20210902  勇哥和银铃提出，将推荐这里的爆料隐藏
             */
            if (relationRefreshHolder.relationConstraintLayout.getVisibility() != View.GONE) {
                relationRefreshHolder.relationConstraintLayout.setVisibility(View.GONE);
            }
            relationRefreshHolder.relationConstraintLayout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Bundle bundle = new Bundle();
                    bundle.putString("id", StringUtil.setStrText(relationBean.getId()));
                    bundle.putString("mediaId", relationBean.getMediaId());
                    bundle.putString("pgcId", relationBean.getPgcId());
                    bundle.putString("mediaType", relationBean.getMediaType());
                    TransitIntent.intentUGCDetailsActivity(bundle);
                }
            });

            StringUtil.setMediaAndVIP(relationBean, relationRefreshHolder.relationAvatar, relationRefreshHolder.relationNickName, relationRefreshHolder.relationVip);

            if (newsInfo.getUpSwitch() != null && newsInfo.getUpSwitch().equals("0") ) {
                relationRefreshHolder.linsUp.setVisibility(View.INVISIBLE);
            } else {
                relationRefreshHolder.linsUp.setVisibility(View.VISIBLE);
            }

            if (relationBean.isUp != null && relationBean.isUp) {
                relationRefreshHolder.relationLike.setImageResource(R.mipmap.icon_praised);
            } else {
                relationRefreshHolder.relationLike.setImageResource(R.mipmap.icon_praise_normal);
            }
            if (!TextUtils.isEmpty(relationBean.getUpCount())) {
                if ("0".equals(relationBean.getUpCount())) {
                    relationRefreshHolder.relationLikeNum.setText("");
                } else {
                    relationRefreshHolder.relationLikeNum.setText(StringUtil.setWString(relationBean.getUpCount()));
                }
            } else {
                relationRefreshHolder.relationLikeNum.setText("");
            }
            String title = "";
            if (StringUtil.isNotNull(relationBean.getContent())) {
                final int[] start = new int[1];
                final Tag[] myTag = new Tag[1];
                SpannableStringBuilder spanned = (SpannableStringBuilder) Html.fromHtml("<html>" + relationBean.getContent() + "</html>", null, new Html.TagHandler() {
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
                                            TransitIntent.getInstance().intentPersonalActivity(false,t.getData_mediaId(), t.getData_mediaId(), t.getData_mediaType());
                                        } else if ("topic".equals(t.getData_type())) {
                                            Bundle bundle = new Bundle();
                                            bundle.putString("topicId", t.getData_id());
                                            TransitIntent.getInstance().intentHuatiDetailActivity(bundle);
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
            }
            relationRefreshHolder.relationContent.setText(title);
            if (!StringUtil.isNotNull(title) && (relationBean.getCover() != null && relationBean.getCover().size() > 0)) {
                relationRefreshHolder.relationContent.setText("[图片]");
            }
        } else {
            if (relationRefreshHolder.relationConstraintLayout.getVisibility() != View.GONE) {
                relationRefreshHolder.relationConstraintLayout.setVisibility(View.GONE);
            }
        }
    }

    /**
     * 设置标签，置顶、快讯、热点
     */
    public void setLabel(String showType, ImageView ivLabel, BaseSearchBean newsInfoBean) {
        if (showType == null) {
            ivLabel.setVisibility(View.GONE);
            return;
        }
        switch (showType) {
            case "ST003": //快讯
                String kaTimeStamp = StringUtil.setIntText(newsInfoBean.getKaTimeStamp());
                long time = Long.parseLong(kaTimeStamp);
                if ((System.currentTimeMillis() - time) < 1000 * 60 * 5) {  //0225王健商量快讯五分钟尤后台设置
                    ivLabel.setVisibility(View.VISIBLE);
                    ivLabel.setImageResource(ThemeConfig.getInstance().getLabelFalsh());
                }
                break;
            case "ST002": //置顶
                ivLabel.setVisibility(View.VISIBLE);
                ivLabel.setImageResource(ThemeConfig.getInstance().getLabelTop());
                break;
            case "ST004": //热门
                ivLabel.setVisibility(View.VISIBLE);
                ivLabel.setImageResource(ThemeConfig.getInstance().getLabelHot());
                break;
            default:
                ivLabel.setVisibility(View.GONE);
                break;
        }
    }

    /**
     * 设置附近和刚刚
     *
     * @param newsInfoBean
     * @param tvNear
     * @param tvJust
     */
    public void setNearAndJust(BaseSearchBean newsInfoBean, TextView tvNear, TextView tvJust) {
        if (newsInfoBean == null) {
            return;
        }
        String latitude = newsInfoBean.getLatitude();
        String longitude = newsInfoBean.getLongitude();
        if (!TextUtils.isEmpty(latitude) && !TextUtils.isEmpty(longitude)) {
            Location locations = UNBDLocationUtil.getInstance().getLocations(context);
            if (locations == null) {
                tvNear.setVisibility(View.GONE);
            } else {
                float[] result = new float[1];
                Location.distanceBetween(locations.getLatitude(), locations.getLongitude(), Double.parseDouble(latitude), Double.parseDouble(longitude), result);
                if (result[0] > 50 * 1000) {
                    tvNear.setVisibility(View.GONE);
                } else {
                    tvNear.setVisibility(View.VISIBLE);
                }
            }

        } else {
            tvNear.setVisibility(View.GONE);
        }
        String releaseTime = newsInfoBean.getCreateTimeStamp();
        if (releaseTime != null) {
            if ((System.currentTimeMillis() - Long.parseLong(releaseTime)) > 1000 * 60 * 60) {
                tvJust.setVisibility(View.GONE);
            } else {
                tvJust.setVisibility(View.VISIBLE);
            }
        } else {
            tvJust.setVisibility(View.GONE);
        }
    }

    @Override
    protected List<? extends WrapContent> getWrapContent() {
        return lists;
    }

    /**
     * 历史条目刷新
     */
    public void historyRefresh() {
        if (mvpView != null && mvpView instanceof RecommendView) {
            ((RecommendView) mvpView).doClickRefresh();
        }
    }

    @Override
    protected void contentClickEvent(int position, String channelId) {
//        SensorContentClickEvent.getInstance().recommendEvent(lists.get(position), position, channelId);
    }
}
