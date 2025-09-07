package com.lcworld.haiwainet.ui.circle.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.circle.bean.CircleBean;
import com.lcworld.haiwainet.ui.video.inteface.ICircleLisnter;

import java.util.List;

/**
 * Created by zhao
 */
public class CircleAdapter extends RecyclerView.Adapter<CircleAdapter.ItemHolder> {
    private final Context context;
    /**
     * 视频发布和新鲜事发布的圈子的背景色不同
     */
    private Boolean isVideo;
    private List<CircleBean> circleBeanList;
    private ICircleLisnter iCircleLisnter;
    private int position = -1;

    public CircleAdapter(Context context, Boolean isVideo) {
        this.context = context;
        this.isVideo = isVideo;
    }

    @NonNull
    @Override
    public ItemHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new ItemHolder(LayoutInflater.from(context).inflate(R.layout.item_circle, null));
    }

    @Override
    public void onBindViewHolder(@NonNull ItemHolder itemHolder, int i) {
        CircleBean circleBean = circleBeanList.get(i);
        itemHolder.tvName.setText(StringUtil.setStrText(circleBean.getCircleName()));
        GlideUtil.showHkImage(circleBean.getCover(), itemHolder.ivQuanzi);
        if (position == i) {
            if (isVideo) {
                itemHolder.consRoot.setBackground(context.getResources().getDrawable(R.drawable.shape_2_4a7eb0_f6f7f8_alpha75));
            } else {
                itemHolder.consRoot.setBackground(context.getResources().getDrawable(R.drawable.shape_2_4a7eb0_write_alpha75));
            }
            itemHolder.tvName.setTextColor(context.getResources().getColor(R.color.color_4A7EB0));
        } else {
            if (isVideo) {
                itemHolder.consRoot.setBackground(context.getResources().getDrawable(R.drawable.shape_2_white_alpha70));
                itemHolder.tvName.setTextColor(context.getResources().getColor(R.color.ffffff_alpha50));
            } else {
                itemHolder.consRoot.setBackground(context.getResources().getDrawable(R.drawable.shape2_33_d8d8d8));
                itemHolder.tvName.setTextColor(context.getResources().getColor(R.color.color_A0A3AF));
            }

        }


        itemHolder.tvName.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                CircleBean CrBean = circleBeanList.get(i);
                if (iCircleLisnter != null)
                    iCircleLisnter.getCircleBean(i, CrBean);
            }
        });
    }


    @Override
    public int getItemCount() {
        return (circleBeanList == null || circleBeanList.size() <= 0) ? 0 : circleBeanList.size();
    }


    public class ItemHolder extends RecyclerView.ViewHolder {
        ImageView ivQuanzi;
        TextView tvName;
        ConstraintLayout consRoot;

        public ItemHolder(View view) {
            super(view);
            ivQuanzi = view.findViewById(R.id.iv_quanzi);
            tvName = view.findViewById(R.id.tv_name);
            consRoot = view.findViewById(R.id.cons_root);
        }
    }

    public void setCircleLisner(ICircleLisnter iCircleLisnter) {
        this.iCircleLisnter = iCircleLisnter;
    }

    public void setCircleBeanList(List<CircleBean> mList) {
        this.circleBeanList = mList;
        notifyDataSetChanged();
    }

    public void setPosition(int position) {
        this.position = position;
        notifyDataSetChanged();
    }
}
