package com.lcworld.haiwainet.ui.home.activity;

import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.tablayout.ImgSlidingTabLayout;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.adapter.SearchStatePagerAdapter;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.widget.NoScrollViewPager;
import com.lcworld.haiwainet.ui.haike.view.SoftKeyboardStateHelper;
import com.lcworld.haiwainet.ui.home.fragment.SearchArticleFragment;
import com.lcworld.haiwainet.ui.home.fragment.SearchFreshFragment;
import com.lcworld.haiwainet.ui.home.fragment.SearchMembersFragment;
import com.lcworld.haiwainet.ui.home.fragment.SearchNewsFragment;
import com.lcworld.haiwainet.ui.home.fragment.SearchTopicFragment;
import com.lcworld.haiwainet.ui.home.fragment.SearchVideoFragment;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;

/**
 * 搜索
 */
@Route(path = ConstantUtils.ACTIVITY_SEARCH_SEARCHACTIVITY)
public class SearchActivity extends BaseActivity<TestModel, TestView, TestPresenter> implements TestView, View.OnClickListener, TextWatcher, OnTabSelectListener, TextView.OnEditorActionListener {
    public static final String CURRENTPAGE = "tabNowCurrentPage";
    @BindView(R.id.rel_search)
    RelativeLayout relSearch;
    @BindView(R.id.ll_searchtop)
    LinearLayout llsearchtop;
    @BindView(R.id.ll_back)
    LinearLayout llBack;
    @BindView(R.id.ll_keywords)
    LinearLayout llkeywords;
    @BindView(R.id.et_search)
    EditText etSearch;
    @BindView(R.id.ll_search)
    LinearLayout llSearch;
    @BindView(R.id.tv_search)
    TextView tvSearch;
    @BindView(R.id.iv_delete)
    ImageView iv_delete;
    @BindView(R.id.layout_top)
    ImgSlidingTabLayout tabLayout;
    @BindView(R.id.viewpage)
    NoScrollViewPager viewpage;
    @BindView(R.id.iv_search)
    ImageView ivSearch;


    private int currentPage;
    public String text;
    private String[] titles;
    private List<Fragment> fragments;
    private SearchStatePagerAdapter mAdapter;

    private SearchNewsFragment newsFragment;  //综合搜索
    private SearchNewsFragment articleFragment;  //资讯搜索
    private SearchNewsFragment videoFragment;  //视频搜索
    private SearchNewsFragment freshFragment;  //新鲜事搜索

