package com.lcworld.haiwainet.framework.util;


import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.UnderlineSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.webkit.SslErrorHandler;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.allure.lbanners.utils.ScreenUtils;
import com.bun.miitmdid.core.InfoCode;
import com.bun.miitmdid.core.MdidSdkHelper;
import com.bun.miitmdid.interfaces.IIdentifierListener;
import com.bun.miitmdid.interfaces.IPermissionCallbackListener;
import com.bun.miitmdid.interfaces.IdSupplier;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.ali.AdvertOutBean;
import com.lcworld.haiwainet.ali.DemoHelper;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.widget.itface.IResult;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.bean.SensorsShareBean;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.widget.MyTypefaceSpan;
import com.lcworld.haiwainet.framework.widget.SuperScriptTextSpan;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.circle.activitiy.CircleDetailActivity;
import com.lcworld.haiwainet.ui.circle.adapter.BaseAllCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.BaseCircleAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.LikeCircleAdapter;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.home.activity.H5SpecialActivity;
import com.lcworld.haiwainet.ui.home.activity.NewsDetailsActivity;
import com.lcworld.haiwainet.ui.home.activity.ShowImagesActivity;
import com.lcworld.haiwainet.ui.home.activity.SpecialScrollingActivity;
import com.lcworld.haiwainet.ui.home.activity.UGCDetailsActivity;
import com.lcworld.haiwainet.ui.home.activity.VideoDetailActivity;
import com.lcworld.haiwainet.ui.home.adapter.BaseViewAdapter;
import com.lcworld.haiwainet.ui.home.bean.PushData;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.main.MainActivity;
import com.lcworld.haiwainet.ui.main.activity.HuatiDetaisActivity;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.nearbyNew.WebViewActivity;
import com.lcworld.haiwainet.ui.video.activity.SmallVideoActivtiy;
import com.lcworld.haiwainet.ui.video.adapter.RecommendVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.AtBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ValueOf;

import net.lucode.hackware.magicindicator.buildins.UIUtil;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.lcworld.haiwainet.framework.util.NumberUtils.div;

import org.jetbrains.annotations.NotNull;

public class StringUtil {
    public static String getString(byte[] data, String charset) {
        if (data == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        } else {
            return getString(data, 0, data.length, charset);
        }
    }

    public static String getString(byte[] data, int offset, int length, String charset) {
        if (data == null) {
            throw new IllegalArgumentException("Parameter may not be null");
        } else if (charset != null && charset.length() != 0) {
            try {
                return new String(data, offset, length, charset);
            } catch (UnsupportedEncodingException var5) {
                return new String(data, offset, length);
            }
        } else {
            throw new IllegalArgumentException("charset may not be null or empty");
        }
    }

    /**
     * 判断字符串是否为null或�?空字符串
     *
     * @param str
     * @return
     */
    public static boolean isNullOrEmpty(String str) {
        boolean result = false;
        if (null == str || "".equals(str.trim()) || "null".equals(str.trim())) {
            result = true;
        }
        return result;
    }

    /**
     * null转换为空字符串
     *
     * @param obj
     * @return
     */
    public static String NulltoString(Object obj) {
        return (obj == null) ? "" : obj.toString();
    }

    /**
     * 如果i小于10，添�?后生成string
     *
     * @param i
     * @return
     */
    public static String addZreoIfLessThanTen(int i) {

        String string = "";
        int ballNum = i + 1;
        if (ballNum < 10) {
            string = "0" + ballNum;
        } else {
            string = ballNum + "";
        }
        return string;
    }

    /**
     * @param string
     * @return
     */
    public static boolean isNotNull(String string) {
        return null != string && !"".equals(string.trim());
    }

    /**
     * 去掉�?��字符串中的所有的单个空格" "
     *
     * @param string
     */
    public static String replaceSpaceCharacter(String string) {
        if (null == string || "".equals(string)) {
            return "";
        }
        return string.replace(" ", "");
    }

    /**
     * 获取小数位为6位的经纬�?
     *
     * @param string
     * @return
     */
    public static String getStringLongitudeOrLatitude(String string) {
        if (StringUtil.isNullOrEmpty(string)) {
            return "";
        }
        if (string.contains(".")) {
            String[] splitArray = string.split("\\.");
            if (splitArray[1].length() > 6) {
                String substring = splitArray[1].substring(0, 6);
                return splitArray[0] + "." + substring;
            } else {
                return string;
            }
        } else {
            return string;
        }
    }

