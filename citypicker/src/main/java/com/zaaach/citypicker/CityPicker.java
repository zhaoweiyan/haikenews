package com.zaaach.citypicker;


import androidx.annotation.IdRes;
import androidx.annotation.StyleRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.zaaach.citypicker.adapter.OnPickListener;
import com.zaaach.citypicker.model.City;
import com.zaaach.citypicker.model.CountryBean;

import java.util.List;

/**
 * @Author: Bro0cL
 * @Date: 2018/2/6 17:52
 */
public class CityPicker {
    private static final String TAG = "CityPicker";

    private static CityPicker mInstance;
    private boolean is_location=true;
    private CityPickerDialogFragment cityPickerFragment;
    private CountryBean countryBean;

    private CityPicker() {
    }

    public static CityPicker getInstance() {
        if (mInstance == null) {
            synchronized (CityPicker.class) {
                if (mInstance == null) {
                    mInstance = new CityPicker();
                }
            }
        }
        return mInstance;
    }

    private FragmentManager mFragmentManager;
    private Fragment mTargetFragment;

    private boolean enableAnim;
    private int mAnimStyle;
    private OnPickListener mOnPickListener;
    private LocationListener locationListener;

    public CityPicker setFragmentManager(FragmentManager fm) {
        this.mFragmentManager = fm;
        return this;
    }

    public CityPicker setTargetFragment(Fragment targetFragment) {
        this.mTargetFragment = targetFragment;
        return this;
    }


    public CityPicker setLocationCuntry(CountryBean countryCodeBean) {
        this.countryBean=countryCodeBean;
        return this;
    }

    public CityPicker setReLocationCuntry(CountryBean countryCodeBean) {
        if (cityPickerFragment!=null) {
            cityPickerFragment.setReLocationCity(countryCodeBean);
        }
        return this;
    }

    /**
     * 设置动画效果
     *
     * @param animStyle
     * @return
     */
    public CityPicker setAnimationStyle(@StyleRes int animStyle) {
        this.mAnimStyle = animStyle;
        return this;
    }

    private int containerId;

    public CityPicker setContainer(@IdRes int containerId){
        this.containerId = containerId;
        return this;
    }

    private List<City> countries;
    private List<City> hotCountries;

    public CityPicker setCountries(List<City> countries) {
        this.countries = countries;
        return this;
    }
    public CityPicker setHotCountries(List<City> countries) {
        this.hotCountries = countries;
        return this;
    }

    /**
     * 启用动画效果，默认为false
     *
     * @param enable
     * @return
     */
    public CityPicker enableAnimation(boolean enable) {
        this.enableAnim = enable;
        return this;
    }

    /**
     * 设置选择结果的监听器
     *
     * @param listener
     * @return
     */
    public CityPicker setOnPickListener(OnPickListener listener) {
        this.mOnPickListener = listener;
        return this;
    }

    public CityPicker setLocationListener(LocationListener locationListener) {
        this.locationListener = locationListener;
        return this;
    }

    public void show() {
        if (mFragmentManager == null) {
            throw new UnsupportedOperationException("CityPicker：method setFragmentManager() must be called.");
        }
        FragmentTransaction ft = mFragmentManager.beginTransaction();
//        final Fragment prev = mFragmentManager.findFragmentByTag(TAG);
//        if (prev != null) {
//            ft.remove(prev).commit();
//            ft = mFragmentManager.beginTransaction();
//        }
//        ft.addToBackStack(null);
        cityPickerFragment = CityPickerDialogFragment.newInstance(enableAnim);
        cityPickerFragment.setCountries(countries);
        cityPickerFragment.setOnPickListener(mOnPickListener);
        cityPickerFragment.setLocation(is_location);
        cityPickerFragment.setLocationCity(countryBean);
        cityPickerFragment.setHotCountries(hotCountries);
        cityPickerFragment.setLocationListener(locationListener);
        if (mTargetFragment != null) {
            cityPickerFragment.setTargetFragment(mTargetFragment, 0);
        }
        ft.add(containerId,cityPickerFragment).commit();
//        cityPickerFragment.show(ft, TAG);
    }

    public CityPicker isLocation(boolean is_location) {
        this.is_location=is_location;
        return this;
    }

}
