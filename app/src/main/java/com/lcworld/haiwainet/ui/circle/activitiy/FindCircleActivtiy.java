package com.lcworld.haiwainet.ui.circle.activitiy;

import android.content.Intent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.TextView;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.event.LikeCircleEvent;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.adapter.CircleTableAdapter;
import com.lcworld.haiwainet.ui.circle.adapter.FindCircleAdapter;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.circle.model.FindCircleImpl;
import com.lcworld.haiwainet.ui.circle.model.FindCircleModel;
import com.lcworld.haiwainet.ui.circle.presenter.FindCirclePresenter;
import com.lcworld.haiwainet.ui.circle.view.FindCircleView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.Constant;
import com.lcworld.haiwainet.ui.utils.ConstantUtils;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.inteface.ICircleLisnter;
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshLoadMoreListener;

import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 发现（查询）圈子的接口地址   http://doc.haiwainet.com.cn/doc/3AUcmUYha
 */
@Route(path = ConstantUtils.ACTIVITY_FIND_CIRCLE)
public class FindCircleActivtiy extends BaseActivity<FindCircleModel, FindCircleView, FindCirclePresenter> implements FindCircleView, OnRefreshLoadMoreListener {

    public static final int NEEDCIRCLE_CODE = 1001;

    @BindView(R.id.list_table)
    ListView listTable;
    @BindView(R.id.samrt_refresh)
    CustomSmartRefreshLayout smartRefreshLayout;
    @BindView(R.id.lv_circle)
    ListView lvCircle;
    @BindView(R.id.tv_no_circle)
    TextView tv_no_circle;

    private List<CircleBean> circleList = new ArrayList<>();

    private FindCircleAdapter findCircleAdapter;
    private int onePage = 1;
    private int currentPage = 1;
    String myCirlceId = "myCirlceId";
    public static final String commendCirlceId = "commendCirlceId";
    private String parentId = "-1";

    private String circleId;
    private Boolean needBack;

    @Override
    public void onCreate() {
        setContentView(R.layout.find_circle_activity);
        showMusicControl();
        ButterKnife.bind(this);
    }

    @Override
    public void initView() {
        smartRefreshLayout.setOnRefreshLoadMoreListener(this);
        smartRefreshLayout.setEnableRefresh(false);

        initAdapter();

    }

