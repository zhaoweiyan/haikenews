package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.Nullable;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.ui.home.bean.SearchHaikeHaoBean;
import com.lcworld.haiwainet.ui.mine.adapter.MyAttAdapter;
import com.lcworld.haiwainet.ui.mine.model.AttentionModel;
import com.lcworld.haiwainet.ui.mine.modelimpl.AttentionImpl;
import com.lcworld.haiwainet.ui.mine.presenter.AttentionPresenter;
import com.lcworld.haiwainet.ui.mine.view.AttentionView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.response.AttentionBean;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 作者 Wang
 * 日期 2017/6/17.
 * 描述 用户的粉丝列表
 */
@Route(path = ConstantUtils.ACTIVITY_FANS)
public class MyFansActivity extends BaseActivity<AttentionModel, AttentionView, AttentionPresenter> implements AttentionView, OnRefreshLoadMoreListener {
    private static final int ADD_ATTENTION = 1001;
    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    @BindView(R.id.ll_top)
    LinearLayout llTop;


    @BindView(R.id.tv_no)
    TextView tv_no;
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
    private int current = 1;
    public static final String RESULT_USER = "RESULT_USER";
    private ArrayList<Object> attBeanList;
    private MyAttAdapter adapter;
    private String searchText;
    private boolean isMyAttOnly = true;
    private String mediaId;
    private String pgcId;
    private String mediaType;

    @Override
    public AttentionModel createModel() {
        return new AttentionImpl();
    }

    @Override
    public AttentionPresenter createPresenter() {
        return new AttentionPresenter();
    }


    @Override
    public void onCreate() {
        setContentView(R.layout.act_huati);
    }

    @Override
    public void initView() {
        ButterKnife.bind(this);
        showMusicControl();
        llTop.setVisibility(View.GONE);
        titleBar.setVisibility(View.VISIBLE);
        getPre();
        setTitleBar();
        initListner();
        initAdapter();
    }

    private void getPre() {
        Intent intent = getIntent();
        if (intent != null) {
            mediaId = intent.getStringExtra("mediaId");
            pgcId = intent.getStringExtra("pgcId");
            mediaType = intent.getStringExtra("mediaType");
        }
    }

    private void setTitleBar() {
        titleBar.setTitleName("我的粉丝");
        tv_no.setText("没有粉丝");
        titleBar.setTitleBold();
        titleBar.setLiftImg(R.mipmap.titlebar_back);
        titleBar.setLeftListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initListner() {
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
    }

    private void initAdapter() {
        ContentServiceBusiness business = new ContentServiceBusiness(this, getMvpView());
        attBeanList = new ArrayList<>();
        adapter = new MyAttAdapter(attBeanList, business, this,"");
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Object obj = attBeanList.get(position);
                String mediaId = "", mediaType = "", pgcId = "";
                if (obj instanceof AttentionBean) {
                    AttentionBean attentionBean = (AttentionBean) obj;
                    mediaId = attentionBean.getMediaId();
                    pgcId = attentionBean.getPgcId();
                    mediaType = attentionBean.getMediaType();
                    if (StringUtil.canJumpPersonal(attentionBean)) {
                        TransitIntent.getInstance().intentPersonalActivity(false,pgcId, mediaId, mediaType);
                    }
                }
            }
        });
    }

    @Override
    public void dealLogicAfterInits() {
        searchFans();
    }

    private void searchFans() {
        if (StringUtil.isNotNull(StringUtil.setStrText(mediaType)) && mediaType.equals("pgc")) {
            getPresenter().searchFans("", pgcId, current);
        } else {
            getPresenter().searchFans(mediaId, "", current);
        }
    }

    @Override
    public void getAtt(List<AttentionBean> list) {
        smartRefreshLayout.finishLoadMore(10);
        smartRefreshLayout.finishRefresh();
        if (current == 1) {
            attBeanList.clear();
        }
        if (list != null && list.size() > 0) {
            attBeanList.addAll(list);
            if (list.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
        }
        if (attBeanList != null && attBeanList.size() > 0) {
            listView.setVisibility(View.VISIBLE);
            tv_no.setVisibility(View.GONE);
        } else {
            listView.setVisibility(View.GONE);
            tv_no.setVisibility(View.VISIBLE);
        }
        adapter.notifyDataSetChanged();
    }

    @Override
    public void setMedia(List<SearchHaikeHaoBean> list) {
        attBeanList.clear();
        attBeanList.addAll(list);
        adapter.setSearchText(searchText);
        adapter.notifyDataSetChanged();
        smartRefreshLayout.setEnableLoadMore(false);
    }


    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        current++;
        searchFans();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        current = 1;
        searchFans();
    }

    @Override
    public void stopRefresh() {
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            switch (requestCode) {
                case ADD_ATTENTION:
                    current = 1;
                    searchFans();
                    break;
            }
        }
    }
}