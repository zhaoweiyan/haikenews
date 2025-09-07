package com.lcworld.haiwainet.framework.network.retrofit;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.text.TextUtils;

import androidx.annotation.RequiresApi;

import com.google.android.exoplayer2.C;
import com.google.gson.Gson;
import com.lcworld.haiwainet.BuildConfig;
import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.bean.CommentRequestBean;
import com.lcworld.haiwainet.framework.bean.LikeRequestBean;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.network.AppConstants;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.ServerConstants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.DeviceUtils;
import com.lcworld.haiwainet.framework.util.HmacSHA256Utils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.Md5Util;
import com.lcworld.haiwainet.framework.util.NumberUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.HomeFragment;
import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;
import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.audio.UiUtils;
import com.lcworld.haiwainet.ui.main.bean.PublishRequestBean;
import com.lcworld.haiwainet.ui.mine.bean.VisonCountBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.nearbyNew.NearbyType;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.RSAUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
//import com.sensorsdata.analytics.android.sdk.SensorsDataAPI;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.logging.HttpLoggingInterceptor;
import okio.Buffer;
import okio.BufferedSource;
import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import rx.Observable;
import rx.android.schedulers.AndroidSchedulers;
import rx.schedulers.Schedulers;

/**
 * Created by hh on 2017/5/12.
 */

public class RetrofitUtils implements AppConstants, ServerConstants {

    private static OkHttpClient okHttpClient;
    private static NetAPI api;
    private static NetAPIPaper apiPaper;
    private static NetAPIAd apiAd;
    private static NetAPIAdStatistics apiAdStatistics;

    private static RetrofitUtils instance;
    private static ParamsMakers makers;


    private static MediaType mediaType;
    private static Gson gson = new Gson();
    private static Retrofit retrofit;

    //5.0之后的api
    public static RetrofitUtils createApi() {
        makers = ParamsMakers.getInstance();
        retrofit = new Retrofit.Builder().baseUrl(SoftApplication.BASE_URL).client(getOkHttpClient()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJavaCallAdapterFactory.create()).build();
        api = retrofit.create(NetAPI.class);
        return new RetrofitUtils();
    }

    /**
     * 广告系统
     */
    public static RetrofitUtils getAdInstance() {
        makers = ParamsMakers.getInstance();
        Retrofit retrofitAd = new Retrofit.Builder().baseUrl(SoftApplication.BASE_ADVERT_URL).client(getOkHttpClient()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJavaCallAdapterFactory.create()).build();
        apiAd = retrofitAd.create(NetAPIAd.class);
        return new RetrofitUtils();
    }

    /**
     * 广告系统 的统计
     */
    public static RetrofitUtils getAdStatisticsInstance() {
        makers = ParamsMakers.getInstance();
        Retrofit retrofitAd = new Retrofit.Builder().baseUrl(SoftApplication.BASE_ADVERT_STATISTICS_URL).client(getOkHttpClient()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJavaCallAdapterFactory.create()).build();
        apiAdStatistics = retrofitAd.create(NetAPIAdStatistics.class);
        return new RetrofitUtils();
    }

    /**
     * 读报模块国内版
     */
    public static RetrofitUtils getNewspapersInstance() {
        if (instance == null) {
            instance = createApi();
        }
        if (apiPaper == null) {
            Retrofit retrofitPaper = new Retrofit.Builder().baseUrl(SoftApplication.API_NEWSPAPERS_HN).client(getOkHttpClient()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJavaCallAdapterFactory.create()).build();
            apiPaper = retrofitPaper.create(NetAPIPaper.class);
        }
        return instance;
    }

    /**
     * 除了读报的其他接口
     */
    public static RetrofitUtils getBaseAppInstance() {
        if (instance == null) {
            instance = createApi();
        }
        return instance;
    }

    /**
     * 获取token
     *
     * @return
     */
    public static OkHttpClient getOkHttpClient() {
        if (okHttpClient == null) {
            HttpLoggingInterceptor logInterceptor = new HttpLoggingInterceptor(new HttpLogger());
            logInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            Interceptor interceptor = new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    return chain.proceed(getRequest(chain.request()));
                }
            };

//            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

