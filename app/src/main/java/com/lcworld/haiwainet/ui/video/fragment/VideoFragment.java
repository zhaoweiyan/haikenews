package com.lcworld.haiwainet.ui.video.fragment;

import static android.view.View.GONE;

import static com.lcworld.haiwainet.framework.application.SoftApplication.getPlayService;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.airbnb.lottie.LottieAnimationView;
import com.flyco.tablayout.ImgSlidingTabLayout;
import com.flyco.tablayout.listener.OnTabSelectListener;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.LogUtils;
import com.lcworld.haiwainet.framework.util.SensorsUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.circle.fragment.MyCircleNewsFragment;
import com.lcworld.haiwainet.ui.home.activity.SearchActivity;
import com.lcworld.haiwainet.ui.home.adapter.HomeFragmentStatePagerAdapter;
import com.lcworld.haiwainet.ui.home.adapter.NewsInfoAdapter;
import com.lcworld.haiwainet.ui.home.bean.TemplateTypeBean;
import com.lcworld.haiwainet.ui.home.bean.TopChannelBean;
import com.lcworld.haiwainet.ui.main.audio.OnPlayerStateListener;
import com.lcworld.haiwainet.ui.main.audio.PlayService;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.lcworld.haiwainet.ui.video.bean.ColumnBean;
import com.lcworld.haiwainet.ui.video.model.VideoImpl;
import com.lcworld.haiwainet.ui.video.model.VideoModel;
import com.lcworld.haiwainet.ui.video.presenter.VideoPresenter;
import com.lcworld.haiwainet.ui.video.response.BaseSearchResponse;
import com.lcworld.haiwainet.ui.video.view.VideoView;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import mvp.cn.common.DoClickRefreshMvpView;

public class VideoFragment extends BaseFragment<VideoModel, VideoView, VideoPresenter> implements VideoView {
    private List<TopChannelBean> mList;
    private HomeFragmentStatePagerAdapter mAdapter;
    private RecommendVideoFragment recommendFragment;