    private SearchMembersFragment membersFragment;  //用户搜索
    private SearchTopicFragment topicFragment;  //话题搜索
    public static final String SEARCH_CONTENT = "searchContent";
    public static final String TABLE_NUM = "tableNum";
    private int fromPage = -1;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_home_search);
    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }

    @Override
    public void initView() {
        initPre();
        initData();
    }

    private void initPre() {
        Bundle bundle = getIntent().getExtras();
        if (bundle != null) {
            fromPage = bundle.getInt(CURRENTPAGE, -1);
        }
    }

    @Override
    public void dealLogicAfterInits() {
        etSearchLisnter();
        initTitleData();
    }


    private void initData() {
        etSearch.requestFocus();
        iv_delete.setVisibility(View.GONE);
        tabLayout.setMarginTop(4);
        viewpage.setNoScroll(false);
        showMusicControl();
        if (tabLayout != null) {
            tabLayout.setImgIndicator(R.mipmap.indicator);
        }
    }


    private void etSearchLisnter() {
        llBack.setOnClickListener(this);
        tvSearch.setOnClickListener(this);
        iv_delete.setOnClickListener(this);
        ivSearch.setOnClickListener(this);
        etSearch.addTextChangedListener(this);
        tabLayout.setOnTabSelectListener(this);
        etSearch.setOnEditorActionListener(this);

        SoftKeyboardStateHelper softKeyboardStateHelper = new SoftKeyboardStateHelper(relSearch);
        softKeyboardStateHelper.addSoftKeyboardStateListener(new SoftKeyboardStateHelper.SoftKeyboardStateListener() {
            @Override
            public void onSoftKeyboardOpened(int keyboardHeightInPx) {
                etSearch.setCursorVisible(true);
            }

            @Override
            public void onSoftKeyboardClosed() {
                etSearch.setCursorVisible(false);
            }
        });
    }

    private void initTitleData() {
        titles = new String[6];
        fragments = new ArrayList<>();

        titles[0] = getResources().getString(R.string.composite);
        newsFragment = SearchNewsFragment.getInstance(0);
        fragments.add(newsFragment);

        titles[1] = getResources().getString(R.string.something_article);
        articleFragment = SearchNewsFragment.getInstance(1);
        fragments.add(articleFragment);

        titles[2] = getResources().getString(R.string.video);
        videoFragment = SearchNewsFragment.getInstance(2);
        fragments.add(videoFragment);

        titles[3] = getResources().getString(R.string.something_new);
        freshFragment = SearchNewsFragment.getInstance(3);
        fragments.add(freshFragment);

        titles[4] = "用户";
        membersFragment = new SearchMembersFragment();
        fragments.add(membersFragment);
        titles[5] = "话题";
        Bundle bundle3 = new Bundle();
        topicFragment = SearchTopicFragment.getInstance(bundle3);
        fragments.add(topicFragment);
        initViewpage();

    }

    /**
     * 设置输入搜索内容
     */
    public void setSearchContent(String content, boolean isHistory, boolean isRecommend) {
        etSearch.setText(content);
        etSearch.setCursorVisible(false);
        search(isHistory, isRecommend);
    }

    public void initViewpage() {
        mAdapter = new SearchStatePagerAdapter(this, fragments, getSupportFragmentManager());
        viewpage.setAdapter(mAdapter);
        tabLayout.setViewPager(viewpage);
        newsFragment.setViewPager(viewpage);
        viewpage.setOnPageChangeListener(new ViewPager.OnPageChangeListener() {
            @Override
            public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

            }

            @Override
            public void onPageSelected(int position) {
                currentPage = position;
                search(false, false);
            }

            @Override
            public void onPageScrollStateChanged(int state) {

            }
        });
        mAdapter.refreshData(fragments);
    }

    /**
     * 搜索
     */
    public void search(boolean isHistory, boolean isRecommend) {
        if (fromPage != -1 && fromPage != currentPage) {
            viewpage.setCurrentItem(fromPage);
            fromPage = -1;
            return;
        }
        text = etSearch.getText().toString().trim();
        llkeywords.setVisibility(View.VISIBLE);
        if (currentPage == 0) {
            if (newsFragment != null) {
                newsFragment.searchContent(text, isHistory, isRecommend);
            }
        } else if (currentPage == 1) {
            if (articleFragment != null) {
                articleFragment.searchContent(text, isHistory, isRecommend);
            }
        } else if (currentPage == 2) {
            if (videoFragment != null) {
                videoFragment.searchContent(text, isHistory, isRecommend);
            }
        } else if (currentPage == 3) {
            if (freshFragment != null) {
                freshFragment.searchContent(text, isHistory, isRecommend);
            }
        } else if (currentPage == 4) {
            if (membersFragment != null) {
                membersFragment.searchContent(text, isHistory, isRecommend);
            }
        } else if (currentPage == 5) {
            if (topicFragment != null) {
                topicFragment.searchContent(text, isHistory, isRecommend);
            }
        }
    }

    /**
     * 清除
     */
    private void clear() {
        llkeywords.setVisibility(View.GONE);
        if (currentPage == 0) {
            if (newsFragment != null) {
                newsFragment.clearContent();
            }
        } else if (currentPage == 1) {
            if (articleFragment != null) {
                articleFragment.clearContent();
            }
        } else if (currentPage == 2) {
            if (videoFragment != null) {
                videoFragment.clearContent();
            }
        } else if (currentPage == 3) {
            if (freshFragment != null) {
                freshFragment.clearContent();
            }
        } else if (currentPage == 4) {
            if (membersFragment != null) {
                membersFragment.clearContent();
            }
        } else if (currentPage == 5) {
            if (topicFragment != null) {
                topicFragment.clearContent();
            }
        }
    }


    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_search:
                search(false, false);
                break;
            case R.id.tv_search://20190103  换成了取消按钮
                if (TextUtils.isEmpty(etSearch.getText().toString())) {
                    finish();
                } else {
                    etSearch.setText("");
                    etSearch.setCursorVisible(true);
                    clear();
                }
                break;
            case R.id.iv_delete:
                etSearch.setText("");
                etSearch.setCursorVisible(true);
                clear();
                break;
            case R.id.ll_back:
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                imm.hideSoftInputFromWindow(etSearch.getWindowToken(), 0);
                finish();
                break;
        }
    }


    /**
     * 退出应用
     */
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            //如果当前全屏模式需要先退出全屏并拦截返回
            if (Constants.isfullscreen) {
                if (this.getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE) {
                    setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                    return true;
                }
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == Configuration.ORIENTATION_PORTRAIT) {
            llsearchtop.setVisibility(View.VISIBLE);
            llkeywords.setVisibility(View.VISIBLE);
            viewpage.setNoScroll(false);
            AppUtils.showBottomUIMenu(SearchActivity.this);
        } else {
            getWindow().addFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN); //显示状态栏
            llsearchtop.setVisibility(View.GONE);
            llkeywords.setVisibility(View.GONE);
            viewpage.setNoScroll(true);
            AppUtils.hideBottomUIMenu(SearchActivity.this);
        }
    }

    @Override
    public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        if (TextUtils.isEmpty(s)) {
            clear();
        }
    }

    @Override
    public void afterTextChanged(Editable s) {
        if (s.length() > 0) {
            iv_delete.setVisibility(View.VISIBLE);
        } else {
            iv_delete.setVisibility(View.GONE);
        }
    }

    @Override
    public void onTabSelect(int position) {
        currentPage = position;
    }

    @Override
    public void onTabReselect(int position) {

    }

    @Override
    public boolean onEditorAction(TextView textView, int actionId, KeyEvent keyEvent) {
        if (actionId == EditorInfo.IME_ACTION_SEARCH) {
            if (AppUtils.isFastClickNoToast()) {
                search(false, false);
            }
        }
        return false;
    }
}
