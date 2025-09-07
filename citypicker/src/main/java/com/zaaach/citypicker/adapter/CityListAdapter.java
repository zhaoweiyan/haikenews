package com.zaaach.citypicker.adapter;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zaaach.citypicker.R;
import com.zaaach.citypicker.adapter.decoration.GridItemDecoration;
import com.zaaach.citypicker.citycode.CityCodeListAdapter;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.model.CountryBean;
import com.zaaach.citypicker.utils.StringUtil;
import com.zaaach.citypicker.utils.Utils;

import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/5 12:06
 */
public class CityListAdapter extends RecyclerView.Adapter<CityListAdapter.BaseViewHolder> {
    private static final int VIEW_TYPE_RECOMMEND = 10;
    private static final int VIEW_TYPE_RECOMMEND_CITY = 11;
    private static final int VIEW_TYPE_HOT_TITLE = 12;
    private static final int VIEW_TYPE_HOT_CITY = 13;

    private Context mContext;
    private List<City> mData;
    private int locateState;
    private InnerListener mInnerListener;
    private LinearLayoutManager mLayoutManager;
    private boolean stateChanged;
    private CountryBean countryBean;
    private List<City> mHotData;
    private OnPickListener mOnPickListener;

    public CityListAdapter(Context context, List<City> data, List<City> hotData, int state) {
        this.mData = data;
        this.mContext = context;
        this.mHotData = hotData;
        this.locateState = state;
    }

    public void setLayoutManager(LinearLayoutManager manager) {
        this.mLayoutManager = manager;
    }

    public void updateData(List<City> data) {
        this.mData = data;
        notifyDataSetChanged();
    }

    public void setLocationCountry(CountryBean countryCodeBean) {
        this.countryBean = countryCodeBean;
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
        if (viewType == VIEW_TYPE_RECOMMEND) {
            view = LayoutInflater.from(mContext).inflate(R.layout.cp_recommend_title_layout, parent, false);
            return new RecommentTitleViewHolder(view);
        } else if (viewType == VIEW_TYPE_RECOMMEND_CITY) {
            view = LayoutInflater.from(mContext).inflate(R.layout.cp_recommend_item_layout, parent, false);
            return new RecommentCityViewHolder(view);
        } else if (viewType == VIEW_TYPE_HOT_TITLE) {
            view = LayoutInflater.from(mContext).inflate(R.layout.cp_hot_title_layout, parent, false);
            return new HotTitleViewHolder(view);
        } else if (viewType == VIEW_TYPE_HOT_CITY) {
            view = LayoutInflater.from(mContext).inflate(R.layout.cp_list_item_hot_layout, parent, false);
            return new HotCityViewHolder(view);
        } else {
            view = LayoutInflater.from(mContext).inflate(R.layout.cp_list_item_default_layout, parent, false);
            return new DefaultViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        if (holder == null) {
            return;
        }
        if (holder instanceof RecommentCityViewHolder) {
            int pos = holder.getAdapterPosition();
            City city=new City();
            if(countryBean==null){
                return;
            }

            city.setCountryId(String.valueOf(countryBean.getCountryCode2()));
            city.setName(String.valueOf(countryBean.getCountryName()));
            ((RecommentCityViewHolder) holder).name.setText(String.valueOf(countryBean.getCountryName()));
            ((RecommentCityViewHolder) holder).name.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (mInnerListener != null) {
                        mInnerListener.dismiss(pos, city);
                    }
                }
            });
        }
        if (holder instanceof RecommentTitleViewHolder) {
            ((RecommentTitleViewHolder) holder).ll_location.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (mOnPickListener != null) {
                        mOnPickListener.pickLocationAddress();
                    }
                }
            });
            StringUtil.setTypeFaceBold(((RecommentTitleViewHolder) holder).tv_recommend, mContext);
        }
        if (holder instanceof HotTitleViewHolder) {
            StringUtil.setTypeFaceBold(((HotTitleViewHolder) holder).tv_recommend, mContext);
        }
        if (holder instanceof HotCityViewHolder) {
            final int pos = holder.getAdapterPosition();
            final City data = mData.get(pos);
            if (data == null) return;
            GridListAdapter mAdapter = new GridListAdapter(mContext, mHotData);
            mAdapter.setInnerListener(new InnerListener() {
                @Override
                public void dismiss(int position, City data) {
                    if (mInnerListener != null) {
                        mInnerListener.dismiss(pos, data);
                    }
                }

                @Override
                public void locate() {

                }
            });
            ((HotCityViewHolder) holder).mRecyclerView.setAdapter(mAdapter);
        }
        if (holder instanceof DefaultViewHolder) {
            final int pos = holder.getAdapterPosition();
            final City data = mData.get(pos);
            if (data == null) {
                return;
            }
            ((DefaultViewHolder) holder).name.setText(data.getName());
            ((DefaultViewHolder) holder).name.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (mInnerListener != null) {
                        mInnerListener.dismiss(pos, data);
                        Utils.setIsSearch(false);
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
                return VIEW_TYPE_RECOMMEND;
            }
            if (position == 1) {
                return VIEW_TYPE_RECOMMEND_CITY;
            }
            if (position == 2) {
                return VIEW_TYPE_HOT_TITLE;
            }
            if (position == 3) {
                return VIEW_TYPE_HOT_CITY;
            }
        }
        return super.getItemViewType(position);
    }

    public void setInnerListener(InnerListener listener) {
        this.mInnerListener = listener;
    }

    static class BaseViewHolder extends RecyclerView.ViewHolder {
        BaseViewHolder(View itemView) {
            super(itemView);
        }
    }

    public static class DefaultViewHolder extends BaseViewHolder {
        TextView name;

        DefaultViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.cp_list_item_name);
        }
    }

    public static class RecommentTitleViewHolder extends BaseViewHolder {
        LinearLayout ll_location;
        TextView tv_recommend;

        RecommentTitleViewHolder(View itemView) {
            super(itemView);
            ll_location = itemView.findViewById(R.id.ll_location);
            tv_recommend = itemView.findViewById(R.id.tv_recommend);
        }
    }

    public static class RecommentCityViewHolder extends BaseViewHolder {
        TextView name;

        RecommentCityViewHolder(View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.cp_gird_item_name);
        }
    }

    public static class HotTitleViewHolder extends BaseViewHolder {
        TextView tv_recommend;

        HotTitleViewHolder(View itemView) {
            super(itemView);
            tv_recommend = itemView.findViewById(R.id.tv_recommend);
        }
    }

    public static class HotCityViewHolder extends BaseViewHolder {
        RecyclerView mRecyclerView;

        HotCityViewHolder(View itemView) {
            super(itemView);
            mRecyclerView = itemView.findViewById(R.id.cp_hot_list);
            mRecyclerView.setHasFixedSize(true);
            mRecyclerView.setLayoutManager(new GridLayoutManager(itemView.getContext(),
                    GridListAdapter.SPAN_COUNT, LinearLayoutManager.VERTICAL, false));
            int space = itemView.getContext().getResources().getDimensionPixelSize(R.dimen.cp_grid_item_space);
            mRecyclerView.addItemDecoration(new GridItemDecoration(GridListAdapter.SPAN_COUNT,
                    space));
        }
    }

    public void setOnPickListener(OnPickListener listener) {
        this.mOnPickListener = listener;
    }
}