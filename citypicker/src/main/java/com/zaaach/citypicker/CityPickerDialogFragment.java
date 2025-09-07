package com.zaaach.citypicker;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zaaach.citypicker.adapter.CityListAdapter;
import com.zaaach.citypicker.adapter.InnerListener;
import com.zaaach.citypicker.adapter.OnPickListener;
import com.zaaach.citypicker.adapter.decoration.DividerItemDecoration;
import com.zaaach.citypicker.adapter.decoration.SectionItemDecoration;
import com.zaaach.citypicker.db.DBManager;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.model.CountryBean;
import com.zaaach.citypicker.utils.Utils;
import com.zaaach.citypicker.view.SideIndexBar;
import com.zaaach.citypicker.view.SideIndexBitmapBar;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/6 20:50
 */
public class CityPickerDialogFragment extends AppCompatDialogFragment implements TextWatcher,
        View.OnClickListener, SideIndexBar.OnIndexTouchedChangedListener, InnerListener {
    private View mContentView;
    private RecyclerView mRecyclerView;
    private View mEmptyView;
    private TextView mOverlayTextView;
    private SideIndexBar mIndexBar;
    private SideIndexBitmapBar mIndexBitmapBar;
    private EditText mSearchBox;
    private LinearLayout mCancelBtn;
    private ImageView mClearAllBtn;
//    private LinearLayout llLocation;
//    private TextView tvLocation;

    private LinearLayoutManager mLayoutManager;
    private CityListAdapter mAdapter;
    private List<City> mAllCities;
    private List<City> mResults;

    private DBManager dbManager;

    private boolean enableAnim = false;
    private int locateState;
    private OnPickListener mOnPickListener;
    private boolean location;
    private boolean isLocation;
    private List<City> mHotCities;
    private CountryBean countryBean;

    /**
     * 获取实例
     *
     * @param enable 是否启用动画效果
     * @return
     */
    public static CityPickerDialogFragment newInstance(boolean enable) {
        final CityPickerDialogFragment fragment = new CityPickerDialogFragment();
        Bundle args = new Bundle();
        args.putBoolean("cp_enable_anim", enable);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle args = getArguments();
        if (args != null) {
            enableAnim = args.getBoolean("cp_enable_anim");
        }

        dbManager = new DBManager(getContext());
        dbManager.saveCountries(countries);
        mAllCities = dbManager.getAllCities();
        mAllCities.add(0, mAllCities.get(0));
        mAllCities.add(1, mAllCities.get(1));
        mAllCities.add(2, mAllCities.get(2));
        mAllCities.add(3, mAllCities.get(3));
        mResults = mAllCities;
    }

    private List<City> countries;

    public void setCountries(List<City> countries) {
        this.countries = countries;
    }

    public void setHotCountries(List<City> countries) {
        this.mHotCities = countries;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        mContentView = inflater.inflate(R.layout.cp_dialog_city_picker, container, false);
        mRecyclerView = mContentView.findViewById(R.id.cp_city_recyclerview);
        mLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
        mRecyclerView.setLayoutManager(mLayoutManager);
        mRecyclerView.setHasFixedSize(true);
        mRecyclerView.addItemDecoration(new SectionItemDecoration(getActivity(), mAllCities), 0);
        mRecyclerView.addItemDecoration(new DividerItemDecoration(getActivity()), 1);
        mAdapter = new CityListAdapter(getActivity(), mAllCities, mHotCities, locateState);
        mAdapter.setInnerListener(this);
        mAdapter.setOnPickListener(mOnPickListener);
        mAdapter.setLayoutManager(mLayoutManager);
        mAdapter.setLocationCountry(countryBean);
        mRecyclerView.setAdapter(mAdapter);
        mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                //确保定位城市能正常刷新
                if (newState == RecyclerView.SCROLL_STATE_IDLE) {
                    mAdapter.refreshLocationItem();
                }
            }
        });

        mEmptyView = mContentView.findViewById(R.id.cp_empty_view);
        mOverlayTextView = mContentView.findViewById(R.id.cp_overlay);

        mIndexBar = mContentView.findViewById(R.id.cp_side_index_bar);
        mIndexBitmapBar = mContentView.findViewById(R.id.cp_side_index_bitmap_bar);
        mIndexBar.setSideIndexBitmapBar(mIndexBitmapBar)
                .setOnIndexChangedListener(this);
        mSearchBox = mContentView.findViewById(R.id.cp_search_box);
        mSearchBox.addTextChangedListener(this);

        mCancelBtn = mContentView.findViewById(R.id.ll_back);
        mClearAllBtn = mContentView.findViewById(R.id.iv_cancel);
        mCancelBtn.setOnClickListener(this);
        mClearAllBtn.setOnClickListener(this);

