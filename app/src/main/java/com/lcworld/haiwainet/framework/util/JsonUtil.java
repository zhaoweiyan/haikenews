package com.lcworld.haiwainet.framework.util;

import android.text.TextUtils;

import com.google.gson.Gson;
import com.lcworld.haiwainet.framework.base.ResponseBean;

public class JsonUtil {

	final static String TAG = "JsonUtil";

	/**
	 * 将对象转化为json字符串
	 * 
	 * @param object
	 * @return
	 */
	public static String Object2Json(Object object) {
		Gson gson = new Gson();
		return gson.toJson(object);
	}

	public static ResponseBean getResponseBean(String json) {
		if (!TextUtils.isEmpty(json)) {
			try {
				Gson gson = new Gson();
				ResponseBean responseBean = gson.fromJson(json,
						ResponseBean.class);
				return responseBean;
			} catch (Exception e) {
				ResponseBean responseBean = new ResponseBean();
				// responseBean.setCode(ResponseCode.RESP_CODE_NONE);
				responseBean.setResult("好像遇到点问题，请稍后再试");
				return responseBean;
			}
		} else {
			ResponseBean responseBean = new ResponseBean();
			// responseBean.setCode(ResponseCode.RESP_CODE_NONE);
			responseBean.setResult("好像遇到点问题，请稍后再试");
			return responseBean;
		}
	}

//	public static String getHeadPic(String json) {
//
//		try {
//			if (!TextUtil.isEmpty(json)) {
//				JSONObject jobj = new JSONObject(json);
//				if (jobj.has(Constants.JSON_DATA)) {
//					jobj = new JSONObject(jobj.getString(Constants.JSON_DATA));
//					if (jobj.has(Constants.HEAD_PIC)) {
//						return jobj.getString(Constants.HEAD_PIC);
//					}
//				}
//			}
//			return Constants.EMPTY_STR;
//		} catch (Exception e) {
//			e.printStackTrace();
//			return Constants.EMPTY_STR;
//		}
//
//	}

}