            Interceptor mTokenInterceptor = new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Request request = chain.request();
                    Response originalResponse = null;
                    try {
                        originalResponse = chain.proceed(request);
                    } catch (IOException e) {
                        // 在这里可以处理网络异常
                        e.printStackTrace();
                    } catch (Exception e) {
                        // 在这里可以处理其他异常
                        e.printStackTrace();
                    }
                    if (originalResponse == null) {
                        throw new IllegalStateException("Response is null");
                    }
                    ResponseBody responseBody = originalResponse.body();
                    BufferedSource source = responseBody.source();
                    source.request(Long.MAX_VALUE);
                    Buffer buffer = source.buffer();
                    Charset charset = Charset.forName("UTF-8");
                    MediaType contentType = responseBody.contentType();
                    if (contentType != null) {
                        charset = contentType.charset(Charset.forName("UTF-8"));
                    }
                    String bodyStr = buffer.clone().readString(charset);
                    Gson gson = new Gson();
                    BaseResponse httpResult = gson.fromJson(bodyStr, BaseResponse.class);
                    String requestUrl = request.url().encodedPath();
                    LogUtils.d("------------>request start>   request_url=" + request.url());
                    synchronized (this) {//同步代码块，当在刷新token的时候暂停其他的request，锁为当前类的单例对象
                        //比较请求的token与本地存储的token   如果不一致还是直接重试
                        String request_token = request.header("access_token");
                        String access_token = "";
                        if (UserData.getNowToken() != null) {
                            access_token = UserData.getNowToken().getToken();
                        }
                        if (request_token != null && access_token != null && !request_token.equals(access_token)) {
                            return chain.proceed(getRequest(request));//重试request
                        }
                        if (UserData.getNowToken() != null && StringUtil.setStrText(httpResult.getCode()).equals("401")) {//401是服务器与客户端约定token过期的标识，在这里就执行刷新token的操作
                            Map<String, Object> obj = new HashMap<>();

                            obj.put("refreshToken", UserData.getNowToken().getRefreshToken());

                            obj.put("sourceType", "SUT02");
                            Call<BaseDataResponse<TokenBean>> call = retrofit.create(UserService.class).upgradeToken(jsonRequest(obj));
                            retrofit2.Response<BaseDataResponse<TokenBean>> response = call.clone().execute();//刷新token必须使用同步请求
                            BaseDataResponse<TokenBean> body = response.body();

                            /**
                             * 重新登录   1202属于禁用的code  1205属于注销的code
                             */

                            if (body.getCode().equals("1202") || body.getCode().equals("1205")) {
                                TransitIntent.intentLoginActivity(body.getCode(), body.getMessage());
                                return originalResponse;
                            }

                            TokenBean token = response.body().getData();
                            /**
                             * pgc 的话存储到pgc的集合
                             * ugc的话存储到ugc的token
                             */
                            if (UserData.getUserInfo() != null && "pgc".equals(UserData.getUserInfo().getMediaType())) {
                                Map<String, TokenBean> pgcTokenList = UserData.getPgcTokenList();
                                if (pgcTokenList == null) {
                                    pgcTokenList = new HashMap<>();
                                }
                                pgcTokenList.put(UserData.getUserInfo().getMediaId(), token);
                                UserData.setPgcTokenList(pgcTokenList);
                            } else {
                                if (UserData.getUgcToken() != null) {
                                    UserData.getUgcToken().setToken(StringUtil.setStrText(token.getToken()));
                                } else {
                                    UserData.setUgcToken(null);
                                }
                            }
                            UserData.setNowToken(token);

                            Request newRequest = request.newBuilder().header("access_token", token.getToken()).build();//重新拼装请求头
                            return chain.proceed(newRequest);//重试request
                        }
                    }
                    return originalResponse;
                }
            };

            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            /**
             * Caused by: java.net.SocketTimeoutException: timeout
             */
            try {
                okHttpClient = builder.readTimeout(HTTP_READ_TIMEOUT, TimeUnit.MILLISECONDS).connectTimeout(HTTP_READ_TIMEOUT, TimeUnit.MILLISECONDS).addInterceptor(interceptor).addInterceptor(mTokenInterceptor).addInterceptor(logInterceptor).build();
            } catch (Exception e) {
                okHttpClient = builder.readTimeout(HTTP_READ_TIMEOUT, TimeUnit.MILLISECONDS).connectTimeout(HTTP_READ_TIMEOUT, TimeUnit.MILLISECONDS).build();
            }

        }
        return okHttpClient;
    }


    private static Request getRequest(Request request) {
        HttpUrl httpUrl = request.url();
        String protocolAndHost = httpUrl.scheme() + "://" + httpUrl.host();
        /**
         *
         * ---------------------------重要********，更改这里的时候，记得更改OSSProvider里面的参数设置(OSSProvider里面也有网络请求，也需要token)
         *   .addHeader("version", AppUtils.getAppVersionName(SoftApplication.softApplication) + "")-------张威让去掉暂时，，版本号 --  20220621  宇鹏，测试，加上
         */
        LogUtils.d("request.url().host()=" + protocolAndHost);
        if (httpUrl.encodedPath().equals(ApiConfig.URL_REFRESH_TOKEN)) {
            return request.newBuilder().header("Content-Type", "application/json;charset=utf-8").addHeader("clientCode", "100002").addHeader("secret", "ViEL1JR+FvKr8Vbo/Dq8v69VoigfFGZ5XgREL5ymi6TnWgGOT7Aw9P4my1vEcPWo6a0Vrgt97oif0QBVRMrSlGKQGQA6CWfcPoYARP8nNYjqrLtae/3qNKNRZP4Oam282VDcB5sCZbsPOJgYSCz9xAZLihERBCnel/mE7sE6ciQ=").addHeader("autograph", "12345678")//明文
                    .addHeader("haikeVersion", "haike" + AppUtils.getAppVersionName(SoftApplication.softApplication)).addHeader("platform", "AndroidApp").addHeader("X-Client-Name", Constants.PRODUCTCODE).addHeader("X-Client-Type", Constants.SOURCETYPE).build();
        } else if (protocolAndHost.equals(BuildConfig.SA_ADVERT_STATISTICS_URL)) {
            String signature = null;
            if (httpUrl.query() != null) {
                signature = HmacSHA256Utils.Companion.hmacSHA256Data(httpUrl.query() + "&timestamp=" + System.currentTimeMillis());
            }
            if (signature != null) {
                return request.newBuilder().header("Content-Type", "application/json;charset=utf-8")
                        .addHeader("timestamp", System.currentTimeMillis() + "")
                        .addHeader("signature", signature).build();
            } else {
                return request.newBuilder().header("Content-Type", "application/json;charset=utf-8")
                        .addHeader("timestamp", System.currentTimeMillis() + "").
                        build();
            }
        } else {
            String token = "";
            if (UserData.getNowToken() != null) {
                token = StringUtil.setStrText(UserData.getNowToken().getToken());
            }
            return request.newBuilder().header("Content-Type", "application/json;charset=utf-8").addHeader("access_token", token).addHeader("clientCode", "100002").addHeader("secret", "ViEL1JR+FvKr8Vbo/Dq8v69VoigfFGZ5XgREL5ymi6TnWgGOT7Aw9P4my1vEcPWo6a0Vrgt97oif0QBVRMrSlGKQGQA6CWfcPoYARP8nNYjqrLtae/3qNKNRZP4Oam282VDcB5sCZbsPOJgYSCz9xAZLihERBCnel/mE7sE6ciQ=").addHeader("autograph", "12345678")//明文
                    .addHeader("haikeVersion", "haike" + AppUtils.getAppVersionName(SoftApplication.softApplication)).addHeader("platform", "AndroidApp").addHeader("X-Client-Name", Constants.PRODUCTCODE).addHeader("X-Client-Type", Constants.SOURCETYPE).build();
        }
    }

    /**
     * json请求方式
     *
     * @return
     */
    private static RequestBody jsonRequest(Map<String, Object> map) {
        if (mediaType == null) {
            mediaType = MediaType.parse("application/json;charset=utf-8");
        }
        if (gson == null) {
            gson = new Gson();
        }
        return RequestBody.create(mediaType, gson.toJson(map));
    }

    /**
     * json请求方式
     *
     * @return
     */
    private static RequestBody jsonRequest(Object obj) {
        if (mediaType == null) {
            mediaType = MediaType.parse("application/json;charset=utf-8");
        }
        if (gson == null) {
            gson = new Gson();
        }
        return RequestBody.create(mediaType, gson.toJson(obj));
    }

    /**
     * json请求方式
     *
     * @return
     */
    private static <T> RequestBody jsonRequest(List<T> mList) {
        if (mediaType == null) {
            mediaType = MediaType.parse("application/json;charset=utf-8");
        }
        if (gson == null) {
            gson = new Gson();
        }
        return RequestBody.create(mediaType, gson.toJson(mList));
    }

    /**
     * json请求方式
     *
     * @return
     */
    private static <T> RequestBody jsonRequest(T[] maps) {
        if (mediaType == null) {
            mediaType = MediaType.parse("application/json;charset=utf-8");
        }
        if (gson == null) {
            gson = new Gson();
        }
        return RequestBody.create(mediaType, gson.toJson(maps));
    }


    private static Observable<?> getObservable(Observable<?> observable) {
        return observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }


    //-------------------------------------------请求内容----------------------------------------------


    /**
     * 第三方绑定手机号
     */
    public static Observable bindThirdLogin(String loginType, String openId, String unionId, String mediaName, String icon, String phone, String phoneCode, String smsCode, String password) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("openId", openId);
        tempMap.put("unionId", unionId);
        tempMap.put("mediaName", mediaName);
        tempMap.put("icon", icon);
        tempMap.put("phone", phone);
        tempMap.put("countryCode", phoneCode);
        tempMap.put("loginType", loginType);

        tempMap.put("smsCode", smsCode);
        tempMap.put("password", password);

        tempMap.put("product", Constants.PRODUCTCODE);
        tempMap.put("sourceType", Constants.SOURCETYPE);

        return getObservable(api.bindThirdLogin(jsonRequest(tempMap)));

    }


    /**
     * 手机号登陆
     * isEncryption 是否加密，0否1是
     */
    @RequiresApi(api = Build.VERSION_CODES.O)
    public static Observable login(String memberName, String password, String countryId, String loginType) {

        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("sourceType", "SUT02");
        tempMap.put("countryCode", countryId);
        tempMap.put("loginType", loginType);
        tempMap.put("isEncryption", 1);
        tempMap.put("productCode", Constants.PRODUCTCODE);
//        tempMap.put("anonymousId", SensorsDataAPI.sharedInstance().getAnonymousId());
        if (loginType != null && loginType.equals(Constants.Login_Sms)) {
            tempMap.put("phone", memberName);
            tempMap.put("smsCode", password);
        } else {
            tempMap.put("phone", RSAUtils.Companion.rsaEncode(memberName));
            tempMap.put("password", RSAUtils.Companion.rsaEncode(password));
        }

        return getObservable(api.login(jsonRequest(tempMap)));

    }

    /**
     * 三方登陆验证
     */
    public static Observable thirdpartlogin2(String loginType, String thirdCode, String thirdToken) {

        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("thirdCode", thirdCode);

        tempMap.put("thirdToken", thirdToken);

        tempMap.put("sourceType", "SUT02");
        tempMap.put("countryCode", "86");
        tempMap.put("loginType", loginType);
//        tempMap.put("anonymousId", SensorsDataAPI.sharedInstance().getAnonymousId());
        return getObservable(api.login(jsonRequest(tempMap)));
    }

    /**
     * 账号注销
     */
    public static Observable withdraw(String phone, String smsCode) {

        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("phone", phone);

        tempMap.put("smsCode", smsCode);
        return getObservable(api.withdraw(jsonRequest(tempMap)));
    }

    /**
     * 提交申诉
     *
     * @return
     */
    public static Observable submitAppeal(String appealContent, String mediaType, String phone, String mediaName, String pgcEmail, String contactsPhone, String contactsName) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("mediaType", mediaType);
        tempMap.put("appealContent", appealContent);
        tempMap.put("mediaName", mediaName);
        tempMap.put("appealStatus", "0");

        if ("ugc".equals(StringUtil.setStrText(mediaType))) {
            tempMap.put("phone", phone);
        } else {
            tempMap.put("pgcEmail", pgcEmail);
            tempMap.put("contactsPhone", contactsPhone);
            tempMap.put("contactsName", contactsName);
        }
        return getObservable(api.submitAppeal(jsonRequest(tempMap)));
    }

    /**
     * 获取用户信息
     *
     * @return
     */
    public static Observable getUserInfo(String mediaId) {
        return getObservable(api.getUserInfo(mediaId));
    }


    /**
     * 验证手机号是否已注册
     */
    public static Observable verifyphonenumberisexist(String phoneNo, String country_code) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("mobile", phoneNo);
        tempMap.put("country_code", country_code);
        return getObservable(api.verifyphonenumberisexist(tempMap));
    }

    /**
     * 获取验证码
     */
    public static Observable getVerificationCode(final String ticket, final String randStr, String phoneNo, String phoneCode, String verifyType) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(phoneCode)) {
            if (phoneCode.length() > 1) {
                if ("+".equals(phoneCode.substring(0, 1))) {
                    phoneCode = phoneCode.replace("+", "");
                }
            }
        }
        tempMap.put("randStr", randStr);
        tempMap.put("ticket", ticket);
        tempMap.put("mobile", phoneNo);
        tempMap.put("countryCode", phoneCode);
        tempMap.put("type", verifyType);
        return getObservable(api.getVerificationCode(jsonRequest(tempMap)));
    }

    /**
     * 验证验证码
     */
    public static Observable testCode(String phoneNo, String verCode, String countryCode, String phoneType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("phone", phoneNo);
        tempMap.put("smsCode", verCode);
        tempMap.put("countryCode", countryCode);
        tempMap.put("type", phoneType);
        return getObservable(api.testCode(jsonRequest(tempMap)));
    }

    /**
     * 修改手机号
     */
    public static Observable changePhone(String beforePhone, String changePhone, String countryCode, String smsCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("beforePhone", beforePhone);
        tempMap.put("changePhone", changePhone);
        tempMap.put("countryCode", countryCode);
        tempMap.put("smsCode", smsCode);
        return getObservable(api.changePhone(tempMap));
    }

    /**
     * 重置密码 isEncryption  是否加密  0否1是
     */
    public static Observable resetPassword(String phoneNo, String newPwd, String confirmPwd, String code) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("phone", RSAUtils.Companion.rsaEncode(phoneNo));
        tempMap.put("newPwd", RSAUtils.Companion.rsaEncode(newPwd));
        tempMap.put("confirmPwd", RSAUtils.Companion.rsaEncode(confirmPwd));
        tempMap.put("smsCode", code);
        tempMap.put("isEncryption", 1);
        return getObservable(api.resetpassword(jsonRequest(tempMap)));
    }

    /**
     * 注册
     */
    public static Observable register(String mobile, String pwd, String country_code, String verify_code) {

        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("isEncryption", 1);
        tempMap.put("phone", RSAUtils.Companion.rsaEncode(mobile));
        tempMap.put("sourceType", Constants.SOURCETYPE);
        tempMap.put("countryCode", country_code);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("registerSource", Constants.PRODUCTCODE);
        tempMap.put("smsCode", verify_code);
        tempMap.put("password", RSAUtils.Companion.rsaEncode(pwd));
//        tempMap.put("anonymousId", SensorsDataAPI.sharedInstance().getAnonymousId());
        return getObservable(api.register(jsonRequest(tempMap)));
    }

    /**
     * oss 列表
     */
    public static Observable getOssList() {
        return getObservable(api.getOssList());
    }

    /**
     * 报纸日期列表
     * 人民日报：rmrb，海外版：rmrbhwb
     */
    public static Observable getDate(Boolean isHw) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        if (isHw) {
            tempMap.put("paperName", "rmrbhwb");
        } else {
            tempMap.put("paperName", "rmrb");
        }
        return getObservable(api.getDate(jsonRequest(tempMap)));
    }


    /**
     * 读报-目录接口
     */
    public static Observable getDirectorylist(String date, String show_width, String show_height) {
        Map<String, Object> paramsMap = new HashMap<>();
        Map<String, Object> tempMap = new HashMap<String, Object>();
        long time = System.currentTimeMillis();
        try {
            tempMap.put("paperName", "rmrb");
            tempMap.put("pjCode", "rmrb_2_201803");
            tempMap.put("time", time + "");
            tempMap.put("securitykey", Md5Util.getMD5("rmrb_2_201803" + "rmrb" + time + "ujjkidafkjjie@!&^"));
            tempMap.put("pagesSize", show_width + "x" + show_height);
            tempMap.put("date", date);
            tempMap.put("sysCode", "paper");
            // makers.addParam(paramsMap, tempMap);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return getObservable(apiPaper.getDirectorylist(tempMap));
    }

    /**
     * 读报-版面
     * paperName  人民日报：rmrb，海外版：rmrbhwb
     * "pagesSize":"984x1860" //默认值984x1860
     */
    public static Observable getNewsPaper(String date, Boolean isHw, String show_width, String show_height) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        if (isHw) {
            tempMap.put("paperName", "rmrbhwb");
        } else {
            tempMap.put("paperName", "rmrb");
        }
        tempMap.put("date", date);
        tempMap.put("pagesSize", show_width + "x" + show_height);
        return getObservable(api.getNewsPaper(jsonRequest(tempMap)));
    }

    /**
     * 读报-封面---21-08-26
     */
    public static Observable getNewsPaperCover(String date) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("date", date);
        return getObservable(api.getNewsPaperCover(jsonRequest(tempMap)));
    }


    /**
     * 读报-详情接口
     */
    public static Observable getdetail(String timestamp, String articleid) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        long time = System.currentTimeMillis();
        tempMap.put("paperName", "rmrb");
        tempMap.put("pjCode", "rmrb_2_201803");
        tempMap.put("time", time + "");
        tempMap.put("securitykey", Md5Util.getMD5("rmrb_2_201803" + "rmrb" + time + "ujjkidafkjjie@!&^"));
        tempMap.put("platform", "android");
        tempMap.put("sysCode", "paper");
        tempMap.put("articleId", articleid);
        return getObservable(apiPaper.getdetail(tempMap));
    }

    /**
     * 人民日报电子报-目录接口
     */
    public static Observable getHWDirectorylist(String currentDate, String show_width, String show_height) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        long time = System.currentTimeMillis();
        tempMap.put("paperName", "rmrbhwb");
        tempMap.put("pjCode", "rmrbhwb_2_201803");
        tempMap.put("time", time + "");
        tempMap.put("securitykey", Md5Util.getMD5("rmrbhwb_2_201803" + "rmrbhwb" + time + "ujjkidafkjjie@!&^"));
        tempMap.put("pagesSize", show_width + "x" + show_height);
        tempMap.put("date", currentDate);
        tempMap.put("sysCode", "paper");
        return getObservable(apiPaper.getHWDirectorylist(tempMap));
    }

    /**
     * 人民日报海外版电子报-版面接口
     */
    public static Observable getHWLayoutlist(String currentDate, String show_width, String show_height) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        long time = System.currentTimeMillis();
        tempMap.put("paperName", "rmrbhwb");
        tempMap.put("pjCode", "rmrbhwb_2_201803");
        tempMap.put("time", time + "");
        tempMap.put("securitykey", Md5Util.getMD5("rmrbhwb_2_201803" + "rmrbhwb" + time + "ujjkidafkjjie@!&^"));
        tempMap.put("pagesSize", show_width + "x" + show_height);
        tempMap.put("date", currentDate);
        tempMap.put("sysCode", "paper");

        return getObservable(apiPaper.getHWLayoutlist(tempMap));
    }

    /**
     * 人民日报海外版电子报-详情接口
     */
    public static Observable getHwdetail(String timestamp, String articleid) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        long time = System.currentTimeMillis();
        tempMap.put("paperName", "rmrbhwb");
        tempMap.put("pjCode", "rmrbhwb_2_201803");
        tempMap.put("time", time + "");
        tempMap.put("securitykey", Md5Util.getMD5("rmrbhwb_2_201803" + "rmrbhwb" + time + "ujjkidafkjjie@!&^"));
        tempMap.put("platform", "android");
        tempMap.put("sysCode", "paper");
        tempMap.put("articleId", articleid);

        return getObservable(apiPaper.getHwdetail(tempMap));
    }

    /**
     * 我的-修改用户信息
     */
    public static Observable getUserAmend(LoginBean loginBean) {

        Map<String, Object> tempMap = new HashMap<>();

        if (StringUtil.isNotNull(loginBean.getMediaName())) {
            tempMap.put("mediaName", loginBean.getMediaName());
        }
        if (StringUtil.isNotNull(loginBean.getGender())) {
            tempMap.put("gender", loginBean.getGender());
        }
        if (StringUtil.isNotNull(loginBean.getIcon())) {
            tempMap.put("icon", loginBean.getIcon());
        }
        if (StringUtil.isNotNull(loginBean.getAddress())) {
            tempMap.put("address", loginBean.getAddress());
        }

        if (StringUtil.isNotNull(loginBean.getAboutAuthor())) {
            tempMap.put("aboutAuthor", loginBean.getAboutAuthor());
        }

        if (StringUtil.isNotNull(loginBean.getLatitude())) {
            tempMap.put("latitude", loginBean.getLatitude());
        }
        if (StringUtil.isNotNull(loginBean.getLongitude())) {
            tempMap.put("longitude", loginBean.getLongitude());
        }
        if (StringUtil.isNotNull(loginBean.getBirthday())) {
            tempMap.put("birthday", loginBean.getBirthday());
        }
        if (StringUtil.isNotNull(loginBean.getCountryCode())) {
            tempMap.put("countryCode", loginBean.getCountryCode());
        }

        if (loginBean.getSchool() != null) {
            tempMap.put("school", loginBean.getSchool());
        }
        tempMap.put("sourceType", Constants.SOURCETYPE);

        return getObservable(api.getUserAmend(jsonRequest(tempMap), UserData.getUserInfo().getMediaId()));
    }


    /**
     * 账号与安全(三方绑定使用)
     */
    public static Observable getAuthorizationBinding(String loginType, String thirdCode, String thirdToken) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(loginType)) {
            tempMap.put("loginType", loginType);
        }
        tempMap.put("sourceType", Constants.SOURCETYPE);
        if (!TextUtils.isEmpty(thirdCode)) {
            tempMap.put("thirdCode", thirdCode);
        }
        if (!TextUtils.isEmpty(thirdToken)) {
            tempMap.put("thirdToken", thirdToken);
        }
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.getAuthorizationBinding(tempMap));
    }

    /**
     * 账号与安全(三方解绑使用)
     */
    public static Observable getAuthorizationRelieve(String loginType) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(loginType)) {
            tempMap.put("loginType", loginType);
        }
        return getObservable(api.getAuthorizationRelieve(tempMap));
    }

    /**
     * 账号与安全(三方绑定使用)
     */
    public static Observable getAuthorizationList() {
        return getObservable(api.getAuthorizationList());
    }


    public static Observable getRecommendCountry() {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("locationUse", 1);
        return getObservable(api.getRecommendCountry(tempMap));
    }

    /**
     * 我的-学校列表
     */
    public static Observable getSchool(String countryCodeThree) {
        return getObservable(api.getSchool(countryCodeThree));
    }

    /**
     * 我的-国家列表
     */
    public static Observable getCountry() {
        if (api == null) {
            createApi();
        }
        return getObservable(api.getCountry());
    }

    /**
     * 我的-热门国家列表
     */
    public static Observable getHotCountry() {
        return getObservable(api.getHotCountry());
    }

    /**
     * 留学国家列表
     */
    public static Observable getAbroadCountry() {
        return getObservable(api.getAbroadCountry());
    }


    /**
     * 我的-国外城市列表
     */
    public static Observable getProvinceUnCN(String countryCode) {
        return getObservable(api.getProvinceUnCN(countryCode));
    }

    /**
     * 我的-省份列表
     */
    public static Observable getProvince(String countryCode) {
        return getObservable(api.getProvince(countryCode));
    }

    /**
     * 我的-城市列表
     */
    public static Observable getCity(String provinceId) {
        return getObservable(api.getCity(provinceId));
    }

    /**
     * 中国+86
     */
    public static Observable getCountryCode(Double Lat, Double lon) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("lat", Lat);
        tempMap.put("lon", lon);
        return getObservable(api.getCountryCode(tempMap));
    }

    public Observable getProtocol() {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.getProtocol(tempMap));
    }

    /**
     * 我的-意见反馈
     * imeiCode  因为安全评估报告问题，不再上传
     */
    public static Observable getCoupleBack(String content, String phone, List<String> imageList, String dicKey, String dicValue) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("feedbackContent", content);
        if (UserData.getUserInfo().getMediaType().equals("pgc")) {
            tempMap.put("mediaId", UserData.getUserInfo().getMediaId());
        } else {
            tempMap.put("pgcId", UserData.getUserInfo().getMediaId());
        }
        if (imageList != null && imageList.size() > 0) {
            tempMap.put("pictureUrlList", imageList);
        }
        tempMap.put("type", dicValue);
        tempMap.put("typeName", dicKey);
        tempMap.put("clientCode", "100002");//  产品id，android端唯一
        tempMap.put("versionCode", AppUtils.getAppVersionCode(SoftApplication.softApplication));
        tempMap.put("mobile", phone);
        tempMap.put("solveStatus", "0");//反馈状态 1 已解决 0 未解决
        return getObservable(api.getCoupleBack(tempMap));
    }

    /**
     * 关注列表(好友、海客号)
     */
    public static Observable getAttention(String mediaId, String pgcId, String followedMediaType, int pageNo) {
        Map<String, Object> tempMap = new HashMap<>();
        if ("ugc".equals(StringUtil.setStrText(followedMediaType))) {
            tempMap.put("mediaId", mediaId);
        } else {
            if (StringUtil.isNotNull(pgcId)) tempMap.put("pgcId", pgcId);
        }
        tempMap.put("size", 10);
        tempMap.put("current", pageNo);
        return getObservable(api.getAttention(jsonRequest(tempMap)));
    }

    /**
     * 粉丝列表(好友、海客号)
     */
    public static Observable searchFans(String mediaId, String pgcId, int pageNo) {
        Map<String, Object> tempMap = new HashMap<>();
        if (StringUtil.isNotNull(mediaId)) {
            tempMap.put("mediaId", StringUtil.setStrText(mediaId));
        } else if (StringUtil.isNotNull(pgcId)) {
            tempMap.put("pgcId", StringUtil.setStrText(pgcId));
        }

        tempMap.put("size", 10);
        tempMap.put("current", pageNo);
        return getObservable(api.getFans(jsonRequest(tempMap)));
    }

    /**
     * 我的圈子
     */
    public Observable getMyCircle(int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("current", pageNo);
        tempMap.put("size", pageSize);

        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }
        return getObservable(api.getMyCircle(jsonRequest(tempMap)));
    }

    /**
     * 热门圈子
     */
    public Observable getHotCircle(int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("current", pageNo);
        tempMap.put("size", pageSize);
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }
        return getObservable(api.getHotCircle(jsonRequest(tempMap)));
    }

    /**
     * 全部圈子
     */
    public Observable getAllCircleNews(int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("current", pageNo);
        tempMap.put("size", pageSize);
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }
        return getObservable(api.getAllCircleNews(jsonRequest(tempMap)));
    }

    /**
     * 发现圈子  左边目录右边圈子
     */
    public static Observable getCircle(int pageNo, int pageSize, String parentId) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("parentId", parentId);
        tempMap.put("current", pageNo);
        tempMap.put("size", pageSize);

        return getObservable(api.getCircle(jsonRequest(tempMap)));
    }

    /**
     * 圈子推荐
     * 发布新鲜事 圈子弹窗
     * 发布视频  圈子弹窗
     * 发现圈子-圈子列表
     * 发布新鲜事 底部圈子推荐
     * 发布视频  底部圈子推荐
     * 20230823--宇鹏，吕杰，圈子推荐新接口新的传参方法，不再需要 recommendCode
     * 最大20条，不需要加载功能
     */
    public static Observable getCommendCircle() {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("current", 1);
        tempMap.put("size", 20);
        tempMap.put("productCode", Constants.PRODUCTCODE);

        return getObservable(api.getCommendCircle(jsonRequest(tempMap)));
    }

    /**
     * 全部圈子
     * 发布新鲜事 圈子弹窗
     * 发布视频  圈子弹窗
     * 发现圈子-圈子列表
     * 发布新鲜事 底部圈子推荐
     * 发布视频  底部圈子推荐
     * 20230823--宇鹏，吕杰，圈子推荐新接口新的传参方法，不再需要 recommendCode
     * 最大20条，不需要加载功能
     */
    public Observable getAllCircle(String searchName, int current, int size) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("current", current);
        tempMap.put("size", size);
        if (StringUtil.isNotNull(searchName)) {
            tempMap.put("word", searchName);
        }
        return getObservable(api.getAllCircle(jsonRequest(tempMap)));
    }

    /**
     * 圈子详情
     */
    public Observable getCircleDetail(String circleId) {

        Map<String, Object> tempMap = new HashMap<>();

        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }

        return getObservable(api.getCircleDetail(circleId, tempMap));
    }

    /**
     * 打卡圈子
     * followType  目前关注状态
     */
    public Observable joinCircle(String circleId, String followType) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("circleId", circleId);
        if ("1".equals(followType)) {
            tempMap.put("status", "0");
        } else {
            tempMap.put("status", "1");
        }
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }

        return getObservable(api.joinCircle(jsonRequest(tempMap)));
    }

    /**
     * 注释来自海客视频
     * 目前只用到 最全-最热-最新
     * 和宇鹏商量不加productCode
     * <p>
     * <p>
     * 这是涉及到4个接口  广场列表置顶和非置顶  关注列表  圈子关联列表
     *
     * @param current
     * @param size
     * @param circleId
     * @param sort        广场列表：置顶排序传参：squareTop,priority,squareTopTime；非置顶排序传参：releaseTimeStamp
     *                    关注列表：releaseTimeStamp
     *                    最全 ：isTop,releaseTimeStamp
     *                    最新：releaseTimeStamp，
     *                    最热：priority,releaseTimeStamp
     * @param contentType
     * @param type        0广场列表，1关注列表
     * @param isTop       1置顶，2非置顶
     */
    public Observable getCircleRelate(int current, int size, int type, int isTop, String sort, String contentType, String circleId) {

        Map<String, Object> params = new HashMap<>();
        params.put("current", current);
        params.put("size", size);
        params.put("sort", sort);
        params.put("contentType", contentType);

        if (StringUtil.isNotNull(circleId)) {
            params.put("circleId", circleId);
        } else {
            params.put("type", type);
            params.put("isTop", isTop);
        }
        return getObservable(api.getCircleRelate(jsonRequest(params)));
    }

    /**
     * @param current
     * @param size
     * @param type        1 关注列表（即喜欢）
     * @param sort        排序 releaseTimeStamp
     * @param contentType CT001,CT002,CT003,CT004,CT005,CT006,CT007,CT008,CT017
     * @return
     */
    public Observable getCircleLike(int current, int size, int type, String sort, String contentType) {

        Map<String, Object> params = new HashMap<>();
        params.put("current", current);
        params.put("size", size);
        params.put("sort", sort);
        params.put("contentType", contentType);
        params.put("type", type);
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            params.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            params.put("mediaType", "sgc");
        }
        return getObservable(api.getCircleLike(jsonRequest(params)));
    }

    /**
     * 发表新鲜事
     */

    public static Observable publish(PublishRequestBean requestBean) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("productCode", Constants.PRODUCTCODE);

        tempMap.put("content", requestBean.getContent());

        if (!StringUtil.isNotNull(requestBean.getFreshType())) {
            tempMap.put("freshType", "0");  //0新鲜事 1爆料 2转发 默认新鲜事
        } else {
            tempMap.put("freshType", requestBean.getFreshType());
        }

        if (requestBean.getTopicList() != null && requestBean.getTopicList().size() > 0) {
            tempMap.put("topicList", requestBean.getTopicList());
        }
        if (requestBean.getAtList() != null && requestBean.getAtList().size() > 0) {
            tempMap.put("atList", requestBean.getAtList());
        }

        if (requestBean.getFileList() != null && requestBean.getFileList().size() > 0) {
            tempMap.put("fileList", requestBean.getFileList());
        }

        if (requestBean.getLocation() != null) {
            tempMap.put("longitude", requestBean.getLocation().getLongitude());
            tempMap.put("latitude", requestBean.getLocation().getLatitude());
        }

        if (requestBean.getCircleBean() != null) {
            CircleBean circleBean = requestBean.getCircleBean();
            tempMap.put("circleId", circleBean.getId());
            tempMap.put("circleName", circleBean.getCircleName());
            tempMap.put("circleCover", circleBean.getCover());
        }
        if (StringUtil.isNotNull(requestBean.getRelatedId())) {
            tempMap.put("relatedType", requestBean.getRelatedType());
            tempMap.put("relatedId", requestBean.getRelatedId());
            tempMap.put("relatedTitle", requestBean.getRelatedTitle());
            tempMap.put("relatedCover", requestBean.getRelatedCover());
        }

        return getObservable(api.publish(jsonRequest(tempMap)));
    }

    /**
     * 个人页动态
     */
    public static Observable memberTopics(String memberId, String authorMemberId) {
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("memberId", memberId);
        tempMap.put("authorMemberId", authorMemberId);
        return getObservable(api.memberTopics(tempMap));
    }

    /**
     * 关注人的动态
     */
    public static Observable concernTopics(String memberId, String longitude, String latitude, int pageNo) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        if (!TextUtils.isEmpty(memberId)) {
            tempMap.put("memberId", memberId);
        }
        tempMap.put("longitude", longitude);
        tempMap.put("latitude", latitude);
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", Constants.PAGE_SIZE);

        return getObservable(api.concernTopics(tempMap));
    }

    /**
     * 我的动态详情 -
     */
    public static Observable detail(String memberId, String topicId, String longitude, String latitude) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("memberId", memberId);
        tempMap.put("topicId", topicId);
        if (!TextUtils.isEmpty(latitude)) {
            tempMap.put("latitude", latitude);
        }
        if (!TextUtils.isEmpty(longitude)) {
            tempMap.put("longitude", longitude);
        }

        return getObservable(api.detail(tempMap));
    }


    /**
     * 子评论
     */
    public static Observable smallPostList(String commentId, int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<>();
        String userid = SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid();
        if (!TextUtils.isEmpty(userid)) {
            tempMap.put("media_id", userid);
        }
        if (!TextUtils.isEmpty(commentId)) {
            tempMap.put("id", commentId);
        }
        tempMap.put("pl", pageSize);
        tempMap.put("pn", pageNo);
        return getObservable(api.smallPostList(tempMap));
    }

    /**
     * 签到
     */
    public static Observable saveSign(String memberId, String latitude, String longitude, String address, String country, String province, String city, String street) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("userId", memberId);
        if (!TextUtils.isEmpty(latitude)) {
            tempMap.put("latitude", latitude);
        }
        if (!TextUtils.isEmpty(longitude)) {
            tempMap.put("longitude", longitude);
        }
        if (!TextUtils.isEmpty(address)) {
            tempMap.put("address", address);
        }