//        llLocation = mContentView.findViewById(R.id.ll_location);
//        llLocation.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (mOnPickListener != null) {
//                    mOnPickListener.pickLocationAddress();
//                }
//            }
//        });
//        tvLocation = mContentView.findViewById(R.id.tv_location);

//        if (isLocation) {
//            llLocation.setVisibility(View.VISIBLE);
//        } else {
//            llLocation.setVisibility(View.GONE);
//        }

//        if (locationListener != null) {
//            if (TextUtils.isEmpty(locationListener.onLocation())) {
//                llLocation.setVisibility(View.GONE);
//            } else {
//                tvLocation.setText("当前定位地点 " + locationListener.onLocation());
//                if (llLocation.getVisibility() == View.VISIBLE) {
//                    llLocation.setVisibility(View.VISIBLE);
//                }
//            }
//        }


        return mContentView;
    }

    private LocationListener locationListener;

    public void setLocationListener(LocationListener locationListener) {
        this.locationListener = locationListener;
    }

    @NonNull
    @Override
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialog = super.onCreateDialog(savedInstanceState);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            window.setBackgroundDrawableResource(android.R.color.transparent);
            window.setLayout(WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT);
        }
        return dialog;
    }

    /**
     * 搜索框监听
     */
    @Override
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
    }

    @Override
    public void onTextChanged(CharSequence s, int start, int before, int count) {
    }

    @Override
    public void afterTextChanged(Editable s) {
        String keyword = s.toString();
        if (TextUtils.isEmpty(keyword)) {
//            if (isLocation) {
//                llLocation.setVisibility(View.VISIBLE);
//            } else {
//                llLocation.setVisibility(View.GONE);
//            }
            Utils.setIsSearch(false);
            mClearAllBtn.setVisibility(View.GONE);
            mEmptyView.setVisibility(View.GONE);
            mResults = mAllCities;
            ((SectionItemDecoration) (mRecyclerView.getItemDecorationAt(0))).setData(mResults);
            mAdapter.updateData(mResults);
        } else {
//            llLocation.setVisibility(View.GONE);
            Utils.setIsSearch(true);
            mClearAllBtn.setVisibility(View.VISIBLE);
            //开始数据库查找
            mResults = dbManager.searchCity(keyword);
            ((SectionItemDecoration) (mRecyclerView.getItemDecorationAt(0))).setData(mResults);
            if (mResults == null || mResults.isEmpty()) {
                mEmptyView.setVisibility(View.VISIBLE);
            } else {
                mEmptyView.setVisibility(View.GONE);
                mAdapter.updateData(mResults);
            }
        }
        mRecyclerView.scrollToPosition(0);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.ll_back) {
            Utils.setIsSearch(false);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else if (id == R.id.iv_cancel) {
            mSearchBox.setText("");
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Utils.setIsSearch(false);
    }

    @Override
    public void onIndexChanged(String index, int position) {
        //滚动RecyclerView到索引位置
        mAdapter.scrollToSection(index);
        mIndexBitmapBar.setVisibility(View.VISIBLE);
        mIndexBitmapBar.setIndexItem(index);

    }

    @Override
    public void dismiss(int position, City data) {
//        dismiss();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            InputMethodManager imm = (InputMethodManager) activity.getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.hideSoftInputFromWindow(mSearchBox.getWindowToken(), 0);
            }
        }
        if (mOnPickListener != null) {
            mOnPickListener.onPick(position, data);
        }
    }

    @Override
    public void locate() {
        if (mOnPickListener != null) {
            mOnPickListener.onLocate();
        }
    }

    public void setOnPickListener(OnPickListener listener) {
        this.mOnPickListener = listener;
    }

    public void setLocation(boolean location) {
        this.isLocation = location;
    }

    public void setLocationCity(CountryBean countryCodeBean) {
        this.countryBean = countryCodeBean;
    }

    public void setReLocationCity(CountryBean countryCodeBean) {
        mAdapter.setLocationCountry(countryCodeBean);
    }
}
