package com.lcworld.haiwainet.ui.nearby.business;

import android.util.Log;

import com.google.gson.Gson;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.PublishCommentBean;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.nearby.listener.ActionListener;
import com.lcworld.haiwainet.ui.nearby.listener.AlertsLikeListener;
import com.lcworld.haiwainet.ui.nearby.listener.CollectListener;
import com.lcworld.haiwainet.ui.nearby.listener.CommentListener;
import com.lcworld.haiwainet.ui.nearby.listener.DeleteListener;
import com.lcworld.haiwainet.ui.nearby.listener.LikeListener;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;

import mvp.cn.common.MvpView;

public class ContentServiceRequest {
    private MvpView view;
    private Gson gson = new Gson();

    public ContentServiceRequest(MvpView view) {
        this.view = view;
    }

    /**
     * 点赞
     *
     * @param likeOrCommentBean
     */
    public void up(final LikeRequestBean likeOrCommentBean, final ActionListener actionListener) {
        RetrofitUtils.getBaseAppInstance().up(likeOrCommentBean).subscribe(new RxSubscriberCallBack<BaseResponse>(view) {

            @Override
            public void onFailed(String message) {
                if (actionListener instanceof AlertsLikeListener) {
                    ((AlertsLikeListener) actionListener).alertsLike(false, likeOrCommentBean.getType(), likeOrCommentBean.getPosition());
                }
            }

            @Override
            public void onSuccess(BaseResponse responseBodyResponse) {
                if (actionListener instanceof LikeListener) {
                    ((LikeListener) actionListener).like(likeOrCommentBean.getType(), likeOrCommentBean.getPosition());
                }
                if (actionListener instanceof AlertsLikeListener) {
                    ((AlertsLikeListener) actionListener).alertsLike(true, likeOrCommentBean.getType(), likeOrCommentBean.getPosition());
                }
            }
        });
    }

    /**
     * 删除内容
     */
    public void deleteContent(BaseSearchBean baseSearchBean, final int position, final ActionListener actionListener) {
        if (baseSearchBean == null) {
            return;
        }
        if (view != null) {
            view.showProgressDialog();
        }
        if (StringUtil.setStrText(baseSearchBean.getContentType()).equals(Constants.TYPE_FREASH)) {
            RetrofitUtils.getBaseAppInstance().deleteUgc(StringUtil.setIntText(baseSearchBean.getId())).subscribe(new RxSubscriberCallBack<BaseResponse>(view) {

                @Override
                public void onFailed(String message) {

                }

                @Override
                public void onSuccess(BaseResponse baseResponse) {
                    ((DeleteListener) actionListener).deleteTopics(position);
                }
            });
        }
    }

