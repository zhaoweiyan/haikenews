package com.lcworld.haiwainet.ui.home.view;


import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

public interface UGCDetailsView extends CommentNoticeView {


    void setDetailsDataFail();
    void setDetailsData(BaseSearchResponse baseSearchResponse);

    void setCommentListData(CommentListBean commentListBean);

    void setCommentRepliesData(ReplyCommentBean replyCommentBean, boolean isHasChild, int position);

    void deleteUgcSucc();

    void setRecommendVideo(BaseSearchResponse baseSearchResponse);
    void setRelateVideo(BaseSearchResponse baseSearchResponse);
}
