package com.lcworld.haiwainet.ui.home.bean.newspapers;

import org.litepal.crud.DataSupport;

import java.io.Serializable;

public class ContenImageBean extends DataSupport implements Serializable{
	private String desc;
	private String url;
	private HWPaperDetailResponse detail;

	public HWPaperDetailResponse getDetail() {
		return detail;
	}

	public void setDetail(HWPaperDetailResponse detail) {
		this.detail = detail;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}
}
