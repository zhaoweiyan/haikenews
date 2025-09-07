package com.lcworld.haiwainet.ui.home.activity;

import android.app.Dialog;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.framework.widget.dialog.FontSizeDialog;
import com.lcworld.haiwainet.framework.widget.dialog.FontSizePopupWindow;
import com.lcworld.haiwainet.framework.widget.dialog.SharePopup;
import com.lcworld.haiwainet.ui.home.bean.newspapers.CatalogPhotoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWCatalogPhotoBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.HWPaperDetailBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.PaperDetailBean;
import com.lcworld.haiwainet.ui.home.model.NewspapersDetailsModel;
import com.lcworld.haiwainet.ui.home.modelimpl.NewspapersDetailsImpl;
import com.lcworld.haiwainet.ui.home.presenter.NewspapersDetailsPresenter;
import com.lcworld.haiwainet.ui.home.view.NewspapersDetailsView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Entities;

import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;


/**
 * 人民日报详情
 */
@Route(path = ConstantUtils.ACTIVITY_URL_PAPERDETAILACTIVITY)
public class PaperDetailActivity extends BaseActivity<NewspapersDetailsModel, NewspapersDetailsView, NewspapersDetailsPresenter> implements NewspapersDetailsView, OnClickListener {

    public TitleBarView titlebarView;
    private WebView webview;

    private PaperDetailBean mBean;
    private HWPaperDetailBean mBeanHW;

    private SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.CHINESE);

    // 报系切换状态值，false：人民日报，true:海外版
    private boolean mSysFlag = false;
    private FontSizePopupWindow mFontPopWindow;// 字体弹出框

    public String mNewsShareLink = "";// 新闻分享url
    public String mNewsId = "";// 人名日报新闻id
    public String mNewsDetaiUrl = "";//海外版新闻链接
    public String mNewsDetaiTitle = "";

    @Override
    public void onCreate() {
        setContentView(R.layout.act_news_detail_normal);
    }

    @Override
    public NewspapersDetailsModel createModel() {
        return new NewspapersDetailsImpl();
    }

    @Override
    public NewspapersDetailsPresenter createPresenter() {
        return new NewspapersDetailsPresenter();
    }

    private LinearLayout llShare;

    public void initView() {

        titlebarView = (TitleBarView) findViewById(R.id.titlebar_view);
        webview = (WebView) findViewById(R.id.webview);
        llShare = (LinearLayout) findViewById(R.id.ll_share);
        llShare.setOnClickListener(this);
        findViewById(R.id.ll_back).setVisibility(View.INVISIBLE);
        findViewById(R.id.ll_input).setVisibility(View.INVISIBLE);
        findViewById(R.id.ll_comment).setVisibility(View.INVISIBLE);
        findViewById(R.id.ll_favorite).setVisibility(View.INVISIBLE);

        titlebarView.setRightListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                showPopWindow();
//                showSizeChangeDialog();
            }
        });
        showMusicControl();
    }

    private void showSizeChangeDialog() {
        final Dialog dialog = new FontSizeDialog(this, R.style.dialog_style, new FontSizeDialog.MyOnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(int type) {
                if (type == 0) {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_SMALL);
                } else if (type == 1) {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_MIDDLE);
                } else if (type == 2) {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_LARGE);
                } else if (type == 3) {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_LARGEST);
                }
                setFontSize();
            }
        });
        dialog.show();
    }

    @Override
    public void dealLogicAfterInits() {

        if (getIntent() != null) {
            mNewsId = getIntent().getStringExtra("news_id");
            mSysFlag = getIntent().getBooleanExtra("systemflag", false);
            if (!mSysFlag) {
                setFontSize();
                getPresenter().getdetail(System.currentTimeMillis() + "", mNewsId);
            } else {
//                getPresenter().getHwdetail(AppUtils.getImei(this), mNewsId, AppUtils.getScreenWidth(this) + "", AppUtils.getScreenHeight(this) + "");
//                mNewsDetaiUrl = getIntent().getStringExtra("detail_url");
//                mNewsShareLink = getIntent().getStringExtra("share_url");
//                mNewsDetaiTitle = getIntent().getStringExtra("share_titel");
//                initWebView();
//                webview.loadUrl(mNewsDetaiUrl);

                setFontSize();
                getPresenter().getHwdetail(System.currentTimeMillis() + "", mNewsId);
            }
        }
    }

    @Override
    public void setDetailsData(PaperDetailBean bean) {
        mBean = bean;
        mNewsShareLink = mBean.getShareUrl();
        if (mBean != null) {
            String time = "";
            if (!TextUtils.isEmpty(mBean.getNewsTimestamp())) {
                Date date = new Date(Long.parseLong(mBean.getNewsTimestamp()));
                time = sdf.format(date);
            }
            exchangeText(mBean.getShortTitle(), mBean.getSubTitle(), mBean.getIntroTitle(), mBean.getCopyfrom(), time, mBean.getContent(), mBean.getAuthors(), mBean.getImgall());
        }
    }

    @Override
    public void setHWDetailsData(HWPaperDetailBean mResponse) {
        mBeanHW = mResponse;
        mNewsShareLink = mBeanHW.getShareUrl();
        if (mBeanHW != null) {
            String time = "";
            if (!TextUtils.isEmpty(mBeanHW.getNewsDatetime())) {
                Date date = new Date(Long.parseLong(mBeanHW.getNewsTimestamp()));
                time = sdf.format(date);
            }
            exchangeTextHW(mBeanHW.getShortTitle(), mBeanHW.getSubTitle(), mBeanHW.getIntroTitle(), mBeanHW.getCopyfrom(), time, mBeanHW.getContent(), mBeanHW.getAuthors(), mBeanHW.getImgall());
        }
    }

    public void setFontSize() {
        // 设置字体大小
        if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
            webview.getSettings().setTextSize(WebSettings.TextSize.LARGER);
        } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_MIDDLE)) {
            webview.getSettings().setTextSize(WebSettings.TextSize.NORMAL);
        } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
            webview.getSettings().setTextSize(WebSettings.TextSize.SMALLER);
        } else {
            // 默认中号
            webview.getSettings().setTextSize(WebSettings.TextSize.NORMAL);
        }
