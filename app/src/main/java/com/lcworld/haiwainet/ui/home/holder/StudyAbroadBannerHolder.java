package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.youth.banner.Banner;
import com.youth.banner.BannerConfig;
import com.youth.banner.loader.ImageLoaderInterface;
import com.youth.banner.view.BannerViewPager;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StudyAbroadBannerHolder extends BaseViewHolder {
    private Banner banner;
    private List<String> images = new ArrayList<>();
    private boolean isStart;
    private Context context;
    private Map<Object, AdBean> titleMaps = new HashMap<>();

    public StudyAbroadBannerHolder(View itemView, Context context) {
        super(itemView);
        this.banner = itemView.findViewById(R.id.banner);
        this.context = context;
    }

    @Override
    public void setData(WrapContent content, int position) {
        if (content == null) {
            return;
        }
        BaseSearchBean baseSearchBean = (BaseSearchBean) content;
        AdContentBean adContentBean = baseSearchBean.getAdContentBean();
        if (adContentBean == null) {
            return;
        }
        List<AdBean> materialList = getRandomAd(adContentBean.getContentMaterialList());
        if (materialList != null && materialList.size() > 0) {
            images.clear();
            for (int i = 0; i < materialList.size(); i++) {
                images.add(materialList.get(i).getHorizontal());
                titleMaps.put(images.get(i), materialList.get(i));

            }
            banner.setImages(images);
            if (!isStart) {
                isStart = true;
                BannerViewPager viewPager = banner.getViewPager();
                ImageUtils.setImageHeightWidth(context, viewPager, 9 / 4f);
//                banner.setImageLoader(new ImageLoader() {
//                    @Override
//                    public void displayImage(Context context, Object path, ImageView imageView) {
//                        Glide.with(context).load(path).into(imageView);
//                    }
//                });
                banner.setImageLoader(new GlideImageLoader());
                banner.setBannerStyle(BannerConfig.CIRCLE_INDICATOR);
                banner.isAutoPlay(true);
                banner.setDelayTime(2000);
                banner.setIndicatorGravity(BannerConfig.RIGHT);
            }
            banner.setOnBannerListener(p -> {
                AdBean adBean = materialList.get(p);
                intoDetailPage(context, adBean,null);
            });
            banner.start();
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }

    private List<AdBean> getRandomAd(List<AdBean> list) {
        if (list != null && list.size() > 0 && list.size() > 5) {
            for (int i = 0, size = list.size(); i < size - 5; i++) {
                list.remove(list.size() - 1);
            }
        }
        return list;
    }

    public class GlideImageLoader implements ImageLoaderInterface<RelativeLayout> {

        @Override
        public void displayImage(Context context, Object path, RelativeLayout relativeLayout) {
            ImageView imageView = relativeLayout.findViewById(R.id.rai_banner);
            TextView tvBroke = relativeLayout.findViewById(R.id.tv_broke);
            TextView tvRelate = relativeLayout.findViewById(R.id.tv_relate);
            TextView tvTitle = relativeLayout.findViewById(R.id.title);
            TextView tvTag = relativeLayout.findViewById(R.id.tv_tag);
            StringUtil.setTypeFaceBold(tvTitle,context);
            StringUtil.setTypeFaceBold(tvBroke,context);
            StringUtil.setTypeFaceBold(tvRelate,context);
            GlideUtil.glideWith(context,path).into(imageView);
            AdBean adBean = titleMaps.get(path);
            if (!TextUtils.isEmpty(adBean.getTitle())) {
                tvTitle.setText(adBean.getTitle());
            }
            tvTag.setVisibility(View.GONE);
        }

        @Override
        public RelativeLayout createImageView(Context context) {
            return (RelativeLayout) LayoutInflater.from(context).inflate(R.layout.item_banner_layout, null);
        }
    }
}
