package com.lcworld.haiwainet.cache;

import com.google.gson.Gson;
import com.lcworld.haiwainet.cache.bean.DownLoadStatus;
import com.lcworld.haiwainet.cache.bean.OtherNewsCache;
import com.lcworld.haiwainet.cache.bean.RecommendCache;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.ui.home.bean.NewChannelData;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.CatalogPhotoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWCatalogPhotoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWMedias;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.Medias;
import com.lcworld.haiwainet.ui.home.bean.newspapers.PaperDetailBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDirectoryItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutItemBean;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;

import org.litepal.crud.DataSupport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Created by Administrator on 2018/1/12.
 */

public class LitePalUtils {
    private static LitePalUtils instance;

    public LitePalUtils() {

    }

    public static LitePalUtils getInstance() {
        if (instance == null) {
            synchronized (LitePalUtils.class) {
                if (instance == null) {
                    instance = new LitePalUtils();
                }
            }
        }
        return instance;
    }

    /**
     * 保存栏目
     */
    public void saveChannel(NewChannelData data) {
        if (UserData.getNowToken() == null) {
            Gson gson = new Gson();
            String channelStr = gson.toJson(data);
            SharedPrefHelper.getInstance(SoftApplication.getInstance()).saveChannel(channelStr);
        }

    }

