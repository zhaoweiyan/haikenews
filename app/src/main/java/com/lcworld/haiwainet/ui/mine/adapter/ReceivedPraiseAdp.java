package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView;
import com.lcworld.haiwainet.ui.main.view.EllipsizeText;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.utils.TransitIntent;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 收到的赞
 */
public class ReceivedPraiseAdp extends MyBaseAdapter<MessageCountBean> {
    private Context mContext;
    private boolean isShowSelect;
    private List<String> idList;
    private TextView tvDelete;

    public ReceivedPraiseAdp(Context context, TextView tvDelete, List<String> idList) {
        super(context);
        this.mContext = context;
        this.tvDelete = tvDelete;
        this.idList = idList;
    }

    public void setData(boolean isShowSelect) {
        this.isShowSelect = isShowSelect;
        notifyDataSetChanged();
    }

    public void setIdList(List<String> idList) {
        this.idList = idList;
        notifyDataSetChanged();
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_received_praise, null);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        if (idList != null && idList.size() > 0) {
            int size = idList.size();
            for (int i = 0; i < size; i++) {
                if (idList.get(i).equals(getItemList().get(position).getMessageId())) {
                    holder.chbSelect.setChecked(true);
                    getItemList().get(position).setSelect(true);
                }
            }
        } else {
            tvDelete.setText("删除");
        }
        MessageCountBean messageCountBean = getItemList().get(position);
        if (isShowSelect) {
            holder.chbSelect.setVisibility(View.VISIBLE);
        } else {
            holder.chbSelect.setVisibility(View.GONE);
        }
        String sourceContentType = messageCountBean.getSourceContentType();
        if (!TextUtils.isEmpty(sourceContentType) && (sourceContentType.equals(Constants.TYPE_VIDEO) || sourceContentType.equals(Constants.TYPE_SMALL_VIDEO))) {
            holder.imgVideo.setVisibility(View.VISIBLE);
        } else {
            holder.imgVideo.setVisibility(View.GONE);
        }
        holder.chbSelect.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (holder.chbSelect.isChecked()) {
                    messageCountBean.setSelect(true);
                    holder.chbSelect.setChecked(true);
                    idList.add(getItemList().get(position).getMessageId());
                    tvDelete.setText("删除(" + idList.size() + ")");
                } else {
                    messageCountBean.setSelect(false);
                    holder.chbSelect.setChecked(false);
                    idList.remove(getItemList().get(position).getMessageId());
                    if (idList.size() > 0) {
                        tvDelete.setText("删除(" + idList.size() + ")");
                    } else {
                        tvDelete.setText("删除");
                    }
                }
            }
        });
        holder.chbSelect.setChecked(messageCountBean.isSelect());
        holder.civHeader.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (StringUtil.canJumpPersonal(getItemList().get(position))) {
                    String pgcId = getItemList().get(position).getFromPgcId();
                    String mediaId = getItemList().get(position).getFromMediaId();
                    String mediaType = getItemList().get(position).getFromMediaType();
                    TransitIntent.intentPersonalActivity(false,pgcId, mediaId, mediaType);
                }

            }
        });

        holder.llReceivedPraise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                TransitIntent.intentDetailsActivity(messageCountBean.getSourceContentType(), messageCountBean.getSourceContentCode(), messageCountBean);
            }
        });
        String fromMediaType = messageCountBean.getFromMediaType();
        if (!TextUtils.isEmpty(fromMediaType)) {
            if (fromMediaType.equals("pgc")) {
                String fromPgcName = messageCountBean.getFromPgcName();
                String fromPgcAvatar = messageCountBean.getFromPgcAvatar();
                GlideUtil.showImage(fromPgcAvatar, holder.civHeader);
                holder.tvNickname.setText(StringUtil.setStrText(fromPgcName));
            } else {
                String fromUserName = messageCountBean.getFromUserName();
                String fromUserAvatar1 = messageCountBean.getFromUserAvatar();
                GlideUtil.showImage(fromUserAvatar1, holder.civHeader);
                holder.tvNickname.setText(StringUtil.setStrText(fromUserName));
            }
        }
        holder.tvNickname.setMaxLines(1);
        holder.tvNickname.setEllipsize(TextUtils.TruncateAt.valueOf("END"));
        StringUtil.setTypeFaceBold(holder.tvNickname, mContext);
        holder.tvContent.setText(messageCountBean.getMessageTitle());
        holder.tvTime.setText(DateUtil.getStringTime(String.valueOf(messageCountBean.getSendTime()), true));

        if (!TextUtils.isEmpty(messageCountBean.getSourceCover())) {
            holder.relCover.setVisibility(View.VISIBLE);
            GlideUtil.showHkImage(messageCountBean.getSourceCover(), holder.rivContent);
        }

        if ("pgc".equals(StringUtil.setStrText(messageCountBean.getFromMediaType())) && "1".equals(StringUtil.setStrText(messageCountBean.getFromIsIdentification()))) {
            holder.ivVip.setVisibility(View.VISIBLE);
        } else {
            holder.ivVip.setVisibility(View.GONE);
        }
        return convertView;
    }


    static class ViewHolder {
        @BindView(R.id.chb_select)
        CheckBox chbSelect;
        @BindView(R.id.civ_header)
        CircleImageView civHeader;
        @BindView(R.id.iv_vip)
        ImageView ivVip;
        @BindView(R.id.tv_nickname)
        EllipsizeText tvNickname;
        @BindView(R.id.tv_content)
        TextView tvContent;
        @BindView(R.id.tv_time)
        TextView tvTime;
        @BindView(R.id.riv_content)
        RoundAngleImageView rivContent;
        @BindView(R.id.img_video)
        ImageView imgVideo;
        @BindView(R.id.rel_cover)
        RelativeLayout relCover;
        @BindView(R.id.ll_received_praise)
        LinearLayout llReceivedPraise;

        public ViewHolder(View rootView) {
            ButterKnife.bind(this, rootView);
        }

    }
}
