package com.lcworld.haiwainet.framework.util;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class JsonHelper {

	private JsonHelper() {
	}

	public static Gson getInstence() {
		return SingleGson.gson;
	}

	private static class SingleGson {
		private static final Gson gson = new Gson();
	}

	public static String objectToJson(Object object) {
		try {
			return getInstence().toJson(object);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static <T> T jsonToObject(String json, Class<T> clazz) {
		try {
			return getInstence().fromJson(json, clazz);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static <T> T jsonToObject(String json, Type typeOfT) {
		try {
			return getInstence().fromJson(json,typeOfT);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public static <T> T jsonToArray(String json) {
		Type type = new TypeToken<ArrayList<String>>(){}.getType();
		try {
			return getInstence().fromJson(json,type);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}




}