    /**
     * 获取栏目
     */
    public NewChannelData getChannel() {

//        List<NewColumnBean> myColumns = DataSupport.where("showType = ?", "INDEX").find(NewColumnBean.class);
//        data.setIndexColumns(myColumns);
//        List<NewChannelBean> otherColumns = DataSupport.findAll(NewChannelBean.class);
//        for(NewChannelBean channelBean : otherColumns) {
//            List<NewColumnBean> cmsColumnVoList = DataSupport.where("showType = ?","OTHER" + channelBean.getChannelId()).find(NewColumnBean.class);
//            channelBean.setChild(cmsColumnVoList);
//        }
//        data.setUnSubscribeColumns(otherColumns);
        String channelStr = SharedPrefHelper.getInstance(SoftApplication.getInstance()).getChannel();
        try {
            Gson gson = new Gson();
            NewChannelData data = gson.fromJson(channelStr, NewChannelData.class);
            return data;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 保存海外版往期列表
     */
    public void saveHWPaperDate(List<TitleBean> list) {
        DataSupport.deleteAll(TitleBean.class, "type = ?", "HW");
        for (TitleBean bean : list) {
            bean.setType("HW");
            bean.save();
        }
    }

    /**
     * 获取海外版往期列表
     */
    public List<TitleBean> getHWPaperDate() {
        List<TitleBean> list = DataSupport.where("type = ?", "HW").find(TitleBean.class);
        return list;
    }

    /**
     * 保存人民日报往期列表
     */
    public void savePeoplePaperDate(List<TitleBean> list) {
        DataSupport.deleteAll(TitleBean.class, "type = ?", "PEOPLE");
        for (TitleBean bean : list) {
            bean.setType("PEOPLE");
            bean.save();
        }
    }

    /**
     * 获取海外版往期列表
     */
    public List<TitleBean> getPeoplePaperDate() {
        List<TitleBean> list = DataSupport.where("type = ?", "PEOPLE").find(TitleBean.class);
        return list;
    }

    /**
     * 保存海外版版面
     */

    public void saveHWPaperLayout(List<HWLayoutBean> list) {
        for (HWLayoutBean bean : list) {
            for (HWLayoutItemBean item : bean.getItems()) {
                item.setBean(bean);
                item.save();
            }
            bean.save();
        }
    }

    /**
     * 获取海外版版面
     */
    public List<HWLayoutBean> getHWPaperLayout(String periodnum) {
        List<HWLayoutBean> list = DataSupport.where("periodNum = ?", periodnum).find(HWLayoutBean.class, true);
        return list;
    }

    /**
     * 保存海外版目录
     */

    public void saveHWPaperDir(List<HWDirectoryBean> list, String periodnum) {
        for (HWDirectoryBean bean : list) {
            for (HWDirectoryItemBean item : bean.getItems()) {
                item.setBean(bean);
                item.save();
            }
            bean.save();
        }
    }

    /**
     * 获取海外版目录
     */
    public List<HWDirectoryBean> getHWPaperDir(String periodnum) {
        List<HWDirectoryBean> list = DataSupport.where("periodNum = ?", periodnum).find(HWDirectoryBean.class, true);
        return list;
    }

    /**
     * 保存海外版详情
     */
    public void saveHWDetail(HWPaperDetailBean detail) {
        for (HWCatalogPhotoBean bean : detail.getImgall()) {
            bean.setDetail(detail);
            bean.save();
        }
        for (HWMedias hwMedias : detail.getMedias()) {
            hwMedias.setDetailBean(detail);
            hwMedias.save();
        }
        detail.save();
    }

    /**
     * 获取海外版详情
     */
    public HWPaperDetailBean getHWDetail(String contentId) {
        List<HWPaperDetailBean> details = DataSupport.where("myId = ?", contentId).find(HWPaperDetailBean.class, true);
        if (details != null && details.size() > 0) {
            return details.get(0);
        } else {
            return null;
        }
    }


    /**
     * 保存人民日报版面
     */

    public void savePeoplePaperLayout(List<LayoutBean> list) {
        for (LayoutBean bean : list) {
            for (LayoutItemBean item : bean.getItems()) {
                item.setBean(bean);
                item.save();
            }
            bean.save();
        }
    }

    /**
     * 获取人民日报版面
     */
    public List<LayoutBean> getPeoplePaperLayout(String periodnum, Boolean isHw) {
        List<LayoutBean> list;
        String paperName = "rmrb";
        if (isHw) {
            paperName = "rmrbhwb";
        }
        try {
            list = DataSupport.where("periodNum = ? and paperName = ?", periodnum, paperName).find(LayoutBean.class, true);
        } catch (Exception e) {
            list = new ArrayList<>();
            e.printStackTrace();
        }

        return list;
    }

    /**
     * 保存人民日报列表
     */
    public void savePeoplePaperDir(List<DirectoryBean> list) {
        for (DirectoryBean bean : list) {
            for (DirectoryItemBean item : bean.getItems()) {
                item.setBean(bean);
                item.save();
            }
            bean.save();
        }
    }

    /**
     * 获取人民日报版面
     */
    public List<DirectoryBean> getPeoplePaperDir(String periodnum) {
        List<DirectoryBean> list = DataSupport.where("periodNum = ?", periodnum).find(DirectoryBean.class, true);
        return list;
    }

    /**
     * 保存人民日报详情
     */
    public void savePeopleDetail(PaperDetailBean detail) {
        for (CatalogPhotoBean bean : detail.getImgall()) {
            bean.setDetail(detail);
            bean.save();
        }
        for (Medias medias : detail.getMedias()) {
            medias.setDetailBean(detail);
            medias.save();
        }
        detail.save();
    }

    /**
     * 获取人民日报详情
     */
    public PaperDetailBean getPeopleDetail(String contentId) {
        List<PaperDetailBean> details = DataSupport.where("myId = ?", contentId).find(PaperDetailBean.class, true);
        if (details != null && details.size() > 0) {
            return details.get(0);
        } else {
            return null;
        }
    }

    public boolean isPaperDownLoaded(String periodnum) {
        List<DownLoadStatus> list = DataSupport.where("periodnum = ?", periodnum).find(DownLoadStatus.class);
        if (list != null && list.size() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public void savePaperDownLoad(String periodnum) {
        DownLoadStatus status = new DownLoadStatus();
        status.setPeriodnum(periodnum);
        status.save();
    }

    public void saveRecommendCache(final String mResponse) {
        List<RecommendCache> list = DataSupport.findAll(RecommendCache.class);
        if (list != null && list.size() > 0) {
            DataSupport.deleteAll(RecommendCache.class);
        }
        RecommendCache cache = new RecommendCache();
        cache.setJsonStr(mResponse);
        cache.setTime(System.currentTimeMillis() / 1000);
        cache.save();
    }

    public RecommendCache getRecommendCache() {
        List<RecommendCache> list = DataSupport.findAll(RecommendCache.class);
        if (list != null && list.size() > 0) {
            return list.get(0);
        } else {
            return null;
        }
    }

    public void saveOtherNewsCache(final BaseSearchResponse mResponse, final String catid) {
        List<OtherNewsCache> list = DataSupport.where("catId = ?", catid).find(OtherNewsCache.class);
        if (list != null && list.size() > 0) {
            DataSupport.deleteAll(OtherNewsCache.class, "catId = ?", catid);
        }
        OtherNewsCache cache = new OtherNewsCache();
        Gson gson = new Gson();
        String str = gson.toJson(mResponse);
        cache.setJsonStr(str);
        cache.setTime(System.currentTimeMillis() / 1000);
        cache.setCatId(catid);
        cache.save();

    }

    public OtherNewsCache getOtherNewsCache(String catid) {
        List<OtherNewsCache> list = DataSupport.where("catId = ?", catid).find(OtherNewsCache.class);
        if (list != null && list.size() > 0) {
            return list.get(0);
        } else {
            return null;
        }
    }

    public List<SearchWordBean> getPlaceHistory() {
        List<SearchWordBean> list = DataSupport.findAll(SearchWordBean.class);
        if (list != null) {
            Collections.reverse(list);
        }
        if (list != null && list.size() > 5) {
            list = list.subList(0, 5);
        }
        return list;
    }

    public void savePlaceHistory(SearchWordBean bean) {
        DataSupport.deleteAll(SearchWordBean.class, "searchContent = ?", bean.getWord());
        bean.save();
        List<SearchWordBean> list = DataSupport.findAll(SearchWordBean.class);
        if (list.size() > 5) {
            DataSupport.delete(SearchWordBean.class, 1);
        }
    }

    public void deletPlaceHistory(String content) {
        List<SearchWordBean> list = DataSupport.where("searchContent = ?", content).find(SearchWordBean.class);
        if (list != null && list.size() > 0) {
            for (SearchWordBean bean : list) {
                bean.delete();
            }
        }
    }

}