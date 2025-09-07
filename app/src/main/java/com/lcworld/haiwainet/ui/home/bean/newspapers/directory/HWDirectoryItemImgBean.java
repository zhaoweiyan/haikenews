package com.lcworld.haiwainet.ui.home.bean.newspapers.directory;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

public class HWDirectoryItemImgBean extends DataSupport implements Serializable{
	private String url;
	private String description;
	private String title;
	private String from;
	public String getUrl() {
		return url;
	}
	public void setUrl(String url) {
		this.url = url;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}
}