    /**
     * @param commentListener
     */
    public void sendComment(CommentRequestBean commentRequestBean, final int position, final CommentListener commentListener) {
        if (view != null) {
            view.showProgressDialog();
        }
        RetrofitUtils.getBaseAppInstance().sendComment(commentRequestBean).subscribe(new RxSubscriberCallBack<BaseDataResponse<PublishCommentBean>>(view) {

            @Override
            public void onFailed(String message) {
                Log.d("test","===评论失败==="+message);
            }

            @Override
            public void onSuccess(BaseDataResponse<PublishCommentBean> baseDataResponse) {
                ToastUtil.showShort("评论成功");
                //评论成功将评论展示出来，
                if (commentListener != null) {
                    PublishCommentBean publishCommentBean = baseDataResponse.getData();//发布成功返回值
//                    CommentBean commentBean = new CommentBean();
//                    commentBean.setZanComment(false);
//                    commentBean.setId(data.getData() + "");
//                    commentBean.setContent(content);
//                    commentBean.setComment_time((System.currentTimeMillis()) + "");
//                    SharedPrefHelper prefHelper = SharedPrefHelper.getInstance(SoftApplication.softApplication);
//                    commentBean.setUid(prefHelper.getUid());
//                    commentBean.setMedia_id(prefHelper.getUserid());
//                    commentBean.setIcon(prefHelper.getAvatar());
//                    commentBean.setUser_name(prefHelper.getUsername());
//                    commentBean.setMine(true);
                    commentListener.comment(publishCommentBean, position);
                }
            }
        });
    }
    /**
     * @param commentListener
     */
    public void sendFlashComment(CommentRequestBean commentRequestBean, final int position, final CommentListener commentListener) {
        if (view != null) {
            view.showProgressDialog();
        }
        RetrofitUtils.getBaseAppInstance().sendFlashComment(commentRequestBean).subscribe(new RxSubscriberCallBack<BaseDataResponse<PublishCommentBean>>(view) {

            @Override
            public void onFailed(String message) {
                Log.d("test","===评论失败==="+message);
            }

            @Override
            public void onSuccess(BaseDataResponse<PublishCommentBean> baseDataResponse) {
                ToastUtil.showShort("闪评提交成功");
                //评论成功将评论展示出来，
                if (commentListener != null) {
                    PublishCommentBean publishCommentBean = baseDataResponse.getData();//发布成功返回值
                    commentListener.comment(publishCommentBean, position);
                }
            }
        });
    }
    /**
     * 删除评论
     *
     * @param commentListener
     */
    public void deleteComment(String content_id, final int position, final CommentListener commentListener) {
        if (view != null) {
            view.showProgressDialog();
        }
        RetrofitUtils.deleteComment(content_id).subscribe(new RxSubscriberCallBack<BaseResponse>(view) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (commentListener != null) {
                    commentListener.deleteComment(position);
                }
            }

        });
    }

    /**
     * 关注或取消关注请求
     *
     * @param followedMediaId   被关注人的mediaId
     * @param followedPgcId     被关注人的pgcId
     * @param followType        //关注状态 0未关注，1已关注，2互相关注 3被关注
     * @param followedMediaType 被关注用户的类型
     * @param position
     * @param actionListener
     */
    public void attention(String followedMediaId, String followedPgcId, String followType, String followedMediaType, int position, ActionListener actionListener) {
        if (view != null) {
            view.showProgressDialog();
        }
        RetrofitUtils.getBaseAppInstance().saveConcern(followedMediaId, followedPgcId, followType, followedMediaType).subscribe(new RxSubscriberCallBack<BaseDataResponse<AttentionBean>>(view) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<AttentionBean> baseResponse) {
                if (actionListener instanceof AttentionListener && baseResponse.getData() != null) {
                    String attentionType = baseResponse.getData().getAttentionType();
                    if (attentionType == null || "0".equals(attentionType) || "3".equals(attentionType)) {
                        ToastUtil.showShort("已取消关注");
                    } else {
                        ToastUtil.showShort("关注成功");
                    }
                    ((AttentionListener) actionListener).attention(position, StringUtil.setIntText(baseResponse.getData().getAttentionType()));
                }
            }
        });
    }

    /**
     * 收藏请求
     *
     * @param behaviorValue   1--添加收藏；0--取消收藏
     * @param collectListener
     */
    public void collect(String contentCode, String contentType, int behaviorValue, final CollectListener collectListener, String relatedMediaId, String relatedMediaType, String relatedPgcId) {
        /**
         * 将这个loading暂时先注释掉，转圈还黑下屏，体验不好
         * 20240507 威岩
         */
//        if (view != null) {
//            view.showProgressDialog();
//        }
        RetrofitUtils.getBaseAppInstance().newsCollection(contentCode, contentType, behaviorValue, relatedMediaId, relatedMediaType, relatedPgcId).subscribe(new RxSubscriberCallBack<BaseResponse>(view) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseResponse baseResponse) {
                if (collectListener != null) {
                    Boolean isCollect = (behaviorValue == 0 ? false : true);
                    if (isCollect) {
                        ToastUtil.showShort("操作成功");
                    } else {
                        ToastUtil.showShort("取消成功");
                    }
                    collectListener.collectSuccess(behaviorValue);
                }
            }
        });
    }

}
