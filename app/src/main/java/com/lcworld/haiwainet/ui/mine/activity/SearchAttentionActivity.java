package com.lcworld.haiwainet.ui.mine.activity;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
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
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.TitleBarView;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagUser;
import com.lcworld.haiwainet.ui.haike.view.SoftKeyboardStateHelper;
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
import butterknife.OnClick;


/**
 * 当只有我的关注的时候，不再请求随机用户
 * <p>
 * 条件1：用户有关注其他用户时，展示关注列表
 * <p>
 * 条件2：用户未关注其他用户时，随机推荐10个用户展示
 */
@Route(path = ConstantUtils.ACTIVITY_SEARCH_ATTENTION)
public class SearchAttentionActivity extends BaseActivity<AttentionModel, AttentionView, AttentionPresenter> implements AttentionView, OnRefreshLoadMoreListener {
    private static final int ADD_ATTENTION = 1001;
    @BindView(R.id.title_bar)
    TitleBarView titleBar;
    @BindView(R.id.iv_back)
    ImageView ivBack;
    @BindView(R.id.tv_no)
    TextView tvNo;
    @BindView(R.id.lins_root)
    LinearLayout linsRoot;
    @BindView(R.id.ll_top)
    LinearLayout llTop;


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
    private View headerView;
    private int current = 1;
    public static final String RESULT_USER = "RESULT_USER";
    private ArrayList<Object> attBeanList;
    private MyAttAdapter adapter;
    private String searchText;
    private boolean isMyAttOnly = true;
    private String mediaId, pgcId, mediaType;

    @Override
    public AttentionModel createModel() {
        return new AttentionImpl();
    }

    @Override
    public AttentionPresenter createPresenter() {
        return new AttentionPresenter();
    }