//        if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
//            webview.getSettings().setTextZoom(120);
//        } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_MIDDLE)) {
//            webview.getSettings().setTextZoom(100);
//        } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
//            webview.getSettings().setTextZoom(80);
//        }else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGEST)) {
//            webview.getSettings().setTextZoom(150);
//        } else {
//            // 默认中号
//            webview.getSettings().setTextZoom(100);
//        }
    }

    /**
     * 显示弹出框
     */
    public void showPopWindow() {
        mFontPopWindow = new FontSizePopupWindow(this, new FontSizePopupWindow.MyOnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(int type) {
                if (type == 1) {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_LARGE);
                } else if (type == 2) {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_MIDDLE);
                } else {
                    SharedPrefHelper.getInstance(PaperDetailActivity.this).saveFontMode(Constants.MODE_FONT_SMALL);
                }
                setFontSize();
            }
        });
        // 设置为false将允许Windows精确定位
        mFontPopWindow.setClippingEnabled(false);
        mFontPopWindow.showAsDropDown(titlebarView, 0, 5);
    }

    /**
     * 给html添加样式
     */
    public void exchangeText(String title, String subTitle, String introTitle, String copyFrom, String time, String content, String authors, List<CatalogPhotoBean> list) {
        Document doc;
        InputStream input;
        try {
            if (SharedPrefHelper.getInstance(this).getNightMode().equals(Constants.MODE_NIGHT)) {
                if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
                    input = getAssets().open("html/app.html");
                } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
                    input = getResources().getAssets().open("html/app.html");
                } else {
                    // 默认中号
                    input = getResources().getAssets().open("html/app.html");
                }
            } else {
                if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
                    input = getResources().getAssets().open("html/app.html");
                } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
                    input = getResources().getAssets().open("html/app.html");
                } else {
                    // 默认中号
                    input = getResources().getAssets().open("html/app.html");
                }
            }
            doc = getDocFromHtmlInputStream(input);
            // 清空jsoup的转义表，会使jsoup失去转义能力
            Entities.EscapeMode.base.getMap().clear();
            Element ct = doc.getElementsByClass("ct").first();
            ct.text("");
            if (!TextUtils.isEmpty(introTitle)) {
                ct.append("<h2>" + introTitle + "</h2>");
            }
            if (!TextUtils.isEmpty(title)) {
                ct.append("<h1>" + title + "</h1>");
            }
            if (!TextUtils.isEmpty(subTitle)) {
                ct.append("<h2>" + subTitle + "</h2>");
            }
            if (!TextUtils.isEmpty(time) && !TextUtils.isEmpty(copyFrom)) {
                ct.append("<p class=other><span class=s>" + copyFrom + "</span><span class=time>" + time + "</span></p>");
            }

            //添加图片
            if (list != null && list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    String url = list.get(i).getImgUrl();
                    String summary = list.get(i).getSummary();
                    ct.append("<p class=imgs>" + "<img src=" + url + " width=375 height=200></p>" + (summary == null ? "" : ("<p>" + summary + "</p>")));
                }
            }
            if (!TextUtils.isEmpty(content)) {
                ct.append(content);
            }

            Element ctEditor = doc.getElementsByClass("editor").first();
            if (!TextUtils.isEmpty(authors)) {
                ctEditor.append(authors);
            }