//        if (!TextUtils.isEmpty(country)) {
//            tempMap.put("country", country);
//        }
//        if (!TextUtils.isEmpty(province)) {
//            tempMap.put("province", province);
//        }
//        if (!TextUtils.isEmpty(city)) {
//            tempMap.put("city", city);
//        }
//        if (!TextUtils.isEmpty(street)) {
//            tempMap.put("street", street);
//        }

        return getObservable(api.saveSign(tempMap));
    }

    /**
     * 首页栏目列表
     */
    public Observable column(Context mContext, String productCode) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("productCode", productCode);
        tempMap.put("productType", 1);//20240626  宇鹏吕杰，传固定值
        tempMap.put("productVersion", AppUtils.getAppVersionName(mContext));
        return getObservable(api.column(jsonRequest(tempMap)));
    }

    /**
     * 视频栏目列表
     */
    public Observable columnVideo() {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("parentColumn", 0);
        tempMap.put("channelCode", 51);
        return getObservable(api.columnVideo(jsonRequest(tempMap)));
    }

    /**
     * 视频列表顶部
     */
    public Observable getRecommendVideoTop() {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("current", 1);
        tempMap.put("size", 3);
        return getObservable(api.getRecommendVideoTop(jsonRequest(tempMap)));
    }

//    public static Observable tag(String tagId) {
//        Map<String, Object> tempMap = new HashMap<String, Object>();
//
//        if (!TextUtils.isEmpty(tagId)) {
//            tempMap.put("type", tagId);
//        }
//
//        return getObservable(api.tag(tempMap));
//    }

    /**
     * 保存栏目
     */
    public Observable saveColumn(List<NewChannelBean> cloumIds) {
        List<String> list = new ArrayList<>();
        for (NewChannelBean bean : cloumIds) {
            list.add(bean.getChannelCode());
        }
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("channelIds", list);
        return getObservable(api.saveColumn(jsonRequest(tempMap)));
    }


    /**
     * 我的足迹
     */
    public static Observable mySign(String memberId, String latitude, String longitude) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("userId", memberId);
        tempMap.put("latitude", latitude);
        tempMap.put("longitude", longitude);

        return getObservable(api.mySign(tempMap));
    }

    /**
     * 关注或取消关注请求
     *
     * @param followedMediaId   被关注人的mediaId
     * @param followedPgcId     被关注人的pgcId
     * @param followType        //关注状态 0未关注，1已关注，2互相关注 3被关注
     * @param followedMediaType 被关注用户的类型
     */
    public Observable saveConcern(String followedMediaId, String followedPgcId, String followType, String followedMediaType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("mediaId", UserData.getUserInfo().getMediaId());
        if ("0".equals(followType) || "3".equals(followType)) {
            tempMap.put("type", "1");//1是去关注
        } else {
            tempMap.put("type", "0");//0是取消关注
        }
        tempMap.put("productCode", Constants.PRODUCTCODE);

        tempMap.put("followedMediaType", followedMediaType);
        if ("ugc".equals(followedMediaType)) {
            tempMap.put("followedMediaId", followedMediaId);
        } else {
            tempMap.put("followedPgcId", followedPgcId);
        }
        return getObservable(api.sendAttention(jsonRequest(tempMap)));
    }

    public static Observable downLoadPeopleDir(Map<String, Object> tempMap) {

        return getObservable(api.getDirectorylist(tempMap));
    }

    public static Observable downLoadPeopleLayout(Map<String, Object> tempMap) {
        return getObservable(api.getLayoutlist(tempMap));
    }

    public static Observable downLoadHwDir(Map<String, Object> tempMap) {
        return getObservable(api.getHWDirectorylist(tempMap));
    }

    public static Observable downLoadHwLayout(Map<String, Object> tempMap) {
        return getObservable(api.getHWLayoutlist(tempMap));

    }

    /**
     * 点赞6.0
     * type 0 取消 1 点赞
     * relationId 内容id和评论id
     * contentType
     * 用户相关根据token已处理
     */
    public Observable up(LikeRequestBean likeOrComment) {
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() == null) {
            TransitIntent.intentLoginActivity(SoftApplication.softApplication, likeOrComment.getContentType());
            return Observable.empty();
        }

        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("sourceType", Constants.SOURCETYPE);
        tempMap.put("contentType", likeOrComment.getContentType());
        tempMap.put("relatedId", likeOrComment.getRelationId());
        tempMap.put("relatedMediaId", likeOrComment.getRelatedMediaId());
        tempMap.put("relatedMediaType", likeOrComment.getRelatedMediaType());
        tempMap.put("relatedPgcId", likeOrComment.getRelatedPgcId());
        tempMap.put("type", likeOrComment.getType());

        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }

        return getObservable(api.up(jsonRequest(tempMap)));
    }

    /**
     * 动态删除
     */
    public static Observable deleteTopic(String freshnewsId, String contentType) {
//        if (ContentServiceBusiness.VIDEO.equals(contentType)) {
//            List<String> ids = new ArrayList<>();
//            if (!TextUtils.isEmpty(freshnewsId)) {
//                ids.add(freshnewsId);
//            }
//            return deleteMyVideo(ids);
//        } else {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(freshnewsId)) {
            tempMap.put("freshnewsId", freshnewsId);
        }
        return getObservable(api.deleteTopic(tempMap));
