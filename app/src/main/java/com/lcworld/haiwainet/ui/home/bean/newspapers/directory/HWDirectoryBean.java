package com.lcworld.haiwainet.ui.home.bean.newspapers.directory;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import org.json.JSONObject;
import org.litepal.crud.DataSupport;

import java.io.Serializable;
import java.util.ArrayList;

public class HWDirectoryBean extends DataSupport implements Serializable{
	private String pageName;
	private String pageNum;
	private String periodNum;
	private String pagePic;

	private ArrayList<HWDirectoryItemBean> items;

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

	public ArrayList<HWDirectoryItemBean> getItems() {
		return items;
	}

	public void setItems(ArrayList<HWDirectoryItemBean> items) {
		this.items = items;
	}

	public static ArrayList<DirectoryBean> fromJsonByObj(String json) {
		try {
			JSONObject jsonObject = new JSONObject(json);
			Gson gson = new Gson();
			if (jsonObject.has("data")) {
				ArrayList<DirectoryBean> list = gson.fromJson(
						jsonObject.getString("data"),
						new TypeToken<ArrayList<DirectoryBean>>() {
						}.getType());
				return list;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return null;
	}
	
}
