package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;


public class PetNameActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView, View.OnClickListener {
    private TextView tv_save;
    private TextView tv_title;
    private EditText et_say;
    private ImageView img_delete;
    private ImageView img_back;
    private String str;
    private int ResultCode = 202;
    private boolean is = false;


    @Override
    public void onCreate() {
        setContentView(R.layout.activity_pet_name);
    }

    @Override
    public void initView() {
        showMusicControl();
        String name = getIntent().getStringExtra("name");
        tv_save = (TextView) findViewById(R.id.tv_save);
        tv_title = (TextView) findViewById(R.id.tv_title);
        StringUtil.setTypeFaceBold(tv_title,this);
        img_back = findViewById(R.id.img_back);
        img_delete = findViewById(R.id.img_delete);
        tv_save.setOnClickListener(this);
        img_delete.setOnClickListener(this);
        img_back.setOnClickListener(this);
        tv_save.setFocusable(is);
        tv_save.setClickable(is);
        et_say = (EditText) findViewById(R.id.et_say);
//        tv_num = (TextView) findViewById(R.id.tv_num);
        et_say.setText(name);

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
//                size += count;
//                size2 += before;
//                tv_num.setText((Maxnum - size + size2) + "");


//                LogUtils.d("et", "start=" + start + "   " + "before=" + before + "   count=" + count + "   co" + co);
            }

            @Override
            public void afterTextChanged(Editable s) {
                if (s.length() >= 4) {
                    is = true;
                    tv_save.setBackground(getResources().getDrawable(R.drawable.bg_save_gr));
                    tv_save.setClickable(is);
                }else{
                    is = false;
                    tv_save.setBackground(getResources().getDrawable(R.drawable.bg_save_back));
                    tv_save.setClickable(is);
                }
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
            case R.id.img_delete:
                et_say.setText("");
                break;
            case R.id.tv_save:

                if (str.length() > 10) {
                    Toast.makeText(PetNameActivity.this, "昵称过长", Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("pet_name", str);
                this.setResult(ResultCode, intent);
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm.isActive()) {
                    imm.hideSoftInputFromWindow(this.getCurrentFocus().getWindowToken(), 0);
                }
                this.finish();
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
