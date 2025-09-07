package com.lcworld.haiwainet.ui.video.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.util.DensityUtils;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.ScreenUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.home.bean.VideoBean;
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean;

import java.util.ArrayList;
import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;

public class SmallVideoAdapter extends RecyclerView.Adapter<SmallVideoAdapter.SmallVideoViewHolder> {
    private Context context;
    private List<BaseSearchBean> lists;
    private IAdapterListener iAdapterListener;

    public SmallVideoAdapter(Context context, List<BaseSearchBean> lists) {
        this.context = context;
        this.lists = lists;
    }

    @NonNull
    @Override
    public SmallVideoViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        if (context == null) {
            context = viewGroup.getContext();
        }
        return new SmallVideoViewHolder(LayoutInflater.from(context).inflate(R.layout.item_smallvideo, viewGroup, false));
    }

    @Override
    public void onBindViewHolder(@NonNull SmallVideoViewHolder viewHolder, int i) {
        viewHolder.setData(lists.get(i), i);
    }

    @Override
    public int getItemCount() {
        if (lists != null && lists.size() > 0) {
            return lists.size();
        }
        return 0;
    }

    class SmallVideoViewHolder extends RecyclerView.ViewHolder {
        @BindView(R.id.roundAngleImageView)
        RoundAngleImageView imageView;
        @BindView(R.id.tv_title)
        TextView title;
        @BindView(R.id.tv_play_count)
        TextView playCount;
        @BindView(R.id.iv_play_count)
        ImageView ivPlayCount;
        @BindView(R.id.iv_vip)
        ImageView ivVip;
        @BindView(R.id.ci_photo)
        CircleImageView photo;
        @BindView(R.id.tv_name)
        TextView name;
        @BindView(R.id.lins_user)
        LinearLayout linsUser;
        @BindView(R.id.lins_status)
        LinearLayout linsStatus;

        private int position;
        private float scale;
        private BaseSearchBean baseSearchBean;

        public SmallVideoViewHolder(@NonNull View itemView) {
            super(itemView);
            ButterKnife.bind(this, itemView);
        }

        void setData(BaseSearchBean baseSearchBean, int position) {
            this.baseSearchBean = baseSearchBean;
            this.position = position;
            if (baseSearchBean == null) {
                return;
            }
            if (StringUtil.isUser(baseSearchBean)) {
                if (StringUtil.isNotNull(baseSearchBean.getAuditStatus())) {
                    linsUser.setVisibility(View.GONE);
                } else {
                    linsUser.setVisibility(View.VISIBLE);
                }
                String auditStatus = StringUtil.setStrText(baseSearchBean.getAuditStatus());
                if (auditStatus.equals(Constants.AuditStatus_WAIT)) {
                    linsStatus.setVisibility(View.VISIBLE);
                    ivPlayCount.setImageResource(R.mipmap.auditstatus_wait);
                    playCount.setText("待审核");
                    playCount.setVisibility(View.VISIBLE);
                    ivPlayCount.setVisibility(View.VISIBLE);
                } else if (auditStatus.equals(Constants.AuditStatus_NOPASS)) {
                    ivPlayCount.setImageResource(R.mipmap.auditstatus_nopass);
                    playCount.setText("审核不通过");
                    linsStatus.setVisibility(View.VISIBLE);
                    playCount.setVisibility(View.VISIBLE);
                    ivPlayCount.setVisibility(View.VISIBLE);
                } else if (auditStatus.equals(Constants.AuditStatus_EDIT)) {
                    ivPlayCount.setImageResource(R.mipmap.auditstatus_edit);
                    playCount.setText("草稿");
                    linsStatus.setVisibility(View.VISIBLE);
                    playCount.setVisibility(View.VISIBLE);
                    ivPlayCount.setVisibility(View.VISIBLE);
                } else {
                    ivPlayCount.setImageResource(R.mipmap.icon_bofang);
                    Long count = 0l;
                    if (!TextUtils.isEmpty(baseSearchBean.getReadCount())) {
                        count = Long.valueOf(baseSearchBean.getReadCount());
                    }
                    if (!TextUtils.isEmpty(baseSearchBean.getPlayCount())) {
                        if (count==0) {
                            count = Long.valueOf(baseSearchBean.getPlayCount());
                        }
                    }
                    playCount.setText(StringUtil.getPlayCount(count,true));
//                    linsStatus.setVisibility(View.GONE);
//                    playCount.setVisibility(View.GONE);
//                    ivPlayCount.setVisibility(View.GONE);
                }
            } else {
                linsUser.setVisibility(View.VISIBLE);
                playCount.setText(StringUtil.getPlayCount(Long.valueOf(baseSearchBean.getPlayCount()),true));
                ivPlayCount.setImageResource(R.mipmap.icon_bofang);
//                playCount.setVisibility(View.GONE);
//                ivPlayCount.setVisibility(View.GONE);
            }
            title.setText(baseSearchBean.getTitle());
            StringUtil.setTypeFaceBold(title, context);
            GlideUtil.loadRound(context, baseSearchBean.getMediaIcon(), photo);
            name.setText(baseSearchBean.getMediaName());
            float scaleTemp;
            if (baseSearchBean.getVideo() != null && baseSearchBean.getVideo().size() > 0 && baseSearchBean.getVideo().get(0) != null) {
                VideoBean videoBean = baseSearchBean.getVideo().get(0);
                if (!StringUtil.isNotNull(videoBean.getHeight())) {
                    videoBean.setHeight("1");
                }
                if (!StringUtil.isNotNull(videoBean.getWidth())) {
                    videoBean.setWidth("1");
                }

                float height = Float.parseFloat(videoBean.getHeight());
                float width = Float.parseFloat(videoBean.getWidth());
                scaleTemp = height / (width == 0 ? 1 : width);
                if (scaleTemp < 1) {
                    scaleTemp = 1;
                }
            } else {
                VideoBean videoBean = new VideoBean();
                videoBean.setHeight("1");
                videoBean.setWidth("1");
                List<VideoBean> mList = new ArrayList<>();
                mList.add(videoBean);
                baseSearchBean.setVideo(mList);
                scaleTemp = 1;
            }
            try {
                if (scale != scaleTemp) {
                    scale = scaleTemp;
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    layoutParams.height = (int) (scale * ((ScreenUtil.getScreenWidth(context) - DensityUtils.dip2px(context, 24)) / 2));
                    imageView.setLayoutParams(layoutParams);
                }
            } catch (Exception e) {
                scale = 1;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                layoutParams.height = (int) (scale * ((ScreenUtil.getScreenWidth(context) - DensityUtils.dip2px(context, 24)) / 2));
                imageView.setLayoutParams(layoutParams);
            }


            List<String> imgs = baseSearchBean.getCover();
            if (imgs != null && imgs.size() > 0) {
                if (imgs.size() > 2) {
//                    Glide.with(context).load(imgs.get(2)).into(imageView);
                    GlideUtil.glideWith(context,imgs.get(2)).into(imageView);
                } else if (imgs.size() == 2) {
//                    Glide.with(context).load(imgs.get(1)).into(imageView);
                    GlideUtil.glideWith(context,imgs.get(1)).into(imageView);
                } else {
//                    Glide.with(context).load(imgs.get(0)).into(imageView);
                    GlideUtil.glideWith(context,imgs.get(0)).into(imageView);
                }
            } else {
                Glide.with(context).load(R.mipmap.ic_default_small).into(imageView);
            }
            if (StringUtil.isOriginUnInderfy(baseSearchBean)) {
                ivVip.setVisibility(View.GONE);
            } else {
                if (StringUtil.isPgcAndUnVip(baseSearchBean)) {
                    ivVip.setVisibility(View.GONE);
                } else {
                    if (StringUtil.isPgcAndVip(baseSearchBean)) {
                        ivVip.setVisibility(View.VISIBLE);
                    } else {
                        ivVip.setVisibility(View.GONE);
                    }
                }
            }
        }

        @OnClick({R.id.roundAngleImageView, R.id.ci_photo, R.id.tv_name})
        void onClickView(View v) {
            if (isFastClick()) {
                return;
            }
            switch (v.getId()) {
                case R.id.roundAngleImageView:
                    iAdapterListener.onClick(baseSearchBean, position);
                    break;
                case R.id.ci_photo:
                case R.id.tv_name:
                    if (v.getId() == R.id.ci_photo || v.getId() == R.id.tv_name) {
                    }
                    break;
                default:
                    break;
            }
        }
    }

    private final int MIN_DELAY_TIME = 1000;  // 两次点击间隔不能少于1000ms
    private long lastClickTime;

    private boolean isFastClick() {
        boolean flag = true;
        long currentClickTime = System.currentTimeMillis();
        if ((currentClickTime - lastClickTime) >= MIN_DELAY_TIME) {
            flag = false;
        }
        lastClickTime = currentClickTime;
        return flag;
    }

    public void setOnItemClick(IAdapterListener iAdapterListener) {
        this.iAdapterListener = iAdapterListener;
    }
}
