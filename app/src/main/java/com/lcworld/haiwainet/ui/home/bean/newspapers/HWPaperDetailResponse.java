package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.lcworld.haiwainet.framework.network.NewspapersBaseResponse;

public class HWPaperDetailResponse extends NewspapersBaseResponse {

	private HWPaperDetailBean data;

	public  HWPaperDetailBean getData() {
		return data;
	}

	public void setData(HWPaperDetailBean data) {
		this.data = data;
	}
}
