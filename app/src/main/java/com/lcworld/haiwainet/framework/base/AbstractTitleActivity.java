package com.lcworld.haiwainet.framework.base;


import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;

import com.lcworld.haiwainet.R;

import mvp.cn.common.MvpView;
import mvp.cn.rx.MvpModel;
import mvp.cn.rx.MvpRxPresenter;

/**
 * @author kai.w
 * @des $des
 */
public abstract class AbstractTitleActivity<M extends MvpModel, V extends MvpView, P extends MvpRxPresenter<M, V>> extends BaseActivity<M, V, P> implements View.OnClickListener {
    private          View          mTitleView;
    private          View          mTitleBarLeftArea;
    private          View          mTitleBarRightArea;
    private          ImageView     mLeftIcon;
    private          TextView      mLeftText;
    public           TextView      mTitleBarName;
    private          ImageView     mTitleBarRightIcon;
    private          TextView      mTitleBarRightText;
    private          View          mTitleViewLine;
    protected        String        mTestImgUrl  = "https://ss0.bdstatic.com/94oJfD_bAAcT8t7mm9GUKT-xh_/timg?image&quality=100&size=b4000_4000&sec=1540180798&di=094aa6ed5c9f5d4db2dacc8d3a51af26&src=http://pic.feizl.com/upload/allimg/170616/0401544L6-9.jpg";
    protected static StringBuilder mTestActHtml = new StringBuilder();