    /**
     * 银行卡号截取替换
     *
     * @param str
     * @return
     */
    public static String StringReplace(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return "";
        }
        //字符串截取
        String s = "";
        if (str.length() == 16) {
            s = str.substring(4, 12);
        } else {
            s = str.substring(4, 15);
        }
        //字符串替换
        String s1 = str.replace(s, " **** ");
        return s1;
    }

    /**
     * 银行卡截取替换
     *
     * @param str
     * @return
     */
    public static String StringReplaceCard(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return "";
        }
        //字符串截取
        String s = "";
        if (str.length() == 16) {
            s = str.substring(4, 12);
        } else {
            s = str.substring(4, 15);
        }
        //字符串替换
        String s1 = str.replace(s, " *********** ");
        return s1;
    }

    /**
     * 取整数
     *
     * @param str
     * @return
     */
    public static int getIntValue(String str) {
        int r = 0;
        if (str != null && str.length() != 0) {
            StringBuffer bf = new StringBuffer();

            char[] chars = str.toCharArray();
            for (int i = 0; i < chars.length; i++) {
                char c = chars[i];
                if (c >= '0' && c <= '9') {
                    bf.append(c);
                } else if (c == ',') {
                    continue;
                } else {
                    if (bf.length() != 0) {
                        break;
                    }
                }
            }
            try {
                r = Integer.parseInt(bf.toString());
            } catch (Exception e) {
            }
        }
        return r;
    }

    /**
     * 双精度值
     *
     * @param str
     * @return
     */
    public static String getDoubleData(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return "";
        }
        BigDecimal bd = new BigDecimal(str);
        String data = bd.setScale(2, BigDecimal.ROUND_HALF_UP).toString();
        return data;
    }

    /**
     * 截取时间
     *
     * @param str
     * @return
     */
    public static String getCutOutData(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return "";
        }
        String strs = str.substring(0, 10);
        return strs;
    }

    /**
     * 截取时间
     *
     * @param str
     * @return
     */
    public static String getCutOutNineData(String str) {
        if (StringUtil.isNullOrEmpty(str)) {
            return "";
        }
        String strs = str.substring(0, 9);
        return strs;
    }

    /**
     * 播放次数
     *
     * @return
     */
    public static String getAttentionCount(int attentionCount) {
        String str;
        if (attentionCount < 10000) {
            str = String.valueOf(attentionCount);
        } else if (attentionCount >= 10000 && attentionCount < 100000000) {
            str = String.format("%.1f", attentionCount / 10000d) + "万";
        } else {
            str = String.format("%.1f", attentionCount / 100000000d) + "亿";
        }
        return str + "人讨论";
    }

    public static String getPlayCount(Long playCount, Boolean isSmallVideo) {
        return getPlayCount(playCount, isSmallVideo, false);
    }

    public static String getPlayCount(Long playCount, Boolean isSmallVideo, Boolean isLive) {
        String str;
        if (playCount < 10000) {
            str = String.valueOf(playCount);
        } else if (playCount < 100000000) {
            str = String.format("%.1f", playCount / 10000d) + "万";
        } else {
            str = String.format("%.1f", playCount / 100000000d) + "亿";
        }
        if (isLive) {
            return str + "人观看";
        } else {
            return isSmallVideo ? str : str + "次播放";
        }

    }

    public static String getRoundNumber(String num) {
        if (num == null || num.isEmpty()) {
            return "0";
        }
        long number = Long.parseLong(num);
        if (number < 10000) {
            return num;
        } else if (number < 100000000) {
            return new BigDecimal(number / 10000d).setScale(1, RoundingMode.HALF_UP) + "万";
        } else {
            return new BigDecimal(number / 100000000d).setScale(1, RoundingMode.HALF_UP) + "亿";
        }
    }

    public static int getVersion(Context context) {
        int version = 0;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            version = packageInfo.versionCode;

        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        return version;
    }


    public static List<String> getStrList(String inputString, int length) {
        int size = inputString.length() / length;
        if (inputString.length() % length != 0) {
            size += 1;
        }
        return getStrList(inputString, length, size);
    }

    /**
     * 把原始字符串分割成指定长度的字符串列表
     *
     * @param inputString 原始字符串
     * @param length      指定长度
     * @param size        指定列表大小
     * @return
     */
    public static List<String> getStrList(String inputString, int length,
                                          int size) {
        List<String> list = new ArrayList<String>();
        for (int index = 0; index < size; index++) {
            String childStr = substring(inputString, index * length,
                    (index + 1) * length);
            list.add(childStr);
        }
        return list;
    }


    /**
     * 分割字符串，如果开始位置大于字符串长度，返回空
     *
     * @param str 原始字符串
     * @param f   开始位置
     * @param t   结束位置
     * @return
     */
    public static String substring(String str, int f, int t) {
        if (f > str.length()) {
            return null;
        }
        if (t > str.length()) {
            return str.substring(f);
        } else {
            return str.substring(f, t);
        }
    }

    public static SpannableStringBuilder setStringBg(String str, int begin, int end, int mipmap) {
        SpannableStringBuilder style = new SpannableStringBuilder(str);
        style.removeSpan(str);
        style.setSpan(new BackgroundColorSpan(mipmap), begin, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
        style.setSpan(new ForegroundColorSpan(Color.WHITE), begin, end, Spannable.SPAN_EXCLUSIVE_INCLUSIVE);
        style.setSpan(new RelativeSizeSpan(0.9f), begin, end, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
//        //设置图片
//        Drawable drawable = SoftApplication.softApplication.getResources().getDrawable(mipmap);
//        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
//        style.setSpan(new ImageSpan(drawable), begin, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        return style;
    }

    /**
     * 验证真实姓名格式
     */
    public static boolean isTrueName(String name) {
//        String telRegex = "^([\\u4e00-\\u9fa5]{2,13}|[a-zA-Z\\.\\s]{4,13})$"; //这里的正则觉着有问题  我ktv竟然不能输入
        return !TextUtils.isEmpty(name);
//        else
//            return name.matches(telRegex);
    }

    public static String setStrText(String text) {
        return text == null ? "" : text;
    }

    public static String setStrText(String text, String defalut) {
        if (defalut != null) {
            return text == null ? defalut : text;
        } else {
            return text == null ? "" : text;
        }
    }

    public static String setIntText(String text) {
        return TextUtils.isEmpty(text) ? "0" : text;
    }

    /**
     * 列表是否为空
     *
     * @param list 列表
     * @return true为空
     */
    public static boolean listIsEmpty(List list) {
        return list == null || list.isEmpty() || list.size() <= 0;
    }

    /**
     * 数值转成万
     *
     * @param number
     * @return
     */
    public static String setWString(int number) {
        if (number > 10000) {
            return div(number, 10000, 1) + "w";
        } else {
            return String.valueOf(number);
        }
    }

    public static String setWString(String number) {
        int intNumber = Integer.parseInt(setIntText(number));
        if (intNumber > 10000) {
            return div(intNumber, 10000, 1) + "w";
        } else {
            return String.valueOf(intNumber);
        }
    }

    public static String setDiscussionNum(String number) {
        long intNumber = Long.parseLong(setIntText(number));
        if (intNumber >= 10000 && intNumber < 99999999) {
            return div(intNumber, 10000, 1) + "万";
        } else if (intNumber >= 100000000) {
            return div(intNumber, 100000000, 1) + "亿";
        }
        return String.valueOf(intNumber);
    }

    public static String setLongNum(String number) {
        Long intNumber = Long.parseLong(setIntText(number));
        if (intNumber >= 10000 && intNumber < 99999999) {
            return div(intNumber, 10000, 1) + "万";
        } else if (intNumber >= 100000000) {
            return div(intNumber, 100000000, 1) + "亿";
        }
        return String.valueOf(intNumber);
    }

    public static InputFilter[] editFilter() {

        InputFilter inputFilter = new InputFilter() {
            Pattern pattern = Pattern.compile("[^a-zA-Z0-9\\u4E00-\\u9FA5_,.?!:;…~_\\-\"\"/@*+'()<>{}/[/]()<>{}\\[\\]=%&$|\\/♀♂#¥£¢€\"^` ，。？！：；……～“”、“（）”、（——）‘’＠‘·’＆＊＃《》￥《〈〉》〈＄〉［］￡［］｛｝｛｝￠【】【】％〖〗〖〗／〔〕〔〕＼『』『』＾「」「」｜﹁﹂｀．\\n]");

            @Override
            public CharSequence filter(CharSequence charSequence, int i, int i1, Spanned spanned, int i2, int i3) {
                Matcher matcher = pattern.matcher(charSequence);
                if (!matcher.find()) {
                    return null;
                } else {
                    ToastUtil.showShort("非法字符！");
                    return "";
                }

            }
        };
        return new InputFilter[]{inputFilter};
    }

    /**
     * @param targetStr 要处理的字符串
     * @description 切割字符串，将文本和img标签碎片化，如"ab<img>cd"转换为"ab"、"<img>"、"cd"
     */
    public static List<String> cutStringByImgTag(String targetStr) {
        List<String> splitTextList = new ArrayList<String>();
        Pattern pattern = Pattern.compile("<img.*?src=\\\"(.*?)\\\".*?>");
        Matcher matcher = pattern.matcher(targetStr);
        int lastIndex = 0;
        while (matcher.find()) {
            if (matcher.start() > lastIndex) {
                splitTextList.add(targetStr.substring(lastIndex, matcher.start()).replaceAll("<p><span>", "").replaceAll("</span></p>", ""));
            }
            splitTextList.add(targetStr.substring(matcher.start(), matcher.end()).replaceAll("<p><span>", "").replaceAll("</span></p>", ""));
            lastIndex = matcher.end();
        }
        if (lastIndex != targetStr.length()) {
            splitTextList.add(targetStr.substring(lastIndex).replaceAll("<p><span>", "").replaceAll("</span></p>", ""));
        }
        return splitTextList;
    }

    /**
     * 从html文本中提取图片地址，或者文本内容
     *
     * @param html       传入html文本
     * @param isGetImage true获取图片，false获取文本
     * @return
     */
    public static ArrayList<String> getTextFromHtml(String html, boolean isGetImage) {
        ArrayList<String> imageList = new ArrayList<>();
        ArrayList<String> textList = new ArrayList<>();
        //根据img标签分割出图片和字符串
        List<String> list = cutStringByImgTag(html);
        for (int i = 0; i < list.size(); i++) {
            String text = list.get(i);
            if (text.contains("<img") && text.contains("src=")) {
                //从img标签中获取图片地址
                String imagePath = getImgSrc(text);
                imageList.add(imagePath);
            } else {
                textList.add(text);
            }
        }
        //判断是获取图片还是文本
        if (isGetImage) {
            return imageList;
        } else {
            return textList;
        }
    }


    /**
     * 获取img标签中的src值
     *
     * @param content
     * @return
     */
    public static String getImgSrc(String content) {
        String str_src = null;
        //目前img标签标示有3种表达式
        //<img alt="" src="1.jpg"/>   <img alt="" src="1.jpg"></img>     <img alt="" src="1.jpg">
        //开始匹配content中的<img />标签
        Pattern p_img = Pattern.compile("<(img|IMG)(.*?)(/>|></img>|>)");
        Matcher m_img = p_img.matcher(content);
        boolean result_img = m_img.find();
        if (result_img) {
            while (result_img) {
                //获取到匹配的<img />标签中的内容
                String str_img = m_img.group(2);

                //开始匹配<img />标签中的src
                Pattern p_src = Pattern.compile("(src|SRC)=(\"|\')(.*?)(\"|\')");
                Matcher m_src = p_src.matcher(str_img);
                if (m_src.find()) {
                    str_src = m_src.group(3);
                }
                //结束匹配<img />标签中的src

                //匹配content中是否存在下一个<img />标签，有则继续以上步骤匹配<img />标签中的src
                result_img = m_img.find();
            }
        }
        return str_src;
    }


    public static Spanned setTextColor(String title, String color, String searchText) {
        if (TextUtils.isEmpty(title)) {
            return Html.fromHtml("");
        }
        if (TextUtils.isEmpty(searchText)) {
            return Html.fromHtml(title);
        }
        if (title.contains(searchText)) {
            return Html.fromHtml(title.substring(0, title.indexOf(searchText))
                    + "<font color='" + color + "'>"
                    + title.substring(title.indexOf(searchText), title.indexOf(searchText) + searchText.length())
                    + "</font>"
                    + title.substring(title.indexOf(searchText) + searchText.length()));
        }
        return Html.fromHtml(title);
    }

    public static void setNoAttention(Context mContext, TextView tvState) {
        if (tvState == null) return;

        tvState.setText("关注");
        tvState.setBackgroundResource(R.drawable.bg_fans_state_attion);
        StringUtils.modifyTextViewDrawable(tvState, mContext.getResources().getDrawable(R.mipmap.guanzhu_media), 0);
        tvState.setTextColor(mContext.getResources().getColor(R.color.a2592FC));
    }

    public static void setAlreadyAttention(Context mContext, TextView tvState) {
        if (tvState == null) return;
        tvState.setText("已关注");
        tvState.setBackgroundResource(R.drawable.bg_attention);
        StringUtils.modifyTextViewDrawable(tvState, null, 0);
        tvState.setTextColor(mContext.getResources().getColor(R.color.color_A0A3AF));
    }

    public static void setBothAttention(Context mContext, TextView tvState) {
        if (tvState == null) return;
        tvState.setText("互相关注");
        tvState.setBackgroundResource(R.drawable.bg_attention);
        StringUtils.modifyTextViewDrawable(tvState, null, 0);
        tvState.setTextColor(mContext.getResources().getColor(R.color.color_A0A3AF));
    }

    /**
     * 关注状态的改变  0未关注 1已关注 2互相关注 3被关注
     * 关注状态的改变
     *
     * @param tv_attention
     * @param attentionType
     */
    public static void setAttention(Context mContext, TextView tv_attention, String attentionType) {
        if (isNotNull(attentionType)) {
            if ("0".equals(attentionType) || "3".equals(attentionType)) {
                setNoAttention(mContext, tv_attention);
            } else if ("1".equals(attentionType)) {
                setAlreadyAttention(mContext, tv_attention);
            } else {
                setBothAttention(mContext, tv_attention);
            }
        } else {
            setNoAttention(mContext, tv_attention);
        }
    }

    /**
     * 关注状态的改变
     * 如果是cms账号，没有关注按钮，则无论如何不显示关注按钮
     * 和此类里的setMediaAndVIP 方法配合使用
     * 只有search/recommend/every/videoRecommend接口有未登录情况下followType是否为空的判断
     *
     * @param tv_attention
     * @param attentionType
     */
    public static void setAttention(View tv_attention, String attentionType) {
        if (isNotNull(attentionType)) {
            if (("1".equals(attentionType) || "2".equals(attentionType)) && (tv_attention.getVisibility() == View.VISIBLE)) {
                tv_attention.setVisibility(View.GONE);
            }
        }
    }


    public static void setAttentionStatus(Context mContext, LinearLayout linearLayout, ImageView imageView, TextView tv_attention, String attentionType) {
        setAttentionStatus(mContext, linearLayout, imageView, tv_attention, attentionType, null);
    }

    public static void setAttentionStatus(Context mContext, LinearLayout linearLayout, ImageView imageView, TextView tv_attention, String attentionType, ImageView ivAttentionTop) {
        if (isNotNull(attentionType)) {
            if ("0".equals(attentionType) || "3".equals(attentionType)) {
                tv_attention.setText("关注");
                tv_attention.setTextColor(mContext.getResources().getColor(R.color.a2592FC));
                imageView.setVisibility(View.VISIBLE);
                linearLayout.setBackgroundResource(R.drawable.attention_shape);
                if (ivAttentionTop != null) {
                    ivAttentionTop.setImageResource(R.mipmap.guanzhu_video);
                }
            } else if ("1".equals(attentionType)) {
                tv_attention.setText("已关注");
                tv_attention.setTextColor(mContext.getResources().getColor(R.color.color_A0A3AF));
                linearLayout.setBackgroundResource(R.drawable.shape2_a0a3af);
                imageView.setVisibility(View.GONE);

                if (ivAttentionTop != null) {
                    ivAttentionTop.setImageResource(R.mipmap.guanzhu_circle_un);
                }

            } else {
                tv_attention.setText("互相关注");
                tv_attention.setTextColor(mContext.getResources().getColor(R.color.color_A0A3AF));
                linearLayout.setBackgroundResource(R.drawable.shape2_a0a3af);
                imageView.setVisibility(View.GONE);
                if (ivAttentionTop != null) {
                    ivAttentionTop.setImageResource(R.mipmap.guanzhu_circle_un);
                }

            }
        } else {
            tv_attention.setText("关注");
            tv_attention.setTextColor(mContext.getResources().getColor(R.color.a2592FC));
            linearLayout.setBackgroundResource(R.drawable.attention_shape);
            imageView.setVisibility(View.VISIBLE);
            if (ivAttentionTop != null) {
                ivAttentionTop.setImageResource(R.mipmap.guanzhu_video);
            }

        }
    }

    /**
     * 转换播放时长
     *
     * @param timeStr 被转换的时长
     * @return 时长
     */
    public static int getPlayLength(String timeStr) {
        if (StringUtil.isNullOrEmpty(timeStr)) {
            return 0;
        }
        String[] time = timeStr.split(":");
        if (time.length == 2) {
            return Integer.valueOf(StringUtil.setIntText(time[0])) * 60 + Integer.valueOf((time[1]));
        } else {
            return Integer.valueOf(StringUtil.setIntText(time[0])) * 60 * 60 + Integer.valueOf((time[1])) * 60 + Integer.valueOf((time[1]));
        }
    }

    public static String getPlayTimeLength(String timeStr) {
        String setIntText = StringUtil.setIntText(timeStr);
        Long timeS = 0l;
        if (setIntText.contains(".")) {
            timeS = Long.parseLong(setIntText.substring(0, setIntText.indexOf(".")));
        } else if (setIntText.contains(":")) {
            return timeStr;
        } else {
            timeS = Long.parseLong(setIntText);

        }

        if (timeS <= 0 || timeS >= 24 * 60 * 60) {
            return "00:00";
        }
        long totalSeconds = timeS;
        int seconds = (int) (totalSeconds % 60);
        int minutes = (int) ((totalSeconds / 60));
//        int minutes = (int) ((totalSeconds / 60) % 60);
        int hours = (int) (totalSeconds / 3600);
        StringBuilder stringBuilder = new StringBuilder();
        Formatter mFormatter = new Formatter(stringBuilder, Locale.getDefault());
//        if (hours > 0) {  //1:20:16  改成78:20  和ios保持统一  王勇
//            return mFormatter.format("%d:%02d:%02d", hours, minutes, seconds).toString();
//        } else {
        return mFormatter.format("%02d:%02d", minutes, seconds).toString();
//        }
    }

    public static String getFileSuffix(String sourceUrl) {
        String splitUrl = sourceUrl;
        if (sourceUrl.startsWith("http://") || sourceUrl.startsWith("https://")) {
            splitUrl = sourceUrl.substring(sourceUrl.indexOf("//") + 2);
        }
        splitUrl = splitUrl.substring(splitUrl.indexOf("/"));

        String[] split = splitUrl.split("/|\\?|&|@");
        String suffix = null;
        for (String str : split) {
            if (!StringUtil.isNullOrEmpty(str) && str.contains(".")) {
                try {
                    suffix = str.substring(str.lastIndexOf(".") + 1).toLowerCase();
                } catch (Exception e) {
                    suffix = null;
                }
            }
        }
        return suffix;
    }

    private static Typeface numberType;
    private static Typeface italicType;


    /**
     * 设置字体粗体
     *
     * @param mContext
     * @return
     */
    public static void setTypeFaceBold(TextView textView, Context mContext) {
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT_BOLD);
        }
    }


    public static void setTypeNumberBoldItalic(TextView textView, Context mContext) {
        if (italicType == null) {
            italicType = Typeface.createFromAsset(mContext.getAssets(), "fonts/din_blackitalic.otf");
        }
        if (textView != null && italicType != textView.getTypeface()) {
            textView.setTypeface(italicType);
        }
    }

    public static void setTypeNumberBold(TextView textView, Context mContext) {
        if (numberType == null) {
            numberType = Typeface.createFromAsset(mContext.getAssets(), "fonts/dincond_bbold.otf");
        }
        if (numberType != textView.getTypeface()) {
            textView.setTypeface(numberType);
        }
    }

    /**
     * @param strAll  全部文字
     * @param keyWord
     * @return
     */
    public static void setTextChange(Context mContext, TextView textView, String strAll, String keyWord) {
        SpannableString span = new SpannableString(strAll);
        if (keyWord != null) {
            span.setSpan(new MyTypefaceSpan(Typeface.DEFAULT), 0, strAll.indexOf(keyWord), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
//            //设置字体前景色
            span.setSpan(new ForegroundColorSpan(mContext.getResources().getColor(R.color.color_4A7EB0)), strAll.indexOf(keyWord), strAll.indexOf(keyWord) + keyWord.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            span.setSpan(new MyTypefaceSpan(Typeface.DEFAULT), strAll.indexOf(keyWord), strAll.indexOf(keyWord) + keyWord.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            span.setSpan(new MyTypefaceSpan(Typeface.DEFAULT), strAll.indexOf(keyWord) + keyWord.length(), strAll.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            textView.setText(span);
        } else {
            textView.setText(strAll);
        }

    }

    /**
     * @param strAll 全部文字
     * @return
     */
    public static void setTextFirst(Context mContext, TextView textView, String strAll) {
        SpannableString span = new SpannableString(strAll);
        if (numberType == null) {
            numberType = Typeface.createFromAsset(mContext.getAssets(), "fonts/dincond_bbold.otf");
        }
        span.setSpan(new MyTypefaceSpan(Typeface.DEFAULT), 6, strAll.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        span.setSpan(new MyTypefaceSpan(numberType), 0, 6, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        //设置字体前景色
        span.setSpan(new ForegroundColorSpan(mContext.getResources().getColor(R.color.color_98989C)), 0, 6, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        span.setSpan(new AbsoluteSizeSpan(UIUtil.dip2px(mContext, 16)), 0, 6, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        span.setSpan(new SuperScriptTextSpan(1.0 / 10.0), 0, 6, SpannableString.SPAN_INCLUSIVE_EXCLUSIVE);
        textView.setText(span);
    }


    public static String getTag(String isAuthor, String mediaType, int mediaIsIdentification) {
        String tag = "";
        if (mediaIsIdentification == 1 && (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc")) && !TextUtils.isEmpty(isAuthor) && isAuthor.equals("1")) {
            tag = "&thinsp;<img src=\"drawable://v_icon\">&thinsp;<img src=\"drawable://icon_author\">";
        } else if (!TextUtils.isEmpty(isAuthor) && isAuthor.equals("1")) {
            tag = "&thinsp;<img src=\"drawable://icon_author\">";
        } else if (!TextUtils.isEmpty(mediaType) && mediaType.equals("pgc") && mediaIsIdentification == 1) {
            tag = "&thinsp;<img src=\"drawable://v_icon\">";
        }
        return tag;
    }

    public static String getAuthorTag(String isAuthor) {
        String tag = "";
        if (!TextUtils.isEmpty(isAuthor) && isAuthor.equals("1")) {
            tag = "&thinsp;<img src=\"drawable://icon_author\">";
        }
        return tag;
    }

    public static String getSelectedTag(String isSelected) {
        String tag = "";
        if (!TextUtils.isEmpty(isSelected) && isSelected.equals("1")) {
            tag = "&thinsp;<img src=\"drawable://icon_selected\">";
        }
        return tag;
    }

    public static String getFlashTag(String commentType) {
        String tag = "";
        if (commentType == null) {
            commentType = "";
        }
        if (TextUtils.isEmpty(commentType) || commentType.equals(Constants.COMMENT_TYPE_FLASH)) {
            tag = "&thinsp;<img src=\"drawable://icon_flash\">";
        }
        return tag;
    }

    /**
     * 设置字体标体
     *
     * @param mContext
     * @return
     */
    public static void setTypeFaceBiao(TextView textView, Context mContext) {
        if (textView != null) {
            textView.setTypeface(Typeface.DEFAULT);
        }
    }

    /**
     * 去重
     *
     * @param list
     * @return
     */
    public static List removeDuplicate(List list) {
        HashSet h = new HashSet(list);
        list.clear();
        list.addAll(h);
        return list;
    }


    /**
     * 设置textView结尾...后面显示的文字和颜色
     *
     * @param context    上下文
     * @param textView   textview
     * @param minLines   最少的行数
     * @param originText 原文本
     * @param endText    结尾文字
     * @param endColorID 结尾文字颜色id
     * @param isExpand   当前是否是展开状态
     */
    public static void toggleEllipsize(final Context context,
                                       final TextView textView,
                                       final int minLines,
                                       final String originText,
                                       final String endText,
                                       final int endColorID,
                                       final int maxLength,
                                       final boolean isExpand) {
        if (TextUtils.isEmpty(originText)) {
            return;
        }
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver
                .OnGlobalLayoutListener() {

            @Override
            public void onGlobalLayout() {
                if (isExpand) {
                    textView.setText(originText);
                } else {
                    int paddingLeft = textView.getPaddingLeft();
                    int paddingRight = textView.getPaddingRight();
                    TextPaint paint = textView.getPaint();
                    float moreText = textView.getTextSize() * endText.length();
                    float availableTextWidth = (textView.getWidth() - paddingLeft - paddingRight) *
                            minLines - moreText;

                    CharSequence ellipsizeStr = TextUtils.ellipsize(originText, paint,
                            availableTextWidth, TextUtils.TruncateAt.MARQUEE);
                    if (maxLength < originText.length()) {
                        CharSequence temp = originText.substring(0, maxLength) + endText;


                        /**
                         * 设置被代替文字的颜色和大小，同下
                         */

                        setSpan(context, temp, originText, endColorID, endText, textView);

                    } else {
                        if (ellipsizeStr.length() < originText.length()) {
                            CharSequence temp = ellipsizeStr + endText;


                            /**
                             * 设置被代替文字的颜色和大小
                             */
                            setSpan(context, temp, originText, endColorID, endText, textView);
                        } else {
                            textView.setText(originText);
                        }
                    }

                }
                if (Build.VERSION.SDK_INT >= 16) {
                    textView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                } else {
                    textView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            }
        });
    }

    /**
     * UnderlineSpan代替ForegroundColorSpan使用，以便同时设置颜色和点击事件
     *
     * @param context
     * @param temp
     * @param originText
     * @param endColorID
     * @param endText
     * @param textView
     */
    private static void setSpan(Context context, CharSequence temp, String originText, int endColorID, String endText, TextView textView) {
        SpannableStringBuilder ssb = new SpannableStringBuilder(temp);
//        ssb.setSpan(new ForegroundColorSpan(context.getResources().getColor
//                        (endColorID)),
//                temp.length() - endText.length(), temp.length(),
//                Spannable.SPAN_INCLUSIVE_EXCLUSIVE);
        ssb.setSpan(new ClickableSpan() {
                        @Override
                        public void onClick(@NonNull View widget) {
                            textView.setText(originText);
                        }
                    }, temp.length() - endText.length(), temp.length(),
                Spannable.SPAN_INCLUSIVE_EXCLUSIVE);
        ssb.setSpan(new UnderlineSpan() {
                        @Override
                        public void updateDrawState(@NonNull TextPaint ds) {
                            super.updateDrawState(ds);
                            ds.setColor(context.getResources().getColor(endColorID));
                            ds.setUnderlineText(false);
                        }
                    }, temp.length() - endText.length(), temp.length(),
                Spannable.SPAN_INCLUSIVE_EXCLUSIVE);
        textView.setText(ssb);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }


    /**
     * 判断是否是当前登录人
     *
     * @param baseSearchBean
     * @return
     */
    public static Boolean isUser(BaseSearchBean baseSearchBean) {
        if (baseSearchBean == null) {
            return false;
        }
        String baseMediaType = StringUtil.setStrText(baseSearchBean.getMediaType());
        String baseMediaId = StringUtil.setStrText(baseSearchBean.getMediaId());
        String basePgcId = StringUtil.setStrText(baseSearchBean.getPgcId());
        String userMediaType = UserData.getUserInfo() != null ? StringUtil.setStrText(UserData.getUserInfo().getMediaType()) : "0";
        String userMediaId = UserData.getUserInfo() != null ? StringUtil.setStrText(UserData.getUserInfo().getMediaId()) : "0";

        return (baseMediaType.equals("ugc") && userMediaType.equals("ugc") && baseMediaId.equals(userMediaId)) ||
                (baseMediaType.equals("pgc") && userMediaType.equals("pgc") && basePgcId.equals(userMediaId));
    }

    /**
     * 判断账户是否相同
     *
     * @param baseSearchBean
     * @return
     */
    public static Boolean isSame(BaseSearchBean baseSearchBean, BaseSearchBean baseSearchBean1) {
        if (baseSearchBean == null) {
            return false;
        }
        if (baseSearchBean1 == null) {
            return false;
        }
        String baseMediaType = StringUtil.setStrText(baseSearchBean.getMediaType());
        String baseMediaId = StringUtil.setStrText(baseSearchBean.getMediaId());
        String basePgcId = StringUtil.setStrText(baseSearchBean.getPgcId());

        String baseMediaType1 = StringUtil.setStrText(baseSearchBean1.getMediaType());
        String baseMediaId1 = StringUtil.setStrText(baseSearchBean1.getMediaId());
        String basePgcId1 = StringUtil.setStrText(baseSearchBean1.getPgcId());

        return (baseMediaType.equals("ugc") && baseMediaType1.equals("ugc") && baseMediaId.equals(baseMediaId1)) ||
                (baseMediaType.equals("pgc") && baseMediaType1.equals("pgc") && basePgcId.equals(basePgcId1));
    }

    /**
     * 判断账户是否相同
     *
     * @param baseSearchBean
     * @return
     */
    public static Boolean isSame(UserBean userBean, BaseSearchBean baseSearchBean) {
        if (baseSearchBean == null) {
            return false;
        }
        if (userBean == null) {
            return false;
        }
        String baseMediaType = StringUtil.setStrText(userBean.getMediaType());
        String baseMediaId = StringUtil.setStrText(userBean.getMediaId());
        String basePgcId = StringUtil.setStrText(userBean.getMediaId());

        String baseMediaType1 = StringUtil.setStrText(baseSearchBean.getMediaType());
        String baseMediaId1 = StringUtil.setStrText(baseSearchBean.getMediaId());
        String basePgcId1 = StringUtil.setStrText(baseSearchBean.getPgcId());

        return (baseMediaType.equals("ugc") && baseMediaType1.equals("ugc") && baseMediaId.equals(baseMediaId1)) ||
                (baseMediaType.equals("pgc") && baseMediaType1.equals("pgc") && basePgcId.equals(basePgcId1));
    }

    /**
     * 判断账户是否相同
     *
     * @param searchHaikeHaoBean
     * @return
     */
    public static Boolean isSame(UserBean userBean, SearchHaikeHaoBean searchHaikeHaoBean) {
        if (searchHaikeHaoBean == null) {
            return false;
        }
        if (userBean == null) {
            return false;
        }
        String baseMediaType = StringUtil.setStrText(userBean.getMediaType());
        String baseMediaId = StringUtil.setStrText(userBean.getMediaId());
        String basePgcId = StringUtil.setStrText(userBean.getMediaId());

        String baseMediaType1 = StringUtil.setStrText(searchHaikeHaoBean.getMediaType());
        String baseMediaId1 = StringUtil.setStrText(searchHaikeHaoBean.getMediaId());
        String basePgcId1 = StringUtil.setStrText(searchHaikeHaoBean.getMediaId());

        return (baseMediaType.equals("ugc") && baseMediaType1.equals("ugc") && baseMediaId.equals(baseMediaId1)) ||
                (baseMediaType.equals("pgc") && baseMediaType1.equals("pgc") && basePgcId.equals(basePgcId1));
    }

    public static Boolean isSame(UserBean userBean, UserBean searchUserBean) {
        if (searchUserBean == null) {
            return false;
        }
        if (userBean == null) {
            return false;
        }
        String baseMediaType = StringUtil.setStrText(userBean.getMediaType());
        String baseMediaId = StringUtil.setStrText(userBean.getMediaId());
        String basePgcId = StringUtil.setStrText(userBean.getMediaId());

        String baseMediaType1 = StringUtil.setStrText(searchUserBean.getMediaType());
        String baseMediaId1 = StringUtil.setStrText(searchUserBean.getMediaId());
        String basePgcId1 = StringUtil.setStrText(searchUserBean.getMediaId());

        return (baseMediaType.equals("ugc") && baseMediaType1.equals("ugc") && baseMediaId.equals(baseMediaId1)) ||
                (baseMediaType.equals("pgc") && baseMediaType1.equals("pgc") && basePgcId.equals(basePgcId1));
    }

    public static boolean isAuthor(String mediaType, String mediaId, String pgcId) {
        String baseMediaType = StringUtil.setStrText(mediaType);
        String baseMediaId = StringUtil.setStrText(mediaId);
        String basePgcId = StringUtil.setStrText(pgcId);
        String userMediaType = UserData.getUserInfo() != null ? StringUtil.setStrText(UserData.getUserInfo().getMediaType()) : "0";
        String userMediaId = UserData.getUserInfo() != null ? StringUtil.setStrText(UserData.getUserInfo().getMediaId()) : "0";

        return (baseMediaType.equals("ugc") && userMediaType.equals("ugc") && baseMediaId.equals(userMediaId)) ||
                (baseMediaType.equals("pgc") && userMediaType.equals("pgc") && basePgcId.equals(userMediaId));
    }

    /**
     * 20201010 最新需求，只要origin非空，就按白名单算
     * 20221213  直播白名单，和宇鹏、吕杰讨论结果，mediaIsPartner判断白名单，origin取数据
     *
     * @return
     */
    public static boolean isOriginUnInderfy(BaseSearchBean baseSearchBean) {
//        return origin != null && "0".equals(StringUtil.setStrText(origin.getMediaIsIdentification()));
        return baseSearchBean.getMediaIsPartner() != null && "1".equals(baseSearchBean.getMediaIsPartner()) && baseSearchBean.getOrigin() != null && baseSearchBean.getOrigin().getPgcId() != null;
    }

    public static boolean isPgcAndVip(BaseSearchBean baseSearchBean) {
        return "pgc".equals(StringUtil.setStrText(baseSearchBean.getMediaType())) && "1".equals(StringUtil.setStrText(baseSearchBean.getMediaIsIdentification()));
    }

    public static boolean isPgcAndUnVip(BaseSearchBean baseSearchBean) {
        return "pgc".equals(StringUtil.setStrText(baseSearchBean.getMediaType())) && !"1".equals(StringUtil.setStrText(baseSearchBean.getMediaIsIdentification()));
    }

    public static boolean canJumpPersonal(BaseSearchBean baseSearchBean) {
        if (baseSearchBean == null) {
            return false;
        }
        if (isOriginUnInderfy(baseSearchBean)) {
            return false;
        } else {
            return true;
        }
    }

    public static boolean canJumpPersonal(AttentionBean attentionBean) {
        if (attentionBean == null) {
            return false;
        }
        // 20201028  都不在判断pgc是否已认证
//        return !("pgc".equals(StringUtil.setStrText(attentionBean.getMediaType())) && "0".equals(StringUtil.setStrText(attentionBean.getIsIdentification())));
        return true;
    }

    public static boolean canJumpPersonal(SearchHaikeHaoBean searchHaikeHaoBean) {
        if (searchHaikeHaoBean == null) {
            return false;
        }
        // 20201028  都不在判断pgc是否已认证
//        return !("pgc".equals(StringUtil.setStrText(searchHaikeHaoBean.getMediaType())) && "0".equals(StringUtil.setStrText(searchHaikeHaoBean.getIsIdentification())));
        return true;
    }

    public static boolean canJumpPersonal(UserBean userBean) {
        if (userBean == null) {
            return false;
        }
        // 20201028  都不在判断pgc是否已认证
        // return !"pgc".equals(StringUtil.setStrText(userBean.getMediaType())) || "1".equals(StringUtil.setStrText(userBean.getIsIdentification()));
        return true;
    }

    public static boolean canJumpPersonal(MessageCountBean messageCountBean) {
        if (messageCountBean == null) {
            return false;
        }
        // 20201028  都不在判断pgc是否已认证
//        return !"pgc".equals(StringUtil.setStrText(messageCountBean.getFromMediaType())) || "1".equals(StringUtil.setStrText(messageCountBean.getFromIsIdentification()));
        return true;
    }

    public static void setMediaAndVIP(BaseSearchBean baseSearchBean, ImageView avatar, TextView
            tvMediaName, ImageView ivVip) {
        setMediaAndVIP(baseSearchBean, avatar, tvMediaName, null, ivVip, null, null);
    }


    public static void setMediaAndVIP(BaseSearchBean baseSearchBean, ImageView avatar, TextView
            tvMediaName, ImageView ivVip, View tvAttention) {
        setMediaAndVIP(baseSearchBean, avatar, tvMediaName, null, ivVip, tvAttention, null);
    }

    /**
     * @param baseSearchBean
     * @param avatar
     * @param tvMediaName
     * @param ivVip
     * @param tvAttention
     * @param rlAvator       只代表pgc未认证的是否显示
     */
    public static void setMediaAndVIP(BaseSearchBean baseSearchBean, ImageView avatar, TextView
            tvMediaName, TextView tvDecrible, ImageView ivVip, View tvAttention, View rlAvator) {
        /**
         * pgc没认证的时候隐藏关注按钮和VIP
         */
        if (isOriginUnInderfy(baseSearchBean)) {
            BaseSearchBean.Origin origin = baseSearchBean.getOrigin();
            ivVip.setVisibility(View.GONE);
            if (tvAttention != null)
                tvAttention.setVisibility(View.GONE);
            if (rlAvator != null) {
                rlAvator.setVisibility(View.GONE);
            } else {
                avatar.setVisibility(View.VISIBLE);
                if (StringUtil.isNotNull(origin.getMediaIcon())) {
                    GlideUtil.showHkCircleImage(origin.getMediaIcon(), avatar);
                } else {
                    GlideUtil.showHkCircleImage("", avatar);
                }
            }
            tvMediaName.setText(StringUtil.setStrText(origin.getMediaName()));
            if (tvDecrible != null) {
                tvDecrible.setText(StringUtil.setStrText("暂无简介"));
            }
        } else {
            if (rlAvator != null) {
                rlAvator.setVisibility(View.VISIBLE);
            }
            if (avatar != null) {
                avatar.setVisibility(View.VISIBLE);
            }
            if ("pgc".equals(StringUtil.setStrText(baseSearchBean.getMediaType())) && "1".equals(StringUtil.setStrText(baseSearchBean.getMediaIsIdentification()))) {
                ivVip.setVisibility(View.VISIBLE);
                if (tvAttention != null)
                    tvAttention.setVisibility(View.VISIBLE);
            } else {//勇哥银铃20201028  不再做pgc未认证判断
//                if ("pgc".equals(StringUtil.setStrText(baseSearchBean.getMediaType())) && !"1".equals(StringUtil.setStrText(baseSearchBean.getMediaIsIdentification()))) {
//                    if (tvAttention != null)
//                        tvAttention.setVisibility(View.GONE);
//                } else {
                if (tvAttention != null)
                    tvAttention.setVisibility(View.VISIBLE);
//                }
                ivVip.setVisibility(View.GONE);
            }

            if (StringUtil.isNotNull(baseSearchBean.getMediaIcon())) {
                GlideUtil.showHkCircleImage(baseSearchBean.getMediaIcon(), avatar);
            } else {
                GlideUtil.showHkCircleImage("", avatar);
            }
            tvMediaName.setText(StringUtil.setStrText(baseSearchBean.getMediaName()));
            if (tvDecrible != null) {
                tvDecrible.setText(StringUtil.setStrText(baseSearchBean.getMediaSignature(), "暂无简介"));
            }
        }

        if (StringUtil.isUser(baseSearchBean)) {
            if (tvAttention != null)
                tvAttention.setVisibility(View.GONE);
        }

    }

    public static Intent getDetailIntent(Context context, PushData pushData) {
        String contentType = pushData.getContentType();
        Bundle bundle = new Bundle();
        Intent detailIntent = null;
        switch (contentType) {
            case Constants.TYPE_ARTICLE:
                bundle.putString("id", pushData.getContentCode());
                detailIntent = new Intent(context, NewsDetailsActivity.class);
                break;
            case Constants.TYPE_ALTAS:
                bundle.putString("id", pushData.getContentCode());
                detailIntent = new Intent(context, ShowImagesActivity.class);
                break;
            case Constants.TYPE_VIDEO:
                bundle.putString(VideoDetailActivity.VIDEO_CONTENTCODE, pushData.getContentCode());
                bundle.putString(VideoDetailActivity.VIDEO_CONTENTTYPE, contentType);
                detailIntent = new Intent(context, VideoDetailActivity.class);
                break;
            case Constants.TYPE_TOPIC:
                bundle.putString("topicId", pushData.getContentCode());
                detailIntent = new Intent(context, HuatiDetaisActivity.class);
                break;
            case Constants.TYPE_FREASH:
                bundle.putString("id", pushData.getContentCode());
                detailIntent = new Intent(context, UGCDetailsActivity.class);
                break;
            case Constants.TYPE_SMALL_VIDEO:
                bundle.putString("mid", pushData.getContentCode());
                detailIntent = new Intent(context, SmallVideoActivtiy.class);
                break;
            case Constants.TYPE_CIRCLE:
                bundle.putString(CircleDetailActivity.CIRCLE_ID, pushData.getContentCode());
                detailIntent = new Intent(context, CircleDetailActivity.class);
                break;
            case Constants.TYPE_SPECIAL:
                if (StringUtil.setStrText(pushData.getIsH5()).equals("1")) {
                    bundle.putString("outLinkUrl", StringUtil.setStrText(pushData.getLinkUrl()));
                    detailIntent = new Intent(context, H5SpecialActivity.class);
                } else {
                    bundle.putString("specialId", pushData.getContentCode());
                    detailIntent = new Intent(context, SpecialScrollingActivity.class);
                }

                break;
            case Constants.TYPE_OUTLINK:
                bundle.putString("outLinkUrl", StringUtil.setStrText(pushData.getLinkUrl()));
                bundle.putString("title", StringUtil.setStrText(pushData.getTitle()));
                bundle.putString("describe", StringUtil.setStrText(pushData.getContent()));
                bundle.putString("icon", StringUtil.setStrText(pushData.getMaterialUrl()));
                LogUtils.d("startActivity5");
                detailIntent = new Intent(context, WebViewActivity.class);
                break;
        }
        if (detailIntent != null) {
            detailIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            detailIntent.putExtras(bundle);
        }
        return detailIntent;
    }
        //--20250617 去掉神策
    public static void sensorUtils(BaseSearchBean baseSearchBeans) {
//        try {
//            if (baseSearchBeans != null && baseSearchBeans.getVideo() != null) {
//                List<VideoBean> searchBeansVideo = baseSearchBeans.getVideo();
//                if (searchBeansVideo != null && searchBeansVideo.size() > 0 && searchBeansVideo.get(0) != null) {
//                    VideoBean videoBean = searchBeansVideo.get(0);
//                    String setIntText = StringUtil.setIntText(videoBean.getLength());
//                    int timeS = 0;
//                    if (setIntText.contains(".")) {
//                        timeS = Integer.parseInt(setIntText.substring(0, setIntText.indexOf(".")));
//                    } else if (setIntText.contains(":")) {
//                        timeS = Integer.parseInt(setIntText.substring(0, setIntText.indexOf(":")));
//                    }
//                    long publishTime;
//                    if (TextUtils.isEmpty(baseSearchBeans.getCreateTimeStamp())) {
//                        publishTime = 0;
//                    } else {
//                        publishTime = Long.parseLong(baseSearchBeans.getCreateTimeStamp());
//                    }
//                    SensorsShareBean sensorsBean = SensorsUtils.getShareBean(baseSearchBeans.getCreateTime(), publishTime, baseSearchBeans.getId(), baseSearchBeans.getTitle(), baseSearchBeans.getContentType(), baseSearchBeans.getChannel(), baseSearchBeans.getChannelTitle(), baseSearchBeans.getCategory());
//                    sensorsBean.setAuthor_mediaId(baseSearchBeans.getMediaId());
//                    sensorsBean.setAuthor_type(baseSearchBeans.getMediaType());
//                    sensorsBean.setAuthor_pgcId(baseSearchBeans.getPgcId());
//                    sensorsBean.setAuthor_medianame(baseSearchBeans.getMediaName());
//                    SensorsUtils.videoPlay(sensorsBean, baseSearchBeans.getChannel(), baseSearchBeans.getChannelTitle(), Double.parseDouble(StringUtil.setIntText(videoBean.getLength())), Integer.valueOf(StringUtil.setIntText(baseSearchBeans.getPlayCount())));
//                }
//
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

    }

    public static void sensorUtils(AdBean adBean) {
//        try {
//            if (adBean != null && adBean.getVideoUrl() != null) {
//                String setIntText = StringUtil.setIntText(adBean.getVideoLength());
//                int timeS = 0;
//                if (setIntText.contains(".")) {
//                    timeS = Integer.parseInt(setIntText.substring(0, setIntText.indexOf(".")));
//                } else if (setIntText.contains(":")) {
//                    timeS = Integer.parseInt(setIntText.substring(0, setIntText.indexOf(":")));
//                }
//                long publishTime = adBean.getPublishTime();
//                SensorsShareBean sensorsBean = SensorsUtils.getShareBean("", publishTime, adBean.getFileCode(), adBean.getTitle(), adBean.getContentType(), null, null, null);
//                sensorsBean.setAuthor_mediaId(adBean.getMediaId());
//                sensorsBean.setAuthor_type(adBean.getMediaType());
//                sensorsBean.setAuthor_pgcId(adBean.getPgcId());
//                sensorsBean.setAuthor_medianame(adBean.getMediaName());
//                SensorsUtils.videoPlay(sensorsBean, null, null, Double.parseDouble(StringUtil.setIntText(adBean.getVideoLength())), Integer.valueOf(StringUtil.setIntText(adBean.getViewCount())));
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        }

    }

    public static void videoEnd(BaseSearchBean baseSearchBean, int playCompletionTimes, long currentPositionWhenPlaying) {
//        if (baseSearchBean != null) {
//            long publishTime;
//            if (TextUtils.isEmpty(baseSearchBean.getCreateTimeStamp())) {
//                publishTime = 0;
//            } else {
//                publishTime = Long.parseLong(baseSearchBean.getCreateTimeStamp());
//            }
//            SensorsShareBean shareBean = SensorsUtils.getShareBean(baseSearchBean.getCreateTime(), publishTime, baseSearchBean.getId(), baseSearchBean.getTitle(), baseSearchBean.getContentType(), baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), baseSearchBean.getCategory());
//            shareBean.setAuthor_mediaId(baseSearchBean.getMediaId());
//            shareBean.setAuthor_pgcId(baseSearchBean.getPgcId());
//            shareBean.setAuthor_type(baseSearchBean.getMediaType());
//            shareBean.setAuthor_medianame(baseSearchBean.getMediaName());
//
//            if (baseSearchBean.getVideo() != null && baseSearchBean.getVideo().get(0) != null) {
//                VideoBean videoBean = baseSearchBean.getVideo().get(0);
//                SensorsUtils.videoEnd(shareBean, baseSearchBean.getChannel(), baseSearchBean.getChannelTitle(), Double.parseDouble(StringUtil.setIntText(videoBean.getLength())), Integer.valueOf(StringUtil.setIntText(baseSearchBean.getPlayCount())), playCompletionTimes, currentPositionWhenPlaying);
//            }
//        }
    }
//    应用被下架，说是SSL安全漏洞的问题，请问一下，是不是只需要将handler.proceed()改成弹框提示，用户操作，同意就handler.proceed()不同意就handler.cancel（）就可以了是吧

    public static void setSSL(SslErrorHandler handler, Context mContext) {
        String umeng_channel = getChannelName(mContext);
        final SslErrorHandler mHandler;
        mHandler = handler;
        if (umeng_channel != null && umeng_channel.contains("Google")) {
            AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
            builder.setMessage("ssl证书验证失败");
            builder.setPositiveButton("继续", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    mHandler.proceed();
                }
            });
            builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
                @Override
                public void onClick(DialogInterface dialog, int which) {
                    mHandler.cancel();
                }
            });
            builder.setOnKeyListener(new DialogInterface.OnKeyListener() {
                @Override
                public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                    if (event.getAction() == KeyEvent.ACTION_UP && keyCode == KeyEvent.KEYCODE_BACK) {
                        mHandler.cancel();
                        dialog.dismiss();
                        return true;
                    }
                    return false;
                }
            });
            AlertDialog dialog = builder.create();
            dialog.show();
        } else {
            mHandler.proceed();
        }

    }

    /**
     * 获取渠道名
     *
     * @param mContext 此处习惯性的设置为activity，实际上context就可以
     * @return 如果没有获取成功，那么返回值为空
     */
    public static String getChannelName(Context mContext) {
        if (mContext == null) {
            return null;
        }
        String channelName = null;
        try {
            PackageManager packageManager = mContext.getPackageManager();
            if (packageManager != null) {
                //注意此处为ApplicationInfo 而不是 ActivityInfo,因为友盟设置的meta-data是在application标签中，而不是某activity标签中，所以用ApplicationInfo
                ApplicationInfo applicationInfo = packageManager.
                        getApplicationInfo(mContext.getPackageName(), PackageManager.GET_META_DATA);
                if (applicationInfo != null) {
                    if (applicationInfo.metaData != null) {
                        channelName = String.valueOf(applicationInfo.metaData.get("UMENG_CHANNEL"));
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return channelName;
    }

    public static BaseSearchBean getMessageEventGuanzhuDetail(MessageEvent event, BaseSearchBean baseSearchBean) {
        if (event.getObject() instanceof UserBean) {
            UserBean userBean = (UserBean) event.getObject();
            if (StringUtil.isSame(userBean, baseSearchBean)) {
                baseSearchBean.setFollowType(event.getParam3() + "");

            }
        } else if (event.getObject() instanceof BaseSearchBean) {
            BaseSearchBean baseBean = (BaseSearchBean) event.getObject();
            if (StringUtil.isSame(baseBean, baseSearchBean)) {
                baseSearchBean.setFollowType(event.getParam3() + "");
            }
        }
        return baseSearchBean;
    }

    public static void setMessageEventGuanzhu(MessageEvent event, List<BaseSearchBean> mList, BaseViewAdapter adapter) {
        if (mList == null || mList.size() <= 0 || adapter == null) {
            return;
        }
        try {
            if (event.getObject() instanceof UserBean) {
                UserBean userBean = (UserBean) event.getObject();
                for (BaseSearchBean baseSearchBean : mList) {
                    if (baseSearchBean.getMoocs() != null && baseSearchBean.getMoocs().size() > 0) {
                        for (BaseSearchBean baseSearchBeanMooc : mList.get(2).getMoocs()) {
                            if (StringUtil.isSame(userBean, baseSearchBeanMooc)) {
                                baseSearchBeanMooc.setFollowType(event.getParam3() + "");
                            }
                        }
                        adapter.notifyItemChanged(2);
                    } else {
                        if (StringUtil.isSame(userBean, baseSearchBean)) {
                            baseSearchBean.setFollowType(event.getParam3() + "");
                        }
                    }
                }
                adapter.notifyDataSetChanged();//adapter不能放在最外层，因为如果不做 instanceof是否 判断就刷新，会增加负载
            } else if (event.getObject() instanceof BaseSearchBean) {
                BaseSearchBean baseSearchBeanEvent = (BaseSearchBean) event.getObject();
                for (BaseSearchBean baseSearchBean : mList) {
                    if (baseSearchBean.getMoocs() != null && baseSearchBean.getMoocs().size() > 0) {
                        for (BaseSearchBean baseSearchBeanMooc : mList.get(2).getMoocs()) {
                            if (StringUtil.isSame(baseSearchBeanEvent, baseSearchBeanMooc)) {
                                baseSearchBeanMooc.setFollowType(event.getParam3() + "");
                            }
                        }
                        adapter.notifyItemChanged(2);
                    } else {
                        if (StringUtil.isSame(baseSearchBeanEvent, baseSearchBean)) {
                            baseSearchBean.setFollowType(event.getParam3() + "");
                        }
                    }
                }
                adapter.notifyDataSetChanged();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    //    设置默认弹窗
    public static AlertDialog setAlertDialog(Context mContext, String message, IResult iResult) {
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        String str = "当前账户因“" + StringUtil.setStrText(message) + "”已被禁用，无法登录，如有疑问点击下方“我要申诉”进行反馈，我们会尽快处理。";
        TextView textView = new TextView(mContext);
        textView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            textView.setLineHeight(ScreenUtil.dip2px(mContext, 22));
        }
        textView.setTextColor(mContext.getResources().getColor(R.color.a111010));
        textView.setPadding(ScreenUtil.dip2px(mContext, 24), ScreenUtil.dip2px(mContext, 28), ScreenUtil.dip2px(mContext, 24), 0);
        StringUtil.setTextChange(mContext, textView, str, message);
        builder.setCancelable(false);
        builder.setNegativeButton("放弃", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                iResult.fail();
            }
        });
        builder.setPositiveButton("我要申诉", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                iResult.sucess();
            }
        });
        builder.setCustomTitle(textView);
        AlertDialog dialog = builder.create();
        dialog.show();
        return dialog;
    }


    public static String setStarPhone(String phone) {
        if (!TextUtils.isEmpty(phone)) {
            String reg;
            if (phone.length() > 7) {
                reg = "^(.{3}).{4}(.+)$";
                return phone.replaceAll(reg, "$1****$2");
            } else if (phone.length() <= 7 && phone.length() > 3) {
                reg = "^(.{3}).{1}(.+)$";
                return phone.replaceAll(reg, "$1*$2");
            } else {
                return phone;
            }
        } else {
            return "";
        }
    }

    public static String setStarMyPhone() {
        if (UserData.getUgcLoginInfo() != null) {
            return setStarPhone(UserData.getUgcLoginInfo().getPhone());
        } else {
            return "";
        }
    }

    public static Double getVideoTimeLength(String timeStr) {
        String setIntText = StringUtil.setIntText(timeStr);
        Double timeS = 0d;
        try {
            if (setIntText.contains(":")) {
                timeS = Double.parseDouble(setIntText.substring(0, setIntText.indexOf(":")));
            } else {
                timeS = Double.parseDouble(setIntText);
            }
        } catch (Exception e) {
            timeS = 0d;
            e.printStackTrace();
        }

        return timeS;
    }

    public static String setNumChinaString(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        } else {
            if (Integer.parseInt(str) > 10000) {
                return div(Integer.parseInt(str), 10000, 1) + "万";
            } else {
                return str;
            }
        }
    }

    public static void setViewGray(View view) {
        if (SoftApplication.THEME_STYLE == 2) {
            Paint paint = new Paint();
            ColorMatrix cm = new ColorMatrix();
            cm.setSaturation(0f);
            paint.setColorFilter(new ColorMatrixColorFilter(cm));
            view.setLayerType(View.LAYER_TYPE_HARDWARE, paint);
        }

    }

    public static CircleBean refreshCircleBean(CircleBean circleBean, int type) {
        if (circleBean == null) {
            return null;
        }
        /**
         * 是否点赞
         */
        circleBean.setIsLike(type);

        if (type == 1) {
            /**
             * 点赞数+1
             */
            circleBean.setLikeCount(ValueOf.toString(Integer.parseInt(StringUtil.setIntText(circleBean.getLikeCount())) + 1));
            /**
             * 将自己的头像加到点赞头像里
             */

            Boolean isHasUserInfo = isHasUserInfo(circleBean);

            if (UserData.getNowToken() != null && !isHasUserInfo && UserData.getUserInfo() != null) {
                circleBean.getLikeUser().add(0, UserData.getUserInfo());
            } else if (UserData.getNowToken() == null && !isHasUserInfo && UserData.getSgcLoginInfo() != null) {
                UserBean userBean = new UserBean();
                userBean.setMediaId(UserData.getSgcLoginInfo().getMediaId());
                userBean.setMediaType(UserData.getSgcLoginInfo().getMediaType());
                userBean.setIcon(UserData.getSgcLoginInfo().getIcon());
                circleBean.getLikeUser().add(0, userBean);
            }
        } else {
            /**
             * 将自己的头像加到点赞头像里
             */

            for (UserBean item : circleBean.getLikeUser()) {
                if (UserData.getNowToken() != null && UserData.getUserInfo() != null && (StringUtil.setStrText(item.getMediaId()).equals(UserData.getUserInfo().getMediaId()) &&
                        StringUtil.setStrText(item.getMediaType()).equals(UserData.getUserInfo().getMediaType()))) {
                    circleBean.getLikeUser().remove(item);
                    break;
                } else if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null && (StringUtil.setStrText(item.getMediaId()).equals(UserData.getSgcLoginInfo().getMediaId()) &&
                        StringUtil.setStrText(item.getMediaType()).equals(UserData.getSgcLoginInfo().getMediaType()))) {
                    circleBean.getLikeUser().remove(item);
                    break;
                }
            }
        }
        return circleBean;
    }

    /**
     * 是否包括本地用户
     *
     * @param circleBean
     * @return
     */
    private static Boolean isHasUserInfo(CircleBean circleBean) {
        Boolean isHasUserInfo = false;
        for (UserBean item : circleBean.getLikeUser()) {
            if (UserData.getNowToken() != null && UserData.getUserInfo() != null && (StringUtil.setStrText(item.getMediaId()).equals(UserData.getUserInfo().getMediaId()) &&
                    StringUtil.setStrText(item.getMediaType()).equals(UserData.getUserInfo().getMediaType()))) {
                isHasUserInfo = true;
                break;
            } else if (UserData.getNowToken() == null && UserData.getSgcLoginInfo() != null && (StringUtil.setStrText(item.getMediaId()).equals(UserData.getSgcLoginInfo().getMediaId()) &&
                    StringUtil.setStrText(item.getMediaType()).equals(UserData.getSgcLoginInfo().getMediaType()))) {
                isHasUserInfo = true;
                break;
            }
        }
        return isHasUserInfo;
    }

    /**
     * 圈子列表-精选列表-海友圈列表 卡片设置标题不同的字号和margin
     *
     * @param tvTitle
     * @param adapter
     */
    public static void setTitleSizeAndMargin(Context context, TextView tvTitle, BaseViewAdapter adapter, Boolean isChangeMargin) {
        if (context == null) {
            return;
        }
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) tvTitle.getLayoutParams();
        if (adapter instanceof RecommendVideoAdapter || adapter instanceof LikeCircleAdapter || adapter instanceof BaseAllCircleAdapter || adapter instanceof BaseCircleAdapter) {
            tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            if (isChangeMargin) {
                params.topMargin = ScreenUtils.dip2px(context, 8);
            }
        } else {
            tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
            if (isChangeMargin) {
                params.topMargin = ScreenUtils.dip2px(context, 12);
            }
        }
        tvTitle.setLayoutParams(params);
    }

    public static String getVideoUrl(BaseSearchBean searchBean) {
        if (searchBean != null && searchBean.getVideo() != null && searchBean.getVideo().size() > 0 && searchBean.getVideo().get(0) != null) {
            return searchBean.getVideo().get(0).getUrl();
        } else {
            return null;
        }
    }

    public static String getCoverUrl(BaseSearchBean searchBean) {
        if (searchBean != null && searchBean.getCover() != null && searchBean.getCover().size() > 0 && searchBean.getCover().get(0) != null) {
            return searchBean.getCover().get(0);
        } else {
            return null;
        }
    }

    /**
     * 将View从父控件中移除
     */
    public static void removeViewFormParent(View v) {
        if (v == null) return;
        ViewParent parent = v.getParent();
        if (parent instanceof FrameLayout) {
            ((FrameLayout) parent).removeView(v);
        }
    }

    public static boolean is16VS9(BaseSearchBean item) {
        if (item != null && item.getVideo() != null && item.getVideo().size() > 0 && item.getVideo().get(0) != null && item.getVideo().get(0).getWidth() != null && item.getVideo().get(0).getHeight() != null) {
            VideoBean videoBean = item.getVideo().get(0);
            int width = Integer.parseInt(videoBean.getWidth());
            int height = Integer.parseInt(videoBean.getHeight());
//            if (height > 0 && width > 0 && NumberUtils.div(width, height, 2) >= NumberUtils.div(16, 9, 2)) {
            if (height > 0 && width > 0 && NumberUtils.div(width, height, 2) >= 1.5) {
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    public static final String ASSET_FILE_NAME_CERT = "com.lcworld.haiwainet.cert.pem"; // TODO （2）设置 asset证书文件名

    public static void initOaid(Context mContext) {
        try {
            boolean isCertInitialized = MdidSdkHelper.InitCert(mContext, DemoHelper.loadPemFromAssetFile(mContext, ASSET_FILE_NAME_CERT));
            // 1. 初始化SDK证书
            if (!isCertInitialized) {
                LogUtils.d("获取证书失败");
            } else {
                initSdk(mContext);
            }
        } catch (Error e) {
            Log.e("OAID", "本地方法调用失败: " + e.getMessage(), e);
        } catch (Exception e) {
            e.printStackTrace();
        }

    }


    private static void initSdk(Context context) {
        try {
            int code = MdidSdkHelper.InitSdk(context, true, true, false, false, new IIdentifierListener() {
                @Override
                public void onSupport(IdSupplier idSupplier) {
                    if (idSupplier != null && idSupplier.isSupported()) {
                        AdvertOutBean.oaid = idSupplier.getOAID();
                    }
                    //
//        // 判断是否支持应用内获取开放匿名设备标识符授权接口
                    if (isSupportRequestOAIDPermission(idSupplier)) {
                        requestOAIDPermission(context, new IPermissionCallbackListener() {
                            @Override
                            public void onGranted(String[] strings) {
                                initSdk(context);
                            }

                            @Override
                            public void onDenied(List<String> list) {
                            }

                            @Override
                            public void onAskAgain(List<String> list) {
                            }
                        });
                    }
                }
            });
            // 4. 根据SDK返回的code进行不同处理
            handleSDKResult(code);
        } catch (Error e) {
            // 记录详细的错误信息，方便排查问题
            Log.e("OAID", "本地方法调用失败: " + e.getMessage(), e);
            // 向用户显示一个友好的提示，告知获取OAID失败
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 判断是否支持应用内获取开放匿名设备标识符授权接口
    public static boolean isSupportRequestOAIDPermission(IdSupplier idSupplier) {
        // 这里调用相应接口判断，假设接口为MdidSdkHelper.isSupportRequestOAIDPermission
        return idSupplier.isSupportRequestOAIDPermission();
    }

    // 请求OAID权限
    public static void requestOAIDPermission(Context context, IPermissionCallbackListener listener) {
        MdidSdkHelper.requestOAIDPermission(context, listener);
    }

    private static void handleSDKResult(int code) {
        switch (code) {
            case InfoCode.INIT_INFO_RESULT_OK:
                LogUtils.d("OAID获取成功，结果同步返回");
                break;
            case InfoCode.INIT_INFO_RESULT_DELAY:
                LogUtils.d("OAID获取结果将异步返回");
                break;
            case InfoCode.INIT_ERROR_CERT_ERROR:
                LogUtils.d("OAID获取失败：证书未初始化或证书无效");
                break;
            case InfoCode.INIT_ERROR_DEVICE_NOSUPPORT:
                LogUtils.d("OAID获取失败：不支持的设备");
                break;
            case InfoCode.INIT_ERROR_LOAD_CONFIGFILE:
                LogUtils.d("OAID获取失败：加载配置文件出错");
                break;
            case InfoCode.INIT_ERROR_MANUFACTURER_NOSUPPORT:
                LogUtils.d("OAID获取失败：不支持的设备厂商");
                break;
            case InfoCode.INIT_ERROR_SDK_CALL_ERROR:
                LogUtils.d("OAID获取失败：sdk调用出错");
                break;
            default:
                LogUtils.d("OAID获取失败：失败码" + code);
                break;
        }
    }

    /**
     * 使用正则表达式解析contentType jumpUrl=http://test-mk.haiwainet.cn/n/2024/16C/011E1214794275479074168.html?id=E_1214794275479074168&contentType=CT001#/
     *
     * @param jumpUrl
     * @return
     */
    public static String getContentType(String jumpUrl) {
        URI uri = null;
        if (StringUtil.isNotNull(jumpUrl)) {
            try {
                uri = new URI(jumpUrl);
                String query = uri.getQuery();
                Pattern pattern = Pattern.compile("contentType=([^&]+)");
                Matcher matcher = pattern.matcher(query);
                if (matcher.find()) {
                    return matcher.group(1);
                }else{
                    /**
                     * 广告的时候，如果找不到contenttype则默认是外链
                     */
                    return "CT004";
                }
            } catch (Exception e) {
                e.printStackTrace();
                return "CT004";
            }
        }
        return null;
    }

    public static String getContentCode(String jumpUrl) {

        URI uri = null;
        if (StringUtil.isNotNull(jumpUrl)) {
            try {
                uri = new URI(jumpUrl);
                String query = uri.getQuery();
                Pattern pattern = Pattern.compile("id=([^&]+)");
                Matcher matcher = pattern.matcher(query);
                if (matcher.find()) {
                    return matcher.group(1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public static AdContentBean adVertToAdContentBean(AdContentBean adContentBean, AdVertBean adVertBean) {
        if (adContentBean == null) {
            adContentBean = new AdContentBean();
        }
        if (adVertBean == null) {
            return null;
        }
        adContentBean.position = adVertBean.getFlowLocation();

        /**
         * adBean赋值adContentBean
         */
        AdBean adBean = new AdBean();
        adBean.setId(adVertBean.getPositionId());
        adBean.setFileCode(StringUtil.getContentCode(adVertBean.getJumpUrl()));
        adBean.setContentType(StringUtil.getContentType(adVertBean.getJumpUrl()));
        adBean.setContentCode(StringUtil.getContentCode(adVertBean.getJumpUrl()));
        adBean.setAccessUrl(adVertBean.getJumpUrl());

        adBean.setTagName(adVertBean.getTagName());
        /**
         * 跳转时，外链类型和专题类型用到了它，但是不需要分别区分，因为跳转时做了相应的判断
         */
        adBean.setOpenType(adVertBean.getOpenType());
        adBean.setTitle(adVertBean.getTitle());
        adBean.setBrief(adVertBean.getSummary());
        adBean.setAdvertText(adVertBean.getSummary());
        /**
         * 订单id 物料内容id   用于统计
         */
        adBean.setOrderId(adVertBean.getOrderId());
        adBean.setMaterialId(adVertBean.getMaterialContentId());
        /**
         *
         * adVertBean和adBean的---materialType---不是一个东西，注意区分
         *
         * adVertBean的materialType用来区分是图片还是视频-1:图片，2:视频
         *
         * adBean的materialType用来区分是内容还是广告
         *
         * ratio 只针对视频-且只首页信息流的视频
         *
         */
        if (adVertBean.getMaterialType() == 1) {
            adBean.setHorizontal(adVertBean.getMaterialUrl());
            adBean.setVertical(adVertBean.getMaterialUrl());
        } else if (adVertBean.getMaterialType() == 2) {
            adBean.setVideoUrl(adVertBean.getMaterialUrl());
            adBean.setHorizontal(adVertBean.getMaterialImg());
            adBean.setVertical(adVertBean.getMaterialImg());
            try {
                adBean.setRatio(Float.valueOf(StringUtil.setIntText(adVertBean.getProportion())));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        adBean.setPublishTime(adVertBean.getPublishTime());
        adBean.setMaterialType("advert");
//       overTime过期时间，用startDate，endDate，startHour，endHour处理
        adBean.setStartDate(adVertBean.getStartDate());
        adBean.setEndDate(adVertBean.getEndDate());
        adBean.setStartHour(adVertBean.getStartHour());
        adBean.setEndHour(adVertBean.getEndHour());
//                    channelList;不嫁接channelList，太麻烦了
        /**
         * 不管是外置浏览器还是内置浏览器，都是H5
         */
        if ("1".equals(adVertBean.getOpenType()) || "3".equals(adVertBean.getOpenType())) {
            adBean.setIsH5("1");
        }
        adBean.setDuration(String.valueOf(adVertBean.getDisplayDuration() * 1000));
        /**
         * collectType和templateType是为了跳转频道设置的，这里不需要
         *   mediaName;
         *   mediaId;
         *   pgcId;  这仨无值，也不设置了
         */

        adBean.setViewCount(adVertBean.getPlayNum());
        adBean.setVideoLength(adVertBean.getMaterialDuration());
        if (adContentBean.getContentMaterialList() != null && adContentBean.getContentMaterialList().size() > 0) {
            adContentBean.getContentMaterialList().add(0, adBean);
        } else {
            List<AdBean> contentMaterialList = new ArrayList<>();
            contentMaterialList.add(adBean);
            adContentBean.setContentMaterialList(contentMaterialList);
        }
        return adContentBean;

    }

    public static void setAdShieldVisible(AdBean adBean, TextView tvShield) {
        if (adBean == null) {
            tvShield.setVisibility(View.GONE);
            return;
        }
        if (StringUtil.isNotNull(adBean.getTagName()) && !"无".equals(adBean.getTagName())) {
            tvShield.setVisibility(View.VISIBLE);
            tvShield.setText(adBean.getTagName());
        } else {
            tvShield.setVisibility(View.GONE);
        }

    }
}
