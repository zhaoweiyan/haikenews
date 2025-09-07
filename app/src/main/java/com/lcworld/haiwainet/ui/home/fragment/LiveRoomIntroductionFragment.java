package com.lcworld.haiwainet.ui.home.fragment;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.ui.home.activity.LiveRoomActivity;
import com.lcworld.haiwainet.ui.home.model.LiveCommentModel;
import com.lcworld.haiwainet.ui.home.presenter.LiveCommentPresenter;
import com.lcworld.haiwainet.ui.home.view.LiveCommentView;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl;
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter;
import com.lcworld.haiwainet.ui.main.view.TestView;

import butterknife.BindView;

/**
 * Author      : <Dr_dong>
 * Date        : 2018/12/17
 * Description :
 */
public class LiveRoomIntroductionFragment extends BaseFragment<TestModel, TestView, TestPresenter> implements TestView {

    @BindView(R.id.tv_intro)
    TextView tvIntro;
    /**
     * 起始页
     */
    private Context mContext;
    private LiveRoomActivity mActivity;

    public static LiveRoomIntroductionFragment newInstance(LiveRoomActivity activity) {
        LiveRoomIntroductionFragment fragment = new LiveRoomIntroductionFragment();
        fragment.mContext = activity;
        fragment.mActivity = activity;
        return fragment;
    }

    public void setSummary(String summary) {
        if (!TextUtils.isEmpty(summary)) {
            tvIntro.setText(summary);
        } else {
            tvIntro.setText("暂无简介");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        return inflater.inflate(R.layout.fragment_live_room_introduction, null);
    }

    @Override
    public void initView(View view) {

    }

    @Override
    public void dealLogicAfterInits() {

    }

    @Override
    public TestPresenter createPresenter() {
        return new TestPresenter();
    }

    @Override
    public TestModel createModel() {
        return new TestImpl();
    }
}
