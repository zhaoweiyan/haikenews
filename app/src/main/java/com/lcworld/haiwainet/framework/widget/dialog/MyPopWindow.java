package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.PopupWindowUtil;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by Administrator on 2017/10/13 0013.
 */

public class MyPopWindow extends PopupWindow implements View.OnClickListener {

    public onStr oS;
    public onItem item;

    public MyPopWindow.onStr getoS() {
        return oS;
    }

    public void setoS(MyPopWindow.onStr oS) {
        this.oS = oS;
    }

    public onItem getItem() {
        return item;
    }

    public void setItem(onItem item) {
        this.item = item;
    }

    private TextView tv_content;
    private TextView tv_have_seen;
    private TextView tv_no_in;
    private TextView tv_nu;
    private TextView tv_nu1;
    private TextView tv_sum;//计数
    private int position;
    private List<Integer> ta = new ArrayList<>();
    private List<Integer> ta1 = new ArrayList<>();


    private LinearLayout ll_reply;
    private RelativeLayout rl_reply;
    private LinearLayout ll_reply_more;
    private RelativeLayout rl_reply_more;

    private ImageView iv_tit;
    private ImageView iv_tit_o;
    private ImageView iv_tit2;
    private ImageView iv_tit2_o;


    private PopupWindow popupWindow;
    private View popupWindowView;
    //我的
    private LinearLayout ll_my;
    private TextView tv_man;
    private TextView tv_woman;
    private LinearLayout ll_ex;

    //取消关注   删除  关注
    private TextView tv_cancel;
    private TextView tv_delecte;
    private TextView tv_attent;

    private Context context;
    private String d;//删除
    private String c;//取消关注

    private int type;

    private int tag = 0;
    private int tag1 = 2;
    private int tag2 = 4;
    private int tag3 = 6;

    public MyPopWindow(Context context, int type) {
        super(context);
        this.context = context;
        this.type = type;

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);

        popupWindowView = inflater.inflate(R.layout.my_pop_win, null);
        popupWindow = new PopupWindow(popupWindowView, LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);

        popupWindow.setBackgroundDrawable(new ColorDrawable());
        popupWindow.setOutsideTouchable(true);

