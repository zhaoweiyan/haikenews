package com.lcworld.haiwainet.ui.home.activity;

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.cheng.channel.Channel;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.framework.base.BaseActivity;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.receiver.MessageEvent;
import com.lcworld.haiwainet.ui.home.bean.NewChannelBean;
import com.lcworld.haiwainet.ui.home.bean.NewChannelData;
import com.lcworld.haiwainet.ui.home.model.ChannelModel;
import com.lcworld.haiwainet.ui.home.modelimpl.ChannelImpl;
import com.lcworld.haiwainet.ui.home.presenter.ChannelPresenter;
import com.lcworld.haiwainet.ui.home.view.ChannelView;

import org.greenrobot.eventbus.EventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * 编辑频道
 */
public class ChannelActivity extends BaseActivity<ChannelModel, ChannelView, ChannelPresenter> implements ChannelView, View.OnClickListener
        , com.cheng.channel.ChannelView.OnChannelListener {

    private ImageView ivClose;
    private com.cheng.channel.ChannelView channel;

    private List<NewChannelBean> cacheChannelShowList;
    private List<NewChannelBean> cacheChannelHiddenList;

    @Override
    public void onCreate() {
        setContentView(R.layout.act_home_channel);
    }


    @Override
    public ChannelPresenter createPresenter() {
        return new ChannelPresenter();
    }

    @Override
    public ChannelModel createModel() {
        return new ChannelImpl();
    }

    @Override
    public void initView() {
        ivClose = (ImageView) findViewById(R.id.iv_close);
        TextView tvChannelTitle = findViewById(R.id.tv_channel_title);
        StringUtil.setTypeFaceBold(tvChannelTitle, this);
        ivClose.setOnClickListener(this);
        channel = findViewById(R.id.channelView);
        channel.setOnChannelItemClickListener(this);
        showMusicControl();
    }

    @Override
    public void dealLogicAfterInits() {
        cacheChannelShowList = new ArrayList<>();
        cacheChannelHiddenList = new ArrayList<>();
        getPresenter().column(this, "PRD001");
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.iv_close:
                back();
                break;
        }
    }

    /**
     * 退出应用
     */
    @Override
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            back();
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    /**
     * @param type 0获取频道列表  1增加栏目  2删除栏目 3返回
     */
    @Override
    public void setData(List<NewChannelBean> list, List<NewChannelBean> channelList, String columnId, String columnName, int type) {
        List<Channel> myChannelList = new ArrayList<>();
        for (NewChannelBean bean : list) {
            Channel channel = new Channel(bean.getChannelName(), bean);
            myChannelList.add(channel);
        }

        List<Channel> otherChannelList = new ArrayList<>();
        for (NewChannelBean bean : channelList) {
            Channel channel = new Channel(bean.getChannelName(), bean);
            otherChannelList.add(channel);
        }
        channel.addPlate("我的频道", myChannelList);
        channel.addPlate("其他频道", otherChannelList);
        channel.setChannelFixedCount(fixedSize(myChannelList));
        channel.inflateData();
    }

    private List<Channel> fixedSize(List<Channel> list) {
        List<Channel> mList = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            Channel channel = list.get(i);
            if (channel.getObj() instanceof NewChannelBean) {
                NewChannelBean bean = (NewChannelBean) channel.getObj();
                if (bean.getIsDefault() == 0) {
                    mList.add(list.get(i));
                }
            }

        }
        return mList;
    }

    private void saveChannel(List<NewChannelBean> showList, List<NewChannelBean> hiddenList) {
        NewChannelData data = new NewChannelData();
        data.setShowList(showList);
        data.setHiddenList(hiddenList);
        LitePalUtils.getInstance().saveChannel(data);
    }

    public void back() {
        if (channel.isChange()) {
            List<Channel> myChannel = channel.getMyChannel();
            List<NewChannelBean> myChannelBean = new ArrayList<>();
            for (Channel channel : myChannel) {
                myChannelBean.add((NewChannelBean) channel.getObj());
            }
            cacheChannelShowList.addAll(myChannelBean);
            if (channel.getOtherChannel().size() > 0) {
                List<Channel> otherChannel = channel.getOtherChannel().get(0);
                List<NewChannelBean> otherChannelBean = new ArrayList<>();
                for (Channel channel : otherChannel) {
                    otherChannelBean.add((NewChannelBean) channel.getObj());
                }
                cacheChannelHiddenList.addAll(otherChannelBean);
            }
            saveChannel(cacheChannelShowList, cacheChannelHiddenList);
            getPresenter().saveCloumns(cacheChannelShowList);
            EventBus.getDefault().post(new MessageEvent(MessageEvent.UPDATE_CHANNELS, cacheChannelShowList, cacheChannelHiddenList));
        }
        finish();
    }

    @Override
    public void channelItemClick(int position, Channel channel) {
        NewChannelBean bean = (NewChannelBean) channel.getObj();
        if (bean == null) {
            return;
        }
        //点击跳转到首页对应的栏目fragment
        back();
        EventBus.getDefault().post(new MessageEvent(MessageEvent.REFRE_REFRESH_HOME_MODE, bean.getChannelName(), position + ""));
    }

    @Override
    public void channelEditFinish(List<Channel> channelList) {

    }

    @Override
    public void channelEditStart() {

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        dismissProgressDialog();
    }
}