//        }
    }

    /**
     * 动态删除(跟帖)
     */
    public static Observable deleteTopic2(String postId, String memberId) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("postId", postId);
        tempMap.put("memberId", memberId);

        LogUtils.d("参数：" + new Gson().toJson(tempMap));

        return getObservable(api.deleteTopic2(tempMap));
    }

    /**
     * 我的 数据
     */
    public static Observable myDetail(String memberId, String myId) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("memberId", memberId);
        tempMap.put("myId", myId);

        return getObservable(api.myDetail(tempMap));
    }

    /**
     * 用户详情数据(带返回关注状态)
     *
     * @param
     * @param memberId 被查看用户的ID
     */
    public static Observable personDetail(String memberId, String toMemberId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("myId", memberId);
        tempMap.put("memberId", toMemberId);
        return getObservable(api.myDetail(tempMap));
    }

    /**
     * 新闻详情
     */
    public static Observable newDetail(String newsId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("mediaId", SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid());
        return getObservable(api.newDetail(newsId, tempMap));
    }

    /**
     * 小视频详情
     *
     * @param mid
     * @return
     */
    public static Observable smallVideoDetail(String mid) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("formatContent", true);
        String userid = SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid();
        if (userid != null) {
            tempMap.put("media_id", userid);
        }
        return getObservable(api.smallVideoDetail(mid, tempMap));
    }


    /**
     * 新闻详情页收藏或取消收藏
     *
     * @param behaviorValue 1--添加收藏；0--取消收藏
     */
    public Observable newsCollection(String contentCode, String contentType, int behaviorValue, String relatedMediaId, String relatedMediaType, String relatedPgcId) {

        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() == null) {
            TransitIntent.intentLoginActivity(SoftApplication.softApplication, contentType);
            return Observable.empty();
        }

        Map<String, Object> tempMap = new HashMap<>();
        /**
         * 登录用户用token识别，游客用mediaId识别
         */
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("mediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("mediaType", "sgc");
        }

        if (Constants.TYPE_CIRCLE.equals(contentType)) {
            tempMap.put("relatedMediaId", relatedMediaId);
            tempMap.put("relatedMediaType", relatedMediaType);
            tempMap.put("relatedPgcId", relatedPgcId);
        }
        tempMap.put("contentCode", contentCode);
        tempMap.put("contentType", contentType);
        tempMap.put("behaviorValue", behaviorValue);


        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.newsCollection(jsonRequest(tempMap)));
    }

    /**
     * 我的收藏
     */
    public static Observable myCollection(int pageNo) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("current", pageNo);
        tempMap.put("size", "10");
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.myCollection(tempMap));
    }

    /**
     * 我的消息
     */
    public static Observable userMessages(String templateCode) {
        List<String> tempList = new ArrayList<>();
        //此处不能为空
        tempList.add("likeup");
        tempList.add("comment");
        tempList.add("follow");
        tempList.add("system");
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("messageType", tempList);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.userMessages(jsonRequest(tempMap)));
    }

    /**
     * 我的消息
     */
    public static Observable messageContentsPage(String messageType, String isRead, int pageNum) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        if (!TextUtils.isEmpty(messageType)) {
            tempMap.put("messageType", messageType);
            tempMap.put("readAll", 1);
        }
        tempMap.put("current", pageNum);
        tempMap.put("size", "10");
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("version", "v1");
        if (!TextUtils.isEmpty(isRead)) {
            tempMap.put("isRead", isRead);// n / y "y"表示已读,不传表示查询所有
        }

        return getObservable(api.messageContentsPage(jsonRequest(tempMap)));
    }

    public static Observable messageContents(List<String> idList) {
        return getObservable(api.messageContents(jsonRequest(idList)));
    }

    public static Observable deleteMessageContents(List<String> idList) {
        return getObservable(api.deleteMessageContents(jsonRequest(idList)));
    }

    public static Observable deleteAllMessageContents(String messageType) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("messageType", messageType);
        return getObservable(api.deleteAllMessageContents(jsonRequest(tempMap)));
    }

    /**
     * 附近的新鲜事
     */
    public static Observable nearTopics(String memberId, String longitude, String latitude, int pageNo) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        if (!TextUtils.isEmpty(memberId)) {
            tempMap.put("memberId", memberId);
        } else {
            tempMap.put("memberId", "0");
        }
        tempMap.put("longitude", NumberUtils.keepPre(longitude, 4));
        tempMap.put("latitude", NumberUtils.keepPre(latitude, 4));
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", Constants.PAGE_SIZE);
        return getObservable(api.nearTopics(tempMap));
    }

    /**
     * 附近的新鲜事
     */
    public static Observable nearTopicsNew(int current, int days, int type, String currlat, String currlng) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", current);
        tempMap.put("days", days);
        SharedPrefHelper sharedPrefHelper = SharedPrefHelper.getInstance(SoftApplication.softApplication);
        if (type == 1) {
            tempMap.put("latitude", currlat);
            tempMap.put("longitude", currlng);
        }

        String userid = sharedPrefHelper.getUserid();
        if (!TextUtils.isEmpty(userid)) {
            tempMap.put("mediaId", userid);
        }
        tempMap.put("size", 20);
        return getObservable(api.nearTopicsNew(tempMap));
    }

    /**
     * 附近的新鲜事
     */
    public static Observable nearTopicsNew() {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("current", "0");
        tempMap.put("days", "7");
        tempMap.put("latitude", "39.9231");
        tempMap.put("longitude", "116.4837");
        tempMap.put("mediaId", "118");
        tempMap.put("size", "10");


        return getObservable(api.nearTopicsNew(tempMap));
    }

    /**
     * 首页专题新闻列表
     */
    public static Observable titlSeminar() {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        return getObservable(api.titlSeminar(tempMap));
    }

    /**
     * 专题列表
     */
    public static Observable semiColumn(double longitude, double latitude, int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("longitude", longitude);
        tempMap.put("latitude", latitude);
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", pageSize);
        return getObservable(api.semiColumn(tempMap));
    }

    /**
     * 单个专题新闻列表
     */
    public static Observable singleSeminar(int specialContentId, int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<String, Object>();

        tempMap.put("specialContentId", specialContentId);
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", pageSize);

        return getObservable(api.singleSeminar(tempMap));
    }

    /**
     * 上传图片
     */
    public static Observable putBubenImage(String osKey, String[] files) {

        MultipartBody.Part[] parts = makers.getBubenImgArray(files);

        return getObservable(api.putBubenImage(parts));
    }


    /**
     * 上传图片(海外网)
     * isCompress   点击原图不压缩(上传视频的封面无原图一说)
     */
    public static Observable putImage(String[] files, Boolean isCompress) {
        MultipartBody.Part[] parts = makers.getImgArray(files, isCompress);
        return getObservable(api.putImage(parts));
    }

    /**
     * 获取意见反馈界面意见分类
     */
    public static Observable getQuestion(String indexCode, int status) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("indexCode", indexCode);
        tempMap.put("status", status);
        return getObservable(api.getQuestion(jsonRequest(tempMap)));
    }

    /**
     * 查询其他新闻
     */
    public static Observable queryOtherNews(String channelId, int pageNo) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(channelId)) {
            if (HomeFragment.SPECIAL_CHANNEL.equals(channelId)) {
                //如果是专题，不传channelId，传type
                tempMap.put("type", 12);
            } else {
                tempMap.put("channelId", channelId);
            }
        }
        tempMap.put("size", 10);
        tempMap.put("current", pageNo);
        tempMap.put("searchType", 1);
        return getObservable(api.searchNews(tempMap));
    }

    /**
     * 附近查看跟多新鲜事
     */
    public static Observable nearByNews(double longtitude, double latitude, String topLeftLon, String topLeftLat, String bottomRightLon, String bottomRightLat, int currentPage, int dayTime, String memberid) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("locLon", longtitude);
        tempMap.put("locLat", latitude);
        tempMap.put("topLeftLon", topLeftLon);
        tempMap.put("topLeftLat", topLeftLat);
        tempMap.put("bottomRightLon", bottomRightLon);
        tempMap.put("bottomRightLat", bottomRightLat);
        tempMap.put("memberId", memberid);

        tempMap.put("pageNo", currentPage);
        tempMap.put("days", dayTime);

        return getObservable(api.nearByNews(tempMap));
    }


    /**
     * 个人详情
     */
    public static Observable userTopicDetail(String umemberId, String longitude, String latitude, String memberId) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        if (!TextUtils.isEmpty(umemberId)) {
            tempMap.put("memberId", umemberId);
        }
        tempMap.put("longitude", longitude);
        tempMap.put("latitude", latitude);
        tempMap.put("memberId", memberId);

        LogUtils.d("参数：" + new Gson().toJson(tempMap));

        return getObservable(api.userTopicDetail(tempMap));
    }


    /**
     * 新闻不感兴趣(新增)
     */
    public static Observable newsUninterest(String contentId, String contentType, String keywords, String uninterestedCodes) {
        Map<String, Object> tempMap = new HashMap<>();
        String memberId = SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid();
        if (!TextUtils.isEmpty(memberId)) {
            tempMap.put("mediaId", memberId);
        }
        tempMap.put("contentId", contentId);
        tempMap.put("otherReason", keywords);
        tempMap.put("status", 1);
        tempMap.put("contentType", contentType);
        if (!TextUtils.isEmpty(uninterestedCodes)) {
            tempMap.put("uninterestedItemCode", uninterestedCodes);
        }
        return getObservable(api.newsUninterest(jsonRequest(tempMap)));
    }

    /**
     * 广告系统不感兴趣(新增)
     */
    public static Observable newsUninterestAdvert(String contentId) {
        UserBean userInfo = UserData.getUserInfo();
        Map<String, Object> tempMap = new HashMap<>();
        if (userInfo != null) {
            tempMap.put("mediaId", userInfo.getMediaId());
            tempMap.put("mediaType", userInfo.getMediaType());
        }
        tempMap.put("contentId", contentId);
        return getObservable(api.uninterestAd(jsonRequest(tempMap)));
    }

    /**
     * 广告统计系统的点击埋点
     */
    public static Observable advertStatisticsClick(String positionId, long orderId, int materialId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("positionId", positionId);
        tempMap.put("orderId", orderId);
        tempMap.put("materialId", materialId);
        return getObservable(apiAdStatistics.getAdVertStatisticsClick(tempMap));
    }
    /**
     * 广告统计系统的阅读埋点-针对图文的
     */
    public static Observable advertStatisticsRead(String positionId, long orderId, int materialId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("positionId", positionId);
        tempMap.put("orderId", orderId);
        tempMap.put("materialId", materialId);
        return getObservable(apiAdStatistics.advertStatisticsRead(tempMap));
    }
    /**
     * 广告统计系统的阅读埋点-针对视频的
     */
    public static Observable advertStatisticsPlay(String positionId, long orderId, int materialId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("positionId", positionId);
        tempMap.put("orderId", orderId);
        tempMap.put("materialId", materialId);
        return getObservable(apiAdStatistics.advertStatisticsPlay(tempMap));
    }
    /**
     * 广告统计系统的有效阅读埋点
     */
    public static Observable advertStatisticsValidRead(String positionId, long orderId, int materialId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("positionId", positionId);
        tempMap.put("orderId", orderId);
        tempMap.put("materialId", materialId);
        return getObservable(apiAdStatistics.advertStatisticsValidRead(tempMap));
    }

    /*媒体号搜索*/

    public Observable searchMedia(String searchType, String word, int pageNo) {
        return searchMedia(searchType, word, "", pageNo, 10);
    }

    public Observable searchMedia(String searchType, String word, String mediaId, int pageNo, int pageSize) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("searchType", searchType);
        tempMap.put("word", word);
        tempMap.put("mediaId", mediaId);
        tempMap.put("current", pageNo);
        tempMap.put("size", pageSize);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("mediaIsFollowReturnSwitch", true);
        tempMap.put("mediaIsBlackReturnSwitch", true);

        tempMap.put("notIsPartner", 1);//过滤白名单
        //        tempMap.put("notIsIdentification", 0);//过滤pgc未认证   2020.10.28为了显示马甲号，这个字段不再传-付轩 20210425 关注按钮暂时显示
        return getObservable(api.searchMedia(jsonRequest(tempMap)));
    }

    public Observable searchMediainfo(String searchType, String mediaId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("searchType", searchType);
        tempMap.put("mediaId", mediaId);
        tempMap.put("size", 1);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("mediaIsFollowReturnSwitch", true);
        tempMap.put("mediaIsBlackReturnSwitch", true);
        tempMap.put("mediaCountReturnSwitch", true);
        return getObservable(api.searchMediainfo(jsonRequest(tempMap)));
    }


    public Observable refreshToken(String refreshToken) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("refreshToken", refreshToken);
        tempMap.put("sourceType", Constants.SOURCETYPE);
        return getObservable(api.refreshToken(jsonRequest(tempMap)));
    }

    public static Observable getPgcLogin(String email, String password, String pgcId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("email", email);
        tempMap.put("password", password);
        tempMap.put("sourceType", "SUT02");
        if (pgcId != null) {
            tempMap.put("pgcId", Integer.parseInt(pgcId));
        }
        return getObservable(api.getPgcLogin(jsonRequest(tempMap)));
    }


    /**
     * 搜索历史/热词推荐
     */
    public Observable searchHotWordData() {
        return getObservable(api.searchHotWordData(Constants.PRODUCTCODE));
    }

    /**
     * 我的历史记录
     */
    public static Observable getMyHistoryData(int current, int size, String relatedType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("size", size);
        tempMap.put("current", current);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("relatedType", relatedType);

        tempMap.put("mediaIsFollowReturnSwitch", true);
        tempMap.put("contentCountReturnSwitch", true);
        tempMap.put("contentUpReturnSwitch", true);
        tempMap.put("contentCollectReturnSwitch", true);
        tempMap.put("commentReturnSwitch", true);
        return getObservable(api.getMyHistoryData(jsonRequest(tempMap)));
    }

    /**
     * 删除我的历史记录
     */
    public static Observable deleteMyHistoryData(String ids) {
        Map<String, Object> tempMap = new HashMap<>();
        if (StringUtil.isNotNull(ids)) {
            tempMap.put("ids", ids);
        } else {
            tempMap.put("ids", "all");
        }
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.deleteMyHistoryData(jsonRequest(tempMap)));
    }

    /**
     * 删除搜索历史记录
     */
    public static Observable deleteHistoryData(String searchId, String memberId) {
        return getObservable(api.deleteHistoryData(searchId));
    }

    /**
     * 专题详情
     */
    public static Observable categoryDetail(String specialId) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(specialId)) {
            tempMap.put("special_id", specialId);
        }
        tempMap.put("size", "5");
        return getObservable(api.categoryDetail(tempMap));
    }

    /**
     * 视频列表专题卡片
     * android和 ios获取结果不同，不必纠结，sort非必传  20240530
     */
    public Observable getSpecialVideo(int pageNo, int pageSize, String sort) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", pageNo);
        tempMap.put("size", pageSize);
        tempMap.put("sort", sort);
        tempMap.put("productCode", "PRD002");
        return getObservable(api.getSpecialVideo(jsonRequest(tempMap)));
    }

    /**
     * 专题查看更多
     */
    public static Observable specialMoreNews(String specialCode, int pageNo, int size) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(specialCode)) {
            tempMap.put("column_id", specialCode);
        }
        tempMap.put("current", pageNo);
        tempMap.put("size", size);
        return getObservable(api.specialMore(tempMap));
    }

    public static Observable visitorLogin(Context mContext) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("loginType", "login-009");
        tempMap.put("deviceNo", DeviceUtils.INSTANCE.getDeviceId(mContext));
        tempMap.put("product", Constants.PRODUCTCODE);
        tempMap.put("sourceType", Constants.SOURCETYPE);
        return getObservable(api.login(jsonRequest(tempMap)));
    }

    /**
     * 用户协议
     */
    public static Observable getProductProtocol() {
        return getObservable(api.getProductProtocol(Constants.PRODUCTCODE));
    }

    public static Observable getUrlsByIds(String ids) {
        Map<String, Object> tempMap = new HashMap<String, Object>();
        tempMap.put("imgIds", ids);
        return getObservable(api.getUrlsByIds(tempMap));
    }


    /**
     * app升级
     */
    public Observable appUpdate() {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("versionCode", AppUtils.getAppVersionCode(SoftApplication.softApplication));
        tempMap.put("versionName", AppUtils.getAppVersionName(SoftApplication.softApplication));
        return getObservable(api.appUpdate(jsonRequest(tempMap)));
    }

    /**
     * 举报
     * <p>
     * reportType举报类型（RT01：内容，RT02：海客号）
     *
     * @return
     */
    public static Observable report(ReportRequestBean reportRequestBean) {
        Map<String, Object> tempMap = new HashMap<>();
        if (reportRequestBean != null) {
            tempMap.put("productCode", Constants.PRODUCTCODE);
            tempMap.put("reportType", "RT01");
            tempMap.put("contentType", reportRequestBean.getContentType());
            if (!TextUtils.isEmpty(reportRequestBean.getContentId())) {
                tempMap.put("contentId", reportRequestBean.getContentId());
            }
            if (!TextUtils.isEmpty(reportRequestBean.getReportReason())) {
                tempMap.put("reportReason", reportRequestBean.getReportReason());
            }
            if (!TextUtils.isEmpty(reportRequestBean.getReportedMediaId())) {
                tempMap.put("reportedMediaId", reportRequestBean.getReportedMediaId());
            }
            if (!TextUtils.isEmpty(reportRequestBean.getReportedPgcId())) {
                tempMap.put("reportedPgcId", reportRequestBean.getReportedPgcId());
            }
            if (!TextUtils.isEmpty(reportRequestBean.getReportedMediaType())) {
                tempMap.put("reportedMediaType", reportRequestBean.getReportedMediaType());
            }
        }
        return getObservable(api.report(jsonRequest(tempMap)));
    }

    /**
     * 广告举报
     *
     * @return
     */
    public static Observable reportAd(ReportRequestBean reportRequestBean) {
        Map<String, Object> tempMap = new HashMap<>();
        if (reportRequestBean != null) {
            if (!TextUtils.isEmpty(reportRequestBean.getReportReason())) {
                tempMap.put("reportReason", reportRequestBean.getReportReason());
            }
            if (!TextUtils.isEmpty(reportRequestBean.getContentId())) {
                tempMap.put("orderId", reportRequestBean.getContentId());
            }
            UserBean userInfo = UserData.getUserInfo();
            if (userInfo != null) {
                tempMap.put("reportId", StringUtil.setStrText(userInfo.getMediaId()));
                tempMap.put("reporterName", StringUtil.setStrText(userInfo.getName()));
                tempMap.put("productId", "100002");
                String oaid = "00000000-0000-0000-0000-000000000000";
                if (AdvertOutBean.oaid != null) {
                    oaid = AdvertOutBean.oaid;
                }
                tempMap.put("deviceNo", oaid);
            }
        }
        return getObservable(api.reportAd(jsonRequest(tempMap)));
    }

    /**
     * 主题色
     */
    public static Observable themeColor() {
        return getObservable(api.checkThemeColor("PRD001"));//100002   产品id，android端唯一
    }

    /**
     * 事件聚合
     */
    public static Observable eventContents(String memberId, double topLeftLon, double topLeftLat, double bottomRightLon, double bottomRightLat, int days) {
        Map<String, Object> tempMap = new HashMap<>();
        if (memberId != null) {
            tempMap.put("memberId", memberId);
        }
        tempMap.put("topLeftLon", topLeftLon);
        tempMap.put("topLeftLat", topLeftLat);
        tempMap.put("bottomRightLon", bottomRightLon);
        tempMap.put("bottomRightLat", bottomRightLat);
        tempMap.put("days", days);
        return getObservable(api.eventContent(tempMap));
    }

    /**
     * 事件轨迹
     */
    public static Observable trajectoryContents(String userid, long eventId, int topicRequired, Integer pageNo, Integer pageSize, double longitude, double latitude) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("memberId", userid);
        tempMap.put("eventId", eventId);
        tempMap.put("topicRequired", topicRequired);
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", pageSize);
        tempMap.put("longitude", longitude);
        tempMap.put("latitude", latitude);

        return getObservable(api.trajectoryContent(tempMap));
    }

    public static Observable eventFollow(String memberId, long eventId, int isCollecting) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("memberId", memberId);
        tempMap.put("eventId", eventId);
        tempMap.put("isCollecting", isCollecting);
        return getObservable(api.eventFollow(tempMap));
    }

    // create by lugq
    public static Observable mapIndex(String memberId, String locLon, String locLat, String topLeftLon, String topLeftLat, String bottomRightLon, String bottomRightLat, String scale, String days, String pageNo, String pageSize) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(memberId)) {
            tempMap.put("memberId", memberId);
        }
        tempMap.put("locLon", locLon);
        tempMap.put("locLat", locLat);
        tempMap.put("topLeftLon", topLeftLon);
        tempMap.put("topLeftLat", topLeftLat);
        tempMap.put("bottomRightLon", bottomRightLon);
        tempMap.put("bottomRightLat", bottomRightLat);
        tempMap.put("scale", scale);
        tempMap.put("days", days);
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", pageSize);
        return getObservable(api.mapIndex(tempMap));
    }


    // create by lugq
    public static Observable nearPeoplesNew(String memberId, Double locLon, Double locLat, String topLeftLon, String topLeftLat, String bottomRightLon, String bottomRightLat, String scale, int days, int pageNo) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("memberId", memberId);
        tempMap.put("locLon", locLon);
        tempMap.put("locLat", locLat);
        tempMap.put("topLeftLon", topLeftLon);
        tempMap.put("topLeftLat", topLeftLat);
        tempMap.put("bottomRightLon", bottomRightLon);
        tempMap.put("bottomRightLat", bottomRightLat);
        tempMap.put("scale", scale);
        tempMap.put("days", days);
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", 10);
        return getObservable(api.nearbyPeople(tempMap));
    }

    /**
     * 热点新闻精选
     *
     * @param pageNo
     * @param pageSize
     * @return
     */
    public static Observable hotNewsSelect(int pageNo, int pageSize, double currentLongitude, double currentLatitude) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("pageNo", pageNo);
        tempMap.put("pageSize", pageSize);
        tempMap.put("longitude", currentLongitude);
        tempMap.put("latitude", currentLatitude);
        return getObservable(api.hotNewsSelect(tempMap));
    }

    /**
     * 批量删除收藏
     *
     * @param
     * @return
     */
    public static Observable deleteCollections(String contentCodes) {
        return getObservable(api.deleteCollections(contentCodes));
    }

    public static Observable message() {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("messageType", "follow,likeup,comment,system");
        return getObservable(api.message(tempMap));
    }


    public static Observable messageDetail(String userCode, String messageType) {
        TreeMap treeMap = new TreeMap();
        treeMap.put("userCode", userCode);
        treeMap.put("messageType", messageType);
        treeMap.put("size", 500);
        return getObservable(api.messageDetail(treeMap));
    }

    public static Observable messageDelete(String ids) {
        return getObservable(api.messageDelete(ids));
    }

    /**
     * 获取媒体号的小视频
     *
     * @param media_id
     * @param pageNum
     * @param status
     * @param pageSize
     * @return
     */
    public static Observable mediaVideo(String media_id, int pageNum, String status, int pageSize) {
        if (media_id.equals(SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid())) {
            return myVideo(media_id, pageNum, status, pageSize);
        }
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(media_id)) {
            tempMap.put("mediaId", media_id);
        }
        tempMap.put("pageNum", pageNum);
        tempMap.put("pageSize", pageSize);
        if (!TextUtils.isEmpty(status)) {
            tempMap.put("status", status);
        }
        tempMap.put("contentType", 2);
        return getObservable(api.smallVideo(jsonRequest(tempMap)));
    }

    public static Observable myVideo(String media_id, int pageNum, String status, int pageSize) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(media_id)) {
            tempMap.put("media_id", media_id);
        }
        tempMap.put("page_num", pageNum);
        tempMap.put("page_size", pageSize);
        if (!TextUtils.isEmpty(status)) {
            tempMap.put("status", status);
        }
        return getObservable(api.myVideo(tempMap));
    }


    /**
     * 海客新闻6.0需要的评论接口，上面这个删除
     *
     * @return
     */
    public Observable sendComment(CommentRequestBean requestBean) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("contentType", requestBean.getContentType());
        tempMap.put("relatedId", requestBean.getRelatedId());
        String relatedTitle = StringUtil.setStrText(requestBean.getRelatedTitle());
        if (relatedTitle.length() > 100) {
            relatedTitle = relatedTitle.substring(0, 100);
        }
        tempMap.put("relatedTitle", relatedTitle);
        tempMap.put("relatedCover", requestBean.getRelatedCover());
        tempMap.put("relatedPgcId", requestBean.getRelatedPgcId());
        tempMap.put("relatedMediaId", requestBean.getRelatedMediaId());
        tempMap.put("relatedMediaType", requestBean.getRelatedMediaType());
        tempMap.put("content", requestBean.getContent());
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("sourceType", "SUT02");
        tempMap.put("isAuthor", requestBean.getIsAuthor());
        if (!TextUtils.isEmpty(requestBean.getAddress())) {
            tempMap.put("address", requestBean.getAddress());
        }
        if (requestBean.getLongitude() > 0) {
            tempMap.put("longitude", requestBean.getLongitude());
        }
        if (requestBean.getLatitude() > 0) {
            tempMap.put("latitude", requestBean.getLatitude());
        }
        return getObservable(api.sendComment(jsonRequest(tempMap)));

    }

    /**
     * 发布闪评接口
     *
     * @return
     */
    public Observable sendFlashComment(CommentRequestBean requestBean) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("productCode", requestBean.getProductCode());
        tempMap.put("sourceType", requestBean.getSourceType());
        tempMap.put("mediaId", requestBean.getMediaId());
        tempMap.put("mediaType", requestBean.getMediaType());
        tempMap.put("contentType", requestBean.getContentType());
        tempMap.put("relatedId", requestBean.getRelatedId());
        tempMap.put("relatedMediaId", requestBean.getRelatedMediaId());
        tempMap.put("relatedPgcId", requestBean.getRelatedPgcId());
        tempMap.put("relatedMediaType", requestBean.getRelatedMediaType());
        tempMap.put("flashCommentId", requestBean.getFlashCommentId());
        tempMap.put("isAuthor", requestBean.getIsAuthor());
        if (!TextUtils.isEmpty(requestBean.getAddress())) {
            tempMap.put("address", requestBean.getAddress());
        }
        if (requestBean.getLongitude() > 0) {
            tempMap.put("longitude", requestBean.getLongitude());
        }
        if (requestBean.getLatitude() > 0) {
            tempMap.put("latitude", requestBean.getLatitude());
        }
        return getObservable(api.sendFlashComment(jsonRequest(tempMap)));

    }

    /**
     * @param messageType 1：新增关注 2：收到的赞 3：评论回复 4：活动提醒 5：验证消息模板
     * @param sendType    1：发 2：回（对评论进行评论）
     * @return
     */
    private static Observable behavior(String parameter, String serviceUrl, String method, String toUser, String contentId, int messageType, int sendType) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(parameter)) {
            tempMap.put("parameter", parameter);
        }
        if (!TextUtils.isEmpty(serviceUrl)) {
            tempMap.put("serviceUrl", serviceUrl);
        }
        if (!TextUtils.isEmpty(method)) {
            tempMap.put("method", method);
        }
        SharedPrefHelper sharedPrefHelper = SharedPrefHelper.getInstance(SoftApplication.softApplication);
        if (!TextUtils.isEmpty(sharedPrefHelper.getAvatar())) {
            tempMap.put("fromUserAvatar", sharedPrefHelper.getAvatar());
        }
        if (!TextUtils.isEmpty(sharedPrefHelper.getUsername())) {
            tempMap.put("fromUserName", sharedPrefHelper.getUsername());
        }
        if (!TextUtils.isEmpty(sharedPrefHelper.getUserid())) {
            tempMap.put("userCode", sharedPrefHelper.getUserid());
        }
        if (!TextUtils.isEmpty(contentId)) {
            tempMap.put("contentId", contentId);
        }
        if (!TextUtils.isEmpty(toUser)) {
            tempMap.put("toUser", toUser);
        }
        tempMap.put("messageType", messageType);
        tempMap.put("sendType", sendType);
        tempMap.put("showType", 1);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.behavior(jsonRequest(tempMap)));
    }

    public static Observable deleteComment(String id) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("id", id);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.deleteComment(id));
    }

    public static Observable updateUser(String userid, Object ext, double latitude, double longitude) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("media_id", userid);
        tempMap.put("position_lat", latitude + "");
        tempMap.put("position_lng", longitude + "");
        tempMap.put("status", 1);
        tempMap.put("sign_time", System.currentTimeMillis());

        return getObservable(api.updateUser(tempMap));
    }


    /**
     * @param searchText
     * @param size
     * @param size       productCode 新闻--PRD001；视频PRD002
     * @return
     */
    public static Observable searchHuati(String searchText, int size, int current) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("title", searchText);
        tempMap.put("size", 10);
        tempMap.put("current", current);
        return getObservable(api.searchHuati(jsonRequest(tempMap)));
    }

    /**
     * 推荐接口
     *
     * @param recommendCode 0 所有内容,1 海客新闻,2 海客新闻视频，3海客视频
     * @param action        0下拉，1上拉
     * @return
     */
    public Observable recommendVideo(int current, String lastTime, int recommendCode, int action) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", current);
        tempMap.put("size", 10);
        tempMap.put("lastTime", lastTime);
        tempMap.put("action", action);
        tempMap.put("productCode", Constants.PRODUCTCODE);

        tempMap.put("recommendCode", recommendCode);
        UserBean userInfo = UserData.getUserInfo();
        if (userInfo != null) {
            tempMap.put("userId", userInfo.getMediaId());
            tempMap.put("userType", userInfo.getMediaType());
        }

