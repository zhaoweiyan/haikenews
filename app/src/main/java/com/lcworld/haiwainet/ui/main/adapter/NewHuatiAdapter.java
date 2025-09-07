package com.lcworld.haiwainet.ui.main.adapter;

import android.content.Context;
import android.location.Location;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.network.BaseDataResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.response.SearchHotKeyResponse;
import com.lcworld.haiwainet.ui.main.activity.HuatiActivity;
import com.lcworld.haiwainet.ui.main.bean.HuatiBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

import cn.jzvd.JzvdStd;


/**
 * @Author: Bro0cL
 */
public class NewHuatiAdapter extends RecyclerView.Adapter<NewHuatiAdapter.BaseViewHolder> {

    private Context mContext;
    private List<HuatiBean> huatiBeanList;
    private int VIEWHEADER = 1001;
    private String searchText;
    private ISelectHuatiListner iSelectHuatiListner;

    public NewHuatiAdapter(List<HuatiBean> list, Context context) {
        this.mContext = context;
        this.huatiBeanList = list;
    }

    @Override
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view;
        if (viewType == VIEWHEADER) {
            view = LayoutInflater.from(mContext).inflate(R.layout.header_huati, parent, false);
            return new DefaultViewHolder(view);
        } else {
            view = LayoutInflater.from(mContext).inflate(R.layout.item_huati, parent, false);
            return new HuatiViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        if (holder == null) {
            return;
        }
        if (holder instanceof HuatiViewHolder) {
            ((HuatiViewHolder) holder).setData(huatiBeanList.get(position), position, mContext);
        } else {
            ((DefaultViewHolder) holder).setData(searchText, mContext);
        }
    }

    @Override
    public int getItemCount() {
        return huatiBeanList == null||huatiBeanList.size()==0 ? 1 : huatiBeanList.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (huatiBeanList == null||huatiBeanList.size()==0) {
            return VIEWHEADER;
        }
        return super.getItemViewType(position);

    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    static class BaseViewHolder extends RecyclerView.ViewHolder {
        BaseViewHolder(View itemView) {
            super(itemView);
        }
    }

    public class HuatiViewHolder extends BaseViewHolder {
        private LinearLayout llHuati;
        private TextView tvHuatiTitle;
        private TextView tvHuatiContent;
        private RoundAngleImageView ivHuati;

        HuatiViewHolder(View itemView) {
            super(itemView);
            llHuati = itemView.findViewById(R.id.ll_huati);
            tvHuatiTitle = itemView.findViewById(R.id.tv_huati_title);
            tvHuatiContent = itemView.findViewById(R.id.tv_huati_content);
            ivHuati = itemView.findViewById(R.id.iv_huati);
        }

        public void setData(HuatiBean huatiBean, int position, Context mContext) {
            tvHuatiContent.setText(huatiBean.getContentCount() + "人讨论");
            tvHuatiTitle.setText(huatiBean.getTitle());
            StringUtil.setTypeFaceBold(tvHuatiTitle, mContext);
            if (!TextUtils.isEmpty(huatiBean.getCover())) {
                GlideUtil.showImage(huatiBean.getCover(), ivHuati);
            } else {
                Glide.with(SoftApplication.softApplication).load(R.mipmap.huati_moren).into(ivHuati);
            }

            llHuati.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (iSelectHuatiListner != null) {
                        iSelectHuatiListner.onSelectHuati(huatiBean);
                    }
                }
            });
        }
    }

    public class DefaultViewHolder extends BaseViewHolder {
        private TextView tvHuatiTitle;
        private LinearLayout llItemHuati;

        DefaultViewHolder(View itemView) {
            super(itemView);
            tvHuatiTitle = itemView.findViewById(R.id.tv_huati_title);
            llItemHuati = itemView.findViewById(R.id.ll_item_huati);
        }

        public void setData(String etSearchString, Context mContext) {
            tvHuatiTitle.setText(StringUtil.setStrText(etSearchString));
            StringUtil.setTypeFaceBold(tvHuatiTitle, mContext);

            llItemHuati.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String title = StringUtil.setStrText(etSearchString) + "";
                    Location locations = UNBDLocationUtil.getInstance().getLocations(mContext);
                    createHuati(title, locations.getLongitude(), locations.getLatitude());
                }
            });
        }

        private void createHuati(String title, double longitude, double latitude) {
            RetrofitUtils.getBaseAppInstance().createHuati(title, "", longitude, latitude).subscribe(new RxSubscriberCallBack<BaseDataResponse<HuatiBean>>(null) {

                @Override
                public void onFailed(String message) {
                    return;
                }

                @Override
                public void onSuccess(BaseDataResponse<HuatiBean> mResponse) {
                    if (iSelectHuatiListner != null) {
                        iSelectHuatiListner.onSelectHuati(mResponse.getData());
                    }
                }
            });
        }
    }

    public interface ISelectHuatiListner {
        void onSelectHuati(HuatiBean huati);
    }

    public void setOnSelectHuati(ISelectHuatiListner iSelectHuatiListner) {
        this.iSelectHuatiListner = iSelectHuatiListner;
    }
}