    @BindView(R.id.view_bg)
    View viewBg;
    @BindView(R.id.view_top)
    View view_top;
    @BindView(R.id.layout_top)
    ImgSlidingTabLayout tableLayout;
    @BindView(R.id.viewpage)
    ViewPager mViewPage;
    @BindView(R.id.tv_audio)
    TextView tvAudio;
    @BindView(R.id.live_ing)
    LottieAnimationView liveIng;
    private List<ColumnBean> columnBeanList;
    /**
     * 现在播放的音频
     */
    private BaseSearchBean nowVideo;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fragment_video, container, false);
        ButterKnife.bind(this, mView);
        return mView;
    }

    @Override
    public VideoPresenter createPresenter() {
        return new VideoPresenter();
    }

    @Override
    public VideoModel createModel() {
        return new VideoImpl();
    }

    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        AppUtils.setViewHeight(view_top, AppUtils.getStatusBarHeight(mActivity));
    }

    @Override
    public void dealLogicAfterInits() {
        mList = new ArrayList<>();
        //初始化viewpager
        initViewpage();
        initLisner();
        getData();
    }


    private int currentPage;

    public void initViewpage() {
        if (mAdapter == null) {
            mAdapter = new HomeFragmentStatePagerAdapter(getChildFragmentManager(), mList);
        }
        mViewPage.setOffscreenPageLimit(1);
        mViewPage.setAdapter(mAdapter);
        mViewPage.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() {
            @Override
            public void onPageSelected(int position) {
                currentPage = position;
                if (mList != null && mList.size() > 0 && mList.get(currentPage) != null) {
                    TopChannelBean topChannelBean = mList.get(currentPage);
//                    SensorsUtils.channelClick(topChannelBean.getColumnId(), topChannelBean.getName());
                }
            }
        });
        tableLayout.setOnTabSelectListener(new OnTabSelectListener() {
            @Override
            public void onTabSelect(int position) {
                currentPage = position;
            }

            @Override
            public void onTabReselect(int position) {
                refresh();
            }
        });

    }

    @OnClick({R.id.iv_search, R.id.lin_audio})
    public void searchNews(View view) {
        switch (view.getId()) {
            case R.id.iv_search:
                Bundle bundle = new Bundle();
                bundle.putInt(SearchActivity.CURRENTPAGE, 2);
                TransitIntent.SearchActivity(bundle);
                break;
            case R.id.lin_audio:
                getNowVideo(null);
                break;
        }
    }

    public void playAudio(BaseSearchBean baseSearchBean) {
        getNowVideo(baseSearchBean);
    }

    private void getNowVideo(BaseSearchBean baseSearchBean) {

        if (baseSearchBean != null && baseSearchBean.getVideo() != null) {
            /**
             * 列表里的音频
             */
            if (nowVideo == null || !StringUtil.setStrText(nowVideo.getId()).equals(StringUtil.setStrText(baseSearchBean.getId()))) {
                nowVideo = baseSearchBean;
                startPlay(nowVideo);
            } else {
                playNowAudio(nowVideo);
            }
        } else {
            /**
             * 获取现在在挂件上的数据
             */
            if (getPlayService() != null && getPlayService().getNowBaseSearchBean() != null) {
                getPlayService().isNextBaseSearch();
                nowVideo = getPlayService().getNowBaseSearchBean();
            }
            /**
             * 挂件上没数据的时候，用视频列表的第一条数据
             */
            if (nowVideo == null) {
                nowVideo = recommendFragment.getFirstVideo();
            }
            if (nowVideo == null) {
                return;
            }
            playNowAudio(nowVideo);
        }
    }


    private void playNowAudio(BaseSearchBean nowVideo) {
        if (getPlayService() != null && getPlayService().isPlaying()) {
            getPlayService().playPause();
            playPauseState();
        } else {
            startPlay(nowVideo);
        }
    }

    private void startPlay(BaseSearchBean nowVideo) {
        /**
         * 挂件
         */
        if(getPlayService()==null){
            return;
        }
        PlayService.updateAppAudioBean(nowVideo);
        SharedPrefHelper.getInstance(mActivity).saveIsShowPlayControl(true);
        getPlayService().play(nowVideo);
        if (mActivity != null && mActivity.mPlayFragment != null) {
            mActivity.mPlayFragment.setShowPlayControl();
        }
        playResumeState();
        /**
         * 当存储的音频列表不存在或者列表不包含当前的播放内容的时候，需要重新请求相关联的音频并存储
         */
        List<BaseSearchBean> audioList = SharedPrefHelper.getInstance(mActivity).getAudioList();
        if (audioList == null || !audioList.contains(nowVideo)) {
            BaseSwitch baseSwitch = new BaseSwitch();
            baseSwitch.replySwitch = true;
            baseSwitch.commentSwitch = true;
            baseSwitch.collectSwitch = true;
            baseSwitch.upSwitch = true;
            baseSwitch.breakingSwitch = true;
            baseSwitch.isFollowSwitch = true;
            baseSwitch.countSwitch = true;
            getPresenter().getRelateVideo(1, StringUtil.setIntText(nowVideo.getReleaseTimeStamp()), baseSwitch);
        }
    }

    private void initLisner() {
        if (getPlayService() != null) {
            getPlayService().setOnPlayPauseListener(() -> playPauseState());
            getPlayService().setPlayStateListener(new PlayService.PlayStateListener() {
                @Override
                public void playState(boolean play, boolean isCancel) {
                    if (play) {
                        playResumeState();
                    } else {
                        playPauseState();
                    }
                }
            });
        }

        if (recommendFragment != null) {
            recommendFragment.setSupperFragment(this);
        }
        viewBg.setOnClickListener(view -> {
                    getData();
        });
    }

    private void playResumeState() {
        if (tvAudio != null && liveIng != null) {
            tvAudio.setCompoundDrawables(null, null, null, null);
            liveIng.setVisibility(View.VISIBLE);
            liveIng.playAnimation();
        }
    }

    private void playPauseState() {
        if (mActivity != null && tvAudio != null && liveIng != null) {
            Drawable drawableRight = mActivity.getResources().getDrawable(R.mipmap.remind_news);
            drawableRight.setBounds(0, 0, drawableRight.getMinimumWidth(), drawableRight.getMinimumHeight());
            tvAudio.setCompoundDrawables(null, null, drawableRight, null);
            liveIng.setVisibility(GONE);
            liveIng.pauseAnimation();
        }
    }

    private void getData() {
        SharedPrefHelper.getInstance(mActivity).setAudioList(null);
        if (!nbtstat()) {
            viewBg.setVisibility(View.VISIBLE);
        } else {
            viewBg.setVisibility(GONE);
            getPresenter().columnVideo();
        }
    }

    @Override
    public void setData(List<ColumnBean> list) {
        addData(list);
    }

    @Override
    public void setRelateVideo(BaseSearchResponse baseSearchResponse) {
        if (baseSearchResponse.getData() != null) {
            List<BaseSearchBean> mBaseSearchBeanList = baseSearchResponse.getData();
            if (mBaseSearchBeanList != null && mBaseSearchBeanList.size() > 0) {
                mBaseSearchBeanList.add(0, nowVideo);
                SharedPrefHelper.getInstance(mActivity).setAudio(nowVideo, mBaseSearchBeanList);
            }
        }
    }

    /**
     * 添加数据
     */
    public void addData(List<ColumnBean> list) {
        mList.clear();
        for (int i = 0; i < list.size(); i++) {
            addColumn(list.get(i), i);
        }
        mAdapter.notifyDataSetChanged();
        if (tableLayout != null) {
            tableLayout.setImgIndicator(R.mipmap.indicator);
        }
        tableLayout.setViewPager(mViewPage);

        this.columnBeanList = list;
        jumpToLiuxueMuke(columnBeanList);
    }


    @Override
    public void onResume() {
        super.onResume();
        jumpToLiuxueMuke(columnBeanList);
    }

    private void jumpToLiuxueMuke(List<ColumnBean> list) {
        if (list == null || list.size() < 0) {
            return;
        }
        /**
         * 跳转
         */
        Bundle bundle = getArguments();
        if (bundle != null && bundle.getString("jumpType") != null) {
            String jumpType = bundle.getString("jumpType");
            for (int i = 0; i < list.size(); i++) {
                ColumnBean columnBean = list.get(i);
                TemplateTypeBean templateTypeBean = columnBean.getTemplateTypeBean();
                if (templateTypeBean != null && templateTypeBean.getTemplateType() != null) {
                    if (StringUtil.setStrText(templateTypeBean.getTemplateType()).equals(jumpType)) {
                        mViewPage.setCurrentItem(i);
                        break;
                    }
                }

            }
        }

    }

    /**
     * templateType={"rootType":"rootList","templateType":"friendsCircle","id":"","isH5":"","url":"","icon":"","title":"","summary":"","color":""}
     *
     * @param bean
     * @param position
     */
    public void addColumn(ColumnBean bean, int position) {
        TopChannelBean topChannelBean = new TopChannelBean();
        topChannelBean.setColumnId(bean.getColumnCode());
        topChannelBean.setName(bean.getColumnName());
        topChannelBean.setColumnBean(bean);
        Bundle bundle = new Bundle();
        bundle.putString(Constants.KEY_COLUMNID, StringUtil.setStrText(bean.getColumnCode()));
        bundle.putString(Constants.KEY_COLUMNNAME, StringUtil.setStrText(bean.getColumnName()));
        TemplateTypeBean templateTypeBean = bean.getTemplateTypeBean();
        if (templateTypeBean != null) {
            switch (StringUtil.setStrText(templateTypeBean.getTemplateType())) {
                /**
                 * 推荐
                 */
                case Constants.JUMP_VIDEO_RECOMMEND:
                    if (recommendFragment == null) {
                        recommendFragment = new RecommendVideoFragment();
                    }
                    recommendFragment.setSupperFragment(this);
                    topChannelBean.setFragment(recommendFragment);
                    break;
                /**
                 * 小视频
                 */
                case Constants.JUMP_SMALL_VIDEO:
                    SmallVideoFragment smallVideoFragment = new SmallVideoFragment();
                    topChannelBean.setFragment(smallVideoFragment);
                    break;
                /**
                 * 9.0开始直播画中画
                 */
                case Constants.JUMP_LIVE_VIDEO:
                    LiveFragment liveFragment = new LiveFragment();
                    topChannelBean.setFragment(liveFragment);
                    break;
                /**
                 * 海友圈
                 */
                case Constants.JUMP_HAI_CIRCLE:
                    MyCircleNewsFragment haiCircleFragment = new MyCircleNewsFragment();
                    topChannelBean.setFragment(haiCircleFragment);
                    break;
//                /**
//                 * 专题
//                 */
//                case "special":
//                    LiveFragment liveFragment1 = new LiveFragment();
//                    topChannelBean.setFragment(liveFragment1);
//                    break;
                default:
                    OtherVideoFragment otherFragment = new OtherVideoFragment();
                    otherFragment.setArguments(bundle);
                    topChannelBean.setFragment(otherFragment);
                    break;
            }
        }
        mList.add(topChannelBean);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.LOGIN_SUCC_ || event.getCode() == MessageEvent.LOGIN_LOGOUT) {
                getData();
            }
        }
    }


    @Override
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    public void refresh() {
        if (mList != null && mList.size() > 0) {
            Fragment fragment = mList.get(currentPage).getFragment();
            if (fragment.isAdded()) {
                ((DoClickRefreshMvpView) fragment).doClickRefresh();
            }
        }
    }

}
