package com.lcworld.haiwainet.ui.main.activity;

import android.content.Intent;
import android.location.Location;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagTopic;
import com.lcworld.haiwainet.ui.main.adapter.HuatiAdapter;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.model.HuatiModel;
import com.lcworld.haiwainet.ui.main.modelimpl.HuatiImpl;
import com.lcworld.haiwainet.ui.main.presenter.HuatiPresenter;
import com.lcworld.haiwainet.ui.main.view.HuatiView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * Created by zhao
 * 作用：
 */
@Route(path = ConstantUtils.ACTIVITY_HUATI)
public class HuatiActivity extends BaseActivity<HuatiModel, HuatiView, HuatiPresenter> implements HuatiView {

    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    @BindView(R.id.lv_huati)
    ListView listView;
    @BindView(R.id.iv_clear)
    ImageView ivClear;
    @BindView(R.id.tv_cancel)
    TextView tvCancle;
    @BindView(R.id.et_search)
    EditText etSerch;
    @BindView(R.id.samrt_refresh)
    CustomSmartRefreshLayout smartRefreshLayout;


    private List<HuatiBean> huatiBeanList;
    private View headerView;
    private int current = 1;
    private HuatiAdapter adapter;
    public static final String RESULT_TOPIC = "RESULT_TOPIC";
    private TextView tvHuatiTitle;

    @Override
    public HuatiPresenter createPresenter() {
        return new HuatiPresenter();
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_huati);
    }

    @Override
    public HuatiModel createModel() {
        return new HuatiImpl();
    }

    @Override
    public void initView() {
        headerView = LayoutInflater.from(this).inflate(R.layout.header_huati, null);
        tvHuatiTitle = headerView.findViewById(R.id.tv_huati_title);
        ButterKnife.bind(this);
        titleBar.setVisibility(View.GONE);
        initListner();
        initAdapter();
//        showMusicControl();
    }

    private void initListner() {
        LinearLayout llItemHuati = headerView.findViewById(R.id.ll_item_huati);
        etSerch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                current = 1;
                if (TextUtils.isEmpty(etSerch.getText())) {
                    ivClear.setVisibility(View.GONE);
                    searchData("");
                } else {
                    ivClear.setVisibility(View.VISIBLE);
                    searchData(etSerch.getText().toString());
                }


            }
        });

        smartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshLayout) {
                current++;
                searchData(etSerch.getText().toString());

            }

            @Override
            public void onRefresh(RefreshLayout refreshLayout) {
                current = 1;
                searchData(etSerch.getText().toString());
            }
        });
        ivClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etSerch.getText().clear();
            }
        });
        tvCancle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        llItemHuati.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String title = etSerch.getText() + "";
                Location locations = UNBDLocationUtil.getInstance().getLocations(HuatiActivity.this);
                getPresenter().createHuati(title, "", locations.getLongitude(), locations.getLatitude());
            }
        });
    }

    private void initAdapter() {
        huatiBeanList = new ArrayList<>();
        adapter = new HuatiAdapter(huatiBeanList, this);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String title = huatiBeanList.get(position).getTitle();
                String huatiId = huatiBeanList.get(position).getTopicId();

                TagTopic tagTopic = new TagTopic(StringUtil.setStrText(title), huatiId);
                Intent intent = getIntent();
                intent.putExtra(RESULT_TOPIC, tagTopic);
                setResult(RESULT_OK, intent);
                finish();
            }
        });
    }

    @Override
    public void dealLogicAfterInits() {
        searchData("");
    }

    private void searchData(String searchText) {
        getPresenter().searchHuati(searchText, 10, current);
    }


    @Override
    public void setSearchData(List<HuatiBean> list) {
        if (current == 1) {
            //如果是第一页则先清空之前集合数据
            huatiBeanList.clear();
        }
        if (list != null && list.size() > 0) {
            listView.removeHeaderView(headerView);
            if (list.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
            huatiBeanList.addAll(list);
            adapter.notifyDataSetChanged();
        } else {
            if (current == 1) {
                listView.removeHeaderView(headerView);
                listView.addHeaderView(headerView);
                if(tvHuatiTitle!=null){
                    StringUtil.setTypeFaceBold(tvHuatiTitle,this);
                    tvHuatiTitle.setText(etSerch.getText().toString());
                }
            }
        }

    }

    @Override
    public void stopRefresh() {
        smartRefreshLayout.finishLoadMore(10);
        smartRefreshLayout.finishRefresh();
    }

    @Override
    public void setHuatiSucc(HuatiBean huatiBean) {
        TagTopic tagTopic = new TagTopic(huatiBean.getTitle(), huatiBean.getTopicId());
        Intent intent = getIntent();
        intent.putExtra(RESULT_TOPIC, tagTopic);
        setResult(RESULT_OK, intent);
        finish();
    }

    @Override
    public void setTopicsData(List<BaseSearchBean> list) {

    }

    @Override
    public void setTopicsDetail(HuatiBean bean) {

    }

}
