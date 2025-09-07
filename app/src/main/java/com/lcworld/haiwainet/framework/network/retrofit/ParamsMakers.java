package com.lcworld.haiwainet.framework.network.retrofit;


import com.google.gson.Gson;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.ParameterKeys;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.JsonHelper;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.Md5Util;
import com.lcworld.haiwainet.framework.util.ZipUtils;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.RequestBody;

public class ParamsMakers implements ParameterKeys {


    private ParamsMakers() {

    }

    private static ParamsMakers requestMaker = null;

    /**
     * 得到JsonMaker的实例
     *
     * @return
     */
    public static ParamsMakers getInstance() {
        if (requestMaker == null) {
            requestMaker = new ParamsMakers();
            return requestMaker;
        } else {
            return requestMaker;
        }
    }

    public String getSign(String biz, String timestamp) throws UnsupportedEncodingException {
        return Md5Util.getMD5(URLEncoder.encode(biz, "UTF-8") + timestamp + Constants.KEY_SECRET);
    }

    public void addParam(Map<String, Object> paramsMap, Map<String, String> tempMap) {
        Gson gson = new Gson();
        String info = gson.toJson(tempMap);
        paramsMap.put(ParameterKeys.KEY_INFO, info);
    }

    public void getRequestBody(Map<String, RequestBody> paramsMap, Map<String, String> tempMap) {

        Gson gson = new Gson();
        String info = gson.toJson(tempMap);
        RequestBody requestInfo = RequestBody.create(MediaType.parse("application/json; charset=UTF-8"), info);
        paramsMap.put(ParameterKeys.KEY_INFO, requestInfo);
    }

    public List<MultipartBody.Part> getImgList(List<String> paths) {
        List<MultipartBody.Part> parts = new ArrayList<>();
        for (int i = 0; i < paths.size(); i++) {
            File f = new File(paths.get(i));
            RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpg"), f);
            MultipartBody.Part part = MultipartBody.Part.createFormData("file", f.getName(), requestFile);
            parts.add(part);
        }
        return parts;
    }

    public MultipartBody.Part[] getBubenImgArray(String[] paths) {
        MultipartBody.Part[] parts = new MultipartBody.Part[paths.length];
        for (int i = 0; i < paths.length; i++) {
            File f = new File(ZipUtils.zipImage(paths[i]));
            RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpeg"), f);
            MultipartBody.Part part = MultipartBody.Part.createFormData("file", f.getName(), requestFile);
            parts[i] = part;
        }
        return parts;
    }

    public MultipartBody.Part[] getImgArray(String[] paths, Boolean isCompress) {
        MultipartBody.Part[] parts = new MultipartBody.Part[paths.length];
        for (int i = 0; i < paths.length; i++) {

            File f = null;
            if (isCompress) {
               f= new File(ZipUtils.zipImage(paths[i]));
            } else {
               f= new File(paths[i]);
            }
            RequestBody requestFile = RequestBody.create(MediaType.parse("image/jpeg"), f);
            MultipartBody.Part part = MultipartBody.Part.createFormData("materialFiles", f.getName(), requestFile);
            parts[i] = part;
        }
        return parts;
    }

    public List<MultipartBody.Part> getImgList(String[] paths) {
        List<MultipartBody.Part> parts = new ArrayList<>();
        for (int i = 0; i < paths.length; i++) {
            File f = new File(ZipUtils.zipImage(paths[i]));
            RequestBody requestFile = RequestBody.create(MediaType.parse("image/*"), f);
            MultipartBody.Part part = MultipartBody.Part.createFormData("file", f.getName(), requestFile);
            parts.add(part);
        }
        return parts;
    }

    public MultipartBody.Part getImgList(String key, String path) {
        File file = new File(path);
        RequestBody requestBody = RequestBody.create(MediaType.parse("image/jpg"), file);
        MultipartBody.Part part = MultipartBody.Part.createFormData(key, file.getName(), requestBody);
        return part;
    }

    public List<MultipartBody.Part> getImgList(Map<String, String> paths) {
        List<MultipartBody.Part> list = new ArrayList<>();
        List<String> keys = getKeys(paths);
        for (int i = 0; i < paths.size(); i++) {
            LogUtils.d("图片地址：" + paths.get(keys.get(i)));
            LogUtils.d("图片的key：" + keys.get(i));
            File file = new File(paths.get(keys.get(i)));
            RequestBody requestBody = RequestBody.create(MediaType.parse("image/jpg"), file);
            MultipartBody.Part part = MultipartBody.Part.createFormData(keys.get(i), file.getName(), requestBody);
            list.add(part);
        }
        return list;
    }

    public List<String> getKeys(Map<String, String> map) {
        List<String> list = new ArrayList<>();
        Set set = map.keySet();
        Iterator iter = set.iterator();
        while (iter.hasNext()) {
            list.add((String) iter.next());
        }
        return list;
    }


}
