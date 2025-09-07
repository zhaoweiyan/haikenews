package com.zaaach.citypicker.citycode;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zaaach.citypicker.R;
import com.zaaach.citypicker.adapter.CityListAdapter;
import com.zaaach.citypicker.adapter.GridListAdapter;
import com.zaaach.citypicker.adapter.InnerListener;
import com.zaaach.citypicker.adapter.OnPickListener;
import com.zaaach.citypicker.adapter.decoration.GridSpacingItemDecoration;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.model.CountryBean;
import com.zaaach.citypicker.model.LocateState;
import com.zaaach.citypicker.utils.StringUtil;
import com.zaaach.citypicker.utils.Utils;
import com.zaaach.citypicker.view.AutoFitTextView;

import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/5 12:06
 */
public class CityCodeListAdapter extends RecyclerView.Adapter<CityCodeListAdapter.BaseViewHolder> {
    private static final int VIEW_TYPE_LOCATION = 10;
    private Context mContext;
    private List<AddressDictionaryBean> mData;
    private int locateState;
    private InnerCodeListener mInnerListener;
    private LinearLayoutManager mLayoutManager;
    private boolean stateChanged;
    private CountryBean strLocation;
    private OnPickListener mOnPickListener;
    private String pinyin;

    public CityCodeListAdapter(Context context, List<AddressDictionaryBean> data, int state) {
        this.mData = data;
        this.mContext = context;
        this.locateState = state;
    }


    public void setLocation(CountryBean location) {
        this.strLocation = location;
    }

    public void setLayoutManager(LinearLayoutManager manager) {
        this.mLayoutManager = manager;
    }

    public void updateData(List<AddressDictionaryBean> data) {
        this.mData = data;
        notifyDataSetChanged();
    }

    public void refreshLocationItem() {
        //如果定位城市的item可见则进行刷新
        if (stateChanged && mLayoutManager.findFirstVisibleItemPosition() == 0) {
            stateChanged = false;
            notifyItemChanged(0);
        }
    }

    /**
     * 滚动RecyclerView到索引位置
     *
     * @param index
     */
    public void scrollToSection(String index) {
        if (mData == null || mData.isEmpty()) {
            return;
        }
        if (TextUtils.isEmpty(index)) {
            return;
        }
        int size = mData.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(index.substring(0, 1), mData.get(i).getSection().substring(0, 1))) {
                if (mLayoutManager != null) {
                    mLayoutManager.scrollToPositionWithOffset(i, 0);
                    if (TextUtils.equals(index.substring(0, 1), "定")) {
                        //防止滚动时进行刷新
                        new Handler().postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                if (stateChanged) {
                                    notifyItemChanged(0);
                                }
                            }
                        }, 1000);
                    }
                    return;
                }
            }
        }
    }

    @Override
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view;
        switch (viewType) {
            case VIEW_TYPE_LOCATION:
                view = LayoutInflater.from(mContext).inflate(R.layout.cp_code_recommend_layout, parent, false);
                return new LocationViewHolder(view);
            default:
                view = LayoutInflater.from(mContext).inflate(R.layout.cp_code_item_layout, parent, false);
                return new DefaultViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        if (holder == null) {
            return;
        }
        if (holder instanceof DefaultViewHolder) {
            final int pos = holder.getAdapterPosition();
            final AddressDictionaryBean data = mData.get(pos);
            if (data == null) return;
            ((DefaultViewHolder) holder).tv_country.setText(data.getCountryCnName());
            ((DefaultViewHolder) holder).tv_country_code.setText("+" + data.getPhoneCode());
            ((DefaultViewHolder) holder).ll_country.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (mInnerListener != null) {
                        mInnerListener.dismiss(pos, data);
                    }
                }
            });
        }
        //定位城市
        if (holder instanceof LocationViewHolder) {
            int pos = holder.getAdapterPosition();

            if (strLocation == null) return;

            StringUtil.setTypeFaceBold(((LocationViewHolder) holder).tv_recommend, mContext);
            ((LocationViewHolder) holder).tv_country.setText(String.valueOf(strLocation.getCountryName()));
            ((LocationViewHolder) holder).tv_country_code.setText("+" + String.valueOf(strLocation.getPhoneCode()));

             AddressDictionaryBean finalData = new AddressDictionaryBean();
             finalData.setCodeTwo(String.valueOf(strLocation.getCountryCode2()));
             finalData.setCountryCnName(String.valueOf(strLocation.getCountryName()));
             finalData.setPhoneCode(String.valueOf(strLocation.getPhoneCode()));

            ((LocationViewHolder) holder).ll_country.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (mInnerListener != null) {
                        mInnerListener.dismiss(pos, finalData);
                    }
                }
            });
        }
    }

    @Override
    public int getItemCount() {
        return mData == null ? 0 : mData.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (!Utils.getIsSearch()) {
            if (position == 0) {
                return VIEW_TYPE_LOCATION;
            }
        }
        return super.getItemViewType(position);
    }

    public void setInnerListener(InnerCodeListener listener) {
        this.mInnerListener = listener;
    }

    static class BaseViewHolder extends RecyclerView.ViewHolder {
        BaseViewHolder(View itemView) {
            super(itemView);
        }
    }

    public static class DefaultViewHolder extends BaseViewHolder {
        LinearLayout ll_country;
        TextView tv_country;
        TextView tv_country_code;

        DefaultViewHolder(View itemView) {
            super(itemView);
            ll_country = itemView.findViewById(R.id.ll_country);
            tv_country = itemView.findViewById(R.id.tv_country);
            tv_country_code = itemView.findViewById(R.id.tv_country_code);
        }
    }

    public static class LocationViewHolder extends BaseViewHolder {
        LinearLayout ll_country;
        TextView tv_recommend;
        TextView tv_country;
        TextView tv_country_code;

        LocationViewHolder(View itemView) {
            super(itemView);
            ll_country = itemView.findViewById(R.id.ll_country);
            tv_country = itemView.findViewById(R.id.tv_country);
            tv_recommend = itemView.findViewById(R.id.tv_recommend);
            tv_country_code = itemView.findViewById(R.id.tv_country_code);
            ll_country.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    if (listener != null) {
                        listener.onLocation();
                    }
                }
            });
        }
    }

    private static LocationListener listener;

    public void setOnLocationListener(LocationListener listener) {
        this.listener = listener;
    }

    public interface LocationListener {
        void onLocation();
    }
}
