package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.lcworld.haiwainet.R;

/**
 * Created by 李振强 on 2018/10/25.
 * QQ:1294668228
 * 微信：lzq1294668228
 * 作用：
 */
public class SearchBar extends LinearLayout {
    private ImageView iv_left;
    public Context mContext;
    public EditText etSearch;
    public TextView tvCancle;
    public ImageView ivClear;
    private SerchListener serchListener;

    public SearchBar(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.mContext = context;
        View.inflate(context, R.layout.layout_search, this);
        etSearch = findViewById(R.id.et_search);
        tvCancle = findViewById(R.id.tv_cancel);
        ivClear = findViewById(R.id.iv_clear);
        iv_left = findViewById(R.id.iv_left);
        initview();
    }

    public void setMoreBg() {
        iv_left.setVisibility(VISIBLE);
        tvCancle.setText("");
        tvCancle.setBackground(mContext.getResources().getDrawable(R.mipmap.more_top_bar));
    }

    private void initview() {

//        etSearch.setFocusable(true);
//        etSearch.setFocusableInTouchMode(true);
//        etSearch.requestFocus();

        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {

            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if ((actionId == 0 || actionId == 3) && event != null) {
                    if (serchListener != null) {
                        serchListener.search();
                    }
                }
                return false;
            }

        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (TextUtils.isEmpty(etSearch.getText())) {
                    ivClear.setVisibility(View.GONE);
                } else {
                    ivClear.setVisibility(View.VISIBLE);
                }
                if (serchListener != null) {
                    serchListener.afterTextChange();
                }
            }
        });

        ivClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etSearch.getText().clear();
            }
        });

        tvCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (serchListener != null) {
                    serchListener.share();
                }
            }
        });

        iv_left.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (serchListener != null) {
                    serchListener.cancle();
                }
            }
        });
    }

    public interface SerchListener {
        void afterTextChange();

        void search();

        void cancle();

        void share();
    }

    public void setSerchListener(SerchListener serchListenner) {
        this.serchListener = serchListenner;
    }


}
