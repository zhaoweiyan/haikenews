package com.lcworld.haiwainet.ui.home.busines;

//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.bean.ChildSpecialVoCBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.CategoryBean;

import java.util.List;

/**
 * Created by 李振强 on 2019/3/20.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class SensorViewWebNewsDetailEvent {
    private static final SensorViewWebNewsDetailEvent OUR_INSTANCE = new SensorViewWebNewsDetailEvent();

    public static SensorViewWebNewsDetailEvent getInstance() {
        return OUR_INSTANCE;
    }

    private SensorViewWebNewsDetailEvent() {

    }


    /**
     * 新闻详情埋点（普通新闻，图集，视频）
     * <p>
     * 存入历史的事件
     *
     * @param bean
     */
//
    public void newsDetailsEvent(BaseSearchBean bean) {
//        SensorsUtils.contentEvent(bean.getId(), bean.getTitle(), bean.getCategory(),
//                bean.getChannel(), bean.getChannelTitle(), bean.getContentType(), bean.getCreateTimeStamp(), bean.getMediaId(), bean.getPgcId(), bean.getMediaType(), bean.getMediaName());
    }

    public void newsDetailsEvent(String contentId, String contentTitle, List<CategoryBean> contentTag, List<String> channel_id, List<String> channel_name, String contentType,
                                 String publish_time, String author_mediaId, String author_pgcId, String author_type, String author_medianame) {
//        SensorsUtils.contentEvent(contentId, contentTitle, contentTag,
//                channel_id, channel_name, contentType, publish_time, author_mediaId, author_pgcId, author_type, author_medianame);
    }

    public void newsDetailsEvent(CircleBean bean) {
//        SensorsUtils.contentEvent(bean.getId(), bean.getCircleName(), null,
//                null, null, "CT015", bean.getCreateTime(), bean.getMediaId(), bean.getPgcId(), bean.getMediaType(), null);
    }


    /**
     * 专题详情埋点  --专题暂时不埋
     */
    public void specialDetailsEvent(ChildSpecialVoCBean cmsCategory) {
//        SensorsUtils.specialDetail(cmsCategory.getColumnSpecial().getSpecialCode(), "新闻", cmsCategory.getColumnSpecial().getSpecialName());
    }


}
