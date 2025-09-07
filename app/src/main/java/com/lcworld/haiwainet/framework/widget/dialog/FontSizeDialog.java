package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;

/**
 * Created by 李振强 on 2018/9/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class FontSizeDialog extends Dialog implements View.OnClickListener {

    private  Context mContext;
    private RelativeLayout rl_little;
    private RelativeLayout rl_normal;
    private RelativeLayout rl_big;
    private RelativeLayout rl_bigger;
    private TextView tv_little;
    private TextView tv_normal;
    private TextView tv_big;
    private TextView tv_bigger;
    private ImageView iv_little;
    private ImageView iv_normal;
    private ImageView iv_bigger;
    private ImageView iv_big;
    private TextView  tv_finish;
    private MyOnCheckedChangeListener itemsOnClick;
    public FontSizeDialog(@NonNull Context context, int themeResId, MyOnCheckedChangeListener itemsOnClick) {
        super(context, themeResId);
        this.mContext = context;
        this.itemsOnClick = itemsOnClick;
        initView();
        initDialog();
    }

    private void initDialog() {
        this.getWindow().setGravity(Gravity.BOTTOM);
        this.setCanceledOnTouchOutside(true);
        this.setCancelable(true);

        WindowManager windowManager = ((Activity)mContext).getWindowManager();
        Display display = windowManager.getDefaultDisplay();
        WindowManager.LayoutParams lp = this.getWindow().getAttributes();
        lp.width = (int)(display.getWidth()); //设置宽度
        this.getWindow().setAttributes(lp);
    }

    private void initView() {
        View view = View.inflate(mContext, R.layout.dialog_change_size,null);
        setContentView(view);

        rl_little = view.findViewById(R.id.rl_little);
        rl_little.setOnClickListener(this);
        rl_normal = view.findViewById(R.id.rl_normal);
        rl_normal.setOnClickListener(this);
        rl_big = view.findViewById(R.id.rl_big);
        rl_big.setOnClickListener(this);
        rl_bigger = view.findViewById(R.id.rl_bigger);
        rl_bigger.setOnClickListener(this);

        tv_little = view.findViewById(R.id.tv_little);
        tv_normal = view.findViewById(R.id.tv_normal);
        tv_big = view.findViewById(R.id.tv_big);
        tv_bigger = view.findViewById(R.id.tv_bigger);

        iv_little = view.findViewById(R.id.iv_little_press);
        iv_normal = view.findViewById(R.id.iv_normal_press);
        iv_big = view.findViewById(R.id.iv_big_press);
        iv_bigger = view.findViewById(R.id.iv_bigger_press);

        tv_finish = view.findViewById(R.id.tv_finish);
        tv_finish.setOnClickListener(this);
        checkSize();
    }

    private void checkSize() {
        // 获取本地保存的字体大小，进行初始化显示
        if (!TextUtils.isEmpty(SharedPrefHelper.getInstance(mContext).getFontMode())) {
            if (SharedPrefHelper.getInstance(mContext).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
              setBig();
              if(itemsOnClick!=null) {
                  itemsOnClick.onCheckedChanged(2);
              }

            } else if (SharedPrefHelper.getInstance(mContext).getFontMode().equals(
                    Constants.MODE_FONT_MIDDLE)) {
               setNormal();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(1);
                }
            } else if (SharedPrefHelper.getInstance(mContext).getFontMode().equals(
                    Constants.MODE_FONT_SMALL)) {
               setLittle();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(0);
                }
            }else if (SharedPrefHelper.getInstance(mContext).getFontMode().equals(
                    Constants.MODE_FONT_LARGEST)) {
                setBigger();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(3);
                }
            }
        }else{
            setNormal();
            if(itemsOnClick!=null) {
                itemsOnClick.onCheckedChanged(1);
            }
        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.rl_little:
               setLittle();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(0);
                }
                break;
            case R.id.rl_normal:
                setNormal();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(1);
                }
                break;
            case R.id.rl_big:
                setBig();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(2);
                }
                break;
            case R.id.rl_bigger:
                setBigger();
                if(itemsOnClick!=null) {
                    itemsOnClick.onCheckedChanged(3);
                }
                break;
             case R.id.tv_finish:
                dismiss();
                 break;
        }
    }

    private void setBigger() {
        iv_little.setVisibility(View.GONE);
        iv_normal.setVisibility(View.GONE);
        iv_big.setVisibility(View.GONE);
        iv_bigger.setVisibility(View.VISIBLE);

        tv_little.setTextColor(Color.parseColor("#515666"));
        tv_normal.setTextColor(Color.parseColor("#515666"));
        tv_big.setTextColor(Color.parseColor("#515666"));
        tv_bigger.setTextColor(Color.parseColor("#1E87FF"));


    }

    private void setBig() {
        iv_little.setVisibility(View.GONE);
        iv_normal.setVisibility(View.GONE);
        iv_big.setVisibility(View.VISIBLE);
        iv_bigger.setVisibility(View.GONE);

        tv_little.setTextColor(Color.parseColor("#515666"));
        tv_normal.setTextColor(Color.parseColor("#515666"));
        tv_big.setTextColor(Color.parseColor("#1E87FF"));
        tv_bigger.setTextColor(Color.parseColor("#515666"));


    }

    private void setNormal() {
        iv_little.setVisibility(View.GONE);
        iv_normal.setVisibility(View.VISIBLE);
        iv_big.setVisibility(View.GONE);
        iv_bigger.setVisibility(View.GONE);

        tv_little.setTextColor(Color.parseColor("#515666"));
        tv_normal.setTextColor(Color.parseColor("#1E87FF"));
        tv_big.setTextColor(Color.parseColor("#515666"));
        tv_bigger.setTextColor(Color.parseColor("#515666"));

    }

    private void setLittle() {
        iv_little.setVisibility(View.VISIBLE);
        iv_normal.setVisibility(View.GONE);
        iv_big.setVisibility(View.GONE);
        iv_bigger.setVisibility(View.GONE);

        tv_little.setTextColor(Color.parseColor("#1E87FF"));
        tv_normal.setTextColor(Color.parseColor("#515666"));
        tv_big.setTextColor(Color.parseColor("#515666"));
        tv_bigger.setTextColor(Color.parseColor("#515666"));


    }


    public interface MyOnCheckedChangeListener{
        void onCheckedChanged(int type);
    }
}
