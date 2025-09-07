package com.aliyun.apsara.alivclittlevideo.net;

import android.content.Context;

import com.aliyun.apsara.alivclittlevideo.constants.AlivcLittleHttpConfig;
import com.aliyun.apsara.alivclittlevideo.constants.AlivcLittleServerApiConstants;
import com.aliyun.apsara.alivclittlevideo.net.data.LittleHttpResponse;
import com.aliyun.apsara.alivclittlevideo.net.data.LittleUserInfo;
import com.aliyun.apsara.alivclittlevideo.view.mine.AlivcLittleUserManager;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import okhttp3.FormBody;
import okhttp3.Request;
import okhttp3.RequestBody;

/**
 * http manager
 */

public class LittleHttpManager {
    private static LittleHttpManager mInstance;
    private HttpEngine mHttpEngine = new HttpEngine();
    private String mPackageName;
    public static LittleHttpManager getInstance() {
        if (mInstance == null) {
            synchronized (LittleHttpManager.class) {
                if (mInstance == null) {
                    mInstance = new LittleHttpManager();
                }
            }
        }
        return mInstance;
    }
    public void init(Context context){
        this.mPackageName = context.getPackageName();
    }
    /**
     * 生成新用户
     *
     * @param callback OnResponseCallback
     */
    public void newGuest(HttpEngine.HttpResponseResultCallback<LittleHttpResponse.LittleUserInfoResponse> callback) {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(AlivcLittleHttpConfig.RequestKey.FORM_KEY_PACKAGE_NAME, mPackageName);
        Request request = new Request.Builder().url(urlAppend(AlivcLittleServerApiConstants.URL_NEW_GUEST, hashMap))
            .get()
            .build();
        mHttpEngine.request(request, LittleHttpResponse.LittleUserInfoResponse.class, callback);
    }

    /**
     * 修改用户昵称
     *
     * @param userId      userId
     * @param token       token
     * @param newNickName new nickname
     * @param callback    callback
     */
    public void requestChangeNickName(String userId, String token, String newNickName,
                                      HttpEngine.HttpResponseResultCallback<LittleHttpResponse
                                          .LittleUserInfoResponse> callback) {

        RequestBody requestBody = new FormBody.Builder()
            .add(AlivcLittleHttpConfig.RequestKey.FORM_KEY_PACKAGE_NAME, mPackageName)
            .add(AlivcLittleHttpConfig.RequestKey.FORM_KEY_USER_ID, userId)
            .add(AlivcLittleHttpConfig.RequestKey.FORM_KEY_TOKEN, token)
            .add(AlivcLittleHttpConfig.RequestKey.FORM_KEY_NEW_NICK_NAME, newNickName)
            .build();

        Request request = new Request.Builder().url(AlivcLittleServerApiConstants.URL_MODIFY_NICK_NAME)
            .post(requestBody)
            .build();
        mHttpEngine.request(request, LittleHttpResponse.LittleUserInfoResponse.class, callback);
    }

    /**
     * 获取sts信息
     */
    public void getStsInfo(HttpEngine.HttpResponseResultCallback<LittleHttpResponse.LittleStsInfoResponse> callback) {
        LittleUserInfo userInfo = AlivcLittleUserManager.getInstance().getUserInfo();

        String token;
        if (userInfo != null) {
            token = userInfo.getToken();
        } else {
            token = "";
        }
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(AlivcLittleHttpConfig.RequestKey.FORM_KEY_PACKAGE_NAME, mPackageName);
        hashMap.put(AlivcLittleHttpConfig.RequestKey.FORM_KEY_TOKEN, token);
        Request request = new Request.Builder().url(urlAppend(AlivcLittleServerApiConstants.URL_GET_STS_INFO, hashMap))
            .get()
            .build();

        mHttpEngine.request( request, LittleHttpResponse.LittleStsInfoResponse.class, callback);

    }







    /**
     * 拼接get 请求的url
     *
     * @param baseUrl baseUrl
     * @param params  要拼接的参数
     * @return
     */
    private String urlAppend(String baseUrl, HashMap<String, String> params) {
        StringBuffer absUrl = new StringBuffer();
        int size = 0;
        if (params != null && params.size() > 0) {
            Set<Map.Entry<String, String>> entries = params.entrySet();
            for (Map.Entry<String, String> item : entries) {
                if (size == 0) {
                    absUrl.append(baseUrl).append("?" + item.getKey() + "=" + item.getValue());
                    size++;
                } else {
                    absUrl.append("&" + item.getKey() + "=" + item.getValue());
                }
            }
        }
        return absUrl.toString();
    }

    public void cancelRequest(String cancelUrl) {
        mHttpEngine.cancel(cancelUrl);
    }

}