//            Document docNew = addBigPictureBrowser(doc);
            initWebView(doc);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

//    private Document addBigPictureBrowser(Document doc) {
//        //增加详情内容中图片的大图浏览
//        Document docNew = Jsoup.parse(doc.html());
//        Elements imgs = docNew.select("img[src]");
//        for (int i = 0; i < imgs.size(); i++) {
//            Element parent = imgs.get(i).parent();
//            String imgSrc = imgs.get(i).attr("src");
//            if (parent != null) {
//                parent.text("<a href=" + imgSrc + ">" + "<img " + " src=" + imgSrc + " /></a>");
//            }
//        }
//        return docNew;
//    }

    public void openImage(String imgUrl) {
//        ViewLargerImageUtil util = ViewLargerImageUtil.getInstance(getContext());
//        util.setLocation(webview, 0);
//        util.start(imgUrl);

//        Intent intent = new Intent();
//        intent.putExtra("imgurl", imgUrl);
//        intent.setClass(this, ShowImageActivity.class);
//        startActivity(intent);
    }

    /**
     * 给html添加样式
     */
    public void exchangeTextHW(String title, String subTitle, String introTitle, String copyFrom, String time, String content, String authors,
                               List<HWCatalogPhotoBean> list) {
        Document doc;
        InputStream input;
        try {
            if (SharedPrefHelper.getInstance(this).getNightMode().equals(Constants.MODE_NIGHT)) {
                if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
                    input = getAssets().open("html/app.html");
                } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
                    input = getResources().getAssets().open("html/app.html");
                } else {
                    // 默认中号
                    input = getResources().getAssets().open("html/app.html");
                }
            } else {
                if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
                    input = getResources().getAssets().open("html/app.html");
                } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
                    input = getResources().getAssets().open("html/app.html");
                } else {
                    // 默认中号
                    input = getResources().getAssets().open("html/app.html");
                }
            }
            doc = getDocFromHtmlInputStream(input);
            // 清空jsoup的转义表，会使jsoup失去转义能力
            Entities.EscapeMode.base.getMap().clear();
            Element ct = doc.getElementsByClass("ct").first();
            ct.text("");
            if (!TextUtils.isEmpty(introTitle)) {
                ct.append("<h2>" + introTitle + "</h2>");
            }
            if (!TextUtils.isEmpty(title)) {
                ct.append("<h1>" + title + "</h1>");
            }
            if (!TextUtils.isEmpty(subTitle)) {
                ct.append("<h2>" + subTitle + "</h2>");
            }
            if (!TextUtils.isEmpty(time) && !TextUtils.isEmpty(copyFrom)) {
                ct.append("<p class=other><span class=s>" + copyFrom + "</span><span class=time>" + time + "</span></p>");
            }

            //添加图片
            if (list != null && list.size() != 0) {
                for (int i = 0; i < list.size(); i++) {
                    String url = list.get(i).getImgUrl();
                    String summary = list.get(i).getSummary();
                    ct.append("<p class=imgs>" + "<img src=" + url + " width=375 height=200></p>" + (summary == null ? "" : ("<p>" + summary + "</p>")));
                }
            }
            if (!TextUtils.isEmpty(content)) {
                ct.append(content);
            }

            Element ctEditor = doc.getElementsByClass("editor").first();
            if (!TextUtils.isEmpty(authors)) {
                ctEditor.append(authors);
            }

