package com.lcworld.haiwainet.ui.home.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.FragmentManager;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.base.BaseFragment;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialog;
import com.lcworld.haiwainet.ui.haike.view.EditTextDialogLive;
import com.lcworld.haiwainet.ui.home.activity.LiveRoomActivity;
import com.lcworld.haiwainet.ui.home.adapter.LiveMessageAdapter;
import com.lcworld.haiwainet.ui.home.bean.LiveMessageBean;
import com.lcworld.haiwainet.ui.home.model.LiveCommentModel;
import com.lcworld.haiwainet.ui.home.modelimpl.LiveCommentImpl;
import com.lcworld.haiwainet.ui.home.presenter.LiveCommentPresenter;
import com.lcworld.haiwainet.ui.home.view.LiveCommentView;
import com.lcworld.haiwainet.ui.main.model.TestModel;
import com.lcworld.haiwainet.ui.main.view.TestView;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import butterknife.BindView;
import butterknife.OnClick;

/**
 * Author      : <Dr_zhao>
 * Date        : 2012/10/18
 * Description :
 */
public class LiveRoomCommentFragment extends BaseFragment<LiveCommentModel, LiveCommentView, LiveCommentPresenter> implements LiveCommentView {

    private final String LIVE_STATE_READY = "3";
    private final String LIVE_STATE_BEGIN = "4";
    private final String LIVE_STATE_PAUSE = "5";
    private final String LIVE_STATE_END = "6";
    private final String LIVE_STATE_REVIEW = "8";

    /**
     * 弹幕类型（1 普通评论，2 闪屏评论，3 回复评论，4 点赞，5 关注，6 分享，7 商品，8 人数，9 播放结束，10 进入了直播间 11取消点赞 12 直播开始
     */

    private final String BARRAGE_TYPE_COMMENT = "1";
    private final String BARRAGE_TYPE_FLASH = "2";
    private final String BARRAGE_TYPE_REPLY = "3";
    private final String BARRAGE_TYPE_LIKE = "4";
    private final String BARRAGE_TYPE_JOIN = "10";
    private final String BARRAGE_TYPE_CANCEL_LIKE = "11";

    private final String TOURIST = "tourist";

    @BindView(R.id.listview)
    ListView listView;

    private Context mContext;
    private LiveRoomActivity mActivity;
    private LiveMessageAdapter adapter;
    private List<LiveMessageBean> list = new ArrayList<>();
    private Gson gson = new Gson();
    private String roomId;
    private String liveNotice;
    private String liveNoticeSwitch;
    private String liveStatus;
    private boolean isJoinLiveRoom;
    private boolean shouldJoinLiveRoom;
    private String commentSwitch;
    private String liveName;

    public static LiveRoomCommentFragment newInstance(LiveRoomActivity activity) {
        LiveRoomCommentFragment fragment = new LiveRoomCommentFragment();
        fragment.mContext = activity;
        fragment.mActivity = activity;
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        return inflater.inflate(R.layout.fragment_live_room_comment, null);
    }

    @Override
    public void initView(View view) {
        ColorDrawable colorDrawable = new ColorDrawable();
        colorDrawable.setColor(Color.TRANSPARENT);
        listView.setDivider(colorDrawable);
        listView.setDividerHeight(DensityUtils.dip2px(mContext, 4));
        adapter = new LiveMessageAdapter(this, list);
        listView.setAdapter(adapter);
    }

    @Override
    public void dealLogicAfterInits() {
        if (!TextUtils.isEmpty(roomId)) {
            setData(roomId);
        }
    }


    public void setLiveStatus(String liveStatus) {
        this.liveStatus = liveStatus;
        shouldJoinLiveRoom = LIVE_STATE_BEGIN.equals(liveStatus) || LIVE_STATE_PAUSE.equals(liveStatus) || LIVE_STATE_READY.equals(liveStatus);
    }


    public void joinChartRoom(String roomId, String liveNotice, String liveNoticeSwitch, String commentSwitch, String liveName) {
        if (!TextUtils.isEmpty(roomId)) {
            this.roomId = roomId;
            this.liveNotice = liveNotice;
            this.liveName = liveName;
            this.liveNoticeSwitch = liveNoticeSwitch;
            this.commentSwitch = commentSwitch;
            if (adapter != null && getPresenter() != null) {
                setData(roomId);
            }
        }
    }


    private void setData(String roomId) {
        if ("1".equals(liveNoticeSwitch) && !TextUtils.isEmpty(liveNotice)) {
            listView.addHeaderView(getHeaderView());
        }
        int currentPage = 1;
        if (LIVE_STATE_BEGIN.equals(liveStatus) || LIVE_STATE_PAUSE.equals(liveStatus)) {//开始、暂停时获取所有数据
            getPresenter().getHistoryMessage(currentPage, roomId, 200, "1,2,3,4,5,6,10");
        } else {//未开始、结束和回放时只请求1、2、3
            getPresenter().getHistoryMessage(currentPage, roomId, 200, "1,2,3");
        }
        if (shouldJoinLiveRoom) {
            isJoinLiveRoom = true;
        }
    }

