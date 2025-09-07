package com.lcworld.haiwainet.framework.widget.edit.listener;


import com.lcworld.haiwainet.framework.widget.edit.bean.FormatRange;

/**
 * Resume:
 * <p>
 * https://github.com/luckyandyzhang/MentionEditText/issues
 */
public interface InsertData {
    public String TAGTOPIC_LIST = "tagTopicList";
    public String TAGUSER_LIST= "tagUserList";

    CharSequence charSequence();

    FormatRange.FormatData formatData();

    int color();
}