        initData();
    }

    private void initData() {
        ll_reply = (LinearLayout) popupWindowView.findViewById(R.id.ll_reply);
        rl_reply = (RelativeLayout) popupWindowView.findViewById(R.id.rl_reply);
        ll_reply_more = (LinearLayout) popupWindowView.findViewById(R.id.ll_reply_more);
        rl_reply_more = (RelativeLayout) popupWindowView.findViewById(R.id.rl_reply_more);
        iv_tit = (ImageView) popupWindowView.findViewById(R.id.iv_tit);
        iv_tit_o = (ImageView) popupWindowView.findViewById(R.id.iv_tit_o);
        iv_tit2 = (ImageView) popupWindowView.findViewById(R.id.iv_tit2);
        iv_tit2_o = (ImageView) popupWindowView.findViewById(R.id.iv_tit2_o);

        tv_cancel = (TextView) popupWindowView.findViewById(R.id.tv_cancel);
        tv_cancel.setOnClickListener(this);
        tv_delecte = (TextView) popupWindowView.findViewById(R.id.tv_delecte);
        tv_delecte.setOnClickListener(this);
        tv_attent = (TextView) popupWindowView.findViewById(R.id.tv_attent);
        tv_attent.setOnClickListener(this);

        tv_content = (TextView) popupWindowView.findViewById(R.id.tv_content);
        tv_content.setTag(1);//设置tag  判断是否点击过
        tv_content.setOnClickListener(this);
        tv_no_in = (TextView) popupWindowView.findViewById(R.id.tv_no_in);

        tv_have_seen = (TextView) popupWindowView.findViewById(R.id.tv_have_seen);
        tv_have_seen.setTag(2);
        tv_have_seen.setOnClickListener(this);
        tv_nu = (TextView) popupWindowView.findViewById(R.id.tv_nu);
        tv_nu.setTag(3);
        tv_nu.setOnClickListener(this);
        tv_nu1 = (TextView) popupWindowView.findViewById(R.id.tv_nu1);
        tv_nu1.setTag(4);
        tv_nu1.setOnClickListener(this);
        tv_sum = (TextView) popupWindowView.findViewById(R.id.tv_sum);//计数
        tv_nu.setText(context.getResources().getString(R.string.un_think) + "阿萨德" + context.getResources().getString(R.string.antistop));
        tv_nu1.setText(context.getResources().getString(R.string.un_think) + "德萨阿" + context.getResources().getString(R.string.antistop));

        ll_my = (LinearLayout) popupWindowView.findViewById(R.id.ll_my);
        tv_man = (TextView) popupWindowView.findViewById(R.id.tv_man);
        tv_man.setOnClickListener(this);
        tv_woman = (TextView) popupWindowView.findViewById(R.id.tv_woman);
        tv_woman.setOnClickListener(this);
        ll_ex = (LinearLayout) popupWindowView.findViewById(R.id.ll_ex);
        ll_ex.setOnClickListener(this);
        setData();
    }

    private void setData() {
        if (type == 1) {//删除 取消 (隐藏)
            rl_reply_more.setVisibility(View.GONE);
        } else if (type == 2) {//内容太水。。(隐藏)
            rl_reply.setVisibility(View.GONE);
        } else if (type == 3) {//我的 性别
            rl_reply_more.setVisibility(View.GONE);
            rl_reply.setVisibility(View.GONE);
            ll_my.setVisibility(View.VISIBLE);
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.tv_content:
                addUnin(tv_content);
                setT();
                tv_sum.setText(ta.size() + "");
                break;
            case R.id.tv_have_seen:
                addUnin2(tv_have_seen);
                tv_sum.setText(ta.size() + "");
                setT();
                break;
            case R.id.tv_nu:
                addUnin3(tv_nu);
                tv_sum.setText(ta.size() + "");
                setT();
                break;
            case R.id.tv_nu1:
                addUnin4(tv_nu1);
                tv_sum.setText(ta.size() + "");
                setT();
                break;
            case R.id.tv_no_in:
                if (tv_no_in.getText().toString().equals(context.getResources().getString(R.string.tr_ue))) {
                    //移除操作
                    dismiss();
                }
                break;
            case R.id.tv_man:
                String sex = tv_man.getText().toString().trim();
                LogUtils.d("sex", sex);
                oS.getS(sex);
                popupWindow.dismiss();
                break;
            case R.id.tv_woman:
                String sex1 = tv_woman.getText().toString().trim();
                oS.getS(sex1);
                popupWindow.dismiss();
                break;
            case R.id.ll_ex:
                popupWindow.dismiss();
                break;
            case R.id.tv_cancel:
                if (item!=null){
                    item.getItem("c");
                }
                popupWindow.dismiss();
                break;
            case R.id.tv_delecte:
                if (item!=null){
                    item.getItem("d");
                }
                popupWindow.dismiss();
                break;
            case R.id.tv_attent:
                if (item!=null){
                    item.getItem("a");//关注
                }
                popupWindow.dismiss();
        }
    }

    //未关注  等其他弹窗(   位置未确定 )
    public void showPop(View ll_main) {
        backgroundAlpha(0.5f);
        popupWindow.setFocusable(true);//展示时拦截事件
        int windowPos[] = PopupWindowUtil.calculatePopWindowPos(ll_main, popupWindowView, iv_tit, iv_tit_o, 1);
        int xOff = 20;//偏移量
        windowPos[0] -= xOff;
        popupWindow.showAtLocation(ll_main, Gravity.TOP | Gravity.START, windowPos[0], windowPos[1]);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {
                backgroundAlpha(1f);
            }
        });
    }

    //评论详情 弹窗
    public void showPop1(ImageView iv_more, int pan) {   //弹窗判断（1,是自己发布的信息，2,是别人发布的信息） 1-删除  2-取消关注
        if (pan == 1) {//自己发布的动态
            tv_cancel.setVisibility(View.GONE);
            tv_delecte.setVisibility(View.VISIBLE);
            tv_attent.setVisibility(View.GONE);
        } else if (pan == 2) {//别人发布的动态
            tv_cancel.setVisibility(View.VISIBLE);
            tv_delecte.setVisibility(View.GONE);
            tv_attent.setVisibility(View.GONE);
        } else if (pan == 3) {//第三人发布
            tv_cancel.setVisibility(View.GONE);
            tv_delecte.setVisibility(View.GONE);
            tv_attent.setVisibility(View.VISIBLE);
        }

        popupWindow.setFocusable(true);//展示时拦截事件
        int windowPos[] = PopupWindowUtil.calculatePopWindowPos(iv_more, popupWindowView, iv_tit2, iv_tit2_o, 2);//2是区分 关注 和关注详情
        int xOff = 20;//偏移量  大--左    小--右
        windowPos[0] -= xOff;
        popupWindow.showAtLocation(iv_more, Gravity.TOP | Gravity.START, windowPos[0], windowPos[1]);
        backgroundAlpha(0.5f);
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {
            @Override
            public void onDismiss() {
                backgroundAlpha(1f);
            }
        });
    }

    //我的     性别
    public void showPop2(ViewGroup ll_main) {
        popupWindow.setFocusable(true);//展示时拦截事件
        popupWindow.showAtLocation(ll_main, Gravity.CENTER | Gravity.CENTER, 0, 0);
        backgroundAlpha(0.5f);//设置背景色
        popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener() {//dimss监听回调
            @Override
            public void onDismiss() {
                backgroundAlpha(1f);
            }
        });
    }

    public void addUnin(TextView textView) {
        switch (tag) {
            case 0:
                textView.setTextColor(context.getResources().getColor(R.color.white));//选中为白色
                textView.setBackgroundColor(context.getResources().getColor(R.color.blue));//wei选中为灰色
                tag = 1;
                position += 1;
                ta.add((Integer) textView.getTag());

                break;
            case 1:
                textView.setTextColor(context.getResources().getColor(R.color.bar_grey));
                textView.setBackgroundColor(context.getResources().getColor(R.color.white));
                tag = 0;
                if (position > 0) {
                    position -= 1;
                    ta.remove(textView.getTag());
                }
        }
    }

    public void addUnin2(TextView textView) {
        switch (tag1) {
            case 2:
                textView.setTextColor(context.getResources().getColor(R.color.white));
                textView.setBackgroundColor(context.getResources().getColor(R.color.blue));
                tag1 = 3;
                position += 1;
                ta.add((Integer) textView.getTag());

                break;
            case 3:
                textView.setTextColor(context.getResources().getColor(R.color.bar_grey));
                textView.setBackgroundColor(context.getResources().getColor(R.color.white));
                tag1 = 2;
                if (position > 0) {
                    position -= 1;
                    ta.remove(textView.getTag());
                }
        }
    }

    public void addUnin3(TextView textView) {
        switch (tag2) {
            case 4:
                textView.setTextColor(context.getResources().getColor(R.color.white));
                textView.setBackgroundColor(context.getResources().getColor(R.color.blue));
                tag2 = 5;
                position += 1;
                ta.add((Integer) textView.getTag());

                break;
            case 5:
                textView.setTextColor(context.getResources().getColor(R.color.bar_grey));
                textView.setBackgroundColor(context.getResources().getColor(R.color.white));
                tag2 = 4;
                if (position > 0) {
                    position -= 1;
                    ta.remove(textView.getTag());
                }
        }
    }

    public void addUnin4(TextView textView) {
        switch (tag3) {
            case 6:
                textView.setTextColor(context.getResources().getColor(R.color.white));
                textView.setBackgroundColor(context.getResources().getColor(R.color.blue));
                tag3 = 7;
                position += 1;
                ta.add((Integer) textView.getTag());

                break;
            case 7:
                textView.setTextColor(context.getResources().getColor(R.color.bar_grey));
                textView.setBackgroundColor(context.getResources().getColor(R.color.white));
                tag3 = 6;
                if (position > 0) {
                    position -= 1;
                    ta.remove(textView.getTag());
                }
        }
    }

    public void setT() {
        if (ta.size() > 0) {
            tv_no_in.setText(context.getResources().getString(R.string.tr_ue));
        } else {
            tv_no_in.setText(context.getResources().getString(R.string.no_interest));
        }
    }

    /**
     * 我的--性别选择的回掉
     */
    public interface onStr {
        public void getS(String string);
    }

    /**
     * 关注 删除  取消关注回掉监听
     */
    public interface onItem {
        public void getItem(String str);
    }

    /**
     * 设置添加屏幕的背景透明度
     *
     * @param bgAlpha
     */
    public void backgroundAlpha(float bgAlpha) {
        WindowManager.LayoutParams lp = ((Activity) context).getWindow().getAttributes();
        lp.alpha = bgAlpha; //0.0-1.0
        ((Activity) context).getWindow().setAttributes(lp);
    }
}
