package com.lcworld.haiwainet.ui.home.bean.newspapers;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

public class TitleBean extends DataSupport implements Serializable {
	private String title;
	private String date;
	private String type;

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
}
