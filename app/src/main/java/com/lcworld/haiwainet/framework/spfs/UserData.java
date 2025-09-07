package com.lcworld.haiwainet.framework.spfs;

import android.text.TextUtils;

import com.blankj.utilcode.util.SPUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.login.bean.LoginBean;
import com.lcworld.haiwainet.ui.login.bean.TokenBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.activity.GsonUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class UserData {

    private static String USER_INFO = "user_info";
    private static String LOGIN_INFO = "login_info";
    private static String VISITOR_INFO = "visitor_info";
    private static String UGC_TOKEN = "ugc_token";
    private static String NOW_TOKEN = "now_token";
    private static String PGC_TOKEN_LIST = "pgc_token_list";
    private static String MY_HISTORY_LIST = "my_history_list";
    private static String LOCATION = "my_history_list";
    private static String CIRCLE_BEAN = "circle_bean";

    /**
     * 20231129 ios将游客信息存入本地，和普通登录用一个本地，
     * 但是安卓发现不能和普通登录用一个本地存储，因为不光点赞，还有其他地方用到了getUgcLoginInfo
     *
     * @return
     */
    public static LoginBean getSgcLoginInfo() {
        String myInfoStr = SPUtils.getInstance(LOGIN_INFO).getString(VISITOR_INFO);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            return GsonUtils.parse(myInfoStr, LoginBean.class);
        }
    }

    public static void setSgcLoginInfo(LoginBean userBean) {
        if (userBean == null) {
            SPUtils instance = SPUtils.getInstance(LOGIN_INFO);
            instance.put(VISITOR_INFO, "");
        } else {
            SPUtils.getInstance(LOGIN_INFO).put(VISITOR_INFO, GsonUtils.parseString(userBean));
        }
    }

    /**
     * 用户登录存一套，用于获取pgc列表，也用于编辑用户信息---张威
     *
     * @return
     */
    public static LoginBean getUgcLoginInfo() {
        String myInfoStr = SPUtils.getInstance(LOGIN_INFO).getString(LOGIN_INFO);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            return GsonUtils.parse(myInfoStr, LoginBean.class);
        }
    }

    public static void setUgcLoginInfo(LoginBean userBean) {
        if (userBean == null) {
            SPUtils instance = SPUtils.getInstance(LOGIN_INFO);
            instance.put(LOGIN_INFO, "");
        } else {
            SPUtils.getInstance(LOGIN_INFO).put(LOGIN_INFO, GsonUtils.parseString(userBean));
        }
    }


    /**
     * 用户信息存一套，用于代码里面使用（包含了pgc ugc，用到的用户信息都从这里取）
     * ---付轩
     *得从  return new UserBean();设置成null，因为还要判断非空去做设置
     * @return
     */
    public static UserBean getUserInfo() {
        String myInfoStr = SPUtils.getInstance(USER_INFO).getString(USER_INFO);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            return GsonUtils.parse(myInfoStr, UserBean.class);
        }
    }

    public static void setUserInfo(UserBean userBean) {
        if (userBean == null) {
            SPUtils instance = SPUtils.getInstance(USER_INFO);
            instance.put(USER_INFO, "");
        } else {
            SPUtils.getInstance(USER_INFO).put(USER_INFO, GsonUtils.parseString(userBean));
        }
    }

    /**
     * ugc Token使用一套 用于获取当前pgc列表--不用了，使用pgcToken也可以获取列表-放着，防万一
     *
     * @return
     */
    public static TokenBean getUgcToken() {
        String myInfoStr = SPUtils.getInstance(UGC_TOKEN).getString(UGC_TOKEN);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            return GsonUtils.parse(myInfoStr, TokenBean.class);
        }
    }

    public static void setUgcToken(TokenBean token) {
        if (token == null) {
            SPUtils instance = SPUtils.getInstance(UGC_TOKEN);
            instance.put(UGC_TOKEN, "");
        } else {
            SPUtils.getInstance(UGC_TOKEN).put(UGC_TOKEN, GsonUtils.parseString(token));
        }
    }

    /**
     * 当前使用的Token使用一套
     *
     * @return
     */
    public static TokenBean getNowToken() {
        String myInfoStr = SPUtils.getInstance(NOW_TOKEN).getString(NOW_TOKEN);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            return GsonUtils.parse(myInfoStr, TokenBean.class);
        }
    }

    public static void setNowToken(TokenBean token) {
        if (token == null) {
            SPUtils instance = SPUtils.getInstance(NOW_TOKEN);
            instance.put(NOW_TOKEN, "");
        } else {
            SPUtils.getInstance(NOW_TOKEN).put(NOW_TOKEN, GsonUtils.parseString(token));
        }
    }

    /**
     * 点击的pgc Token集合
     *
     * @return
     */
    public static Map<String, TokenBean> getPgcTokenList() {
        String myInfoStr = SPUtils.getInstance(PGC_TOKEN_LIST).getString(PGC_TOKEN_LIST);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            HashMap<String, TokenBean> map = new HashMap<>();
            Gson gson = new Gson();
            map = gson.fromJson(myInfoStr, new TypeToken<HashMap<String, TokenBean>>() {
            }.getType());
            return map;
        }
    }

    public static void setPgcTokenList(Map<String, TokenBean> tokenMap) {
        if (tokenMap == null) {
            SPUtils instance = SPUtils.getInstance(PGC_TOKEN_LIST);
            instance.put(PGC_TOKEN_LIST, "");
        } else {
            SPUtils.getInstance(PGC_TOKEN_LIST).put(PGC_TOKEN_LIST, GsonUtils.parseString(tokenMap));
        }
    }

    /**
     * 我的历史，本地存储
     */
    public static void putMyHistory(BaseSearchBean baseSearchBean) {
        if (baseSearchBean != null) {
            List<BaseSearchBean> myHistoryList = getMyHistoryList();
            if (myHistoryList == null || myHistoryList.size() <= 0) {
                myHistoryList = new ArrayList<>();
            }
//            if (!myHistoryList.contains(baseSearchBean)) {
            myHistoryList.add(0, baseSearchBean);
            if (myHistoryList.size() > 50) {
                myHistoryList = myHistoryList.subList(40, myHistoryList.size());
            }
            SPUtils.getInstance(MY_HISTORY_LIST).put(MY_HISTORY_LIST, GsonUtils.parseString(myHistoryList));
//            }
        }
    }

    public static List<BaseSearchBean> getMyHistoryList() {
        String myInfoStr = SPUtils.getInstance(MY_HISTORY_LIST).getString(MY_HISTORY_LIST);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            List<BaseSearchBean> mList = new ArrayList<>();
            Gson gson = new Gson();
            mList = gson.fromJson(myInfoStr, new TypeToken<List<BaseSearchBean>>() {
            }.getType());
            return mList;
        }
    }

    public static void deleteMyHistoryList(List<BaseSearchBean> list, BaseSearchBean baseSearchBean) {

        Iterator<BaseSearchBean> iterator = list.iterator();

        while (iterator.hasNext()) {
            BaseSearchBean baseSearchBean1 = iterator.next();
            if (baseSearchBean1.getId().equals(StringUtil.setIntText(baseSearchBean.getId()))) {
                iterator.remove();
            }
        }
        List<BaseSearchBean> myHistoryList = getMyHistoryList();
        if (myHistoryList != null) {
            while (iterator.hasNext()) {
                BaseSearchBean baseSearchBean1 = iterator.next();
                if (baseSearchBean1.getId().equals(StringUtil.setIntText(baseSearchBean.getId()))) {
                    iterator.remove();
                }
            }
            SPUtils.getInstance(MY_HISTORY_LIST).put(MY_HISTORY_LIST, GsonUtils.parseString(list));
        }
    }

    /**
     * 存储圈子跳发布小视频
     *
     * @return
     */
    public static CircleBean getCircleBean() {
        String myInfoStr = SPUtils.getInstance(CIRCLE_BEAN).getString(CIRCLE_BEAN);
        if (TextUtils.isEmpty(myInfoStr)) {
            return null;
        } else {
            return GsonUtils.parse(myInfoStr, CircleBean.class);
        }
    }

    public static void setCircleBean(CircleBean circleBean) {
        if (circleBean == null) {
            SPUtils instance = SPUtils.getInstance(CIRCLE_BEAN);
            instance.put(CIRCLE_BEAN, "");
        } else {
            SPUtils.getInstance(CIRCLE_BEAN).put(CIRCLE_BEAN, GsonUtils.parseString(circleBean));
        }
    }

}
