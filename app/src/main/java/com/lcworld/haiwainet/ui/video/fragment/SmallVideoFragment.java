package com.lcworld.haiwainet.ui.video.fragment;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

import com.aliyun.svideo.common.utils.PermissionUtils;
import com.aliyun.svideo.common.utils.PermissonDialog;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.fragment.OtherFragment;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.adapter.IAdapterListener;
import com.lcworld.haiwainet.ui.video.adapter.SmallVideoAdapter;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSwitch;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import butterknife.ButterKnife;

public class SmallVideoFragment extends OtherFragment implements View.OnClickListener, OnRefreshLoadMoreListener {
    private SmallVideoAdapter adapter;
    private int pageNum = 1;
    private List<BaseSearchBean> lists = new ArrayList<>();
    private String mediaId;
    private BaseSearchBean baseSearchBean;
    private BaseSearchBean baseSearch;
    private String mediaType;
    private static final int PERMISSION_REQUEST_CODE = 1001;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        mView = inflater.inflate(R.layout.fra_small_video, container, false);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        return mView;
    }

    @Override
    public void initView(View view) {
        ButterKnife.bind(this, mView);
        Bundle arguments = getArguments();
        if (arguments != null) {
            channelId = arguments.getString(Constants.KEY_COLUMNID);
            mediaId = arguments.getString("mediaId");
            mediaType = arguments.getString("mediaType");
            baseSearchBean = (BaseSearchBean) arguments.getSerializable("baseSearchBean");
        }

        smartRefreshLayout = mView.findViewById(R.id.smart_refresh_layout);
        lvNews = mView.findViewById(R.id.recycler);
        smartRefreshLayout.setEnableLoadMore(true);
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);

        StaggeredGridLayoutManager manager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
        manager.setGapStrategy(StaggeredGridLayoutManager.GAP_HANDLING_NONE);
        lvNews.setItemAnimator(null);
        lvNews.setLayoutManager(manager);

        adapter = new SmallVideoAdapter(mActivity, lists);
        lvNews.setAdapter(adapter);
        initlisenter();


    }

    private void initlisenter() {
        /**
         * 勇哥-----@王宇鹏 @赵利冲 自己发布的内容，待审核+审核未通过状态的暂时设置成不可点击，这样有问题吗
         */
        adapter.setOnItemClick(new IAdapterListener() {
            @Override
            public void onClick(Object o, int position) {
                if (o instanceof BaseSearchBean) {
                    BaseSearchBean baseSearchBean = (BaseSearchBean) o;
                    if (baseSearchBean != null) {
                        if (StringUtil.setStrText(baseSearchBean.getAuditStatus()).equals(Constants.AuditStatus_EDIT)) {
                            checkPermission(baseSearchBean);
                        } else  {
                            String auditStatus = StringUtil.setStrText(baseSearchBean.getAuditStatus());
                            String isMod =baseSearchBean.getIsMod()==null?"0":baseSearchBean.getIsMod();
                            if (StringUtil.isNotNull(auditStatus) && auditStatus.equals(Constants.AuditStatus_NOPASS)&&"0".equals(isMod)) {
                                ToastUtil.showShort("该内容未审核通过，不支持浏览");
                                return;
                            }else if(StringUtil.isNotNull(auditStatus) && auditStatus.equals(Constants.AuditStatus_WAIT)&&"0".equals(isMod)){
                                ToastUtil.showShort("该内容待审核，不支持浏览");
                                return;
                            }
                            Bundle bundle = new Bundle();
                            bundle.putString("mid", baseSearchBean.getId());
                            bundle.putString("mediaId", baseSearchBean.getMediaId());
                            bundle.putString("pgcId", baseSearchBean.getPgcId());
                            bundle.putString("mediaType", baseSearchBean.getMediaType());
                            TransitIntent.getInstance().intentSmallVideoActivity(bundle);
//                            SensorContentClickEvent.getInstance().smallVideoEvent(baseSearchBean, position, "50");
                        }
                    }

                }
            }
        });

    }

    /**
     * 检查权限
     */
    private void checkPermission(BaseSearchBean baseSearch) {
        if(PermissionUtils.checkPermissionStorage(getActivity(),PERMISSION_REQUEST_CODE)){
            TransitIntent.getInstance().intentVideoEdit(getActivity(),baseSearch);
        }
    }
    @Override
    public void onClick(View v) {
    }

    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        pageNum++;
        getSmallData();

    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {
        pageNum = 1;
        getSmallData();
    }

    private void getSmallData() {
        contentType = Constants.TYPE_SMALL_VIDEO;
//        if (userInfo != null) {
//            if (userInfo.getMediaId().equals(mediaId)) {
//                getPresenter().getMySmallVideo(pageNum, contentType);
//                return;
//            }
//        }
        BaseSwitch baseSwitch = new BaseSwitch();
        baseSwitch.setAllTrue();
        baseSwitch.filterBlackSwitch = true;
        if (StringUtil.isNotNull(mediaId)) {
            getPresenter().queryOtherNews(mediaId, mediaType, pageNum, contentType, channelId, baseSwitch);
        } else {
            getPresenter().queryOtherNews(pageNum, contentType, channelId,baseSwitch);
        }
    }

    @Override
    public void dealLogicAfterInits() {
        smartRefreshLayout.autoRefresh();
    }

    @Override
    public void setData(List<BaseSearchBean> data) {
        if (pageNum == 1) {
            lists.clear();
        }
        if (data != null && data.size() > 0) {
            if (data.size() < 10) {
                smartRefreshLayout.setEnableLoadMore(false);
            } else {
                smartRefreshLayout.setEnableLoadMore(true);
            }
            lists.addAll(data);
        }

        if (baseSearchBean != null && StringUtil.isNotNull(baseSearchBean.getId())) {
            lists.add(0, baseSearchBean);
            baseSearchBean = null;
        }

        adapter.notifyDataSetChanged();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            if (event.getCode() == MessageEvent.DELETE_SUCC) {
                String videoId = event.getParam1();
                if (lists != null && lists.size() > 0) {
                    Iterator<BaseSearchBean> iterator = lists.iterator();
                    while (iterator.hasNext()) {
                        if (videoId.equals(StringUtil.setIntText(iterator.next().getId()))) {
                            iterator.remove();
                        }
                    }
                    adapter.notifyDataSetChanged();
                }

            }
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }
//Fragment 没有回调这个方法 只能在activity回调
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
                TransitIntent.getInstance().intentVideoEdit(getActivity(),baseSearch);
            }
        }
    }

}
