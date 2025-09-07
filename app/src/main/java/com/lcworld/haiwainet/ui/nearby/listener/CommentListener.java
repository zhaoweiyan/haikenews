package com.lcworld.haiwainet.ui.nearby.listener;

import com.lcworld.haiwainet.framework.bean.PublishCommentBean;

public interface CommentListener {
    void comment(PublishCommentBean dataBean, int position);

    void deleteComment(int position);
}
