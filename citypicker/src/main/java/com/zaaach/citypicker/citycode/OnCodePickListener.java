package com.zaaach.citypicker.citycode;

import com.zaaach.citypicker.model.City;

public interface OnCodePickListener {
    void onPick(int position, AddressDictionaryBean data);
    void onBack();

    void pickLocationAddress();
}
