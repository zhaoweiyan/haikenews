package com.lcworld.haiwainet.ui.mine.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.AbroadStudyBean;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

@Route(path = ConstantUtils.ACTIVITY_MY_ABROAD)
public class MyAbroadStudyActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements View.OnClickListener {
    private TextView tvPreStep;
    private TextView tvTitle;
    private TextView tvNextStep;
    private AbroadStudyBean abroadStudyBean;
    private ImageView[] imageView = new ImageView[4];
    private int[] selected = {R.mipmap.abroad_plan_study_c, R.mipmap.abroad_studing_c, R.mipmap.abroad_work_c, R.mipmap.abroad_back_country_c};
    private int[] normal = {R.mipmap.abroad_plan_study_g, R.mipmap.abroad_studing_g, R.mipmap.abroad_work_g, R.mipmap.abroad_back_country_g};

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.activity_my_abroad_study);
        showMusicControl();
    }

    @Override
    public void initView() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            abroadStudyBean = (AbroadStudyBean) bundle.getSerializable("school");
        }
        this.tvNextStep = findViewById(R.id.tv_next_step);
        this.tvNextStep.setVisibility(View.GONE);
        this.tvNextStep.setOnClickListener(this);
        this.tvPreStep = findViewById(R.id.tv_pre_step);
        this.tvPreStep.setOnClickListener(this);
        this.tvTitle = findViewById(R.id.tv_title);
        StringUtil.setTypeFaceBold(tvTitle, this);

        imageView[0] = findViewById(R.id.iv0);
        imageView[1] = findViewById(R.id.iv1);
        imageView[2] = findViewById(R.id.iv2);
        imageView[3] = findViewById(R.id.iv3);
        imageView[0].setOnClickListener(this);
        imageView[1].setOnClickListener(this);
        imageView[2].setOnClickListener(this);
        imageView[3].setOnClickListener(this);
        if (abroadStudyBean != null) {
            setSelected(abroadStudyBean.getStageCode());
        }
    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv0:
                setSelected("plansOfStudyAbroad");
                break;
            case R.id.iv1:
                setSelected("studingAbroad");
                break;
            case R.id.iv2:
                setSelected("workingAbroad");
                break;
            case R.id.iv3:
                setSelected("goHomeAfterGraduated");
                break;
            case R.id.tv_next_step:
                if(abroadStudyBean.getStageCode()!=null){
                    ActivitiesAdd.addActivity(this);
                    TransitIntent.getInstance().intentAbroadCountry(abroadStudyBean);
                }else{
                    ToastUtil.showShort("请选择留学阶段");
                }
                break;
            case R.id.tv_pre_step:
                finish();
                break;
        }
    }

    private void setSelected(String stageCode) {
        abroadStudyBean.setStageCode(stageCode);
        switch (StringUtil.setStrText(stageCode)) {
            case "plansOfStudyAbroad":
                abroadStudyBean.setStageName("计划留学");
                setPosition(0);
                break;
            case "studingAbroad":
                abroadStudyBean.setStageName("正在留学");
                setPosition(1);
                break;
            case "workingAbroad":
                abroadStudyBean.setStageName("海外工作");
                setPosition(2);
                break;
            case "goHomeAfterGraduated":
                abroadStudyBean.setStageName("毕业回国");
                setPosition(3);
                break;
        }
    }

    private void setPosition(int p) {
        for (int i = 0; i < 4; i++) {
            if (i == p) {
                imageView[i].setImageResource(selected[i]);
            } else {
                imageView[i].setImageResource(normal[i]);
            }
        }

        ActivitiesAdd.addActivity(MyAbroadStudyActivity.this);
        TransitIntent.getInstance().intentAbroadCountry(abroadStudyBean);
    }


}