//        20230823   新换了一个接口，不再传位置
//        UNBDLocationUtil instance = UNBDLocationUtil.getInstance();
//        Location locations = instance.getLocations(activity);
//        if (locations != null) {
//            tempMap.put("longitude", locations.getLongitude());
//            tempMap.put("latitude", locations.getLatitude());
//        }
//        if (StringUtil.isNotNull(countryCode)) {
//            tempMap.put("countryCode", countryCode);
//        }
//        tempMap.put("deviceId", AppUtils.getImei(SoftApplication.softApplication));用户点击同意收集个人信息之前就请求了，容易被拒
        return getObservable(api.recommend(jsonRequest(tempMap)));
    }

    /**
     * 首页推荐接口---20230519  改用这个作为首页推荐接口
     *
     * @param recommendCode 0 所有内容,1 海客新闻,2 海客新闻视频，3海客视频
     * @param action        0下拉，1上拉
     * @return
     */
    public Observable recommendList(Activity acitity, int current, int action, String lastTime, int recommendCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("sort", "priority,releaseTimeStamp");
        tempMap.put("current", current);
        tempMap.put("size", 20);
        tempMap.put("action", action);
        tempMap.put("lastTime", lastTime);
        UserBean userInfo = UserData.getUserInfo();
        if (userInfo != null) {
            if ("pgc".equals(userInfo.getMediaType())) {
                tempMap.put("userId", userInfo.getMediaId());
                tempMap.put("userType", "pgc");
            } else {
                tempMap.put("userId", userInfo.getMediaId());
                tempMap.put("userType", "ugc");
            }
        }
        tempMap.put("recommendCode", recommendCode);
        tempMap.put("contentType", "CT001,CT002,CT003,CT004,CT005,CT007,CT008");

//        UNBDLocationUtil instance = UNBDLocationUtil.getInstance();
//        Location locations = instance.getLocations(acitity);
//        if (locations != null) {
//            tempMap.put("longitude", locations.getLongitude());
//            tempMap.put("latitude", locations.getLatitude());
//        }

//        tempMap.put("deviceId", AppUtils.getImei(SoftApplication.softApplication));用户点击同意收集个人信息之前就请求了，容易被拒
        return getObservable(api.recommendList(jsonRequest(tempMap)));
    }

    /**
     * 视频详情列表
     *
     * @return
     */
    public Observable recommendVideoList(int current, int size, String contentCode, String contentType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", current);
        tempMap.put("size", size);
        tempMap.put("contentCode", contentCode);
        tempMap.put("contentType", contentType);

        return getObservable(api.recommendVideoList(jsonRequest(tempMap)));
    }

    /**
     * 首页推荐置顶接口---20230519
     *
     * @param recommendCode 0 所有内容,1 海客新闻,2 海客新闻视频，3海客视频
     * @return
     */
    public Observable recommendTop(int recommendCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", 1);
        tempMap.put("size", "100");
        UserBean userInfo = UserData.getUserInfo();
        if (userInfo != null) {
            if ("pgc".equals(userInfo.getMediaType())) {
                tempMap.put("userId", userInfo.getMediaId());
                tempMap.put("userType", "pgc");
            } else {
                tempMap.put("userId", userInfo.getMediaId());
                tempMap.put("userType", "ugc");
            }
        }
        tempMap.put("recommendCode", recommendCode);
        tempMap.put("contentType", "CT001,CT002,CT003,CT004,CT005,CT007,CT008");
        return getObservable(api.recommendTop(jsonRequest(tempMap)));
    }

    public Observable createHuati(String title, String cover, double longitude, double latitude) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("title", title);
        tempMap.put("cover", cover);
        tempMap.put("priority", 0);
        tempMap.put("isTop", 0);
        tempMap.put("longitude", longitude);
        tempMap.put("latitude", latitude);
        tempMap.put("jumpType", "n");
        tempMap.put("partakeStatus", "1");
        tempMap.put("sourceType", Constants.SOURCETYPE);
        return getObservable(api.createHuati(jsonRequest(tempMap)));
    }


    public static Observable huati(String topicId, int currentPage) {
        Map<String, Object> tempMap = new HashMap<>();
        if (!TextUtils.isEmpty(topicId)) {
            tempMap.put("topicId", topicId);
        }
        String mediaId = SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid();
        if (!TextUtils.isEmpty(mediaId)) {
            tempMap.put("mediaId", mediaId);
        }
        tempMap.put("current", currentPage);
        tempMap.put("size", 30);
        return getObservable(api.huati2(tempMap));
    }

    public static Observable getHuatiDetail(String topicId) {
        return getObservable(api.getHuatiDetail(topicId));
    }

    /**
     * 查询各种类型数据  查询类型
     * channelId   根据频道搜索
     * ids  id列表，逗号分隔
     *
     * @param pageNum     页码
     * @param contentType 类型
     * @param channelId   栏目id------传参channelCode给channelId，而不是columnId---付轩，银铃，刘晋，威岩
     * @param word        搜索关键字
     * @param circleId    圈子id--传这个代表查询圈子最新的列表
     * @param sort        排序方式--地址和时间
     * @param ids         查询详情使用
     * @param baseSwitch  开关
     * @return
     */

    public Observable queryAllType(int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String ids, BaseSwitch baseSwitch) {
        return getObservable(api.queryAllType(jsonRequest(getMap(pageNum, contentType, channelId, columnId, word, circleId, sort, ids, "", baseSwitch))));
    }

    public Observable queryAllDiscoverType(Context context, int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String ids, String templateType, BaseSwitch baseSwitch) {
        Map<String, Object> objectMap = getMap(pageNum, contentType, channelId, columnId, word, circleId, sort, ids, "", baseSwitch);
        if (UNBDLocationUtil.getInstance() != null) {
            UNBDLocationUtil instance = UNBDLocationUtil.getInstance();
            Location locations = instance.getLocations(context);
            if (locations != null) {
                if (locations.getLatitude() > 0) {
                    objectMap.put("lat", locations.getLatitude());
                }
                if (locations.getLongitude() > 0) {
                    objectMap.put("lon", locations.getLongitude());
                }
            }
        }
        if (!TextUtils.isEmpty(templateType) && (templateType.equals("freshNearby") || templateType.equals("discover"))) {
            objectMap.put("distance", 200);
            objectMap.put("distanceUnit", "km");
        }

        return getObservable(api.queryAllType(jsonRequest(objectMap)));
    }

    public Observable queryDetail(String contentType, String mediaType, String mediaId, String pgcId, String ids, BaseSwitch baseSwitch) {
        Map<String, Object> map = getMap(1, contentType, "", "", "", "", "", ids, "", baseSwitch);
        map = setMapUser(map, contentType, mediaType, mediaId, pgcId);
        return getObservable(api.queryAllType(jsonRequest(map)));
    }

    public Observable queryHuatiDetail(int pageNum, String contentType, String relatedTopicId, String word, BaseSwitch baseSwitch) {
        return getObservable(api.queryAllType(jsonRequest(getMap(pageNum, contentType, "", "", word, "", "", "", relatedTopicId, baseSwitch))));
    }

    public Observable queryAllType(int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String ids, String mediaId, String mediaType, BaseSwitch baseSwitch) {
        Map<String, Object> map = getMap(pageNum, contentType, channelId, columnId, word, circleId, sort, ids, "", baseSwitch);
        map = setMapUser(map, contentType, mediaType, mediaId, mediaId);
        return getObservable(api.queryAllType(jsonRequest(map)));
    }


    public Observable queryHotCircle(int pageNum, String circleId, String sort, String ids, BaseSwitch baseSwitch) {
        Map<String, Object> map = getMap(pageNum, " CT001,CT002,CT003,CT004,CT005,CT007,CT008", "", "", "", circleId, sort, ids, "", baseSwitch);
        if (UserData.getUserInfo() != null) {
            if (StringUtil.isNotNull(UserData.getUserInfo().getMediaType())) {
                map.put("mediaType", UserData.getUserInfo().getMediaType());
                if ("ugc".equals(UserData.getUserInfo().getMediaType())) {
                    if (StringUtil.isNotNull(UserData.getUserInfo().getMediaId())) {
                        map.put("mediaId", UserData.getUserInfo().getMediaId());
                    }
                } else {
                    if (StringUtil.isNotNull(UserData.getUserInfo().getMediaId())) {
                        map.put("pgcId", UserData.getUserInfo().getMediaId());
                    }
                }
            }
        }

        return getObservable(api.queryHotCircle(jsonRequest(map)));
    }

    public Observable advertOut(String channelId) {
        Map<String, Object> tempMap = new HashMap<>();
        if (StringUtil.isNotNull(channelId)) {
            tempMap.put("channelId", channelId);
        }
        return getObservable(api.advertOut(tempMap));
    }


    private Map<String, Object> getMap(int pageNum, String contentType, String channelId, String columnId, String word, String circleId, String sort, String ids, String relatedTopicId, BaseSwitch baseSwitch) {

        Map<String, Object> tempMap = getBaseSwitch(baseSwitch);

        tempMap.put("current", pageNum);
        tempMap.put("size", 10);
        if (StringUtil.isNotNull(ids)) {
            tempMap.put("ids", ids);
        } else {
            tempMap.put("productCode", Constants.PRODUCTCODE);
        }
        if (StringUtil.isNotNull(contentType)) tempMap.put("contentType", contentType);
        if (StringUtil.isNotNull(word)) tempMap.put("word", word);
        if (StringUtil.isNotNull(channelId))
            tempMap.put("channelId", channelId);//传参channelCode给channelId，而不是columnId---付轩，银铃，刘晋，威岩
        if (StringUtil.isNotNull(columnId))
            tempMap.put("columnId", columnId);//传参channelCode给channelId，而不是columnId---付轩，银铃，刘晋，威岩
        if (StringUtil.isNotNull(relatedTopicId)) tempMap.put("relatedTopicId", relatedTopicId);
        if (StringUtil.isNotNull(sort)) {
            if ("distance".equals(sort)) {
                UNBDLocationUtil instance = UNBDLocationUtil.getInstance();
                if (instance.getLocations(SoftApplication.softApplication) != null) {
                    Location locations = instance.getLocations(SoftApplication.softApplication);
                    tempMap.put("lon", locations.getLongitude());
                    tempMap.put("lat", locations.getLatitude());
                    tempMap.put("sort", sort);
                }
            } else {
                tempMap.put("sort", sort);
            }
        } else {
            tempMap.put("sort", "releaseTime");
        }
        if (StringUtil.isNotNull(circleId)) tempMap.put("relatedCircleId", circleId);


        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("currentMediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("currentMediaType", "sgc");
        }

        return tempMap;
    }

    private Map<String, Object> getBaseSwitch(BaseSwitch baseSwitch) {

        Map<String, Object> tempMap = new HashMap<>();
        if (baseSwitch != null) {
            tempMap.put("mediaIsFollowReturnSwitch", baseSwitch.isFollowSwitch);
            tempMap.put("mediaIsBlackReturnSwitch", baseSwitch.isBlackSwitch);
            tempMap.put("contentCountReturnSwitch", baseSwitch.countSwitch);
            tempMap.put("contentUpReturnSwitch", baseSwitch.upSwitch);
            tempMap.put("contentCollectReturnSwitch", baseSwitch.collectSwitch);
            tempMap.put("commentReturnSwitch", baseSwitch.commentSwitch);
            tempMap.put("replyReturnSwitch", baseSwitch.replySwitch);
            tempMap.put("breakingReturnSwitch", baseSwitch.breakingSwitch);
            tempMap.put("filterFollowSwitch", baseSwitch.filterFollowSwitch);
            tempMap.put("filterBlackSwitch", baseSwitch.filterBlackSwitch);
            tempMap.put("contentRemindReturnSwitch", baseSwitch.remindSwitch);
        }
        return tempMap;
    }

    /**
     * productCode  PRD001改成PRD002，合并后，直播只看海客视频的
     *
     * @param pageNum
     * @param size
     * @param contentType
     * @param ids
     * @param baseSwitch
     * @return
     */
    public Observable queryLiveNews(int pageNum, int size, String contentType, String ids, BaseSwitch baseSwitch) {
        Map<String, Object> tempMap = getBaseSwitch(baseSwitch);
        /**
         * 只针对直播排序，传俩值
         */
        tempMap.put("sort", "priority,createTime");
        tempMap.put("current", pageNum);
        tempMap.put("contentType", contentType);
        tempMap.put("size", size);
        tempMap.put("productCode", "PRD001");
        if (StringUtil.isNotNull(ids)) {
            tempMap.put("ids", ids);
        }

        return getObservable(api.queryLiveType(jsonRequest(tempMap)));
    }

    /**
     * 直播发送消息
     * 接口按张威的文档走，中原的文档字段有出入
     */
    public Observable sendLiveMessage(String json) {
        LiveMessageBean liveMessageBean = (new Gson()).fromJson(json, LiveMessageBean.class);
        Map<String, Object> tempMap = new HashMap<>();

        tempMap.put("isAuthor", liveMessageBean.getIsAuthor());
        tempMap.put("liveId", liveMessageBean.getLiveId());
        tempMap.put("barrageType", liveMessageBean.getBarrageType());
        tempMap.put("chatroomId", liveMessageBean.getChatroomId());
        tempMap.put("productCode", liveMessageBean.getProductCode());
        tempMap.put("sourceType", liveMessageBean.getSourceType());
        tempMap.put("liveName", liveMessageBean.getLiveName());
        tempMap.put("mediaId", liveMessageBean.getMediaId());
        tempMap.put("pgcId", liveMessageBean.getPgcId());
        tempMap.put("mediaType", liveMessageBean.getMediaType());
        tempMap.put("mediaName", liveMessageBean.getMediaName());
        tempMap.put("mediaGender", liveMessageBean.getMediaGender());
        tempMap.put("mediaIcon", liveMessageBean.getMediaIcon());
        tempMap.put("barrageContent", liveMessageBean.getBarrageContent());
        tempMap.put("mediaIsIdentification", 0);
        tempMap.put("mediaIdentificationType", 0);
        tempMap.put("isAuthor", liveMessageBean.getIsAuthor());
        tempMap.put("flashCommentId", liveMessageBean.getflashCommentId());   //新增字段，加一步校验

        return getObservable(api.sendLiveMessage(jsonRequest(tempMap)));
    }

    /**
     * 预约直播
     */
    public Observable getMessageSubrecords(String contentCode, String contentType, String noticeMethod, String reasonCode, String status) {

        Map<String, Object> params = new HashMap<>();
        params.put("contentCode", contentCode);
        params.put("contentType", contentType);
        params.put("noticeMethod", noticeMethod);
        params.put("reasonCode", reasonCode);
        params.put("status", status);
        return getObservable(api.getMessageSubrecords(jsonRequest(params)));
    }

    /**
     * @param current
     * @param liveId
     * @param size
     * @param barrageTypes sort: 1 - 按时间正序排列   2-按时间倒序查询，返回结果按正序排列
     */
    public Observable getLiveHistoryMessage(int current, String liveId, int size, String barrageTypes) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", current);
        tempMap.put("size", size);
        tempMap.put("barrageTypes", barrageTypes);
        tempMap.put("liveId", liveId);
        tempMap.put("sort", 2);
        return getObservable(api.getLiveHistoryMessage(jsonRequest(tempMap)));
    }

    /**
     * 代替极光消息
     *
     * @return
     */
    public Observable getJPushMessage(Context mContext, long lastTime) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("lastTime", lastTime);
        tempMap.put("deviceId", DeviceUtils.INSTANCE.getDeviceId(mContext));
        return getObservable(api.getJPushMessage(jsonRequest(tempMap)));
    }

    /**
     * 点击通知栏消息，用于统计点击数
     *
     * @return
     */
    public Observable clickJPushMessage(Context mContext, String messageId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("messageId", messageId);
        tempMap.put("deviceId", DeviceUtils.INSTANCE.getDeviceId(mContext));
        return getObservable(api.clickJPushMessage(jsonRequest(tempMap)));
    }

    /**
     * 闪屏列表
     *
     * @return
     */
    public Observable loadFlashList(String liveId, String flashCommentType, int pageNum) {
        Map<String, Object> tempMap = new HashMap<>();
        if (StringUtil.isNotNull(liveId)) {
            tempMap.put("liveId", liveId);
        }
        tempMap.put("flashCommentType", flashCommentType);
//        tempMap.put("playStatus", 1);//是否可见（中台可不传，app默认传1） 2022127 ios没加这个参数，我就给注释掉了，海客视频没给注释掉
        tempMap.put("productCode", Constants.PRODUCTCODE);//产品编码（必填）：PRD001--海客新闻；PRD002--海客视频(宇鹏直接加上这个参数，没和后端沟通，默认不加这个参数就是海客视频的)

        tempMap.put("current", 1);
        tempMap.put("size", 1000);

        return getObservable(api.loadFlashList(jsonRequest(tempMap)));
    }

    /**
     * 文章闪屏列表
     *
     * @return
     */
    public Observable loadNewsFlashList(String contentCode, String contentType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("contentCode", contentCode);
        tempMap.put("contentType", contentType);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("current", 1);
        tempMap.put("size", 20);

        return getObservable(api.loadNewsFlashList(jsonRequest(tempMap)));
    }

    private Map<String, Object> getSecurityReminderMap(String contentType, String columnId, String sort, BaseSwitch baseSwitch) {
        Map<String, Object> tempMap = getBaseSwitch(baseSwitch);
        tempMap.put("current", 1);
        tempMap.put("size", 3);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        if (StringUtil.isNotNull(contentType)) tempMap.put("contentType", contentType);
        if (StringUtil.isNotNull(columnId)) tempMap.put("columnId", columnId);
        if (StringUtil.isNotNull(sort)) {
            if ("distance".equals(sort)) {
                UNBDLocationUtil instance = UNBDLocationUtil.getInstance();
                if (instance.getLocations(SoftApplication.softApplication) != null) {
                    Location locations = instance.getLocations(SoftApplication.softApplication);
                    tempMap.put("lon", locations.getLongitude());
                    tempMap.put("lat", locations.getLatitude());
                    tempMap.put("sort", sort);
                }
            } else {
                tempMap.put("sort", sort);
            }
        } else {
            tempMap.put("sort", "createTime");
        }
        return tempMap;
    }


    /**
     * 查询各种类型数据  查询类型
     * channelId   根据频道搜索
     * ids  id列表，逗号分隔
     * 查详情不传 productCode----20240424 张威宇鹏
     *
     * @param pageNum
     * @return
     */
    public Observable queryUGCDetails(int pageNum, String mediaType, String mediaId, String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        Map<String, Object> tempMap = getBaseSwitch(baseSwitch);
        tempMap.put("current", pageNum);
        tempMap.put("size", 10);
        tempMap.put("contentType", contentType);
        tempMap.put("word", word);
        if (StringUtil.isNotNull(ids)) {
            tempMap.put("ids", ids);
        } else {
            tempMap.put("productCode", Constants.PRODUCTCODE);
        }
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("currentMediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("currentMediaType", "sgc");
        }
        return getObservable(api.queryUGCDetails(jsonRequest(tempMap)));
    }

    /**
     * 获取图文详情
     *
     * @return
     */
    public Observable queryImageTextDetails(int pageNum, String mediaType, String mediaId, String pgcId, String contentType, String word, String ids, BaseSwitch baseSwitch) {
        Map<String, Object> tempMap = getBaseSwitch(baseSwitch);
        if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null) {
            tempMap.put("currentMediaId", UserData.getSgcLoginInfo().getMediaId());
            tempMap.put("currentMediaType", UserData.getSgcLoginInfo().getMediaType());
        }
        tempMap.put("current", pageNum);
        tempMap.put("size", 10);
        tempMap.put("contentType", contentType);
        tempMap.put("word", word);
        if (StringUtil.isNotNull(ids)) {
            tempMap.put("ids", ids);
        } else {
            tempMap.put("productCode", Constants.PRODUCTCODE);
        }
        return getObservable(api.queryImageTextDetails(jsonRequest(tempMap)));
    }

    private Map<String, Object> setMapUser(Map<String, Object> map, String contentType, String mediaType, String mediaId, String pgcId) {
//        添加了一个boolean类型的请求参数hideChanged，默认false，是否隐藏修改（修改后待审核和修改后不通过），false就是展示修改的内容，true隐藏修改的内容，展示修改之前的线上内容@赵利冲
        contentType = StringUtil.setStrText(contentType);
        if (StringUtil.isNotNull(mediaType)) {
            UserBean userInfo = UserData.getUserInfo();
            map.put("mediaType", mediaType);
            if ("ugc".equals(mediaType)) {
                if (StringUtil.isNotNull(mediaId)) {
                    map.put("mediaId", mediaId);
                }
            } else {
                if (StringUtil.isNotNull(mediaId)) {
                    map.put("pgcId", pgcId);
                }
            }
            /**
             * all  全量数据
             * auditStatus  审核状态
             * 下面参数是为了得到我的页的待审核，审核不通过等全量数据
             */
            if (userInfo != null) {
                if (mediaType.equals(userInfo.getMediaType()) && mediaId.equals(userInfo.getMediaId())) {
                    map.put("all", true);
                    //        添加了一个boolean类型的请求参数hideChanged，默认false，是否隐藏修改（修改后待审核和修改后不通过），false就是展示修改的内容，true隐藏修改的内容，展示修改之前的线上内容@赵利冲
                    map.put("hideChanged", true);
                    if (contentType.contains(Constants.TYPE_ARTICLE) || contentType.contains(Constants.TYPE_ALTAS) || contentType.contains(Constants.TYPE_OUTLINK) || contentType.contains(Constants.TYPE_VIDEO) || contentType.contains(Constants.TYPE_FREASH)) {
                        map.put("auditStatus", Constants.AuditStatus_WAIT + "," + Constants.AuditStatus_PASS + "," + Constants.AuditStatus_NOPASS);
                    } else if (contentType.contains(Constants.TYPE_SMALL_VIDEO)) {
                        map.put("auditStatus", Constants.AuditStatus_WAIT + "," + Constants.AuditStatus_PASS + "," + Constants.AuditStatus_NOPASS + "," + Constants.AuditStatus_EDIT);
                    }
                }
            }
        }
        return map;
    }

    public Observable getRelateVideo(int current, String releaseTimeStamp, BaseSwitch baseSwitch) {
        Map<String, Object> tempMap = getBaseSwitch(baseSwitch);
        tempMap.put("current", current);
        tempMap.put("size", 5);
        tempMap.put("releaseTimeStamp", releaseTimeStamp);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.getRelateVideo(jsonRequest(tempMap)));
    }

    /**
     * 广告位（开屏、banner、广告）
     *
     * @param advertCode 1 首页轮播图 2视频的推荐横滑 3开屏 5留学推荐位  10011直播轮播图
     * @return
     */
    public Observable ad(int advertCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("sourceType", "SUT02");
        tempMap.put("size", 5);
        tempMap.put("advertCode", advertCode);
        return getObservable(api.ad(jsonRequest(tempMap)));
    }

    public Observable adRecommend() {
        return getObservable(api.adRecommend());
    }

    /**
     * advertCode  3是新闻开平图 17是视频开屏图  18是视频首页右上角广告图   "10013" 首页右下角挂件图标
     *
     * @param advertCode
     * @param ratio
     * @return
     */
    public Observable splash(int advertCode, float ratio) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("sourceType", "SUT02");
        tempMap.put("advertCode", advertCode);
        /**
         * 20240712 只有悬浮广告位 增加status,只有advertCode"等于10013"时候有-吕杰
         */
        if (advertCode == 10013) {
            tempMap.put("status", 1);
        }
        if (advertCode == 3) {
            tempMap.put("ratio", ratio);
        }

        tempMap.put("productVersion", AppUtils.getAppVersionName(SoftApplication.softApplication));
        return getObservable(api.ad(jsonRequest(tempMap)));
    }


    public static Observable getTopics(double latitude, double longitude) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("lon", longitude);
        tempMap.put("lat", latitude);
        tempMap.put("current", "1");
        tempMap.put("orderBy", "2");
        tempMap.put("searchType", "9");
        tempMap.put("size", "4");
        return getObservable(api.getTopics(tempMap));
    }

    public static Observable nearbyService(int currentPage) {

        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", currentPage);
        tempMap.put("days", 7);
        SharedPrefHelper sharedPrefHelper = SharedPrefHelper.getInstance(SoftApplication.softApplication);
        if (NearbyType.getInstance().type == 0) {
            tempMap.put("latitude", NearbyType.getInstance().currLat);
            tempMap.put("longitude", NearbyType.getInstance().currLng);
        } else if (NearbyType.getInstance().type == 2) {
            tempMap.put("topLeftLat", NearbyType.getInstance().leftTopLat);
            tempMap.put("topLeftLon", NearbyType.getInstance().leftTopLng);
            tempMap.put("bottomRightLat", NearbyType.getInstance().rightBottomLat);
            tempMap.put("bottomRightLon", NearbyType.getInstance().rightBottomLng);
        }

        String userid = sharedPrefHelper.getUserid();
        if (!TextUtils.isEmpty(userid)) {
            tempMap.put("mediaId", userid);
        }
        tempMap.put("size", 20);
        return getObservable(api.nearbyService(tempMap));
    }


    /**
     * 视频上传
     *
     * @return
     */
    public Observable videoUpload(Map requestbody) {
        return getObservable(api.videoUpload(jsonRequest(requestbody)));
    }

    /**
     * 获取视频图片上传凭证
     *
     * @return
     */
    public static Observable getImageAuthInfo(String title, String imageExt, String videoId) {
        Map<String, Object> params = new HashMap<>();
        params.put("title", title);
        params.put("imageType", "default");
        if (UserData.getUserInfo() != null) {
            params.put("mediaId", UserData.getUserInfo().getMediaId());
            params.put("mediaType", UserData.getUserInfo().getMediaType());
        }
        params.put("osKey", "HKBBXWSSK");
        params.put("plt", "android");

        return getObservable(api.getImageAuthinfo(jsonRequest(params)));
    }

    /**
     * 获取视频上传凭证
     *
     * @return
     */
    public Observable getVideoAuthInfo(String title, String objectVideoName, String objectVideoPath, String objectImagePath) {
        /**
         * 这里的fileName  UUID.mp4
         */
        Map<String, Object> params = new HashMap<>();
        if (UserData.getUserInfo() != null) {
            if ("ugc".equals(StringUtil.setStrText(UserData.getUserInfo().getMediaType()))) {
                params.put("mediaId", StringUtil.setStrText(UserData.getUserInfo().getMediaId()));
            } else {
                params.put("pgcId", StringUtil.setStrText(UserData.getUserInfo().getMediaId()));
            }
            params.put("mediaType", StringUtil.setStrText(UserData.getUserInfo().getMediaType()));
        }
        params.put("title", title);
        params.put("fileName", objectVideoName);
        params.put("plt", "android");
        params.put("productCode", Constants.PRODUCTCODE);
        params.put("localCoverPath", objectImagePath);
        params.put("localVideoPath", objectVideoPath);
        return getObservable(api.getVideoAuthInfo(jsonRequest(params)));
    }

    /**
     * 刷新获取视频上传凭证
     *
     * @return
     */
    public Observable refreshVideoAuthInfo(String videoId) {

        Map<String, Object> params = new HashMap<>();
        params.put("videoId", videoId);

        return getObservable(api.getVideoAuthInfo(jsonRequest(params)));
    }

    /**
     * 热点新闻
     *
     * @param pageNo
     * @return
     */
    public static Observable hotNews(int pageNo) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("searchType", 1);
