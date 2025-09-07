package com.zaaach.citypicker.citycode;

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
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.zaaach.citypicker.LocationListener;
import com.zaaach.citypicker.R;
import com.zaaach.citypicker.adapter.decoration.DividerItemDecoration;
import com.zaaach.citypicker.model.CountryBean;
import com.zaaach.citypicker.utils.StringUtil;
import com.zaaach.citypicker.utils.Utils;
import com.zaaach.citypicker.view.SideIndexBar;
import com.zaaach.citypicker.view.SideIndexBitmapBar;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/6 20:50
 */
public class CityCodePickerDialogFragment extends AppCompatDialogFragment implements TextWatcher,
        View.OnClickListener, SideIndexBar.OnIndexTouchedChangedListener, InnerCodeListener, CityCodeListAdapter.LocationListener {
    private View mContentView;
    private RecyclerView mRecyclerView;
    private View mEmptyView;
    private ImageView img_back;
    private TextView mOverlayTextView, tvTitle;
    private SideIndexBitmapBar mIndexBitmapBar;
    private SideIndexBar mIndexBar;
    private LinearLayoutManager mLayoutManager;
    private CityCodeListAdapter mAdapter;
    private List<AddressDictionaryBean> mResults;


    private boolean enableAnim = false;
    private int locateState;
    private OnCodePickListener mOnPickListener;
    private boolean location;
    private boolean isLocation;

    /**
     * 获取实例
     *
     * @param enable 是否启用动画效果
     * @return
     */
    public static CityCodePickerDialogFragment newInstance(boolean enable) {
        final CityCodePickerDialogFragment fragment = new CityCodePickerDialogFragment();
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

    }

    private List<AddressDictionaryBean> mCountries;
    private CountryBean mCountry;

    public void setCountries(List<AddressDictionaryBean> countries) {
        this.mCountries = countries;
        Collections.sort(mCountries, new Comparator<AddressDictionaryBean>() {
            @Override
            public int compare(AddressDictionaryBean lhs, AddressDictionaryBean rhs) {
                String s1 = lhs.getSection();
                String s2 = rhs.getSection();
                return Collator.getInstance(Locale.ENGLISH).compare(s1, s2);
            }
        });
    }

    public void setLocalCountry(CountryBean country) {
        this.mCountry = country;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        mContentView = inflater.inflate(R.layout.cp_dialog_city_code_picker, container, false);
        mRecyclerView = mContentView.findViewById(R.id.cp_city_recyclerview);
        mLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
        mRecyclerView.setLayoutManager(mLayoutManager);
        mRecyclerView.setHasFixedSize(true);
        mCountries.add(0, mCountries.get(0));
        mRecyclerView.addItemDecoration(new SectionItemCodeDecoration(getActivity(), mCountries), 0);
        mRecyclerView.addItemDecoration(new DividerItemDecoration(getActivity()), 1);
        mAdapter = new CityCodeListAdapter(getActivity(), mCountries, locateState);

        mAdapter.setInnerListener(this);
        mAdapter.setOnLocationListener(this);
        mAdapter.setLocation(mCountry);
        mAdapter.setLayoutManager(mLayoutManager);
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
        img_back = mContentView.findViewById(R.id.img_back);
        tvTitle = mContentView.findViewById(R.id.tv_title);
        StringUtil.setTypeFaceBold(tvTitle, getActivity());
//        tv_recommend_city = mContentView.findViewById(R.id.tv_recommend_city);
        img_back.setOnClickListener(this);
        mIndexBar = mContentView.findViewById(R.id.cp_side_index_bar);
        mIndexBitmapBar = mContentView.findViewById(R.id.cp_side_index_bitmap_bar);
        mIndexBar.setSideIndexBitmapBar(mIndexBitmapBar)
                .setOnIndexChangedListener(this);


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
            mEmptyView.setVisibility(View.GONE);
            mResults = mCountries;
            ((SectionItemCodeDecoration) (mRecyclerView.getItemDecorationAt(0))).setData(mResults);
            Utils.setIsSearch(false);
            mAdapter.updateData(mResults);
        } else {
            //开始数据库查找
            int size = mCountries.size();
            mResults = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                if (mCountries.get(i).getCountryCnName().contains(keyword)) {
                    mResults.add(mCountries.get(i));
                }
            }
            ((SectionItemCodeDecoration) (mRecyclerView.getItemDecorationAt(0))).setData(mResults);
            if (mResults == null || mResults.isEmpty()) {
                mEmptyView.setVisibility(View.VISIBLE);
            } else {
                mEmptyView.setVisibility(View.GONE);
                Utils.setIsSearch(true);
                mAdapter.updateData(mResults);
            }
        }
        mRecyclerView.scrollToPosition(0);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.img_back) {
            if (mOnPickListener != null) {
                mOnPickListener.onBack();
            }
            dismiss();
        }
    }

    @Override
    public void onIndexChanged(String index, int position) {
        //滚动RecyclerView到索引位置
        mAdapter.scrollToSection(index);
        mIndexBitmapBar.setVisibility(View.VISIBLE);
        mIndexBitmapBar.setIndexItem(index);
    }


    @Override
    public void dismiss(int position, AddressDictionaryBean data) {
        if (mOnPickListener != null) {
            mOnPickListener.onPick(position, data);
        }
    }

    public void setOnPickListener(OnCodePickListener listener) {
        this.mOnPickListener = listener;
    }

    public void setLocation(boolean location) {
        this.isLocation = location;

    }

    @Override
    public void onLocation() {
        if (mOnPickListener != null) {
            mOnPickListener.pickLocationAddress();
        }
    }


}
