package com.lcworld.haiwainet.framework.widget.edit.bean;

import android.graphics.Color;

import com.lcworld.haiwainet.framework.widget.edit.listener.InsertData;

import java.io.Serializable;

/**
 * Resume:
 * <p>
 * https://github.com/luckyandyzhang/MentionEditText/issues
 */
public class TagUser implements Serializable, InsertData {

    private final CharSequence mediaId;
    private CharSequence mediaName;
    private CharSequence mediaType;

    public TagUser(CharSequence userId, CharSequence userName, String userType) {
        this.mediaId = userId;
        this.mediaName = userName;
        this.mediaType = userType;
    }

    public CharSequence getUserId() {
        return mediaId;
    }

    public CharSequence getUserName() {
        return mediaName;
    }

    public void setUserName(CharSequence userName) {
        mediaName = userName;
    }

    public CharSequence getUserType() {
        return mediaType;
    }

    public void setUserType(CharSequence userType) {
        this.mediaType = userType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TagUser tagUser = (TagUser) o;

        if (mediaId != null ? !mediaId.equals(tagUser.mediaId) : tagUser.mediaId != null)
            return false;
        if (mediaName != null ? !mediaName.equals(tagUser.mediaName) : tagUser.mediaName != null)
            return false;
        return mediaType != null ? mediaType.equals(tagUser.mediaType) : tagUser.mediaType == null;
    }

    @Override
    public int hashCode() {
        int result = mediaId != null ? mediaId.hashCode() : 0;
        result = 31 * result + (mediaName != null ? mediaName.hashCode() : 0);
        result = 31 * result + (mediaType != null ? mediaType.hashCode() : 0);
        return result;
    }

    @Override
    public CharSequence charSequence() {
        return "@" + mediaName+" ";
    }

    @Override
    public FormatRange.FormatData formatData() {
        return new UserConvert(this);
    }

    @Override
    public int color() {
        return Color.parseColor("#4A7EB0");
    }

    private class UserConvert implements FormatRange.FormatData {

        //        public static final String USER_FORMART = "&nbsp;<span data_type='media' data_mediaId='%s' data_mediaType='%s'>%s</span>&nbsp;";
        public static final String USER_FORMART = "<tag data_type='media' data_mediaId='%s' data_mediaType='%s'>@%s </tag>";//去掉空格标签 &nbsp
        private final TagUser tagUser;

        public UserConvert(TagUser tagUser) {
            this.tagUser = tagUser;
        }

        @Override
        public CharSequence formatCharSequence() {
            return String.format(USER_FORMART, tagUser.getUserId(), tagUser.getUserType(), tagUser.getUserName());
        }

        @Override
        public TagUser getBean() {
            return tagUser;
        }
    }
}