//        tempMap.put("showType", 3); //01-15  彬总让把showType换成channelId
        tempMap.put("channelId", "10");
        tempMap.put("current", pageNo);
        tempMap.put("size", 10);
        return getObservable(api.searchNews(tempMap));
    }


    public static Observable getShieldItem() {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", 1);
        tempMap.put("size", 1000);
        return getObservable(api.queryShieldItem(jsonRequest(tempMap)));
    }

    public Observable nearFreshNews(int currentPage) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", currentPage);
        tempMap.put("days", 7);
        SharedPrefHelper sharedPrefHelper = SharedPrefHelper.getInstance(SoftApplication.softApplication);
        if (NearbyType.getInstance().type == 0) {
            tempMap.put("latitude", NearbyType.getInstance().currLat);
            tempMap.put("longitude", NearbyType.getInstance().currLng);
        } else if (NearbyType.getInstance().type == 2) {
            tempMap.put("topLeftLat", NearbyType.getInstance().leftTopLat);
            tempMap.put("topLeftLon", NearbyType.getInstance().leftTopLng);
            tempMap.put("bottomRightLat", NearbyType.getInstance().rightBottomLat);
            tempMap.put("bottomRightLon", NearbyType.getInstance().rightBottomLng);
        }

        String userid = sharedPrefHelper.getUserid();
        if (!TextUtils.isEmpty(userid)) {
            tempMap.put("mediaId", userid);
        }
        tempMap.put("size", 20);
        return getObservable(api.nearTopicsNew(tempMap));
    }

    public static Observable messageRead(String mediaId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("messageType", "1");
        tempMap.put("userCode", mediaId);
        return getObservable(api.messageRead(tempMap));
    }

    //增加视觉播放次数
    public static Observable addVisionVideoCount(String contentId) {
        VisonCountBean visonCountBean = new VisonCountBean();
        visonCountBean._id = contentId;

        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("index", "index_news");
        tempMap.put("type", "_doc");
        tempMap.put("data", "videoPlayCount");
        tempMap.put("query", visonCountBean);
        return getObservable(api.addVisionVideoCount(tempMap));
    }

    public static Observable nearbyTwoMeetings(String current) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("columnCode", "60");
        tempMap.put("nodeType", "1,8");
        tempMap.put("current", current);
        tempMap.put("size", "20");
        tempMap.put("userId", SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid());
        return getObservable(api.nearbyTwoMeetings(jsonRequest(tempMap)));
    }

    public static Observable listTwoMeetings(int current) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("columnCode", "60");
        tempMap.put("nodeType", "1,7,8,9");
        tempMap.put("current", current + "");
        tempMap.put("size", "20");
        tempMap.put("userId", SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid());
        return getObservable(api.nearbyTwoMeetings(jsonRequest(tempMap)));
    }

    public static Observable listAbord(int current, String columnId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", current + "");
        tempMap.put("size", 10);
        String userid = SharedPrefHelper.getInstance(SoftApplication.softApplication).getUserid();
        if (!TextUtils.isEmpty(userid)) {
            tempMap.put("userCode", userid);
        }
        return getObservable(api.abordList(columnId, tempMap));
    }

    public static Observable getPlace() {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("longitude", (NearbyType.getInstance().leftTopLng + NearbyType.getInstance().rightBottomLng) / 2);
        tempMap.put("latitude", (NearbyType.getInstance().leftTopLat + NearbyType.getInstance().rightBottomLat) / 2);
        return getObservable(api.getPlace((tempMap)));
    }

    public static Observable moreReport(int current, int size, double longitude, double latitude, String relatednewsId, String mediaId) {

        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("current", current);
        tempMap.put("size", size);
        tempMap.put("longitude", longitude);
        tempMap.put("latitude", latitude);
        tempMap.put("relatednewsId", relatednewsId);
        tempMap.put("mediaId", mediaId);
        return getObservable(api.moreReport((tempMap)));
    }

    public static Observable scanAuthentication(String pgcId, String token, String qrCode, String qrType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("pgcId", pgcId);
        tempMap.put("token", token);
        tempMap.put("qrCode", qrCode);
        tempMap.put("qrType", qrType);
        return getObservable(api.scanAuthentication(jsonRequest(tempMap)));
    }

    public static Observable commentSearch(BaseSwitch baseSwitch, String contentType, String sort, String ids, String current, String size, String relatedId, String commentId, String relatedType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("contentType", contentType);

        if (!TextUtils.isEmpty(sort)) {
            tempMap.put("sort", sort);
        }
        if (!TextUtils.isEmpty(ids)) {
            tempMap.put("ids", ids);//只在评论详情传，评论详情传父评论id
        }
        tempMap.put("current", current);
        tempMap.put("size", size);
//        tempMap.put("productCode", Constants.PRODUCTCODE);//2023.12.14  评论两端发的应该都能看见
        if (!TextUtils.isEmpty(relatedId)) {
            tempMap.put("relatedId", relatedId);
        }
        if (!TextUtils.isEmpty(relatedType)) {
            tempMap.put("relatedType", relatedType);
        }
        if (!TextUtils.isEmpty(commentId)) {
            tempMap.put("commentId", commentId);
        }
        tempMap.put("contentCountReturnSwitch", baseSwitch.countSwitch);
        tempMap.put("contentUpReturnSwitch", baseSwitch.upSwitch);
        tempMap.put("commentReturnSwitch", baseSwitch.commentSwitch);
        tempMap.put("replyReturnSwitch", baseSwitch.replySwitch);
        return getObservable(api.commentSearch(jsonRequest(tempMap)));
    }

    public Observable commentReplies(CommentRequestBean requestBean) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("commentId", requestBean.getCommentId());
        tempMap.put("content", requestBean.getContent());
        if (requestBean.getLongitude() > 0) {
            tempMap.put("longitude", requestBean.getLongitude());
        }
        if (requestBean.getLatitude() > 0) {
            tempMap.put("latitude", requestBean.getLatitude());
        }
        tempMap.put("contentType", requestBean.getContentType());
        if (!TextUtils.isEmpty(requestBean.getAddress())) {
            tempMap.put("address", requestBean.getAddress());
        }
        tempMap.put("isAuthor", requestBean.getIsAuthor());
        tempMap.put("parentId", requestBean.getParentId());
        tempMap.put("relatedId", requestBean.getRelatedId());
        tempMap.put("relatedMediaId", requestBean.getRelatedMediaId());
        tempMap.put("relatedMediaType", requestBean.getRelatedMediaType());
        tempMap.put("relatedPgcId", requestBean.getRelatedPgcId());
        tempMap.put("relatedTitle", requestBean.getRelatedTitle());
        tempMap.put("relatedCover", requestBean.getRelatedCover());
        if (!TextUtils.isEmpty(requestBean.getToMediaId())) {
            tempMap.put("toMediaId", requestBean.getToMediaId());
        }
        if (!TextUtils.isEmpty(requestBean.getToMediaIcon())) {
            tempMap.put("toMediaIcon", requestBean.getToMediaIcon());
        }
        if (!TextUtils.isEmpty(requestBean.getToPgcId())) {
            tempMap.put("toPgcId", requestBean.getToPgcId());
        }
        if (!TextUtils.isEmpty(requestBean.getToMediaType())) {
            tempMap.put("toMediaType", requestBean.getToMediaType());
        }
        if (!TextUtils.isEmpty(requestBean.getToMediaIsAuthor())) {
            tempMap.put("toMediaIsAuthor", requestBean.getToMediaIsAuthor());
        }
        if (!TextUtils.isEmpty(requestBean.getToMediaName())) {
            tempMap.put("toMediaName", requestBean.getToMediaName());
        }
        if (!TextUtils.isEmpty(requestBean.getToContent())) {
            tempMap.put("toContent", requestBean.getToContent());
        }
        tempMap.put("productCode", Constants.PRODUCTCODE);
        return getObservable(api.commentReplies(jsonRequest(tempMap)));
    }


    /**
     * 第一时间推荐
     *
     * @return
     */
    public Observable getMediaMember(long pgcId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("pgcId", pgcId);
        if (UserData.getUserInfo() != null) {
            tempMap.put("mediaId", Long.parseLong(UserData.getUserInfo().getMediaId()));
        }
        return getObservable(api.getMediaMember(jsonRequest(tempMap)));
    }


    /**
     * 第一时间列表
     *
     * @param templateCode
     * @return
     */
    public static Observable firstTimeList(String templateCode, int current) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("templateCode", templateCode);
        tempMap.put("current", current);
        tempMap.put("size", 10);
        return getObservable(api.firstTimeList(jsonRequest(tempMap)));
    }

    /**
     * 快讯
     *
     * @param templateCode
     * @return
     */
    public static Observable alertsList(String templateCode, long startSendTime, long endSendTime) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("templateCode", templateCode);
        tempMap.put("size", 10000);
        tempMap.put("startSendTime", startSendTime);
        tempMap.put("endSendTime", endSendTime);
        return getObservable(api.firstTimeList(jsonRequest(tempMap)));
    }

    /**
     * 第一时间推荐图
     *
     * @param advertCode
     * @return
     */
    public static Observable firstTimeFigure(String advertCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("advertCode", advertCode);
        return getObservable(api.firstTimeFigure(jsonRequest(tempMap)));
    }

    public static Observable childChannel(String channelCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("channelCode", channelCode);
        tempMap.put("size", 1000);
        tempMap.put("isService", 1);
        tempMap.put("display", 1);
        return getObservable(api.childChannel(jsonRequest(tempMap)));
    }

    public static Observable discoverChannel() {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("channelCode", "1191162504999292930");
        tempMap.put("size", 1000);
        tempMap.put("current", 1);
        tempMap.put("isService", 1);
        return getObservable(api.discoverChannel(jsonRequest(tempMap)));
    }

    public static Observable consulChannel(String channelCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("channelCode", channelCode);
        tempMap.put("size", 1000);
        tempMap.put("current", 1);
        tempMap.put("isService", 1);
        return getObservable(api.discoverChannel(jsonRequest(tempMap)));
    }

    public Observable securityReminder(String contentType, String columnId, String sort, BaseSwitch baseSwitch) {
        return getObservable(api.securityReminder(jsonRequest(getSecurityReminderMap(contentType, columnId, sort, baseSwitch))));
    }

    /**
     * 获取pgcId列表
     *
     * @return
     */
    public static Observable getPgcList() {
        return getObservable(api.getPgcList());
    }

    /**
     * 我的小视频
     *
     * @param pageNum 下线 PUB-00 在线 PUB-01---刘昊---王勇-冬贺--威岩--彭刚---将这个参数去掉了，因为草稿也是下线状态
     * @return
     */
    public Observable mySmallVideo(int pageNum, String contentType) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("contentType", contentType);
        tempMap.put("current", pageNum);
        tempMap.put("size", 10);
        tempMap.put("productCode", Constants.PRODUCTCODE);
