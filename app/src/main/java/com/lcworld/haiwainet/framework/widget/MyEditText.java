package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.ToastUtil;


/**
 * 输入框
 */
public class MyEditText extends RelativeLayout{

    private Context context;
    private LinearLayout llCentre;
    private EditText etSearch;
    private TextView tvSearch;
    private LinearLayout llLeft;

    private MyTextChangedListener changedListener;
    private MySearchListener searchListener;

    public MyEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
        View.inflate(context, R.layout.view_edittext, this);
        this.context = context;
        initView();
    }

    public void initView(){
        llCentre= (LinearLayout) findViewById(R.id.ll_centre);
        etSearch= (EditText) findViewById(R.id.et_search);
        tvSearch= (TextView) findViewById(R.id.tv_search);
        llLeft= (LinearLayout) findViewById(R.id.ll_left);

        llCentre.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                llCentre.setVisibility(View.GONE);
                llLeft.setVisibility(View.VISIBLE);

            }
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (s.length()==0){
                    //清空的时候还原
                    llCentre.setVisibility(VISIBLE);
                    llLeft.setVisibility(GONE);
                    etSearch.setFocusable(true);
                    showKeyboard(etSearch);
                }
                if (changedListener!=null){
                    changedListener.onTextChanged(s.toString());
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {

            @Override
            public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                if ((actionId == 0 || actionId == 3) && event != null) {
                    //点击搜索要做的操作
                    if (searchListener!=null){
                        String search=etSearch.getText().toString();
                        if (TextUtils.isEmpty(search)){
                            ToastUtil.showShort(context.getResources().getString(R.string.enter_search));
                        }else{
                            searchListener.search(search);
                        }
                    }
                }
                return false;
            }

        });


    }


    //显示虚拟键盘
    public static void showKeyboard(View v) {
        InputMethodManager imm = ( InputMethodManager ) v.getContext( ).getSystemService( Context.INPUT_METHOD_SERVICE );
        imm.showSoftInput(v,InputMethodManager.SHOW_FORCED);
    }

    public void seSearchText(String text){
        tvSearch.setText(text);
    }

    public void setMyTextChanged(MyTextChangedListener changedListener){
        this.changedListener=changedListener;
    }

    public interface MyTextChangedListener{
        void onTextChanged(String text);
    }

    public void setSearchListener(MySearchListener searchListener){
        this.searchListener=searchListener;
    }

    public interface MySearchListener{
        void search(String text);
    }

    public String getText(){
        return etSearch.getText().toString();
    }

}
