package com.lcworld.haiwainet.framework.util;

import android.text.TextUtils;

import java.io.File;

/**
 * 网络请求uil
 * 
 * @author David
 * 
 *         2016-7-20
 */
public class HttpUtils {
	/**
	 * 登录统一请求
	 */
	public static String SERVER_LOGIN = "http://bbs.haiwainet.cn/uc_server/";
	/**
	 * 所有接口统一请求（除登录）
	 */
	public static String SERVER_COMMON="http://appserver.haiwainet.cn/MServer/";
//	public static String SERVER_COMMON="http://10.1.11.18/MServer/";
	//	http://10.1.11.18/MServer/getFavoriteLive?auth={"imei":"u88","os":"android"}&info={"userId":"87426","pageNum":1,"pageSize":10}
	/**
	 * Live headlines(直播推荐页
	 */
	public static String URL_GET_LIVE_HEADLINES = SERVER_COMMON + "liveIndex";
	/**
	 * Next page of live list(翻页接口,不带子栏目直播列表)
	 */
	public static String URL_GET_LIVE_LIST = SERVER_COMMON + "liveList";
	/**
	 * Live all(直播全部页)
	 */
	public static String URL_GET_LIVE_ALL = SERVER_COMMON + "liveAllIndex";
    /**
     * Live list with child channel(带子栏目的直播列表)
     */
	public static String URL_GET_LIVE_LIST_WITH_CHILD_CHANNELS = SERVER_COMMON + "livePage";
	/**
	 * Live attention(直播关注列表)
	 */
	public static String URL_GET_LIVE_ATTENTION = SERVER_COMMON + "getFavoriteLive";
	/**
	 *Live trailer(直播预告)
	 */
	public static String URL_GET_LIVE_TRAILER = SERVER_COMMON + "liveTrailerList";
	/**
	 * Live attention click(关注/取消直播)
	 */
	public static String URL_LIVE_ATTENTION_CLICK = SERVER_COMMON + "favoriteLive";
	/**
	 *Live search(直播搜索)
	 */
	public static String URL_LIVE_SEARCH = SERVER_COMMON + "searchLive";
	/**
	 * 获取新闻栏目
	 */
	public static String URL_GETGROUPCHANNEL=SERVER_COMMON+"getGroupChannel";
	/**
	 * 获取视频栏目
	 */
	public static String URL_GETVIDEOCHANNELS=SERVER_COMMON+"getVideoChannels";
	/**
	 * 获取新闻列表页
	 */
	public static String URL_GETCHANNELNEWS=SERVER_COMMON+"getChannelNews";
	/**
	 * 获取新闻详情页
	 */
	public static String URL_GETNEWSDETAIL=SERVER_COMMON+"getNewsDetail";
	/**
	 * 获取专题新闻列表
	 */
	public static String URL_GETSPECIALLIST=SERVER_COMMON+"getSpecialList";
	/**
	 * 收藏
	 */
	public static String URL_GETUSERFAVORITE=SERVER_COMMON+"getUserFavorite";
	/**
	 * 获取收藏列表
	 */
	public static String URL_GETFAVORITENEWS=SERVER_COMMON+"getFavoriteNews";
	/**
	 * 取消收藏
	 */
	public static String URL_DELFAVORITENEWS=SERVER_COMMON+"delFavoriteNews";
	/**
	 * 获取历史消息
	 */
	public static String URL_GETHISTORYMESSAGE=SERVER_COMMON+"getHistoryMessage";
	/**
	 * 订阅专题
	 */
	public static String URL_SUBSCRIBETOPICS=SERVER_COMMON+"subscribeTopics";
	/**
	 * 订阅专题
	 */
	public static String URL_GETSUBSCRIBEDTOPICS=SERVER_COMMON+"getSubscribedTopics";
	/**
	 * 意见反馈
	 */
	public static String URL_FEEDBACK=SERVER_COMMON+"feedback";
	/**
	 * 搜索热词
	 */
	public static String URL_SEARCHHOTWORDS=SERVER_COMMON+"searchHotWords";
	/**
	 * 搜索
	 */
	public static String URL_SEARCHNEWS=SERVER_COMMON+"searchNews";
	/**
	 * 专题页
	 */
	public static String URL_GETSPECIALPAGE=SERVER_COMMON+"getSpecialPage";
	/**
	 * loading页加载信息
	 */
	public static String URL_GETLOADINGINFOS=SERVER_COMMON+"getLoadingInfos";
	/**
	 * 绑定账号
	 */
	public static String URL_MCONNECT="http://bbs.haiwainet.cn/member.php?";
	/**
	 * 版本升级
	 */
	public static String URL_UPDATEVERSION=SERVER_COMMON+"updateVersion";

	/**
	 * 人民日报电子报-目录接口
	 */
	public static String URL_GETLIST="http://rmrbapi.people.cn:80/paper/getlist";

	/**
	 * 人民日报海外版电子报-版面接口
	 */
	public static String URL_GETNEWS_HW="http://58.68.147.165/i/haiwai/getnews.json";

	/**
	 * 人民日报电子报-版面和往期接口
	 */
	public static String URL_PREPAPER="http://rmrbapi.people.cn:80/paper/prepaper";
	/**
	 * 人民日报海外版电子报-往期标题接口
	 */
	public static String URL_GETPREPAPER_HW="http://58.68.147.165/i/haiwai/getprepaper.json";

	/**
	 * 人民日报电子报-本期目录接口
	 */
	public static String URL_GETNEWS_HW_THIS="http://58.68.147.165/i/haiwai/getnews.json";
	/**
	 * 人民日报电子报-item详情
	 */
	public static String URL_ITEMDETAIL="http://rmrbapi.people.cn/content/getdetail";
	/**
	 * 人民日报海外版电子报-item详情
	 */
	public static String URL_ITEMDETAIL_HW="http://58.68.147.165/i/haiwai/getdetail.json";


	/** 根据路径删除文件 */
	public static boolean deleteFile(String path) {
		if (TextUtils.isEmpty(path)) return true;
		File file = new File(path);
		if (!file.exists()) return true;
		if (file.isFile()) {
			boolean delete = file.delete();
			return delete;
		}
		return false;
	}
	
}
