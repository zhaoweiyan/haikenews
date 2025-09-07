package com.lcworld.haiwainet.ui.attention.fragment;

import static android.view.View.GONE;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;

import com.flyco.tablayout.ImgSlidingTabLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.attention.model.PersonageModel;
import com.lcworld.haiwainet.ui.attention.modelimpl.PersonageImpl;
import com.lcworld.haiwainet.ui.attention.presenter.PersonagePresenter;
import com.lcworld.haiwainet.ui.attention.view.PersonageView;
import com.lcworld.haiwainet.ui.home.fragment.OtherFragment;
import com.lcworld.haiwainet.ui.login.bean.UserBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.lcworld.haiwainet.ui.video.fragment.SmallVideoFragment;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

import java.util.ArrayList;
import java.util.List;

public class PersonDetailFragment extends BaseFragment<PersonageModel, PersonageView, PersonagePresenter> implements PersonageView, View.OnClickListener, AppBarLayout.OnOffsetChangedListener {
    private ViewPager viewpage;
    private ImgSlidingTabLayout tabLayout;
    //    private Toolbar toolbar;
    private TextView tvBarTitle, tvName, tv_sex, tvSign, tvAttentionCount, tvFansCount, tvFreshCount, tvAttentionState, tvVideoCount;
    private ImageView ivAttentionTop, ivAttention, ivVip, ivBack;
    private String pgcId, mediaType, attentionType, memberId;
    private boolean isUpdateMediaInfo;
    private CircleImageView ivAvatar;
    private UserBean userBean;
    private View view_line;
    private AppCompatActivity activity;
    private LinearLayout linsAttention;
    private TextView tvAddress, tvEdit, tvAge;
    private View viewLineDp;

    public static PersonDetailFragment newInstance(AppCompatActivity activity, String mediaId, String pgcId, String mediaType) {
        PersonDetailFragment fragment = new PersonDetailFragment();
        fragment.activity = activity;
        fragment.memberId = mediaId;
        fragment.pgcId = pgcId;
        fragment.mediaType = mediaType;
        return fragment;
    }

