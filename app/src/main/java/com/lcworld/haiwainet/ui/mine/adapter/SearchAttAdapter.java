package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.widget.mediainfoview.AttMediaInfoView;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;

import java.util.List;


/**
 * @Author: Bro0cL
 */
public class SearchAttAdapter extends RecyclerView.Adapter<SearchAttAdapter.BaseViewHolder> {

    private ContentServiceBusiness business;
    private Context mContext;
    private List<Object> attList;
    private int VIEWHEADER = 1001;
    private String searchText;
    private String type;
    private ISelectHuatiListner iSelectHuatiListner;
    private boolean hasMyAttData = false;

    public SearchAttAdapter(List<Object> list, ContentServiceBusiness business, Context context, String type) {
        this.attList = list;
        this.business = business;
        this.mContext = context;
        this.type = type;
    }

    @Override
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view;
        if (viewType == VIEWHEADER) {
            view = LayoutInflater.from(mContext).inflate(R.layout.header_my_attention, parent, false);
            return new DefaultViewHolder(view);
        } else {
            view = LayoutInflater.from(mContext).inflate(R.layout.item_my_att, parent, false);
            return new HuatiViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        if (holder == null) {
            return;
        }
        if (holder instanceof HuatiViewHolder) {
            if (hasMyAttData) {
                ((HuatiViewHolder) holder).setData(attList.get(position - 1), position - 1, mContext);
            } else {
                ((HuatiViewHolder) holder).setData(attList.get(position), position, mContext);
            }
        }
    }

    @Override
    public int getItemCount() {
        return hasMyAttData ? attList.size() + 1 : attList.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (hasMyAttData && position == 0) {
            return VIEWHEADER;
        }
        return super.getItemViewType(position);

    }

    public void setSearchText(String searchText) {
        this.searchText = searchText;
    }

    public void hasMyAtt(boolean hasMyAttData) {
        this.hasMyAttData = hasMyAttData;
    }

    static class BaseViewHolder extends RecyclerView.ViewHolder {
        BaseViewHolder(View itemView) {
            super(itemView);
        }
    }

    public class HuatiViewHolder extends BaseViewHolder {
        private AttMediaInfoView attMediainfo;

        HuatiViewHolder(View itemView) {
            super(itemView);
            attMediainfo = itemView.findViewById(R.id.att_mediainfo);
        }

        public void setData(Object huatiBean, int position, Context mContext) {
            attMediainfo.setKeyWord(searchText, position, type);
            attMediainfo.setBusiness(business, null);
            attMediainfo.setAtt(huatiBean, searchText);
            attMediainfo.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (iSelectHuatiListner != null)
                        iSelectHuatiListner.onSelectHuati(huatiBean);
                }
            });
//            if (canClickBack) {
//                //这里不能点击，是为了setOnItemClickListener可以点击
                attMediainfo.lins_info.setClickable(false);
               attMediainfo.setAttentionVisibility(View.GONE);
//            } else {
//                holder.attMediainfo.lins_info.setClickable(true);
//                holder.attMediainfo.setAttentionVisibility(View.VISIBLE);
//            }

        }
    }

    public class DefaultViewHolder extends BaseViewHolder {
        DefaultViewHolder(View itemView) {
            super(itemView);
        }
    }

    public interface ISelectHuatiListner {
        void onSelectHuati(Object huati);
    }

    public void setOnSelectHuati(ISelectHuatiListner iSelectHuatiListner) {
        this.iSelectHuatiListner = iSelectHuatiListner;
    }
}
