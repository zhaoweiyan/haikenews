package com.lcworld.haiwainet.ui.mine.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.zaaach.citypicker.citycode.AddressDictionaryBean;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.editor.util.ActivitiesAdd;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.login.bean.AbroadStudyBean;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

@Route(path = ConstantUtils.ACTIVITY_MY_COUNTRY)
public class MyAbroadCountryActivity extends BaseActivity<TestModel, TestView, TestPresenter> {
    private AbroadStudyBean abroadStudyBean;
    private MyAbroadCountryActivity mContext;
    private MyAdapter myAdapter;
    @BindView(R.id.tv_pre_step)
    TextView tv_pre_step;
    @BindView(R.id.tv_title)
    TextView tv_title;
    @BindView(R.id.tv_next_step)
    TextView tv_next_step;
    @BindView(R.id.tv_yes)
    TextView tv_yes;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;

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
        ButterKnife.bind(this);
        mContext = this;
        tv_yes.setVisibility(View.GONE);
        tv_next_step.setVisibility(View.GONE);
        recyclerView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new GridLayoutManager(this, 3));
        myAdapter = new MyAdapter();
        recyclerView.setAdapter(myAdapter);
        recyclerView.setItemAnimator(null);
    }

    @Override
    public void dealLogicAfterInits() {
        RetrofitUtils.getBaseAppInstance().getAbroadCountry().subscribe(new RxSubscriberCallBack<AddressResponse>(null) {

            @Override
            public void onFailed(String message) {

            }

            @Override
            public void onSuccess(AddressResponse addressResponse) {
                List<AddressDictionaryBean> addressResponseData = addressResponse.getData();
                if (myAdapter != null)
                    myAdapter.setData(addressResponseData);
            }

        });
    }


    @OnClick({R.id.tv_pre_step, R.id.tv_next_step})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.tv_next_step:
                if (StringUtil.isNotNull(abroadStudyBean.getCountryCode())) {
                    ActivitiesAdd.addActivity(this);
                    TransitIntent.getInstance().intentAbroadSchool(abroadStudyBean);
                } else {
                    ToastUtil.showShort("请选择留学国家");
                }
                break;
            case R.id.tv_pre_step:
                finish();
                break;
        }
    }

    private class MyAdapter extends RecyclerView.Adapter<MyAdapter.MyHolder> {

        private List<AddressDictionaryBean> addressBeanList;

        @NonNull
        @Override
        public MyAdapter.MyHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new MyAdapter.MyHolder(LayoutInflater.from(mContext).inflate(R.layout.item_abroad_country, viewGroup, false));
        }

        @Override
        public void onBindViewHolder(@NonNull MyAdapter.MyHolder myHolder, int i) {
            myHolder.setData(i);
        }

        public void setData(List<AddressDictionaryBean> addressBeanList) {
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
                    AddressDictionaryBean addressBean = addressBeanList.get(position);
                    tvCountryName.setText(StringUtil.setStrText(addressBean.getCountryCnName()));
                    GlideUtil.showHkImage(addressBean.getNationalFlag(), ivCountryFlag);

                    if (addressBean.getCodeThree().equals(abroadStudyBean.getCountryCode())) {
                        addressBean.isSelect = true;
                    } else {
                        addressBean.isSelect = false;
                    }

                    if (addressBean.isSelect) {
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
                    AddressDictionaryBean addressDictionaryBean = addressBeanList.get(position);
                    abroadStudyBean.setCountryCode(StringUtil.setStrText(addressDictionaryBean.getCodeThree()));
                    abroadStudyBean.setCountryName(StringUtil.setStrText(addressDictionaryBean.getCountryCnName()));
                    notifyDataSetChanged();

                    ActivitiesAdd.addActivity(MyAbroadCountryActivity.this);
                    TransitIntent.getInstance().intentAbroadSchool(abroadStudyBean);
                }
            }
        }
    }
}
