package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.lcworld.haiwainet.framework.network.NewspapersBaseResponse;

public class PaperDetailResponse extends NewspapersBaseResponse{

	private PaperDetailBean data;

	public  PaperDetailBean getData() {
		return data;
	}

	public void setData(PaperDetailBean data) {
		this.data = data;
	}

}
