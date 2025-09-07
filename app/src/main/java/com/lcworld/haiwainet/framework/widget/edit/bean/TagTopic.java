package com.lcworld.haiwainet.framework.widget.edit.bean;

import android.graphics.Color;

import com.lcworld.haiwainet.framework.widget.edit.listener.InsertData;

import java.io.Serializable;

/**
 * Resume:
 * <p>
 * https://github.com/luckyandyzhang/MentionEditText/issues
 */
public class TagTopic implements Serializable, InsertData {

    private final CharSequence topicName;
    private final CharSequence topicId;

    private CharSequence tagUrl;

    public TagTopic(CharSequence tagLable, CharSequence tagId) {
        this.topicName = tagLable;
        this.topicId = tagId;
    }

    public CharSequence getTagLable() {
        return topicName;
    }

    public CharSequence getTagId() {
        return topicId;
    }

    public CharSequence getTagUrl() {
        return tagUrl;
    }

    public void setTagUrl(CharSequence tagUrl) {
        this.tagUrl = tagUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        TagTopic tagTopic = (TagTopic) o;

        if (topicName != null ? !topicName.equals(tagTopic.topicName) : tagTopic.topicName != null)
            return false;
        if (topicId != null ? !topicId.equals(tagTopic.topicId) : tagTopic.topicId != null) return false;
        return tagUrl != null ? tagUrl.equals(tagTopic.tagUrl) : tagTopic.tagUrl == null;
    }

    @Override
    public int hashCode() {
        int result = topicName != null ? topicName.hashCode() : 0;
        result = 31 * result + (topicId != null ? topicId.hashCode() : 0);
        result = 31 * result + (tagUrl != null ? tagUrl.hashCode() : 0);
        return result;
    }

    @Override
    public CharSequence charSequence() {
        return "#" + topicName + "# ";
    }

    @Override
    public FormatRange.FormatData formatData() {
        return new TagConvert(this);
    }

    @Override
    public int color() {
        return Color.parseColor("#4A7EB0");
    }

    private class TagConvert implements FormatRange.FormatData {
//        public static final String TAG_FORMAT = "&nbsp;<span data_id='%s' data_type='topic'>%s</span>&nbsp;";
        public static final String TAG_FORMAT = "<tag data_id='%s' data_type='topic'>#%s# </tag>";//去掉空格标签
        private final TagTopic tagTopic;

        public TagConvert(TagTopic tagTopic) {
            this.tagTopic = tagTopic;
        }

        @Override
        public CharSequence formatCharSequence() {
            return String.format(TAG_FORMAT, tagTopic.getTagId(), tagTopic.getTagLable(),
                     tagTopic.getTagLable() );
        }
        @Override
        public TagTopic getBean() {
            return tagTopic;
        }
    }
}
