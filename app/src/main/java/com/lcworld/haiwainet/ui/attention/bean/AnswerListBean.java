package com.lcworld.haiwainet.ui.attention.bean;

import java.io.Serializable;
import java.util.List;

/**
 * @author lyxRobert
 * @date 2018/5/18 19:14
 * @desc
 * @csdn http://blog.csdn.net/u014452224
 * @email lyxrobert@126.com
 */

public class AnswerListBean implements Serializable {

    private List<DataBean> data;

    public List<DataBean> getData() {
        return data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class DataBean implements Serializable {

        public DataBean(String id, String nickName, String content, String created) {
            this.id = id;
            this.nickName = nickName;
            this.content = content;
            this.created = created;
        }

        /**
         * comments : 1
         * likes : 0
         * commented : false
         * liked : false
         * topComments : [{"id":"0de47363-151d-46a4-a398-d1c1b707b2ae","userId":"66f8753e-821d-4fee-b219-4de7d39774b1","nickName":"Ruby老师","content":"试试看","created":"2018-05-21T04:58:22"}]
         * id : 2e70be4e-cc95-490d-b7a2-bc9b23a00fe9
         * userId : 66f8753e-821d-4fee-b219-4de7d39774b1
         * nickName : Ruby老师
         * content : 这个还行吧
         * created : 2018-05-21T04:33:58
         */

        private int comments;
        private int likes;
        private boolean commented;
        private boolean liked;
        private String id;
        private String userId;
        private String nickName;
        private String content;
        private String created;
        public void addLikeCount(){
            likes++;
        }

        public void delLikeCount(){
            likes--;
        }
        private List<TopCommentsBean> topComments;

        public int getComments() {
            return comments;
        }

        public void setComments(int comments) {
            this.comments = comments;
        }

        public int getLikes() {
            return likes;
        }

        public void setLikes(int likes) {
            this.likes = likes;
        }

        public boolean isCommented() {
            return commented;
        }

        public void setCommented(boolean commented) {
            this.commented = commented;
        }

        public boolean isLiked() {
            return liked;
        }

        public void setLiked(boolean liked) {
            this.liked = liked;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getUserId() {
            return userId;
        }

        public void setUserId(String userId) {
            this.userId = userId;
        }

        public String getNickName() {
            return nickName;
        }

        public void setNickName(String nickName) {
            this.nickName = nickName;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }

        public String getCreated() {
            return created;
        }

        public void setCreated(String created) {
            this.created = created;
        }

        public List<TopCommentsBean> getTopComments() {
            return topComments;
        }

        public void setTopComments(List<TopCommentsBean> topComments) {
            this.topComments = topComments;
        }

        public static class TopCommentsBean implements Serializable {

            private String id;
            private String userId;
            private String nickName;
            private String toUser;
            private String content;
            private String created;

            public TopCommentsBean(String id, String nickName, String toUser, String content) {
                this.id = id;
                this.nickName = nickName;
                this.toUser = toUser;
                this.content = content;
            }


            public String getId() {
                return id;
            }

            public void setId(String id) {
                this.id = id;
            }

            public String getUserId() {
                return userId;
            }

            public void setUserId(String userId) {
                this.userId = userId;
            }

            public String getNickName() {
                return nickName;
            }

            public void setNickName(String nickName) {
                this.nickName = nickName;
            }

            public String getContent() {
                return content;
            }

            public void setContent(String content) {
                this.content = content;
            }

            public String getCreated() {
                return created;
            }

            public void setCreated(String created) {
                this.created = created;
            }

            public String getToUser() {
                return toUser;
            }

            public void setToUser(String toUser) {
                this.toUser = toUser;
            }
        }
    }
}
