package com.lcworld.haiwainet.ui.main.activity;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.ReportDialog;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.framework.widget.SearchBar;
import com.lcworld.haiwainet.framework.widget.edit.bean.TagTopic;
import com.lcworld.haiwainet.framework.widget.share.MoreShareDialog;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.main.model.HuatiModel;
import com.lcworld.haiwainet.ui.main.modelimpl.HuatiImpl;
import com.lcworld.haiwainet.ui.main.presenter.HuatiPresenter;
import com.lcworld.haiwainet.ui.main.view.HuatiView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.GlideBlurformation;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import java.util.ArrayList;
import java.util.List;


/**
 * Created by zhao
 */

@Route(path = ConstantUtils.ACTIVITY_HUATI_DETAIL)
public class HuatiDetaisActivity extends BaseActivity<HuatiModel, HuatiView, HuatiPresenter> implements HuatiView {
    private RecyclerView lvContent;
    private SearchBar searchBar;
    private NewsInfoAdapter adapter;
    private List<BaseSearchBean> mList;
    private ReportDialog reportDialog;
    private String memberId;
    private int pos;
    private int currentPage = 1;
    private String topicId;
    private String vagueContent;
    private CustomSmartRefreshLayout smartRefreshLayout;
    private ImageView ivPublish;
    private String title;
    private static final int HUATIDETAILS = 1001;
    private HuatiBean huatiBean;
    private String newsImg;

    private String contentType = Constants.TYPE_FREASH + "," + Constants.TYPE_SMALL_VIDEO;
    private RoundAngleImageView mIvHuatiIcon;
    private ImageView mImgTopicBg;
    private TextView mTvTitle;
    private TextView mTvDiscuss;
    private MoreShareDialog moreShareDialog;
    private ContentServiceBusiness business;