//        tempMap.put("publishStatus", "PUB-01");
        return getObservable(api.mySmallVideo(jsonRequest(tempMap)));
    }

    /**
     * 留学阶段
     * 小幺鸡 http://doc.haiwainet.com.cn/doc/AclR35ioY
     *
     * @param indexCode 字典索引 (行业/留学) businessScope/studyStage
     * @return
     */
    public Observable getAbroadStudyStatus(String indexCode) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("indexCode", indexCode);
        return getObservable(api.getAbroadStudyStatus(jsonRequest(tempMap)));
    }

    /**
     * 删除小视频--删除图文图集都用它
     * AUDIT-00审核中 AUDIT-01通过  AUDIT-02未通过  AUDIT-03草稿--小幺鸡字典那里找
     * 20201126  岳岳和银铃商量结果---edit只删除纯审核不过的，纯待审核的，其他用publish
     *
     * @return
     */
    public Observable deleteVideo(String auditStatus, String videoId, String isMod) {
        isMod = StringUtil.setStrText(isMod);
        auditStatus = StringUtil.setStrText(auditStatus);
        if ("0".equals(isMod) && (auditStatus.equals(Constants.AuditStatus_WAIT) || auditStatus.equals(Constants.AuditStatus_NOPASS))) {
            return getObservable(api.deleteMyVideoE(videoId));
        } else {
            return getObservable(api.deleteMyVideoP(videoId));
        }
    }

    /**
     * 删除新鲜事
     *
     * @param ugcId
     * @return
     */
    public Observable deleteUgc(String ugcId) {
        return getObservable(api.deleteUgc(ugcId));
    }

    /**
     * 确认邀请
     *
     * @param pgcId
     * @return
     */
    public Observable ensureRequest(long pgcId) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("pgcId", pgcId);
        return getObservable(api.ensureRequest(jsonRequest(tempMap)));
    }

    public Observable getRecommendAtlasOrVideoData(String contentType, String contentCode, int size) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("size", size);
        tempMap.put("productCode", Constants.PRODUCTCODE);
        tempMap.put("contentType", contentType);
        tempMap.put("contentCode", contentCode);
        return getObservable(api.recommendAtlas(jsonRequest(tempMap)));
    }

    /**
     * @param id 对应ID( 1：开屏----2：海客号顶部----3：信息流广告-置顶下方----4：信息流广告-位置不限---5：APP悬浮广告)
     * @return
     */
    public Observable getAdVert(int id) {
        Map<String, Object> tempMap = new HashMap<>();
        tempMap.put("id", id);
        return getObservable(api.getAdVert(tempMap));
    }


}


































