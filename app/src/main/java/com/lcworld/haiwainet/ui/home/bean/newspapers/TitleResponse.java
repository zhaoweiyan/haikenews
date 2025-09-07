package com.lcworld.haiwainet.ui.home.bean.newspapers;

import com.lcworld.haiwainet.framework.network.NewspapersBaseResponse;

import java.util.List;

public class TitleResponse extends NewspapersBaseResponse {


	private List<TitleBean> data;

	public List<TitleBean> getData() {
		return data;
	}

	public void setData(List<TitleBean> data) {
		this.data = data;
	}

	public static class ResultBean {

		private String code;
		private String msg;
		private long etag;
		private boolean more;

		public String getCode() {
			return code;
		}

		public void setCode(String code) {
			this.code = code;
		}

		public String getMsg() {
			return msg;
		}

		public void setMsg(String msg) {
			this.msg = msg;
		}

		public long getEtag() {
			return etag;
		}

		public void setEtag(long etag) {
			this.etag = etag;
		}

		public boolean isMore() {
			return more;
		}

		public void setMore(boolean more) {
			this.more = more;
		}
	}

}
