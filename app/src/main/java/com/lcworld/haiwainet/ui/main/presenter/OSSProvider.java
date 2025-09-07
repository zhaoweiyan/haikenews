package com.lcworld.haiwainet.ui.main.presenter;

import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.alibaba.sdk.android.oss.common.auth.OSSAuthCredentialsProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationToken;
import com.alibaba.sdk.android.oss.common.utils.IOUtils;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;

import org.json.JSONObject;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class OSSProvider extends OSSAuthCredentialsProvider {

    private String mAuthServerUrl;

    public OSSProvider(String authServerUrl) {
        super(authServerUrl);
        this.mAuthServerUrl = authServerUrl;
    }

    @Override
    public OSSFederationToken getFederationToken() throws ClientException {
        OSSFederationToken authToken;
        String authData;
        try {
            URL stsUrl = new URL(mAuthServerUrl);
            HttpURLConnection conn = (HttpURLConnection) stsUrl.openConnection();
            conn.setRequestProperty("access_token", UserData.getNowToken() != null ? UserData.getNowToken().getToken() : "");
            conn.setRequestProperty("version", AppUtils.getAppVersionName(SoftApplication.softApplication) + "");
            conn.setRequestProperty("secret", "ViEL1JR+FvKr8Vbo/Dq8v69VoigfFGZ5XgREL5ymi6TnWgGOT7Aw9P4my1vEcPWo6a0Vrgt97oif0QBVRMrSlGKQGQA6CWfcPoYARP8nNYjqrLtae/3qNKNRZP4Oam282VDcB5sCZbsPOJgYSCz9xAZLihERBCnel/mE7sE6ciQ=");
            conn.setRequestProperty("autograph", "12345678");//明文
            conn.setConnectTimeout(10000);
            InputStream input = conn.getInputStream();
            authData = IOUtils.readStreamAsString(input, OSSConstants.DEFAULT_CHARSET_NAME);
//            if (mDecoder != null) {
//                authData = mDecoder.decode(authData);
//            }
            JSONObject jsonObj = new JSONObject(authData);
            int statusCode = jsonObj.getInt("code");
            if (statusCode == 200) {
                JSONObject jsonData = jsonObj.getJSONObject("data").getJSONObject("credentials");
                String ak = jsonData.getString("accessKeyId");
                String sk = jsonData.getString("accessKeySecret");
                String token = jsonData.getString("securityToken");
                String expiration = jsonData.getString("expiration");
                authToken = new OSSFederationToken(ak, sk, token, expiration);
            } else {
                String errorCode = jsonObj.getString("code");
                String errorMessage = jsonObj.getString("message");
                throw new ClientException("ErrorCode: " + errorCode + "| ErrorMessage: " + errorMessage);
            }
            return authToken;
        } catch (Exception e) {
            throw new ClientException(e);
        }

    }
}