//            Document docNew = addBigPictureBrowser(doc);
            initWebView(doc);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Document getDocFromHtmlInputStream(InputStream input) throws IOException {
        Document doc = null;
        int bufferSize = input.available();// 取得输入流的字节长度
        byte buffer[] = new byte[bufferSize];
        input.read(buffer);// 将数据读入数组
        input.close();// 读取完毕关闭流
        String txthtml = StringUtil.getString(buffer, "utf-8");
        txthtml = txthtml.replaceAll("text-indent:2rem;", "");
        doc = Jsoup.parse(txthtml);
        return doc;
    }

    private void initWebView(Document docNew) {
        webview.loadDataWithBaseURL(null, docNew.html(), "text/html", "utf-8", null);
        webview.getSettings().setJavaScriptEnabled(true);
        webview.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url != null) {
                    openImage(url);
                }
                return true;
            }
        });
    }

    private void initWebView() {
        WebSettings websettings = webview.getSettings();
        websettings.setJavaScriptEnabled(true);// 支持JavaScript
        websettings.setSaveFormData(false);// 不保存数据
        websettings.setSavePassword(false);// 不可保存密码
        websettings.setSupportZoom(false);// 不可缩放
        websettings.setJavaScriptCanOpenWindowsAutomatically(true);
        websettings.setLoadsImagesAutomatically(true);
        websettings.setDomStorageEnabled(true);
        websettings.setBlockNetworkImage(true);
        webview.setWebViewClient(new WebViewClient() {

            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                view.loadUrl(url);
                return true;
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                super.onPageFinished(view, url);
                view.getSettings().setBlockNetworkImage(false);
            }

        });

        if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
            websettings.setTextSize(WebSettings.TextSize.LARGER);
        } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_MIDDLE)) {
            websettings.setTextSize(WebSettings.TextSize.NORMAL);
        } else if (SharedPrefHelper.getInstance(this).getFontMode().equals(Constants.MODE_FONT_SMALL)) {
            websettings.setTextSize(WebSettings.TextSize.SMALLER);
        } else {
            // 默认中号
            websettings.setTextSize(WebSettings.TextSize.NORMAL);
        }
        // 取消滚动条
        webview.setScrollBarStyle(ScrollView.SCROLLBARS_OUTSIDE_OVERLAY);
    }

    private SharePopup sharePopup;

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_add:
                break;
            case R.id.ll_share:
                if (sharePopup == null) {
                    sharePopup = new SharePopup(this);
                }
                if (mSysFlag && mBeanHW != null) {
                    sharePopup.setShareContent(mBeanHW.getTitle(),
                            "http://m.haiwainet.cn/epaper/rmrbhwb/content_" + mBeanHW.getArticleId() + ".html",
                            mBeanHW.getShortTitle(),
                            mBeanHW.getCover());
                } else if (mBean != null) {
                    sharePopup.setShareContent(mBean.getTitle(),
                            "http://m.haiwainet.cn/epaper/rmrb/content_" + mBean.getArticleId() + ".html",
                            mBean.getShortTitle(),
                            mBean.getCover());
                }
                sharePopup.show(llShare);
                break;
        }
    }

}

