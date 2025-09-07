package com.lcworld.haiwainet.framework.base;

import com.google.gson.Gson;

import org.json.JSONObject;

/**
 * 请求的返回消息实体
 * 
 */
public class ResponseBean {
	/**
	 * 返回码
	 */
	private int errorCode = -1;

	/**
	 * 返回消息
	 */
	private String result;
	public int getErrorCode() {
		return errorCode;
	}

	public void setErrorCode(int errorCode) {
		this.errorCode = errorCode;
	}

	public String getResult() {
		return result;
	}

	public void setResult(String result) {
		this.result = result;
	}

	public String toString() {
		return "state = " + errorCode + " message = " + result;
	}
	public static ResponseBean fromJsonByObj(String json) {
		try {
			JSONObject jsonObject = new JSONObject(json);
			Gson gson = new Gson();
			ResponseBean bean = gson.fromJson(
						json,ResponseBean.class);
				return bean;
			
		} catch (Exception e) {
			e.printStackTrace();

		}
		return null;
	}
}
