package com.lcworld.haiwainet.ui.home.fragment;

import android.app.Activity;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.spfs.SearchHistoryData;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.NoScrollViewPager;
import com.lcworld.haiwainet.framework.widget.ShowListView;
import com.lcworld.haiwainet.framework.widget.dialog.ContentDialog;
import com.lcworld.haiwainet.framework.widget.dialog.SearchTypePopup;
import com.lcworld.haiwainet.ui.home.activity.SearchActivity;
import com.lcworld.haiwainet.ui.home.adapter.SearchHistorylAdapter;
import com.lcworld.haiwainet.ui.home.adapter.SearchWordAdapter;
import com.lcworld.haiwainet.ui.home.bean.SearchWordBean;
import com.lcworld.haiwainet.ui.home.model.SearchBaseModel;
import com.lcworld.haiwainet.ui.home.presenter.SearchBasePresenter;
import com.lcworld.haiwainet.ui.home.view.SearchBaseView;
import com.lcworld.haiwainet.ui.home.view.taglayout.FlowLayout;
import com.lcworld.haiwainet.ui.home.view.taglayout.TagAdapter;
import com.lcworld.haiwainet.ui.home.view.taglayout.TagFlowLayout;
import com.lcworld.haiwainet.ui.main.view.EllipsizeText;

import java.util.ArrayList;
import java.util.List;

import static com.lcworld.haiwainet.ui.home.view.taglayout.TagFlowLayout.OnClickListener;
import static com.lcworld.haiwainet.ui.home.view.taglayout.TagFlowLayout.OnTagClickListener;


/**
 * Created by zhao
 */

public abstract class SearchBaseFragment<M extends SearchBaseModel, V extends SearchBaseView, P extends SearchBasePresenter<M, V>> extends BaseFragment<M, V, P> implements SearchBaseView {
    private ShowListView lvHistory;
    private TagFlowLayout tagFlow;
    private LinearLayout llHistory;
    private ShowListView lvWord;
    private LinearLayout llWord;
    private ScrollView scrollView;
    private List<SearchWordBean> listHistory;
    private SearchHistorylAdapter hAdapter;
    private List<SearchWordBean> listWord;
    private SearchWordAdapter wAdapter;
    private SearchTypePopup searchTypePop;
    protected SearchActivity activity;

    private boolean isVisible;
    private boolean showProgressDialog = true;
    private int deletepositon = -1;

    private Boolean isHistory = false;
    private Boolean isRecommend = false;
    private View viewSpace;


