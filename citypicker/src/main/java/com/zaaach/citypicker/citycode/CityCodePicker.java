package com.zaaach.citypicker.citycode;


import androidx.annotation.IdRes;
import androidx.annotation.StyleRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.zaaach.citypicker.LocationListener;
import com.zaaach.citypicker.model.CountryBean;

import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/6 17:52
 */
public class CityCodePicker {
    private static final String TAG = "CityPicker";

    private static CityCodePicker mInstance;
    private boolean is_location=true;

    private CityCodePicker() {
    }

    public static CityCodePicker getInstance() {
        if (mInstance == null) {
            synchronized (CityCodePicker.class) {
                if (mInstance == null) {
                    mInstance = new CityCodePicker();
                }
            }
        }
        return mInstance;
    }

    private FragmentManager mFragmentManager;
    private Fragment mTargetFragment;

    private boolean enableAnim;
    private int mAnimStyle;
    private OnCodePickListener mOnPickListener;
    private LocationListener locationListener;
    private CountryBean mCountry;
    public CityCodePicker setFragmentManager(FragmentManager fm) {
        this.mFragmentManager = fm;
        return this;
    }

    public CityCodePicker setTargetFragment(Fragment targetFragment) {
        this.mTargetFragment = targetFragment;
        return this;
    }

    /**
     * 设置动画效果
     *
     * @param animStyle
     * @return
     */
    public CityCodePicker setAnimationStyle(@StyleRes int animStyle) {
        this.mAnimStyle = animStyle;
        return this;
    }

    private int containerId;

    public CityCodePicker setContainer(@IdRes int containerId){
        this.containerId = containerId;
        return this;
    }

    private List<AddressDictionaryBean> countries;

    public CityCodePicker setCountries(List<AddressDictionaryBean> countries) {
        this.countries = countries;
        return this;
    }
    public CityCodePicker setLocalCountry(CountryBean country) {
        this.mCountry = country;
        return this;
    }
    /**
     * 启用动画效果，默认为false
     *
     * @param enable
     * @return
     */
    public CityCodePicker enableAnimation(boolean enable) {
        this.enableAnim = enable;
        return this;
    }

    /**
     * 设置选择结果的监听器
     *
     * @param listener
     * @return
     */
    public CityCodePicker setOnPickListener(OnCodePickListener listener) {
        this.mOnPickListener = listener;
        return this;
    }

    public CityCodePicker setLocationListener(LocationListener locationListener) {
        this.locationListener = locationListener;
        return this;
    }

    public void show() {
        if (mFragmentManager == null) {
            throw new UnsupportedOperationException("CityPicker：method setFragmentManager() must be called.");
        }
        FragmentTransaction ft = mFragmentManager.beginTransaction();
        final CityCodePickerDialogFragment cityPickerFragment =
                CityCodePickerDialogFragment.newInstance(enableAnim);
        cityPickerFragment.setCountries(countries);
        cityPickerFragment.setLocalCountry(mCountry);
        cityPickerFragment.setOnPickListener(mOnPickListener);
        cityPickerFragment.setLocation(is_location);
        cityPickerFragment.setLocationListener(locationListener);
        if (mTargetFragment != null) {
            cityPickerFragment.setTargetFragment(mTargetFragment, 0);
        }
        ft.add(containerId,cityPickerFragment).commit();
//        cityPickerFragment.show(ft, TAG);
    }

    public CityCodePicker isLocation(boolean is_location) {
        this.is_location=is_location;
        return this;
    }

}
