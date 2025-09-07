package com.lcworld.haiwainet.framework.widget;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;

import com.google.gson.Gson;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataBean;
import com.lcworld.haiwainet.ui.main.bean.ShieldItemDataResponse;
import com.lcworld.haiwainet.ui.nearby.listener.ShieldListener;
import com.zhy.view.flowlayout.FlowLayout;
import com.zhy.view.flowlayout.TagAdapter;
import com.zhy.view.flowlayout.TagFlowLayout;
import com.zhy.view.flowlayout.TagView;

import java.util.ArrayList;
import java.util.List;

import rx.Subscriber;

public class ShieldDialog extends Dialog {
    private ShieldListener listener;
    private TextView confirm;
    private Context context;
    private List<String> keywords = new ArrayList<>();
    private List<Integer> uninterestedCodes = new ArrayList<>();
    private String contentId;
    private String contentType;
    private int position;
    private List<ShieldItemDataBean> data = new ArrayList<>();
    private TextView tvShield;


    public ShieldDialog(Context context) {
        super(context);
        this.context = context;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_news_more);
        confirm = findViewById(R.id.unInterest);
        tvShield = findViewById(R.id.tv_shield);
        StringUtil.setTypeFaceBold(tvShield,context);
        final TagFlowLayout tagFlowLayout = findViewById(R.id.id_flowlayout);
        final List<String> wordList = new ArrayList<>();
        String shieldItemData = SharedPrefHelper.getInstance(context).getShieldItemData();
        if (shieldItemData == null) {
            return;
        }
        ShieldItemDataResponse response = new Gson().fromJson(shieldItemData, ShieldItemDataResponse.class);

        if (response.getData() == null) {
            return;
        }else {
            data.addAll(response.getData());
        }
        for (ShieldItemDataBean bean : data) {
            wordList.add(bean.getUninterestedItemName());
        }
        tagFlowLayout.setAdapter(new TagAdapter<String>(wordList) {
            @Override
            public View getView(FlowLayout parent, int position, String s) {
                TextView tv = (TextView) LayoutInflater.from(context).inflate(R.layout.item_more_keyword,
                        tagFlowLayout, false);
                tv.setText(s);
                return tv;
            }
        });
        tagFlowLayout.setOnTagClickListener(new TagFlowLayout.OnTagClickListener() {
            @Override
            public boolean onTagClick(View view, int position, FlowLayout parent) {
                TextView textView = (TextView) ((TagView) view).getChildAt(0);
                if (!keywords.contains(wordList.get(position))) {
                    textView.setTextColor(Color.parseColor("#1E87FF"));
                    textView.setBackgroundResource(R.drawable.bg_more_tag_selected);
                    keywords.add(wordList.get(position));
                    uninterestedCodes.add(data.get(position).getUninterestedItemCode());
                } else {
                    textView.setTextColor(Color.parseColor("#A0A3AF"));
                    textView.setBackgroundResource(R.drawable.bg_more_tag_normal);
                    keywords.remove(wordList.get(position));
                    uninterestedCodes.remove((Integer) data.get(position).getUninterestedItemCode());
                }
                if (keywords.size() == 0) {
                    confirm.setText("不感兴趣");
                } else {
                    confirm.setText("确定");
                }
                return false;
            }
        });
        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (keywords.size() == 0) {
                    keywords.add("不感兴趣");
                    uninterestedCodes.add(0);
                }
                confirm();
            }
        });
    }

    public void setContentId(String contentId,String contentType,int position ) {
        this.contentId = contentId;
        this.contentType = contentType;
        this.position = position;
    }


    public void setShieldListener(ShieldListener listener) {
        this.listener = listener;
    }

    private void confirm() {
        StringBuilder words = new StringBuilder();
        StringBuilder codes = new StringBuilder();
        for (int i = 0; i < keywords.size(); i++) {
            if (i == 0) {
                words.append(keywords.get(0));
                codes.append(uninterestedCodes.get(0));
            } else {
                words.append(",");
                words.append(keywords.get(i));
                codes.append(",");
                codes.append(uninterestedCodes.get(i));
            }
        }
        newsUninterest(words.toString(), codes.toString());
    }

    private void newsUninterest(String myKeywords, String codes) {
        RetrofitUtils.newsUninterest(contentId,contentType, myKeywords, codes).subscribe(new Subscriber<BaseResponse>() {
            @Override
            public void onCompleted() {
            }

            @Override
            public void onError(Throwable e) {
            }

            @Override
            public void onNext(BaseResponse mResponse) {
                if (mResponse == null) {
                    return;
                }
                if (!"200".equals(mResponse.getCode())) {
                    ToastUtil.showShort(mResponse.getMessage());
                    return;
                }
//                EventBus.getDefault().post(new MessageEvent(MessageEvent.NOINTEREST_NEWS_LIST, position + "", contentId));
                if (listener != null) {
                    listener.shield(position);
                }
                dismiss();
            }
        });
    }
}