    @Override
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof SearchActivity) {
            this.activity = (SearchActivity) activity;
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = onCreateView(inflater, container);
        return mView;
    }

    @Override
    public void initView(View view) {
        lvHistory = mView.findViewById(R.id.lv_history);
        tagFlow = mView.findViewById(R.id.tag_flow);
        TextView tv_clear = mView.findViewById(R.id.tv_clear);
        llHistory = mView.findViewById(R.id.ll_history);
        viewSpace = mView.findViewById(R.id.view_space);
        lvWord = mView.findViewById(R.id.lv_word);
        llWord = mView.findViewById(R.id.ll_word);
        TextView tv_history = mView.findViewById(R.id.tv_history);
        StringUtil.setTypeFaceBold(tv_history, getActivity());
        TextView tv_word = mView.findViewById(R.id.tv_word);
        StringUtil.setTypeFaceBold(tv_word, getActivity());
        scrollView = mView.findViewById(R.id.scrollView);
        tv_clear.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                SearchHistoryData.setClearHistoryWord();
                llHistory.setVisibility(View.GONE);
                listHistory.clear();
                hAdapter.notifyDataSetChanged();
                ScreenUtil.setViewWidthHeight(activity, viewSpace, 0, 10);
            }
        });
        initAdapter();
    }

    private void initAdapter() {
        listHistory = new ArrayList<>();
        hAdapter = new SearchHistorylAdapter(mActivity);
        lvHistory.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (activity != null) {
                    final SearchWordBean bean = (SearchWordBean) parent.getAdapter().getItem(position);
                    showProgressDialog = true;
                    isHistory = true;
                    isRecommend = false;
                    activity.setSearchContent(listHistory.get(position).getWord(), isHistory, isRecommend);
                }
            }
        });
        lvHistory.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                deletepositon = position;
                final SearchWordBean bean = (SearchWordBean) parent.getAdapter().getItem(position);
                new ContentDialog(mActivity, getResources().getString(R.string.deletecontent), new ContentDialog.MyCallBack() {
                    @Override
                    public void onCommit() {
                        listHistory.remove(deletepositon);
                        SearchHistoryData.setHistoryWord(listHistory);
                        hAdapter.notifyDataSetChanged();
                    }
                }).show();
                return true;
            }
        });

        listWord = new ArrayList<>();
        wAdapter = new SearchWordAdapter(mActivity);
        wAdapter.setItemList(listWord);
        lvWord.setAdapter(wAdapter);
        lvWord.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (activity != null) {
                    showProgressDialog = true;
                    isHistory = false;
                    isRecommend = true;
                    activity.setSearchContent(listWord.get(position).getWord(), isHistory, isRecommend);
                }
            }
        });
    }

    /**
     * 初始化关键词
     */
    public void initWord(List<SearchWordBean> wordList) {
        tagFlow.setOnTagClickListener(new OnTagClickListener() {
            @Override
            public boolean onTagClick(View view, int position, com.lcworld.haiwainet.ui.home.view.taglayout.FlowLayout parent) {
                if (activity != null) {
                    showProgressDialog = true;
                    isHistory = true;
                    isRecommend = false;
                    activity.setSearchContent(wordList.get(position).getWord(), isHistory, isRecommend);
                }
                return false;
            }
        });
        tagFlow.setAdapter(new TagAdapter<SearchWordBean>(wordList) {
            @Override
            public View getView(FlowLayout parent, int position, SearchWordBean searchWordBean) {
                EllipsizeText tv = (EllipsizeText) LayoutInflater.from(getActivity()).inflate(R.layout.item_news_keyword,
                        tagFlow, false);
                tv.setTextColor(Color.parseColor("#19191B"));
                tv.setTextSize(14);
                tv.setText(searchWordBean.getWord());
                tv.setMaxLines(1);
                tv.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
                return tv;
            }
        });
    }

    @Override
    public void dealLogicAfterInits() {
        getHotWordData();
    }


    public void getHotWordData() {
        getPresenter().searchHotWordData();
    }

    protected String searchHistory(String searchText) {
        if (hAdapter == null) {
            return "";
        }
        if (!TextUtils.isEmpty(searchText)) {
            SearchWordBean shb = new SearchWordBean();
            shb.setWord(searchText);
            shb.setId("");
            if (listHistory != null && listHistory.size() > 0) {
                for (int i = 0; i < listHistory.size(); i++) {
                    if (listHistory.get(i).getWord().equals(searchText)) {
                        shb.setId(listHistory.get(i).getId());
                        listHistory.remove(i);
                        i--;
                    }
                }
                listHistory.add(0, shb);
//                if (listHistory.size() > 5) {
//                    listHistory.remove(5);
//                }
            } else {
                if (listHistory == null) {
                    listHistory = new ArrayList<>();
                }
                listHistory.add(0, shb);
            }
            llHistory.setVisibility(View.VISIBLE);
            ScreenUtil.setViewWidthHeight(activity, viewSpace, 0, 24);
            SearchHistoryData.setHistoryWord(listHistory);
            initWord(listHistory);
            hAdapter.notifyDataSetChanged();
            return shb.getId();
        } else {
            return "";
        }
    }

    @Override
    public void setHotWordData(List<SearchWordBean> historyList, List<SearchWordBean> wordList) {
        listHistory.clear();
        listHistory.addAll(historyList);
        initWord(historyList);
        hAdapter.notifyDataSetChanged();
        if (listHistory.size() == 0) {
            llHistory.setVisibility(View.GONE);
            ScreenUtil.setViewWidthHeight(activity, viewSpace, 0, 10);
        } else {
            llHistory.setVisibility(View.VISIBLE);
            ScreenUtil.setViewWidthHeight(activity, viewSpace, 0, 24);
        }
        listWord.clear();
        listWord.addAll(wordList);
        wAdapter.notifyDataSetChanged();
        if (listWord.size() == 0) {
            llWord.setVisibility(View.GONE);
        } else {
            llWord.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void stopRefresh() {

    }

    protected void scrollViewIsVisibile(int visible) {
        if (scrollView != null){
            scrollView.setVisibility(visible);
        }
    }

}
