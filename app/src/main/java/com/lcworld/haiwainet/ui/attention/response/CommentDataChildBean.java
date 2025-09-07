package com.lcworld.haiwainet.ui.attention.response;

import com.lcworld.haiwainet.ui.attention.bean.CommentBean;

import java.util.List;

public class CommentDataChildBean {

    private List<CommentBean> childs_list;

    private CommentBean comment;

    public List<CommentBean> getChilds_list() {
        return childs_list;
    }

    public void setChilds_list(List<CommentBean> childs_list) {
        this.childs_list = childs_list;
    }

    public CommentBean getComment() {
        return comment;
    }

    public void setComment(CommentBean comment) {
        this.comment = comment;
    }
}
