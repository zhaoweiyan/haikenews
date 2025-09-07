package com.lcworld.haiwainet.framework.widget.share;

import java.io.Serializable;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/11/9
 * Description : 分享
 */
public class ShareBean implements Serializable {

    private static final long serialVersionUID = 7369243980822888975L;
    public Article article;
    public Author author;

    public ShareBean(boolean isArticle, int articleType, String id, String title, String cover, String describe, String url, String articleChannel) {
        if (isArticle) {
            article = new Article(articleType, id, title, cover, describe, url, articleChannel);
        } else {
            author = new Author(id, title, cover, describe, url);
        }
    }

    public ShareBean(String checkedStatus, boolean isArticle, int articleType, String id, String title, String cover, String describe, String url, String articleChannel) {
        if (isArticle) {
            article = new Article(checkedStatus,articleType, id, title, cover, describe, url, articleChannel);
        } else {
            author = new Author(id, title, cover, describe, url);
        }
    }

    public class Article implements Serializable {

        private static final long serialVersionUID = -1760593936427627795L;
        /**
         * 内容唯一标识
         */
        public String articleId;
        /**
         * 内容类型
         */
        public int articleType;
        /**
         * 标题
         */
        public String articleTitle;
        /**
         * 封面图数组
         */
        public String articleCover;
        /**
         * 内容描述
         */
        public String articleDescribe;
        /**
         * 视频url
         */
        public String articleUrl;
        /**
         * 文章栏目
         */
        public String articleChannel;
        /**
         * 审核状态
         */
        public String checkedStatus;

        public Article(int articleType, String articleId, String articleTitle, String articleCover, String articleDescribe,
                       String articleUrl, String articleChannel) {
            this.articleType = articleType;
            this.articleId = articleId;
            this.articleTitle = articleTitle;
            this.articleCover = articleCover;
            this.articleDescribe = articleDescribe;
            this.articleUrl = articleUrl;
            this.articleChannel = articleChannel;
        }

        public Article(String checkedStatus,int articleType, String articleId, String articleTitle, String articleCover, String articleDescribe,
                       String articleUrl, String articleChannel) {
            this.checkedStatus = checkedStatus;
            this.articleType = articleType;
            this.articleId = articleId;
            this.articleTitle = articleTitle;
            this.articleCover = articleCover;
            this.articleDescribe = articleDescribe;
            this.articleUrl = articleUrl;
            this.articleChannel = articleChannel;
        }

    }

    public class Author {
        /**
         * 媒体号ID
         */
        public String authorId;
        /**
         * 媒体号名称
         */
        public String authorName;
        /**
         * 媒体号头像
         */
        public String authorAvatar;
        /**
         * 媒体号描述
         */
        public String authorDescription;
        public String authorUrl;

        public Author(String authorId, String authorName, String authorAvatar, String authorDescription, String authorUrl) {
            this.authorId = authorId;
            this.authorName = authorName;
            this.authorAvatar = authorAvatar;
            this.authorDescription = authorDescription;
            this.authorUrl = authorUrl;
        }
    }
}
