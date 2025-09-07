package com.lcworld.haiwainet.ui.home.bean.newspapers.layout;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;
import org.litepal.crud.DataSupport;

import java.io.Serializable;
import java.util.ArrayList;

public class HWLayoutBean extends DataSupport implements Serializable {

	private String pageName;
	private String pageNum;
	private String periodNum;
	private String pagePic;

	private ArrayList<HWLayoutItemBean> items;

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

	public ArrayList<HWLayoutItemBean> getItems() {
		return items;
	}

	public void setItems(ArrayList<HWLayoutItemBean> items) {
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
