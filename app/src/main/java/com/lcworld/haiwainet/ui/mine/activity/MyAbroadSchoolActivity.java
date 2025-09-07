package com.lcworld.haiwainet.ui.mine.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.login.bean.AbroadStudyBean;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.mine.bean.SchoolBean;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import org.greenrobot.eventbus.EventBus;

import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_MY_SCHOOL)
public class MyAbroadSchoolActivity extends BaseActivity<TestModel, TestView, TestPresenter> {

    private AbroadStudyBean abroadStudyBean;

    @BindView(R.id.tv_pre_step)
    TextView tv_pre_step;
    @BindView(R.id.tv_title)
    TextView tv_title;
    @BindView(R.id.tv_yes)
    TextView tv_yes;
    @BindView(R.id.tv_next_step)
    TextView tv_next_step;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    private MyAbroadSchoolActivity mContext;
    private MyAdapter myAdapter;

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
        setContentView(R.layout.activity_abroad_country);
        showMusicControl();
    }

    @Override
    public void initView() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            abroadStudyBean = (AbroadStudyBean) bundle.getSerializable("school");
        }
        tv_title.setText("留学学校");
        mContext = this;
        tv_next_step.setVisibility(View.GONE);
        tv_yes.setVisibility(View.VISIBLE);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new GridLayoutManager(mContext, 3));
        myAdapter = new MyAdapter();
        recyclerView.setAdapter(myAdapter);
        recyclerView.setItemAnimator(null);
    }

    @Override
    public void dealLogicAfterInits() {
        RetrofitUtils.getBaseAppInstance().getSchool(abroadStudyBean.getCountryCode()).subscribe(new RxSubscriberCallBack<BaseDataResponse<List<SchoolBean>>>(null) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(BaseDataResponse<List<SchoolBean>> addressResponse) {
                List<SchoolBean> schoolBeans = addressResponse.getData();
                if (myAdapter != null)
                    myAdapter.setData(schoolBeans);
            }

        });
    }


    @OnClick({R.id.tv_pre_step, R.id.tv_yes})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.tv_yes:
                if (StringUtil.isNotNull(abroadStudyBean.getSchoolCode())) {
                    EventBus.getDefault().post(new MessageEvent(MessageEvent.SCHOOLBEAN, abroadStudyBean));
                    ActivitiesAdd.finishAllActivity();
                    finish();
                } else {
                    ToastUtil.showShort("请选择留学学校");
                }

                break;
            case R.id.tv_pre_step:
                finish();
                break;
        }
    }


    private class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyHolder> {
        private List<SchoolBean> addressBeanList;

        @NonNull
        @Override
        public MyAdapter.MyHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new MyAdapter.MyHolder(LayoutInflater.from(mContext).inflate(R.layout.item_abroad_school, viewGroup, false));
        }

        @Override
        public void onBindViewHolder(@NonNull MyAdapter.MyHolder myHolder, int i) {
            myHolder.setData(i);
        }

        public void setData(List<SchoolBean> addressBeanList) {
            this.addressBeanList = addressBeanList;
            notifyDataSetChanged();
        }

        @Override
        public int getItemCount() {
            return addressBeanList != null ? addressBeanList.size() : 0;
        }

        private class MyHolder extends RecyclerView.ViewHolder implements View.OnClickListener {
            private ImageView ivCountryFlag, imSelect;
            private TextView tvCountryName;
            private View itemView;
            private int position;

            public MyHolder(@NonNull View itemView) {
                super(itemView);
                this.itemView = itemView;
                itemView.setOnClickListener(this);
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) itemView.getLayoutParams();
                layoutParams.height = ScreenUtil.getScreenWidth(mContext) / 3;
                itemView.setLayoutParams(layoutParams);
                this.ivCountryFlag = itemView.findViewById(R.id.iv_country_flag);
                this.tvCountryName = itemView.findViewById(R.id.tv_country_name);
                this.imSelect = itemView.findViewById(R.id.im_select);
            }

            private void setData(int position) {
                this.position = position;
                if (addressBeanList != null) {
                    SchoolBean schoolBean = addressBeanList.get(position);
                    tvCountryName.setText(StringUtil.setStrText(schoolBean.getCircleName()));
                    GlideUtil.showHkImage(schoolBean.getCover(), ivCountryFlag);
                    if (schoolBean.getId().equals(abroadStudyBean.getSchoolCode())) {
                        schoolBean.isSelect = true;
                    } else {
                        schoolBean.isSelect = false;
                    }

                    if (schoolBean.isSelect) {
                        tvCountryName.setTextColor(Color.parseColor("#44A8FE"));
                        imSelect.setVisibility(View.VISIBLE);
                    } else {
                        tvCountryName.setTextColor(Color.parseColor("#19191B"));
                        imSelect.setVisibility(View.GONE);
                    }

                }
            }

            @Override
            public void onClick(View v) {
                if (v == itemView) {
                    SchoolBean schoolBean = addressBeanList.get(position);
                    abroadStudyBean.setSchoolCode(StringUtil.setStrText(schoolBean.getId()));
                    abroadStudyBean.setSchoolName(StringUtil.setStrText(schoolBean.getCircleName()));
                    notifyDataSetChanged();
                }
            }
        }
    }
}
