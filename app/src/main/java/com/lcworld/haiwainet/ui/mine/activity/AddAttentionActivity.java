package com.lcworld.haiwainet.ui.mine.activity;

import android.text.Editable;
import android.text.TextWatcher;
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
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.mine.adapter.MyAttAdapter;
import com.lcworld.haiwainet.ui.mine.model.AttentionModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.AttentionImpl;
import com.lcworld.haiwainet.ui.mine.presenter.AttentionPresenter;
import com.lcworld.haiwainet.ui.mine.view.AttentionView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

/**
 * 海客
 */
@Route(path = ConstantUtils.ACTIVITY_ADD_ATTENTION)
public class AddAttentionActivity extends BaseActivity<AttentionModel, AttentionView, AttentionPresenter> implements AttentionView, OnRefreshLoadMoreListener {
    private static final int ADD_ATTENTION = 1001;
    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    //    @BindView(R.id.lins_bg_defalut)
//    LinearLayout linsBgDefalut;
//    @BindView(R.id.iv_default)
//    ImageView ivDefault;
//    @BindView(R.id.tv_bg_defalut)
//    TextView tvBgDefalut;
    @BindView(R.id.ll_top)
    LinearLayout llTop;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_cancel)
    TextView tvCancel;


    @BindView(R.id.lv_huati)
    ListView listView;
    @BindView(R.id.iv_clear)
    ImageView ivClear;
    @BindView(R.id.et_search)
    EditText etSerch;
    @BindView(R.id.samrt_refresh)
    CustomSmartRefreshLayout smartRefreshLayout;

    private int current = 1;
    private ArrayList<Object> attBeanList;
    private MyAttAdapter adapter;
    private String searchText;
    private ContentServiceBusiness business;

    @Override
    public AttentionModel createModel() {
        return new AttentionImpl();
    }

    @Override
    public AttentionPresenter createPresenter() {
        return new AttentionPresenter();
    }

    @OnClick({R.id.iv_clear, R.id.iv_back, R.id.tv_cancel})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_clear:
                etSerch.getText().clear();
                break;
            case R.id.iv_back:
                setResult(RESULT_OK);
                finish();
                break;
        }
    }


    @Override
    public void onCreate() {
        setContentView(R.layout.act_huati);
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        llTop.setVisibility(View.VISIBLE);
        titleBar.setVisibility(View.GONE);
        ivBack.setVisibility(View.VISIBLE);
        tvCancel.setVisibility(View.GONE);
        business = new ContentServiceBusiness(this, getMvpView());
//        ivDefault.setImageResource(R.mipmap.nosubscribed);
//        tvBgDefalut.setText(getString(R.string.noattion));
        etSerch.setHint("搜索用户昵称");
        initListner();
        initAdapter();
        showMusicControl();
    }

    private void initListner() {
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        smartRefreshLayout.setEnableRefresh(true);
        smartRefreshLayout.setEnableLoadMore(true);
        etSerch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                ivClear.setVisibility(View.VISIBLE);
                current = 1;
                searchMedia(etSerch.getText().toString());
            }
        });
    }

    private void initAdapter() {
        attBeanList = new ArrayList<>();
        adapter = new MyAttAdapter(attBeanList, business,this,"");
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Object obj = attBeanList.get(position);
                String name = "", mediaId = "", mediaType = "";
                if (obj instanceof SearchHaikeHaoBean) {
                    SearchHaikeHaoBean searchHaikeHaoBean = (SearchHaikeHaoBean) obj;
                    name = searchHaikeHaoBean.getName();
                    mediaId = searchHaikeHaoBean.getMediaId();//已经给的就是最终的media，不需要比较pgcId--付轩
                    mediaType = searchHaikeHaoBean.getMediaType();
                }
            }
        });
    }

    @Override
    public void dealLogicAfterInits() {
        searchMedia("");
    }


    private void searchMedia(String searchText) {
        this.searchText = searchText;
        getPresenter().searchMedia("pgc,ugc", searchText, current);
    }

    @Override
    public void setMedia(List<SearchHaikeHaoBean> list) {
        smartRefreshLayout.finishLoadMore(10);
        smartRefreshLayout.finishRefresh();
        if (current == 1) {
            attBeanList.clear();
        }
        LogUtils.d("list=="+list.size()+"  attBeanList== "+attBeanList.size());
        if (list != null && list.size() > 0) {
            listView.setVisibility(View.VISIBLE);
            attBeanList.addAll(list);
            if (list.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
            adapter.notifyDataSetChanged();
        }
        if (attBeanList == null || attBeanList.size() <= 0) {
            listView.setVisibility(View.GONE);
//            linsBgDefalut.setVisibility(View.VISIBLE);
            adapter.notifyDataSetChanged();
        }
    }


    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        current++;
        searchMedia(searchText);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        current = 1;
        searchMedia(searchText);
    }

    @Override
    public void stopRefresh() {
    }

    @Override
    public void getAtt(List<AttentionBean> list) {
    }
}
