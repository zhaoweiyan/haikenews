package com.lcworld.haiwainet.ui.home.bean.newspapers.layout;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;
import org.litepal.crud.DataSupport;

import java.io.Serializable;
import java.util.ArrayList;

public class LayoutBean extends DataSupport implements Serializable {

    private String pageName;//pageName=要闻
    private String pageNum;//pageNum=02
    private String paperName;//paperName=rmrbhwb
    private String periodNum;//periodNum=2021-08-05
    private String pagePic;//http://vimg.people.cn/prod/common/img/data/paper/rmrbhwb//paper/rmrbhwb/images/2021-08/05/01/rmrbhwb2021080501_c.jpg
    private String posterUrl;//http://test-mk.haiwainet.cn/poster_v6/epaper/2021/0907/57b51bef-fcd5-4466-945d-5542b3449d3b.jpg
    private ArrayList<LayoutItemBean> items;

    public String getPaperName() {
        return paperName;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public String getPosterUrl() {
        return posterUrl;
    }

    public void setPosterUrl(String posterUrl) {
        this.posterUrl = posterUrl;
    }

    public String getPageName() {
        return pageName;
    }

    public void setPageName(String pageName) {
        this.pageName = pageName;
    }

    public String getPageNum() {
        return pageNum;
    }

    public void setPageNum(String pageNum) {
        this.pageNum = pageNum;
    }

    public String getPeriodNum() {
        return periodNum;
    }

    public void setPeriodNum(String periodNum) {
        this.periodNum = periodNum;
    }

    public String getPagePic() {
        return pagePic;
    }

    public void setPagePic(String pagePic) {
        this.pagePic = pagePic;
    }

    public ArrayList<LayoutItemBean> getItems() {
        return items;
    }

    public void setItems(ArrayList<LayoutItemBean> items) {
        this.items = items;
    }

    public static ArrayList<LayoutBean> fromJsonByObj(String json) {
        try {
            JSONObject jsonObject = new JSONObject(json);
            Gson gson = new Gson();
            if (jsonObject.has("data")) {
                ArrayList<LayoutBean> list = gson.fromJson(
                        jsonObject.getString("data"),
                        new TypeToken<ArrayList<LayoutBean>>() {
                        }.getType());
                return list;
            }

        } catch (Exception e) {
            e.printStackTrace();

        }
        return null;
    }
}
