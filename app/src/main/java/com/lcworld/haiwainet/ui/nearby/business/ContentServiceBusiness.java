package com.lcworld.haiwainet.ui.nearby.business;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.widget.ReportDialog;
import com.lcworld.haiwainet.framework.widget.ShieldDialog;
import com.lcworld.haiwainet.ui.nearby.listener.ActionListener;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.ShieldListener;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import mvp.cn.common.MvpView;

/**
 * 内容服务，点赞、评论、举报等业务
 */
public class ContentServiceBusiness {
    private Context context;
    private ContentServiceRequest request;
    private ReportDialog reportDialog;

    public ContentServiceBusiness(Context context, MvpView view) {
        this.context = context;
        this.request = new ContentServiceRequest(view);
    }

    /**
     * 点赞6.0
     * type 0 取消 1 点赞
     * relationId 内容id和评论id
     * contentType 图文图集等
     * 用户相关后期会根据token做处理，这里暂时先赋值空字符串
     */
    public void like(LikeRequestBean likeBean, ActionListener actionListener) {
        if (likeBean != null) {
//            SensorsUtils.likeClick(String.valueOf(likeBean.getType()), likeBean.getLikeType(), likeBean.getRelationId(), likeBean.getContentTitle(), likeBean.getCategory(), likeBean.getContentType(),
//                    likeBean.getChannel_id(), likeBean.getChannel_name(), likeBean.getPublishTime(), likeBean.getMediaId(), likeBean.getPgcId(), likeBean.getMediaType(), likeBean.getMediaNam());
            request.up(likeBean, actionListener);
        }
    }

    /**
     * 举报
     *
     * @param
     */
    public void report(ReportRequestBean reportRequestBean) {
        if (reportDialog == null) {
            reportDialog = new ReportDialog(context);
        }
        reportDialog.show(reportRequestBean);
    }

    /**
     * ugc详情
     *
     * @param topicsBean
     */
    public void dynamicDetail(BaseSearchBean topicsBean) {
        Bundle bundle = new Bundle();
        bundle.putString("id", topicsBean.getId());
        bundle.putString("mediaId", topicsBean.getMediaId());
        bundle.putString("pgcId", topicsBean.getPgcId());
        bundle.putString("mediaType", topicsBean.getMediaType());
        TransitIntent.intentUGCDetailsActivity(bundle);
    }

    /**
     * 删除内容（新鲜事，或小视频）
     *
     * @param position
     * @param actionListener
     */
    public void deleteContent(BaseSearchBean baseSearchBean, final int position, ActionListener actionListener) {
        request.deleteContent(baseSearchBean, position, actionListener);
    }

    /**
     * 屏蔽（不敢兴趣）
     */
    public void shield(String contentId,String contentType, int position, ShieldListener shieldListener) {
        if (UserData.getNowToken() != null) {
            ShieldDialog dialog = new ShieldDialog(context);
            dialog.setContentId(contentId,contentType,position);
            dialog.setShieldListener(shieldListener);
            dialog.show();
        } else {
            TransitIntent.intentLoginActivity(context, null);
        }
    }

    /**
     * 海客新闻6.0  评论  上面的接口后期删除
     */

    public void sendComment(CommentRequestBean commentRequestBean, int position, CommentListener commentListener) {
        if (UserData.getNowToken() != null) {
            request.sendComment(commentRequestBean, position, commentListener);
        } else {
            TransitIntent.intentLoginActivity(context, null);
        }
    }
    public void sendFlashComment(CommentRequestBean commentRequestBean, int position, CommentListener commentListener) {
        request.sendFlashComment(commentRequestBean, position, commentListener);
    }

    /**
     * 关注
     * followType  //关注状态 0未关注，1已关注，2互相关注 3被关注 付轩
     */

    public void attention(String followedMediaId, String followedPgcId, String followType, String followedMediaType, int position, ActionListener attentionListener) {
        if (UserData.getNowToken() != null) {
            request.attention(followedMediaId, followedPgcId, followType, followedMediaType, position, attentionListener);
//            if (!TextUtils.isEmpty(followedMediaId) && followedMediaType.equals("ugc")) {
//                SensorsUtils.attentionClick(followedMediaId, followedMediaType, followType);
//            } else if (!TextUtils.isEmpty(followedPgcId) && followedMediaType.equals("pgc")) {
//                SensorsUtils.attentionClick(followedPgcId, followedMediaType, followType);
//            }
        } else {
            TransitIntent.intentLoginActivity(context, null);
        }
    }


    /**
     * 删除评论
     */
    public void deleteComment(String content_id, int position, CommentListener commentListener) {
        if (UserData.getNowToken() != null) {
            request.deleteComment(content_id, position, commentListener);
        } else {
            TransitIntent.intentLoginActivity(context, null);
        }
    }


    /**
     * 收藏
     */
    public void collect(String contentCode, String contentType, int behaviorValue, CollectListener collectListener, String relatedMediaId, String relatedMediaType, String relatedPgcId) {
            request.collect(contentCode, contentType, behaviorValue, collectListener, relatedMediaId, relatedMediaType, relatedPgcId);
    }
}