    /**
     * 设置公告头
     *
     * @return
     */
    private TextView getHeaderView() {
        TextView tvNotice = new TextView(mActivity);
        tvNotice.setPadding(DensityUtils.dip2px(mActivity, 10), DensityUtils.dip2px(mActivity, 5), DensityUtils.dip2px(mActivity, 10), DensityUtils.dip2px(mActivity, 5));
        tvNotice.setBackgroundResource(R.drawable.bg_live_comment);
        tvNotice.setText(liveNotice);
        tvNotice.setTextColor(Color.parseColor("#F59127"));
        tvNotice.setTextSize(14);
        tvNotice.setShadowLayer(3.0f, 0, 1.0f, Color.parseColor("#99111010"));
        return tvNotice;
    }

    private void addMessage(LiveMessageBean liveMessageBean) {
        if (liveMessageBean != null && !TextUtils.isEmpty(liveMessageBean.getMediaId()) && !BARRAGE_TYPE_CANCEL_LIKE.equals(liveMessageBean.getBarrageType())) {
            list.add(liveMessageBean);
            adapter.notifyDataSetChanged();
            listView.smoothScrollToPosition(Integer.MAX_VALUE);
        }
    }

    /**
     * @param barrageType 1 普通评论，2 闪屏评论，3 回复评论，4 点赞，5 关注，6 分享，7 商品，8 人数，9 播放结束，10 进入了直播间 11取消点赞
     * @param content
     * @param isAuthor    0否1是
     */
    public void sendMessage(String barrageType, String content, String isAuthor, String flashCommentId) {
        LiveMessageBean liveMessageBean = new LiveMessageBean();
        liveMessageBean.setIsAuthor(isAuthor);
        liveMessageBean.setLiveId(roomId);
        liveMessageBean.setBarrageType(barrageType);
        liveMessageBean.setChatroomId(roomId);
        liveMessageBean.setProductCode("PRD002");
        liveMessageBean.setSourceType("SUT02");
        liveMessageBean.setLiveName(liveName);
        if (UserData.getUserInfo() != null) {
            String mediaType = UserData.getUserInfo().getMediaType();
            if ("ugc".equals(mediaType)) {
                liveMessageBean.setMediaId(UserData.getUserInfo().getMediaId());
            } else {
                liveMessageBean.setPgcId(UserData.getUserInfo().getMediaId());
            }
            liveMessageBean.setMediaType(mediaType);
            liveMessageBean.setMediaName(UserData.getUserInfo().getName());
            liveMessageBean.setMediaGender(UserData.getUserInfo().getGender());
            liveMessageBean.setMediaIcon(UserData.getUserInfo().getIcon());
            liveMessageBean.setBarrageContent(content);
            if (LIVE_STATE_BEGIN.equals(liveStatus) || LIVE_STATE_PAUSE.equals(liveStatus)) {
                addMessage(liveMessageBean);
            } else if (BARRAGE_TYPE_COMMENT.equals(barrageType) || BARRAGE_TYPE_FLASH.equals(barrageType) || BARRAGE_TYPE_REPLY.equals(barrageType)) {
                if (BARRAGE_TYPE_FLASH.equals(barrageType)) {
                    liveMessageBean.setflashCommentId(StringUtil.setStrText(flashCommentId));
                }
                addMessage(liveMessageBean);
            }
            getPresenter().sendMessage(barrageType, new Gson().toJson(liveMessageBean));
        } else if (BARRAGE_TYPE_JOIN.equals(barrageType)) {
            liveMessageBean.setMediaType(TOURIST);
            getPresenter().sendMessage(barrageType, new Gson().toJson(liveMessageBean));
        } else if (!BARRAGE_TYPE_LIKE.equals(barrageType) && !BARRAGE_TYPE_CANCEL_LIKE.equals(barrageType)) {
            /**
             * 游客可以点赞
             */
            TransitIntent.intentLoginActivity(mContext, null);
        }
    }


