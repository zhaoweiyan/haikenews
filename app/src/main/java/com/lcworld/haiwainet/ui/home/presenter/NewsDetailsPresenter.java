package com.lcworld.haiwainet.ui.home.presenter;

import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.ui.home.bean.CommentListBean;
import com.lcworld.haiwainet.ui.home.bean.ReplyCommentBean;
import com.lcworld.haiwainet.ui.home.model.NewsDetailsModel;
import com.lcworld.haiwainet.ui.home.view.NewsDetailsView;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import mvp.cn.rx.MvpRxPresenter;

/**
 * 作者 Wang
 * 日期 2017/7/4.
 * 描述 新闻详情
 */

public class NewsDetailsPresenter extends MvpRxPresenter<NewsDetailsModel, NewsDetailsView> {
    /**
     * 新闻详情
     */
    public void requstQueryAllType(int pageNum, String mediaType, String mediaId, String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().queryAllType(pageNum, mediaType, mediaId, pgcId, contentType, word, ids, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {
                getView().setDetailsDataFail();
            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setDetailsData(baseSearchResponse);
            }

        });
    }
    /**
     * 图文详情改为新接口
     */
    public void getImageTextInfo(int pageNum, String mediaType, String mediaId, String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().queryImageText(pageNum, mediaType, mediaId, pgcId, contentType, word, ids, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setDetailsData(baseSearchResponse);
            }

        });
    }

    /**
     * 获取推荐视频
     *
     * @param contentType
     * @param contentCode
     */
    public void getRecommendVideo(String contentType, String contentCode) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().getRecommend(contentType, contentCode,  2).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setRecommendVideo(baseSearchResponse);
            }

        });
    }

    /**
     * 获取评论
     */
    public void requstCommentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId, String commentId, String relatedType) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }
        getModel().commentSearch(baseSwitch, contentType, sort, ids, current, size, relatedId, commentId, relatedType).subscribe(new RxSubscriberCallBack<CommentListBean>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().showToast(message);
            }

            @Override
            public void onSuccess(CommentListBean commentListBean) {
                if (getView() == null) {
                    return;
                }
                getView().setCommentListData(commentListBean);
            }

        });
    }

    /**
     * 回复评论
     */
    public void requstCommentReplies(CommentRequestBean requestBean, boolean isHasChild, int position) {
        if (getView() == null) {
            return;
        }
        if (!getView().nbtstat()) {
            return;
        }

        getModel().commentReplies(requestBean).subscribe(new RxSubscriberCallBack<ReplyCommentBean>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().showToast(message);
            }

            @Override
            public void onSuccess(ReplyCommentBean replyCommentBean) {
                if (getView() == null) {
                    return;
                }
                getView().setCommentRepliesData(replyCommentBean, isHasChild, position);
            }

        });
    }

    public void deleteVideo(String auditStatus, String newsId, String isMod) {
        if (getView() == null) {
            return;
        }
        RetrofitUtils.getBaseAppInstance().deleteVideo(auditStatus, newsId, isMod).subscribe(new RxSubscriberCallBack<BaseResponse>(getView()) {
            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse mResponse) {
                if (getView() == null) {
                    return;
                }
                getView().deleteSucc(newsId);
            }
        });
    }

    public void getRelateVideo(int current,String releaseTimeStamp,BaseSwitch baseSwitch){
        getModel().getRelateVideo(current,releaseTimeStamp, baseSwitch).subscribe(new RxSubscriberCallBack<BaseSearchResponse>(getView()) {
            @Override
            public void onFailed(String message) {
                if (getView() == null) {
                    return;
                }
                getView().showToast(message);
            }

            @Override
            public void onSuccess(BaseSearchResponse baseSearchResponse) {
                if (getView() == null) {
                    return;
                }
                getView().setRelateVideo(baseSearchResponse);
            }

        });
    }
}