    @OnClick({R.id.iv_clear, R.id.tv_cancel})
    public void click(View view) {
        switch (view.getId()) {
            case R.id.iv_clear:
                etSerch.getText().clear();
                break;
            case R.id.tv_cancel:
                // 隐藏软键盘
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) {
                    imm.hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 0);
                }
                break;
        }
    }

    @Override
    public void onCreate() {
        setContentView(R.layout.act_huati);
    }

    @Override
    public void initView() {
        headerView = LayoutInflater.from(this).inflate(R.layout.header_my_attention, null);
//        showMusicControl();
        TextView tv_attention = (TextView) headerView.findViewById(R.id.tv_attention);
        StringUtil.setTypeFaceBold(tv_attention, this);
        ButterKnife.bind(this);
        Intent intent = getIntent();
        if (intent != null) {
            isMyAttOnly = intent.getBooleanExtra("isAttOnly", true);
            mediaId = intent.getStringExtra("mediaId");
            pgcId = intent.getStringExtra("pgcId");
            mediaType = intent.getStringExtra("mediaType");
        }
        if (isMyAttOnly) {
            llTop.setVisibility(View.GONE);
        } else {
            llTop.setVisibility(View.VISIBLE);
            tvCancle.setVisibility(View.GONE);
            ivBack.setVisibility(View.GONE);
        }
        ivClear.setVisibility(View.GONE);
        etSerch.setHint("搜索用户昵称");
        setTitleBar();
        initListner();
        initAdapter();
    }

    private void setTitleBar() {
        if (isMyAttOnly) {
            titleBar.setTitleName("我的关注");
            titleBar.setRightText("添加");
        } else {
            titleBar.setTitleName("联系人");
        }

        titleBar.setTitleBold();
        titleBar.setLiftImg(R.mipmap.titlebar_back);
        titleBar.setLeftListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        titleBar.setRightListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.getInstance().intentAddAttentionActivtiy(SearchAttentionActivity.this, ADD_ATTENTION);
            }
        });
    }

    private void initListner() {
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        etSerch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

            }

            @Override
            public void afterTextChanged(Editable s) {
                if (TextUtils.isEmpty(etSerch.getText())) {
                    ivClear.setVisibility(View.GONE);
                    current = 1;
                    searchAtt();
                } else {
                    ivClear.setVisibility(View.VISIBLE);
                    searchMedia(etSerch.getText().toString());
                }
            }
        });
        LinearLayout linsRoot = findViewById(R.id.lins_root);
        SoftKeyboardStateHelper softKeyboardStateHelper = new SoftKeyboardStateHelper(linsRoot);
        softKeyboardStateHelper.addSoftKeyboardStateListener(new SoftKeyboardStateHelper.SoftKeyboardStateListener() {
            @Override
            public void onSoftKeyboardOpened(int keyboardHeightInPx) {
                LogUtils.d("");
                tvCancle.setVisibility(View.VISIBLE);
                if (!isMyAttOnly) {
                    titleBar.setVisibility(View.GONE);
                }
            }

            @Override
            public void onSoftKeyboardClosed() {
                tvCancle.setVisibility(View.GONE);
                if (!isMyAttOnly) {
                    titleBar.setVisibility(View.VISIBLE);
                }
            }
        });
    }

    private void initAdapter() {
        ContentServiceBusiness business = new ContentServiceBusiness(this, getMvpView());
        attBeanList = new ArrayList<>();
        adapter = new MyAttAdapter(attBeanList, business, this, "");

        adapter.setClickBack(!isMyAttOnly);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position < listView.getHeaderViewsCount()) {
                    return;
                }
                Object obj = attBeanList.get(position - listView.getHeaderViewsCount());
                String name = "", mediaId = "", mediaType = "";
                if (obj instanceof AttentionBean) {
                    AttentionBean attentionBean = (AttentionBean) obj;
                    name = attentionBean.getName();
                    mediaId = StringUtil.isNotNull(attentionBean.getPgcId()) ? attentionBean.getPgcId() : attentionBean.getMediaId();
                    mediaType = attentionBean.getMediaType();
                    if (!StringUtil.canJumpPersonal(attentionBean)) {
                        return;
                    }
                } else if (obj instanceof SearchHaikeHaoBean) {
                    SearchHaikeHaoBean searchHaikeHaoBean = (SearchHaikeHaoBean) obj;
                    name = searchHaikeHaoBean.getName();
                    mediaId = searchHaikeHaoBean.getMediaId();//已经给的就是最终的media，不需要比较pgcId--付轩
                    mediaType = searchHaikeHaoBean.getMediaType();
                    if (!StringUtil.canJumpPersonal(searchHaikeHaoBean)) {
                        return;
                    }
                }
                if (isMyAttOnly) {
                    //跳转个人页
                    TransitIntent.intentPersonalActivity(false,mediaId, mediaId, mediaType);
                } else {
                    TagUser tagUser = new TagUser(mediaId, StringUtil.setStrText(name), mediaType);
                    Intent intent = getIntent();
                    intent.putExtra(RESULT_USER, tagUser);
                    setResult(RESULT_OK, intent);
                    finish();
                }

            }
        });
    }

    private void searchMedia(String searchText) {
        this.searchText = searchText;
        getPresenter().searchMedia("pgc,ugc", searchText, 1);
    }

    @Override
    public void dealLogicAfterInits() {
        searchAtt();
    }

    private void searchAtt() {
        getPresenter().getAttention(mediaId, pgcId, mediaType, current);
    }

    @Override
    public void getAtt(List<AttentionBean> list) {
        smartRefreshLayout.finishLoadMore(10);
        smartRefreshLayout.finishRefresh();
        if (current == 1) {
            attBeanList.clear();
            listView.removeHeaderView(headerView);
        }
        if (list != null && list.size() > 0) {
            if (current == 1 && !isMyAttOnly) {
                listView.addHeaderView(headerView);
            }
            attBeanList.addAll(list);
            if (list.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
            adapter.notifyDataSetChanged();
        } else {
            if (current == 1 && !isMyAttOnly) {
                searchMedia("");
            }
        }
        if (isMyAttOnly && (attBeanList == null || attBeanList.size() <= 0)) {
            if (attBeanList != null && attBeanList.size() > 0) {
                listView.setVisibility(View.VISIBLE);
                tvNo.setVisibility(View.GONE);
            } else {
                listView.setVisibility(View.GONE);
                tvNo.setVisibility(View.VISIBLE);
            }
            adapter.notifyDataSetChanged();
        }
    }

    @Override
    public void setMedia(List<SearchHaikeHaoBean> list) {
        listView.removeHeaderView(headerView);
        attBeanList.clear();
        attBeanList.addAll(list);
        adapter.setSearchText(searchText);
        adapter.notifyDataSetChanged();
        smartRefreshLayout.setEnableLoadMore(false);
    }


    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        current++;
        searchAtt();
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        current = 1;
        searchAtt();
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
                    searchAtt();
                    break;
            }
        }
    }
}