    /**
     * 海客新闻没有回复评论
     * <p>
     * 回复评论
     */
    private void sendReplyComment(String content, LiveMessageBean fromLiveMessageBean) {
        if (UserData.getUserInfo() == null) {
            return;
        }
        LiveMessageBean liveMessageBean = new LiveMessageBean();
        liveMessageBean.setLiveId(roomId);
        liveMessageBean.setBarrageType(BARRAGE_TYPE_REPLY);
        liveMessageBean.setChatroomId(roomId);
        liveMessageBean.setProductCode("PRD002");
        liveMessageBean.setSourceType("SUT02");
        liveMessageBean.setLiveName(liveName);
        String mediaType = UserData.getUserInfo().getMediaType();
        if ("ugc".equals(mediaType)) {
            liveMessageBean.setMediaId(UserData.getUserInfo().getMediaId());
        } else {
            liveMessageBean.setPgcId(UserData.getUserInfo().getMediaId());
        }
        liveMessageBean.setMediaType(mediaType);
        liveMessageBean.setMediaName(UserData.getUserInfo().getName());
        liveMessageBean.setMediaGender(UserData.getUserInfo().getGender());
        liveMessageBean.setMediaIcon(UserData.getUserInfo().getIcon());
        if ("1".equals(fromLiveMessageBean.getIsAuthor())) {
            liveMessageBean.setToMediaIsAuthor("1");
        }
        liveMessageBean.setToMediaId(fromLiveMessageBean.getMediaId());
        liveMessageBean.setToMediaType(fromLiveMessageBean.getMediaType());
        liveMessageBean.setToMediaName(fromLiveMessageBean.getMediaName());
        liveMessageBean.setBarrageContent(content);
        addMessage(liveMessageBean);
        getPresenter().sendMessage(BARRAGE_TYPE_REPLY, new Gson().toJson(liveMessageBean));
    }


    @Override
    public void setHistoryData(List<LiveMessageBean> lists) {
        if (lists != null && lists.size() > 0) {
            Iterator<LiveMessageBean> iterator = lists.iterator();
            while (iterator.hasNext()) {
                LiveMessageBean liveMessageBean = iterator.next();
                if (BARRAGE_TYPE_JOIN.equals(liveMessageBean.getBarrageType()) && TOURIST.equals(liveMessageBean.getMediaType())) {
                    iterator.remove();
                } else {
                    this.list.add(liveMessageBean);
                }
            }
//            this.list.addAll(lists);
            adapter.notifyDataSetChanged();
            handler.sendEmptyMessage(1);
        }
        //发送加入直播间
        if (shouldJoinLiveRoom) {
            sendMessage(BARRAGE_TYPE_JOIN, null, "0", null);
        }
    }


    private Handler handler = new Handler() {
        @Override
        public void handleMessage(android.os.Message msg) {
            if (msg.what == 1) {
                listView.smoothScrollToPosition(Integer.MAX_VALUE);
                new Thread() {
                    @Override
                    public void run() {
                        try {
                            Thread.sleep(1000);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        handler.sendEmptyMessage(2);
                    }
                }.start();
            } else if (msg.what == 2) {
                listView.setSelection(Integer.MAX_VALUE);
            }
        }
    };

    @Override
    public void setHistoryFail() {
        //发送加入直播间
        if (shouldJoinLiveRoom) {
            sendMessage(BARRAGE_TYPE_JOIN, null, "0", null);
        }
    }

    /**
     * 这里不加入点赞数，因为进入直播间返回的点赞数不正确，只有点赞后才正确，直播详情的点赞数够用了
     *
     * @param data
     */
    @Override
    public void sendMessageSuccess(LiveMessageBean data) {
//     viewPersonBeautify   在线人数 20221128 张威宇鹏讨论，最终直播的列表和详情全部用这个美化后的字段，不再使用这个onlineCount
        if (data != null && BARRAGE_TYPE_JOIN.equals(data.getBarrageType())) {
//            JsonObject onlineObject = new JsonParser().parse(data.getBarrageContent()).getAsJsonObject();
//            int onlineCount = onlineObject.get("onlineCount").getAsInt();
//            mActivity.personNum(onlineCount);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (isJoinLiveRoom) {
            isJoinLiveRoom = false;
        }
    }

    public void setItemClick(LiveMessageBean liveMessageBean, int position) {
        if (UserData.getUserInfo() != null) {
            String barrageType = liveMessageBean.getBarrageType();
            if ("1".equals(barrageType) || "2".equals(barrageType) || "3".equals(barrageType)) {
                if (StringUtil.setStrText(commentSwitch).equals("0")) {
                    ToastUtil.showShort("当前内容不支持评论");
                } else {
                    FragmentManager manager = getChildFragmentManager();//区分是v4的Fragment还是app包里面的
                    EditTextDialogLive editTextDialog = EditTextDialogLive.getEditTextDialogInstance().initView(mActivity, mActivity.tvSendComment, "@" + liveMessageBean.getMediaName());
                    editTextDialog.show(manager, "custom");
                    editTextDialog.setMyOnClickListener((text) -> sendReplyComment(text, liveMessageBean));
                }
            }
        } else {
            TransitIntent.intentLoginActivity(mContext, null);
        }
    }

    @Override
    public LiveCommentPresenter createPresenter() {
        return new LiveCommentPresenter();
    }

    @Override
    public LiveCommentModel createModel() {
        return new LiveCommentImpl();
    }
}
