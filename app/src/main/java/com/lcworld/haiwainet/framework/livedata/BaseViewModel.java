package com.lcworld.haiwainet.framework.livedata;

import android.app.Activity;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;

import com.lcworld.haiwainet.framework.application.SoftApplication;

public class BaseViewModel {

    public static ItemViewModel getViewModel(ViewModelStore viewModelStore) {
        return new ViewModelProvider(viewModelStore, ViewModelProvider.AndroidViewModelFactory.getInstance(SoftApplication.softApplication)).get(ItemViewModel.class);
    }

}