    //      "<div class=“activityBox”>\n" +
//          "\t<div class=“activityImgBox”>\n" +
//          "\t\t<img src=“图片地址（服务器地址）” />\n" +
//          "\t\t<p class=“imgExplain”>图片说明</p>\n" +
//          "           </div>\n" +
//          "\t<p class=“paragraphBox”>段落</p>\n" +
//          "\t<div class=“activityPBox”>\n" +
//          "\t\t<img src=“图片地址（服务器地址）” />\n" +
//          "\t\t<p class=“imgExplain”>图片说明</p>\n" +
//          "           </div>\n" +
//          "\t<p class=“paragraphBox”>段落</p>\n" +
//          "</div>";
    static {

        String head = "<head>" +
            "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0, user-scalable=no\"> " +
            "<style>html{padding:15px;} body{word-wrap:break-word;font-size:13px;padding:0px;margin:0px} p{padding:0px;margin:0px;font-size:13px;color:#222222;line-height:1.3;} img{padding:0px,margin:0px;max-width:100%; width:auto; height:auto;}</style>" +
            "</head>";
        mTestActHtml.append("<html>")
            .append("\n")
            .append(head)
            .append("\n")
            .append("<body>")
            .append("\n")
            .append("<div class=\"activityBox\">")
            .append("\n")
            .append("<div class=\"activityImgBox\">")
            .append("\n")
            .append("<img src=\"https://ss0.bdstatic.com/94oJfD_bAAcT8t7mm9GUKT-xh_/timg?image&quality=100&size=b4000_4000&sec=1540180798&di=094aa6ed5c9f5d4db2dacc8d3a51af26&src=http://pic.feizl.com/upload/allimg/170616/0401544L6-9.jpg\" />")
            .append("\n")
            .append("<p class=\"imgExplain\">")
            .append("我是图片说明")
            .append("</p>")
            .append("\n")
            .append("</div>")
            .append("\n")
            .append("<p class=\"paragraphBox\">")
            .append("我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落")
            .append("</p>")
            .append("\n")
            .append("<div class=\"activityImgBox\">")
            .append("\n")
            .append("<img src=\"https://ss0.bdstatic.com/94oJfD_bAAcT8t7mm9GUKT-xh_/timg?image&quality=100&size=b4000_4000&sec=1540180798&di=094aa6ed5c9f5d4db2dacc8d3a51af26&src=http://pic.feizl.com/upload/allimg/170616/0401544L6-9.jpg\" />")
            .append("\n")
            .append("<p class=\"imgExplain\">")
            .append("我是图片说明")
            .append("</p>")
            .append("\n")
            .append("</div>")
            .append("\n")
            .append("<p class=\"paragraphBox\">")
            .append("我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落我是测试段落")
            .append("</p>")
            .append("\n")
            .append("</div>")
            .append("</body>")
            .append("\n")
            .append("</html>");

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.titlebar_left:
                titleLeftClick(v);
                break;

            case R.id.titlebar_right:
                titleRightClick(v);
                break;
            default:
                break;
        }
    }

    protected void titleLeftClick(View view) {
        finish();
    }

    protected void titleRightClick(View view) {

    }


    protected void initTitle(Toolbar toolbar) {
//        setSupportActionBar(toolbar);
        getLayoutInflater().inflate(R.layout.titlebar_view, toolbar);
        toolbar.setMinimumHeight(0);
        toolbar.setContentInsetsRelative(0, 0);

        mTitleView = findViewById(R.id.titlebar_view);
        mTitleBarLeftArea = findViewById(R.id.titlebar_left);
        mTitleBarRightArea = findViewById(R.id.titlebar_right);

        mLeftIcon = findViewById(R.id.titlebar_leftImage);
        mLeftText = findViewById(R.id.titlebar_leftText);
        mTitleBarName = findViewById(R.id.titlebar_name);
        mTitleBarRightIcon = findViewById(R.id.iv_rightImage);
        mTitleBarRightText = findViewById(R.id.titlebar_rightText);

        mTitleViewLine = findViewById(R.id.view_line);

        mTitleBarLeftArea.setOnClickListener(this);
        mTitleBarRightArea.setOnClickListener(this);
    }


    protected void setTitleBg(int bgColor) {
        mTitleView.setBackgroundColor(bgColor);
    }

    protected void setLeftIcon(int leftIconId) {
        mTitleBarLeftArea.setVisibility(View.VISIBLE);
        mLeftIcon.setVisibility(View.VISIBLE);
        mLeftIcon.setBackgroundResource(leftIconId);
    }

    protected void setLeftText(String leftText) {
        mTitleBarLeftArea.setVisibility(View.VISIBLE);
        mLeftText.setVisibility(View.VISIBLE);
        mLeftText.setText(leftText);
    }

    protected void setLeftText(String title, int textColor, int textSize) {
        mTitleBarLeftArea.setVisibility(View.VISIBLE);
        mLeftText.setVisibility(View.VISIBLE);
        mLeftText.setText(title);
        mLeftText.setTextColor(color(textColor));
        mLeftText.setTextSize(textSize);
    }

    protected void setTitle(String title) {
        mTitleBarName.setText(title);
    }

    protected void setTitle(String title, int textColor, int textSize) {
        mTitleBarName.setText(title);
        mTitleBarName.setTextColor(color(textColor));
        mTitleBarName.setTextSize(textSize);
    }

    protected void setRightIcon(int rightIconId) {
        mTitleBarRightArea.setVisibility(View.VISIBLE);
        mTitleBarRightIcon.setBackgroundResource(rightIconId);
    }

    protected void setRightText(String text) {
        mTitleBarRightArea.setVisibility(View.VISIBLE);
        mTitleBarRightText.setVisibility(View.VISIBLE);
        mTitleBarRightText.setText(text);
    }

    protected void setRightText(String text, int textColor, int textSize) {
        mTitleBarRightArea.setVisibility(View.VISIBLE);
        mTitleBarRightText.setVisibility(View.VISIBLE);
        mTitleBarRightText.setText(text);
        mTitleBarRightText.setTextColor(textColor);
        mTitleBarRightText.setTextSize(TypedValue.COMPLEX_UNIT_PX, textSize);
    }

    protected void showLine() {
        mTitleViewLine.setVisibility(View.VISIBLE);
    }


    protected int color(int colorId) {
        return ContextCompat.getColor(getApplicationContext(), colorId);
    }

    protected float dimen(int dimenId) {
        return getApplicationContext().getResources().getDimension(dimenId);
    }

    protected int dimenToInt(int dimenId) {
        return getApplicationContext().getResources().getDimensionPixelSize(dimenId);
    }

    protected String string(int stringId) {
        return getApplicationContext().getResources().getString(stringId);
    }


    protected int dp2px(Float dpValue) {
        float scale = this.getResources().getDisplayMetrics().density;
        return Float.floatToIntBits(dpValue * scale + 0.5f);
    }

    protected int px2dp(Float pxValue) {
        float scale = this.getResources().getDisplayMetrics().density;
        return Float.floatToIntBits(pxValue / scale + 0.5f);
    }

}
