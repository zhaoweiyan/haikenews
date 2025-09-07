package com.lcworld.haiwainet.ui.home.busines;

//import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.ui.home.bean.ContentListBean;
import com.lcworld.haiwainet.ui.home.bean.NewsConstructBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

/**
 * 内容曝光
 */
public class SensorContentClickEvent {
    private static final SensorContentClickEvent OUR_INSTANCE = new SensorContentClickEvent();

    public static SensorContentClickEvent getInstance() {
        return OUR_INSTANCE;
    }

    private SensorContentClickEvent() {

    }

    /**
     * 其它频道埋点
     *
     * @param newsInfoBean
     */
    public void otherChannelEvent(BaseSearchBean newsInfoBean) {
//        SensorsUtils.contentEvent(newsInfoBean.getId(), newsInfoBean.getTitle(), newsInfoBean.getCategory(),
//                newsInfoBean.getChannel(), newsInfoBean.getChannelTitle(), newsInfoBean.getContentType(), newsInfoBean.getCreateTimeStamp(),newsInfoBean.getMediaId(),newsInfoBean.getPgcId(),newsInfoBean.getMediaType(),newsInfoBean.getMediaName());
    }

    /**
     * 推荐频道埋点
     *
     * @param newsConstructBean
     * @param position
     */
    public void recommendEvent(NewsConstructBean newsConstructBean, int position, String channelId) {
        ContentListBean bean = newsConstructBean.getBean();
        String contentType = bean.getContentType();
        //新闻和专题
//        if ("1".equals(contentType) || "6".equals(contentType)) {
//            NewsInfoBean newsInfoBean = bean.getNewsInfo();
//            SensorsUtils.contentEvent(newsInfoBean.getId(), newsInfoBean.getTitle(), newsInfoBean.getCategory(),
//                    newsInfoBean.getChannel(), newsInfoBean.getContentType(), newsInfoBean.getPublishTime());
//        }
        //新鲜事和用户小视频
//        if ("3".equals(contentType) || "9".equals(contentType)) {
//            TopicsBean freshnewsInfo = bean.getFreshnewsInfo();
//            SensorsUtils.contentEvent(freshnewsInfo.getId(), freshnewsInfo.getTitle(), freshnewsInfo.getCategory(),
//                    null, freshnewsInfo.getContentType(), freshnewsInfo.getCreateTime());
//        }
    }

    /**
     * 关注新鲜事埋点
     */
    public void refreshEvent(BaseSearchBean freshnewsInfo) {
//        SensorsUtils.contentEvent(freshnewsInfo.getId(), freshnewsInfo.getTitle(), freshnewsInfo.getCategory(),
//              null,  null, freshnewsInfo.getContentType(), freshnewsInfo.getCreateTimeStamp(),freshnewsInfo.getMediaId(),freshnewsInfo.getPgcId(),freshnewsInfo.getMediaType(),freshnewsInfo.getMediaName());
    }

    /**
     * 小视频频道埋点
     *
     * @param baseSearchBean
     * @param position
     */
    public void smallVideoEvent(BaseSearchBean baseSearchBean, int position, String channelId) {
//        SensorsUtils.contentEvent(baseSearchBean.getId(), baseSearchBean.getTitle(), baseSearchBean.getCategory(),
//                baseSearchBean.getChannel(),baseSearchBean.getChannelTitle(), baseSearchBean.getContentType(), baseSearchBean.getCreateTimeStamp(),baseSearchBean.getMediaId(),baseSearchBean.getPgcId(),baseSearchBean.getMediaType(),baseSearchBean.getMediaName());
    }

}
