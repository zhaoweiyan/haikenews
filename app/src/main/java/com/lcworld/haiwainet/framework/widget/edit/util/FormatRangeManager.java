package com.lcworld.haiwainet.framework.widget.edit.util;


import com.lcworld.haiwainet.framework.widget.edit.bean.FormatRange;
import com.lcworld.haiwainet.framework.widget.edit.bean.Range;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagTopic;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagUser;
import com.lcworld.haiwainet.framework.widget.edit.listener.InsertData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Resume:
 *
 * @author 汪波
 * @version 1.0
 * @since 2017/4/8 汪波 first commit
 */
public class FormatRangeManager extends RangeManager {

    public CharSequence getFormatCharSequence(String text) {
        if (isEmpty()) {
            return text;
        }

        int lastRangeTo = 0;
        ArrayList<? extends Range> ranges = get();
        Collections.sort(ranges);

        StringBuilder builder = new StringBuilder("");
        CharSequence newChar;
        for (Range range : ranges) {
            if (range instanceof FormatRange) {
                FormatRange formatRange = (FormatRange) range;
                FormatRange.FormatData convert = formatRange.getConvert();

                newChar = convert.formatCharSequence();

                builder.append(text.substring(lastRangeTo, range.getFrom()));

                builder.append(newChar);

                lastRangeTo = range.getTo();
            }
        }
        builder.append(text.substring(lastRangeTo));
        return builder.toString();
    }

    public Map<String, Object> getInsertDataList(String text) {
        if (isEmpty()) {
            return null;
        }
        List<TagTopic> tagTopicList = new ArrayList<>();
        List<TagUser> tagUserList = new ArrayList<>();
        ArrayList<? extends Range> ranges = get();
        Collections.sort(ranges);
        for (Range range : ranges) {
            if (range instanceof FormatRange) {
                FormatRange formatRange = (FormatRange) range;
                FormatRange.FormatData convert = formatRange.getConvert();
                InsertData bean = convert.getBean();
                if (bean instanceof TagUser) {
                    tagUserList.add((TagUser) bean);
                } else if (bean instanceof TagTopic) {
                    tagTopicList.add((TagTopic) bean);
                }

            }
        }

        //不能去重
//        tagUserList = StringUtil.removeDuplicate(tagUserList);
//
//        tagTopicList = StringUtil.removeDuplicate(tagTopicList);

        Map<String, Object> tempMap = new HashMap<String, Object>();

        if (tagTopicList != null && tagTopicList.size() > 0) {
            tempMap.put(InsertData.TAGTOPIC_LIST, tagTopicList);
        }
        if (tagUserList != null && tagUserList.size() > 0) {
            tempMap.put(InsertData.TAGUSER_LIST, tagUserList);
        }

        return tempMap;
    }
}