    private static final int PERMISSION_REQUEST_CODE = 1001;
    private static final int ALL_PERMISSION_REQUEST_CODE = 1002;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_huati_details);
    }

    @Override
    public void initView() {

        smartRefreshLayout = findViewById(R.id.srl_content);
        lvContent = findViewById(R.id.lv_content);
        ivPublish = findViewById(R.id.iv_publish);
        searchBar = findViewById(R.id.search_bar);

        mIvHuatiIcon = (RoundAngleImageView) findViewById(R.id.iv_huati_icon);
        mImgTopicBg = (ImageView) findViewById(R.id.img_topic_bg);
        mTvTitle = (TextView) findViewById(R.id.tv_title_topic);
        mTvDiscuss = (TextView) findViewById(R.id.tv_discuss);
        business = new ContentServiceBusiness(this, this);
        searchBar.setMoreBg();
        searchBar.setSerchListener(new SearchBar.SerchListener() {
            @Override
            public void afterTextChange() {

            }

            @Override
            public void search() {
                vagueContent = searchBar.etSearch.getText() + "";
                currentPage = 1;
                getdata();
            }

            @Override
            public void cancle() {
                finish();
            }

            @Override
            public void share() {
                if (passTopic) {
                    showMoreDialog();
                }
            }
        });

        smartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            @Override
            public void onLoadMore(RefreshLayout refreshLayout) {
                getdata();
            }

            @Override
            public void onRefresh(RefreshLayout refreshLayout) {
                currentPage = 1;
                getdata();
            }
        });
        initadapter();
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            topicId = bundle.getString("topicId");
        }

        ivPublish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() != null) {
                    pushFresh();
                } else {
                    TransitIntent.intentLoginActivity(HuatiDetaisActivity.this, null);
                }
            }
        });
        showMusicControl();
    }

    private void pushFresh() {
        TagTopic tagTopic = new TagTopic(title, topicId);
        TransitIntent.getInstance().intentRefreshResultActivity(HuatiDetaisActivity.this, tagTopic, HUATIDETAILS);
    }

    private void getdata() {
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.countSwitch = true;
        baseSwitch.upSwitch = true;
        baseSwitch.collectSwitch = true;
        baseSwitch.commentSwitch = true;
        baseSwitch.isFollowSwitch = true;
        baseSwitch.replySwitch = true;
        getPresenter().huatiRefresh(currentPage, contentType, topicId, vagueContent, baseSwitch);
    }

    private void initadapter() {

        mList = new ArrayList<>();
        adapter = new NewsInfoAdapter(this, mList, this);
        lvContent.setLayoutManager(new LinearLayoutManager(this));
        lvContent.setAdapter(adapter);

    }

    @Override
    public void dealLogicAfterInits() {
        getPresenter().getHuatiDetail(topicId);
        getdata();
    }

    @Override
    public void setSearchData(List<HuatiBean> list) {

    }

    @Override
    public void setTopicsData(List<BaseSearchBean> list) {
        smartRefreshLayout.finishLoadMore(10);
        smartRefreshLayout.finishRefresh();
        if (currentPage == 1) {
            //如果是第一页则先清空之前集合数据
            mList.clear();
        }
        if (list != null && list.size() >= Constants.PAGE_SIZE) {
            //如果请求的当前页数据满足10条，则允许继续上拉加载
            smartRefreshLayout.setEnableLoadMore(true);
            currentPage++;
        } else {
            //如果请求的当前页数据不满10条，则禁止上拉加载
            smartRefreshLayout.setEnableLoadMore(false);
        }
        boolean hasResult;
        if (list != null && list.size() != 0) {
            mList.addAll(list);
            hasResult = true;
        } else {
            hasResult = false;
        }
//        SensorsUtils.sendSearchRequest(vagueContent, hasResult, false, false, "话题");

        adapter.setSearchText(vagueContent);
        adapter.notifyDataSetChanged();
    }

    private boolean passTopic;

    @Override
    public void setTopicsDetail(HuatiBean bean) {
        passTopic = (bean != null);
        if (bean != null) {
            huatiBean = bean;
            title = bean.getTitle();
            searchBar.etSearch.setHint(title);
//            SensorsUtils.topicDetailsVeiw(bean.getTopicId(), bean.getTitle(), "CT006", Integer.valueOf(bean.getContentCount()));
            mTvTitle.setText("#" + StringUtil.setStrText(bean.getTitle()) + "#");
            mTvDiscuss.setText(StringUtil.setIntText(bean.getContentCount()) + "人讨论");
            if (StringUtil.isNotNull(bean.getCover())) {
                Glide.with(this).load(StringUtil.setStrText(bean.getCover()))
                        .apply(RequestOptions.bitmapTransform(new GlideBlurformation(25, 6))).into(mImgTopicBg);
                GlideUtil.showHkImage(bean.getCover(), mIvHuatiIcon);
            } else {
                Glide.with(this).load(R.mipmap.huati_moren)
                        .apply(RequestOptions.bitmapTransform(new GlideBlurformation(25, 6))).into(mImgTopicBg);
            }

        }

    }

    @Override
    public void stopRefresh() {

    }

    @Override
    public void setHuatiSucc(HuatiBean huatiBean) {

    }


    @Override
    public HuatiModel createModel() {
        return new HuatiImpl();
    }

    @Override
    public HuatiPresenter createPresenter() {
        return new HuatiPresenter();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == HUATIDETAILS && resultCode == Activity.RESULT_OK) {
            Bundle bundle = data.getExtras();
            if (bundle != null) {
                BaseSearchBean baseSearchBean = (BaseSearchBean) bundle.getSerializable("baseSearchBean");
                if (baseSearchBean != null) {
                    mList.add(0, baseSearchBean);
                    adapter.notifyDataSetChanged();
                }
            }
        }
        if (requestCode == ALL_PERMISSION_REQUEST_CODE && resultCode == Activity.RESULT_OK) {
            pushFresh();
        }
    }

    /**
     * 弹出更多
     */
    private void showMoreDialog() {
        if (moreShareDialog == null) {
            moreShareDialog = new MoreShareDialog(this);
        }
        BaseSearchBean baseSearchBean = new BaseSearchBean();
        baseSearchBean.setTitle(huatiBean.getTitle());
        baseSearchBean.setShareUrl(huatiBean.getShareUrl());
        baseSearchBean.setId(huatiBean.getTopicId());
        baseSearchBean.setMediaId(huatiBean.getMediaId());
        baseSearchBean.setPgcId(huatiBean.getPgcId());
        baseSearchBean.setContentType("CT006");
        baseSearchBean.setCreateTime(huatiBean.getCreateTime());
        if (StringUtil.isNotNull(huatiBean.getCover())) {
            List<String> coveList = new ArrayList<>();
            coveList.add(StringUtil.setStrText(huatiBean.getCover()));
            baseSearchBean.setCover(coveList);
        }
        baseSearchBean.setSummary(huatiBean.getTitle());
        moreShareDialog.setShareContent(baseSearchBean, business);
        moreShareDialog.show();

//        SensorsShareBean shareBean = SensorsUtils.getShareBean(StringUtil.setStrText(baseSearchBean.getId()), StringUtil.setStrText(baseSearchBean.getTitle()), "13", baseSearchBean.getChannelTitle(), baseSearchBean.getTags());
//        SensorsUtils.shareClick(shareBean);
    }


    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults); PermissonDialog.releaseInstance();
        if (requestCode == PERMISSION_REQUEST_CODE) {
            boolean isAllGranted = true;

            // 判断是否所有的权限都已经授予了
            for (int grant : grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false;
                    break;
                }
            }

            if (isAllGranted) {
                // 如果所有的权限都授予了
                pushFresh();
            }
        }
    }
}
