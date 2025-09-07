package com.lcworld.haiwainet.ui.nearby.view;

import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdVertBean;

public interface DiscoverBannerView extends DiscoverView {
    void setAdData(AdContentBean data);
    void setAdVertData(AdVertBean adVertBean);
    void setAdVertDataFail();
    void setAdDataFail();
}