    private void initAdapter() {
        findCircleAdapter = new FindCircleAdapter(circleList, this);
        lvCircle.setAdapter(findCircleAdapter);
        findCircleAdapter.setCircleLisner(new ICircleLisnter() {
            @Override
            public void getCircleBean(int position, CircleBean circleBean) {
//                if (UserData.getNowToken() == null) {
//                    TransitIntent.intentLoginActivity(FindCircleActivtiy.this, null);
//                } else {
                    getPresenter().newsCollection(circleBean.getId(), Constants.TYPE_CIRCLE, circleBean.getIsLike() == 0 ? 1 : 0, circleBean.getMediaId(), circleBean.getMediaType(), circleBean.getPgcId());
//                }
            }
        });
        lvCircle.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (needBack) {
                    CircleBean circleBean = circleList.get(position);
                    if (circleBean != null) {
                        Intent intent = new Intent();
                        intent.putExtra("circleBean", circleBean);
                        setResult(RESULT_OK, intent);
                        finish();
                    }
                } else {
                    TransitIntent.intentCircleDetailActivtiy(StringUtil.setIntText(circleList.get(position).getId()));
                }

            }
        });
    }


    @Override
    public void dealLogicAfterInits() {
        circleId = getIntent().getStringExtra(CircleDetailActivity.CIRCLE_ID);
        needBack = getIntent().getBooleanExtra("needBack", false);
        /**
         * 进来先请求目录
         */
        if(circleId!=null){
            getCircleLeftRight(onePage, circleId);
        }else{
            getCircleLeftRight(onePage, myCirlceId);
        }
        setLeftList(new ArrayList<>());
    }

    @Override
    public FindCircleModel createModel() {
        return new FindCircleImpl();
    }

    @Override
    public FindCirclePresenter createPresenter() {
        return new FindCirclePresenter();
    }


    @Override
    public void getMyCircleSucc(@NotNull List<? extends CircleBean> circleBean) {
        setRightList((List<CircleBean>) circleBean);
    }

    @Override
    public void getCircleSucc(List<CircleBean> circleBeanList, String parentId) {
        if ("-1".equals(parentId)) {
            setLeftList(circleBeanList);
        } else {
            setRightList(circleBeanList);
        }
    }

    @Override
    public void getCommendCircleSucc(List<CircleBean> circleBean) {
        setRightList(circleBean);
    }

    @Override
    public void likeCircleSucc(String contentCode, int isLikeCircle) {
        for (int i = 0; i < circleList.size(); i++) {
            if (circleList.get(i) != null && contentCode.equals(circleList.get(i).getId())) {
                circleList.get(i).setIsLike(isLikeCircle);
                findCircleAdapter.setCircleBeanList(circleList);
                break;
            }
        }

        EventBus.getDefault().post(new LikeCircleEvent("-1",0 )
        );
    }


    @Override
    public void onLoadMore(RefreshLayout refreshLayout) {
        currentPage++;
        getCircleLeftRight(currentPage, parentId);
    }

    @Override
    public void onRefresh(RefreshLayout refreshLayout) {

    }


    /**
     * 左边目录和右边圈子用的是同一个接口，区别只在 左边目录的parentId =-1
     */
    public void getCircleLeftRight(int pageNo, String parentId) {
        this.parentId = parentId;
        if (myCirlceId.equals(parentId)) {
            getPresenter().getMyCircle();
        } else if (commendCirlceId.equals(parentId)) {
            getPresenter().getAllCircle(null, pageNo);
        }

    }


    /**
     * 右边数据
     *
     * @param circleBeanList
     */
    private void setRightList(List<CircleBean> circleBeanList) {
        smartRefreshLayout.finishLoadMore(10);
        if (currentPage == onePage) {
            circleList.clear();
        }
        if (circleBeanList != null && circleBeanList.size() > 0) {
            circleList.addAll(circleBeanList);
        }
        findCircleAdapter.notifyDataSetChanged();
        if (circleList != null && circleList.size() > 0) {
            lvCircle.setVisibility(View.VISIBLE);
            tv_no_circle.setVisibility(View.GONE);
        } else {
            lvCircle.setVisibility(View.GONE);
            tv_no_circle.setVisibility(View.VISIBLE);
            if (myCirlceId.equals(parentId)) {
                tv_no_circle.setText("还没有关注圈子");
            } else {
                tv_no_circle.setText("还没有圈子");
            }
        }

        /**
         * 王炎-王勇-威岩 全部圈子加上分页
         */
        if (circleBeanList.size() < 20) {
            smartRefreshLayout.setEnableLoadMore(false);
        } else {
            smartRefreshLayout.setEnableLoadMore(true);
        }
    }

    /**
     * 左边目录数据
     *
     * @param circleBeanList
     */
    private void setLeftList(List<CircleBean> circleBeanList) {
        CircleBean commendcircleBean = new CircleBean();
        commendcircleBean.setId(commendCirlceId);
        commendcircleBean.setCircleName("全部圈子");
        circleBeanList.add(0, commendcircleBean);


        CircleBean mycircleBean = new CircleBean();
        mycircleBean.setId(myCirlceId);
        mycircleBean.setCircleName("我的");
        circleBeanList.add(0, mycircleBean);


        CircleTableAdapter circleTableAdapter = new CircleTableAdapter(circleBeanList, this);
        listTable.setAdapter(circleTableAdapter);
        /**
         * 初始设置
         * 有id传过来跳id，没有跳我的圈子
         */
        if (circleId != null) {
            if (circleId.equals(myCirlceId)) {
                circleTableAdapter.setPosition(0);
                getCircleLeftRight(currentPage, myCirlceId);
            } else if (circleId.equals(commendCirlceId)) {
                circleTableAdapter.setPosition(1);
                getCircleLeftRight(currentPage, commendCirlceId);
            }
        } else {
            circleTableAdapter.setPosition(0);
            getCircleLeftRight(currentPage, myCirlceId);
        }


        listTable.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                currentPage = onePage;
                circleTableAdapter.setPosition(position);
                CircleBean circleBean = circleBeanList.get(position);
                if (circleBean.getId().equals(myCirlceId) && UserData.getNowToken() == null) {
                    tv_no_circle.setText("还没有关注圈子");  //20210903  勇哥，东贺----未登录跳转登录页
                    lvCircle.setVisibility(View.GONE);
                    tv_no_circle.setVisibility(View.VISIBLE);
                    TransitIntent.intentLoginActivity(FindCircleActivtiy.this, null);
                } else {
                    lvCircle.setVisibility(View.VISIBLE);
                    tv_no_circle.setVisibility(View.GONE);
                    getCircleLeftRight(currentPage, circleBean.getId());
                }

            }
        });
    }

    @Override
    public void getMyCircleFail() {

    }


    @Override
    public void doClickRefresh() {

    }
}