    @Override
    public void onOffsetChanged(AppBarLayout appBarLayout, int verticalOffset) {
        int absVerticalOffset = Math.abs(verticalOffset);
        int totalScrollRange = appBarLayout.getTotalScrollRange();
        float rate = Float.intBitsToFloat(absVerticalOffset) / Float.intBitsToFloat(totalScrollRange);
        if (rate > 0.5) {
            view_line.setVisibility(View.VISIBLE);
            tvBarTitle.setVisibility(View.VISIBLE);
        } else {
            view_line.setVisibility(View.GONE);
            tvBarTitle.setVisibility(View.INVISIBLE);
        }

        if (rate > 0.9) {
            if (linsAttention.getVisibility() == View.VISIBLE) {
                ivAttentionTop.setVisibility(View.VISIBLE);
            }

        } else {
            ivAttentionTop.setVisibility(View.GONE);

        }
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.lins_attention:
            case R.id.iv_attention_top:
                setAttention();
                break;
            case R.id.tv_edit:
                isUpdateMediaInfo = true;
                if (UserData.getUserInfo() != null && UserData.getUserInfo().getMediaType().equals("ugc")) {
                    TransitIntent.intentEditInfoActivity();
                } else {
                    ToastUtil.showShort("pgc用户暂无编辑权限");
                }
                break;
            case R.id.iv_back:
                mActivity.finish();
                break;
            case R.id.ll_attention:
                if (userBean != null) {
                    TransitIntent.intentSearchAttentionActivtiy(mActivity, 0, true, StringUtil.setStrText(userBean.getMediaId()), StringUtil.setStrText(userBean.getMediaId()), StringUtil.setStrText(userBean.getMediaType()));
                }
                break;
            case R.id.ll_fans:
                if (userBean != null) {
                    TransitIntent.intentFansActivity(StringUtil.setStrText(userBean.getMediaId()), StringUtil.setStrText(userBean.getMediaId()), StringUtil.setStrText(userBean.getMediaType()));
                }
                break;
        }
    }

    private void setAttention() {
        if (userBean != null) {
            if (UserData.getNowToken() != null) {
                new ContentServiceBusiness(mActivity, this).attention(userBean.getMediaId(), userBean.getMediaId(), userBean.getFollowType(), userBean.getMediaType(), -1,
                        new AttentionListener() {
                            @Override
                            public void attention(int position, String type) {
                                if (type != null && ("1".equals(type) || "2".equals(type))) {
                                    ToastUtil.showShort("关注成功");
                                } else {
                                    ToastUtil.showShort("取消关注成功");
                                }
                                userBean.setFollowType(type);
                                StringUtil.setAttentionStatus(mActivity, linsAttention, ivAttention, tvAttentionState, userBean.getFollowType(), ivAttentionTop);
                                EventBus.getDefault().post(new MessageEvent(MessageEvent.GUANZHU_SUCC, Integer.parseInt(StringUtil.setIntText(type)), userBean));
                            }
                        });
            } else {
                TransitIntent.intentLoginActivity(mActivity, null);
            }
        }

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        return inflater.inflate(R.layout.fragment_personage, null);
    }


    @Override
    public void initView(View view) {
        EventBus.getDefault().register(this);
        Bundle bundle = getArguments();
        if (bundle != null) {
            memberId = bundle.getString("mediaId");
            pgcId = bundle.getString("pgcId");
            mediaType = bundle.getString("mediaType");
            if (!StringUtil.isNotNull(mediaType) && bundle.getSerializable("baseSearchBean") != null) {
                BaseSearchBean baseSearchBean = (BaseSearchBean) bundle.getSerializable("baseSearchBean");
                memberId = baseSearchBean.getMediaId();
                pgcId = baseSearchBean.getPgcId();
                mediaType = baseSearchBean.getMediaType();
            }
        }
        tabLayout = view.findViewById(R.id.layout_top);
        AppBarLayout mAppBar = view.findViewById(R.id.appbar);
        mAppBar.addOnOffsetChangedListener(this);
        ivVip = view.findViewById(R.id.iv_vip);
        viewpage = view.findViewById(R.id.viewpage);
        tvBarTitle = view.findViewById(R.id.tv_bar_name);
        tvName = view.findViewById(R.id.tv_name);
        tvEdit = view.findViewById(R.id.tv_edit);
        tv_sex = view.findViewById(R.id.tv_sex);
        tvSign = view.findViewById(R.id.tv_sign);
        viewLineDp = view.findViewById(R.id.view_line_dp);
        tvAttentionCount = view.findViewById(R.id.tv_attention_count);
        tvFreshCount = view.findViewById(R.id.tv_fresh_count);
        tvFansCount = view.findViewById(R.id.tv_fans_count);
        tvAttentionState = view.findViewById(R.id.tv_attention_state);
        linsAttention = view.findViewById(R.id.lins_attention);
        ivAttentionTop = view.findViewById(R.id.iv_attention_top);
        ivAttention = view.findViewById(R.id.iv_attention);
        ivAvatar = view.findViewById(R.id.iv_avatar);
        tvVideoCount = view.findViewById(R.id.tv_dynamic_count);
        view_line = view.findViewById(R.id.view_line);
        tvAge = view.findViewById(R.id.tv_age);
        tvAddress = view.findViewById(R.id.tv_address);
        ivBack = view.findViewById(R.id.iv_back);

        linsAttention.setOnClickListener(this);
        ivBack.setOnClickListener(this);
        tvEdit.setOnClickListener(this);
        ivAttentionTop.setOnClickListener(this);

        view.findViewById(R.id.ll_attention).setOnClickListener(this);
        view.findViewById(R.id.ll_fans).setOnClickListener(this);
        view.findViewById(R.id.ll_refresh).setOnClickListener(this);
        view.findViewById(R.id.ll_small_video).setOnClickListener(this);
        View viewBar = view.findViewById(R.id.view_bar);

        if (Build.VERSION.SDK_INT >= 19) {
            viewBar.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(mActivity)));
        }
        BaseSearchBean baseSearchBean = null;
        if (mediaType != null) {
            baseSearchBean = new BaseSearchBean();
            baseSearchBean.setMediaType(mediaType);
            baseSearchBean.setPgcId(pgcId);
            baseSearchBean.setMediaId(memberId);
        }
        if (StringUtil.isUser(baseSearchBean)) {
            linsAttention.setVisibility(View.GONE);
            ivAttentionTop.setVisibility(View.GONE);
            if (mediaType.equals("pgc")) {
                tvEdit.setVisibility(View.GONE);
            } else {
                tvEdit.setVisibility(View.VISIBLE);
            }
        } else {
            linsAttention.setVisibility(View.VISIBLE);
            ivAttentionTop.setVisibility(View.VISIBLE);
            tvEdit.setVisibility(View.GONE);
        }

        StringUtil.setTypeNumberBold(tvAttentionCount, mActivity);
        StringUtil.setTypeNumberBold(tvFreshCount, mActivity);
        StringUtil.setTypeNumberBold(tvFansCount, mActivity);
        StringUtil.setTypeNumberBold(tvVideoCount, mActivity);

        StringUtil.setTypeFaceBold(tvBarTitle, mActivity);

        initViewpage(bundle);
    }

    /**
     * 初始化viewpage
     *
     * @param bundle
     */
    private void initViewpage(Bundle bundle) {
        BaseSearchBean baseSearchBean = null;
        if (bundle != null) {
            baseSearchBean = (BaseSearchBean) bundle.getSerializable("baseSearchBean");
        }
        String[] titles;
        List<Fragment> fragments = new ArrayList<>();
        if ("pgc".equals(mediaType)) {
            titles = new String[4];
            titles[0] = "文章";
            titles[1] = "视频";
            titles[2] = "新鲜事";
            titles[3] = "小视频";

            OtherFragment otherFragment1 = new OtherFragment();
            Bundle bundle1 = new Bundle();
            bundle1.putString("mediaId", pgcId);
            bundle1.putString("mediaType", mediaType);
            bundle1.putString("contentType", Constants.TYPE_ARTICLE + "," + Constants.TYPE_ALTAS + "," + Constants.TYPE_OUTLINK);
            otherFragment1.setArguments(bundle1);
            fragments.add(otherFragment1);

            OtherFragment otherFragment2 = new OtherFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("mediaId", pgcId);
            bundle2.putString("mediaType", mediaType);
            bundle2.putString("contentType", Constants.TYPE_VIDEO);
            otherFragment2.setArguments(bundle2);
            fragments.add(otherFragment2);

            OtherFragment otherFragment3 = new OtherFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putString("mediaId", pgcId);
            bundle3.putString("mediaType", mediaType);
            bundle3.putString("contentType", Constants.TYPE_FREASH);
            bundle3.putBoolean("isShowAttentionButton", false);
            otherFragment3.setArguments(bundle3);
            fragments.add(otherFragment3);

            SmallVideoFragment otherFragment4 = new SmallVideoFragment();
            Bundle bundle4 = new Bundle();
            bundle4.putString("mediaId", pgcId);
            bundle4.putString("mediaType", mediaType);
            if (baseSearchBean != null) {
                bundle4.putSerializable("baseSearchBean", baseSearchBean);
            }
            otherFragment4.setArguments(bundle4);
            fragments.add(otherFragment4);
        } else {
            titles = new String[2];
            titles[0] = "新鲜事";
            titles[1] = "小视频";
            OtherFragment otherFragment1 = new OtherFragment();
            Bundle bundle1 = new Bundle();
            bundle1.putString("mediaId", memberId);
            bundle1.putString("mediaType", mediaType);
            bundle1.putString("contentType", Constants.TYPE_FREASH);
            bundle1.putBoolean("isShowAttentionButton", false);
            otherFragment1.setArguments(bundle1);
            fragments.add(otherFragment1);
            SmallVideoFragment otherFragment2 = new SmallVideoFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("mediaId", memberId);
            bundle2.putString("mediaType", mediaType);
            if (baseSearchBean != null) {
                bundle2.putSerializable("baseSearchBean", baseSearchBean);
            }
            otherFragment2.setArguments(bundle2);
            fragments.add(otherFragment2);
        }
        PersonHomeFragmentStatePagerAdapter pagerAdapter = new PersonHomeFragmentStatePagerAdapter(getFragmentManager(),
                titles, fragments);
        viewpage.setAdapter(pagerAdapter);
        viewpage.setOffscreenPageLimit(4);
        tabLayout.setViewPager(viewpage);
        if (tabLayout != null) {
            tabLayout.setImgIndicator(R.mipmap.indicator);
        }
        if (baseSearchBean != null) {
            if ("pgc".equals(mediaType)) {
                viewpage.setCurrentItem(3);
            } else {
                viewpage.setCurrentItem(1);
            }
        } else {
            viewpage.setCurrentItem(0);
        }
    }

    @Override
    public void dealLogicAfterInits() {
        getData();
    }

    private void getData() {
        if (mediaType != null) {
            if ("pgc".equals(mediaType)) {
                getPresenter().userInfo(mediaType, pgcId);
            } else {
                getPresenter().userInfo(mediaType, memberId);
            }
        }
    }

    /**
     * 可见时即请求
     */
    @Override
    public void setUserVisibleHint(boolean isVisibleToUser) {
        super.setUserVisibleHint(isVisibleToUser);
        if (isVisibleToUser) {
            getData();
        }
    }

    /**
     * 付轩-董良-威岩   年龄
     *
     * @param data
     */
    @Override
    public void setUserInfoData(List<UserBean> data) {
        if (data != null && data.size() > 0) {
            this.userBean = data.get(0);
            this.attentionType = userBean.getFollowType();
            tvBarTitle.setText(StringUtil.setStrText(userBean.getName()));
            tvName.setText(StringUtil.setStrText(userBean.getName()));
            if (!TextUtils.isEmpty(userBean.getSignature())) {
                tvSign.setText(userBean.getSignature());
            } else {
                tvSign.setVisibility(View.GONE);
            }
            if (StringUtil.isNotNull(userBean.getGender())) {
                tv_sex.setVisibility(View.VISIBLE);
                if ("f".equals(userBean.getGender())) {
                    tv_sex.setText("性别: 女");
                } else {
                    tv_sex.setText("性别: 男");
                }
            } else {
                tv_sex.setVisibility(View.GONE);
            }
            if (!TextUtils.isEmpty(userBean.getAge())) {
                tvAge.setText("年龄: " + userBean.getAge() + "岁");
            } else {
                tvAge.setVisibility(View.GONE);
            }

            if (!TextUtils.isEmpty(userBean.getAddress())) {
                tvAddress.setText("位置: " + userBean.getAddress());
                tvAddress.setVisibility(View.VISIBLE);
            } else {
                tvAddress.setVisibility(View.GONE);
            }

            if (userBean.getIcon() != null) {
                GlideUtil.showHkCircleImage(userBean.getIcon(), ivAvatar);
            }

//            if (linsAttention.getVisibility() == View.VISIBLE) {   20201028  pgc未认证不再判断
//                if (StringUtil.setStrText(userBean.getMediaType()).equals("pgc") && StringUtil.setStrText(userBean.getIsIdentification()).equals("1")) {
//                    linsAttention.setVisibility(View.VISIBLE);
//                    ivAttentionTop.setVisibility(View.VISIBLE);
//                } else if (StringUtil.setStrText(userBean.getMediaType()).equals("pgc") && !StringUtil.setStrText(userBean.getIsIdentification()).equals("1")) {
//                    linsAttention.setVisibility(View.GONE);
//                    ivAttentionTop.setVisibility(View.GONE);
//                } else {
//                    linsAttention.setVisibility(View.VISIBLE);
//                    ivAttentionTop.setVisibility(View.VISIBLE);
//                }
//            }

            if (StringUtil.setStrText(userBean.getMediaType()).equals("pgc") && StringUtil.setStrText(userBean.getIsIdentification()).equals("1")) {
                ivVip.setVisibility(View.VISIBLE);
            } else if (StringUtil.setStrText(userBean.getMediaType()).equals("pgc") && !StringUtil.setStrText(userBean.getIsIdentification()).equals("1")) {
                ivVip.setVisibility(View.GONE);
            } else {
                ivVip.setVisibility(View.GONE);
            }

            StringUtil.setAttentionStatus(mActivity, linsAttention, ivAttention, tvAttentionState, userBean.getFollowType(), ivAttentionTop);

            tvAttentionCount.setText(userBean.getFollowCount());
            tvFansCount.setText(userBean.getBeFollowedCount());
            tvFreshCount.setText(userBean.getFreshCount());
            tvVideoCount.setText(userBean.getSmallvideoCount());
            if (tabLayout != null) {
                tabLayout.setVisibility(View.VISIBLE);
                viewLineDp.setVisibility(View.VISIBLE);
            }

        } else {
            ToastUtil.showShort("该用户不存在");
            if (tabLayout != null) {
                tabLayout.setVisibility(View.GONE);
                viewLineDp.setVisibility(View.GONE);
            }

        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessage(MessageEvent event) {
        if (event != null) {
            switch (event.getCode()) {
                case MessageEvent.LOGIN_SUCC_:
                    getData();
                    break;
                case MessageEvent.DELETE_TOPIC:
                    if (UserData.getNowToken() != null) {
                        getData();
                    }
                    break;
                case MessageEvent.GUANZHU_SUCC:
                    if (event.getObject() instanceof UserBean) {
                        UserBean userBean = (UserBean) event.getObject();
                        if (StringUtil.isSame(userBean, userBean)) {
                            userBean.setFollowType(event.getParam3() + "");

                        }
                    } else if (event.getObject() instanceof BaseSearchBean) {
                        BaseSearchBean baseBean = (BaseSearchBean) event.getObject();
                        if (StringUtil.isSame(userBean, baseBean)) {
                            userBean.setFollowType(event.getParam3() + "");
                        }
                    }
                    StringUtil.setAttentionStatus(mActivity, linsAttention, ivAttention, tvAttentionState, userBean.getFollowType(), ivAttentionTop);
                    break;
            }
        }
    }

    @Override
    public void onDestroyView() {
        EventBus.getDefault().unregister(this);
        super.onDestroyView();
    }

    @Override
    public PersonageModel createModel() {
        return new PersonageImpl();
    }

    @Override
    public PersonagePresenter createPresenter() {
        return new PersonagePresenter();
    }
}
