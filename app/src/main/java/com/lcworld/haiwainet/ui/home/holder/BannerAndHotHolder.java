package com.lcworld.haiwainet.ui.home.holder;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ImageUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ThemeConfig;
import com.lcworld.haiwainet.ui.home.bean.WrapContent;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.AdContentBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;
import com.luck.picture.lib.tools.ScreenUtils;
import com.youth.banner.Banner;
import com.youth.banner.BannerConfig;
import com.youth.banner.loader.ImageLoaderInterface;
import com.youth.banner.view.BannerViewPager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BannerAndHotHolder extends BaseViewHolder {
    private Banner banner;
    private List<String> images = new ArrayList<>();
    private Map<Object, AdBean> titleMaps = new HashMap<>();
    private Context context;
    private boolean isStart;

    public BannerAndHotHolder(View itemView, Context context) {
        super(itemView);
        this.context = context;
        this.banner = itemView.findViewById(R.id.banner);
    }

    private void setBanner(AdContentBean data) {
        if (data == null) {
            return;
        }
//        final List<AdBean> materialList = getRandomAd(data.getContentMaterialList());  20210511  王勇，全量展示，不限制数量
        final List<AdBean> materialList = data.getContentMaterialList();
        if (materialList != null && materialList.size() > 0) {
            images.clear();
            for (int i = 0; i < materialList.size(); i++) {
                images.add(materialList.get(i).getHorizontal());
                titleMaps.put(images.get(i), materialList.get(i));
            }
            banner.setImages(images);
            banner.setOnBannerListener(position -> {
                AdBean adBean = materialList.get(position);
                /**
                 * 将成智的本类的跳转放到了基类里---威岩
                 */
                intoDetailPage(context, adBean,null);
            });
            if (!isStart) {
                isStart = true;
                BannerViewPager viewPager = banner.getViewPager();
                viewPager.setClipToPadding(false);
                viewPager.setPageMargin(ScreenUtils.dip2px(SoftApplication.softApplication, 16));
                viewPager.setPadding(ScreenUtils.dip2px(SoftApplication.softApplication, 16), 0, ScreenUtils.dip2px(SoftApplication.softApplication, 16), 0);
                ImageUtils.setHomeImageHeightWidth(context, viewPager, 16 / 9f);
                banner.setImageLoader(new GlideImageLoader());
                banner.setBannerStyle(BannerConfig.CIRCLE_INDICATOR);
                banner.isAutoPlay(true);
                banner.setDelayTime(2000);
//                banner.setBannerStyle(BannerConfig.NOT_INDICATOR);
            }
            banner.setmIndicatorSelectedResId(ThemeConfig.getInstance().getBannerIndicatorSelected());
            banner.start();
        }
    }

    private List<AdBean> getRandomAd(List<AdBean> list) {
        if (list != null && list.size() > 0 && list.size() > 5) {
            for (int i = 0, size = list.size(); i < size - 5; i++) {
                list.remove(list.size() - 1);
            }
        }
        return list;
    }

    @Override
    public void setData(WrapContent content, int position) {
        if (content != null) {
            BaseSearchBean baseSearchBean = (BaseSearchBean) content;
            setBanner(baseSearchBean.getAdContentBean());
        }
    }

    @Override
    public void setData(List<Object> payloads) {

    }

    public class GlideImageLoader implements ImageLoaderInterface<RelativeLayout> {
        @Override
        public void displayImage(Context context, Object path, RelativeLayout relativeLayout) {
            ImageView imageView = relativeLayout.findViewById(R.id.rai_banner);
            TextView tvTitle = relativeLayout.findViewById(R.id.title);
            TextView tvBroke = relativeLayout.findViewById(R.id.tv_broke);
            TextView tvRelate = relativeLayout.findViewById(R.id.tv_relate);
            StringUtil.setTypeFaceBold(tvTitle, context);
            StringUtil.setTypeFaceBold(tvBroke, context);
            StringUtil.setTypeFaceBold(tvRelate, context);
            TextView tvTag = relativeLayout.findViewById(R.id.tv_tag);
            if (path != null) {
                GlideUtil.glideWith(context, path).into(imageView);
            }
            /**
             * 20220803  标签，标题不再需要，只要一张图和圆点即可
             */
//            AdBean adBean = titleMaps.get(path);
//            if (!TextUtils.isEmpty(adBean.getTitle())) {
//                tvTitle.setText(adBean.getTitle());
//            }
//            if (Constants.TYPE_SPECIAL.equals(StringUtil.setStrText(adBean.getContentType()))) {
//                tvTag.setVisibility(View.VISIBLE);
//                tvTag.setText("专题");
//                tvTag.setBackgroundResource(ThemeConfig.getInstance().getBannerLabelBg());
//            } else {
//                if ("2".equals(adBean.getMaterialType())) {//广告
//                    tvTag.setVisibility(View.VISIBLE);
//                    tvTag.setText("广告");
//                    tvTag.setBackgroundResource(R.drawable.bg_banner_ad);
//                } else if (adBean.getContentDetailsType() == ContentDetailsType.SPECIAL) {//专题
//                    tvTag.setVisibility(View.VISIBLE);
//                    tvTag.setText("专题");
//                    tvTag.setBackgroundResource(ThemeConfig.getInstance().getBannerLabelBg());
//                } else {
                    tvTag.setVisibility(View.GONE);
                    tvTag.setText("");
//                }
//            }

        }

        @Override
        public RelativeLayout createImageView(Context context) {
            return (RelativeLayout) LayoutInflater.from(context).inflate(R.layout.item_home_banner_layout, null);
        }
    }
}
