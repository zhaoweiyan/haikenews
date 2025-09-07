package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;

/**
 * 修改签名
 */
public class SignatureActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView, View.OnClickListener {

    private TextView tv_save;
    private TextView tv_title;
    private EditText et_say;
    private TextView tv_num;
    private ImageView img_back;
    private String str;
    private int remainSize;
    private int ResultCode = 200;
    private boolean is = false;
    private final int MAX_WORD = 30;

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_signature);
    }

    @Override
    public void initView() {
        showMusicControl();
        String signature = getIntent().getStringExtra("signature");
        tv_save = (TextView) findViewById(R.id.tv_save);
        tv_title = (TextView) findViewById(R.id.tv_title);
        img_back = findViewById(R.id.img_back);
        StringUtil.setTypeFaceBold(tv_title, this);
        tv_save.setOnClickListener(this);
        img_back.setOnClickListener(this);
        tv_save.setFocusable(is);
        tv_save.setClickable(is);
        et_say = (EditText) findViewById(R.id.et_say);
        tv_num = (TextView) findViewById(R.id.tv_num);
        et_say.setText(signature);
        remainSize = signature.length();
        tv_num.setText(remainSize + "/50");

    }

    @RequiresApi(api = Build.VERSION_CODES.JELLY_BEAN)
    @Override
    public void dealLogicAfterInits() {


        et_say.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                //禁用换行
//                if (s.toString().contains("\n")) {
//                    String[] str = s.toString().split("\n");
//                    StringBuilder sb = new StringBuilder();
//                    for (String aStr : str) {
//                        sb.append(aStr);
//                    }
//                    et_say.setText(sb.toString());
//                    et_say.setSelection(start);
//                }
//                remainSize = remainSize + before - count;
                if (remainSize == MAX_WORD) {
                    et_say.setHint("你还没有添加签名哦");
                }
                tv_num.setText(et_say.getText().toString().length() + "/50");
                is = true;
                tv_save.setBackground(getResources().getDrawable(R.drawable.bg_save_gr));
                tv_save.setClickable(is);
            }

            @Override
            public void afterTextChanged(Editable s) {
                str = s + "";
            }
        });
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.img_back:
                finish();
                break;
            case R.id.tv_save:
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.hideSoftInputFromWindow(et_say.getWindowToken(), 0);
                }
                if (!TextUtils.isEmpty(str)) {
                    Intent intent = new Intent();
                    intent.putExtra("result", str);
                    this.setResult(ResultCode, intent);
                    this.finish();
                } else {
                    ToastUtil.showShort("签名不能为空");
                }
                break;
        }
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }
}
