package com.lcworld.haiwainet.ui.mine.adapter;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.adapter.MyBaseAdapter;
import com.lcworld.haiwainet.framework.spfs.UserData;
import com.lcworld.haiwainet.framework.util.DateUtil;
import com.lcworld.haiwainet.framework.util.GlideUtil;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.widget.CircleImageView;
import com.lcworld.haiwainet.ui.main.activity.HuatiDetaisActivity;
import com.lcworld.haiwainet.ui.main.view.EllipsizeText;
import com.lcworld.haiwainet.ui.mine.bean.MessageCountBean;
import com.lcworld.haiwainet.ui.nearby.business.ContentServiceBusiness;
import com.lcworld.haiwainet.ui.utils.TransitIntent;
import com.lcworld.haiwainet.ui.video.inteface.AttentionListener;

import java.util.List;

import butterknife.BindView;
import butterknife.ButterKnife;

/**
 * 新增关注
 */
public class NewFocusedAdp extends MyBaseAdapter<MessageCountBean> {

    private Context mContext;
    private boolean isShowSelect;
    private List<String> idList;
    private TextView tvDelete;
    private ContentServiceBusiness business;

    public NewFocusedAdp(ContentServiceBusiness business, Context context, TextView tvDelete, List<String> idList) {
        super(context);
        this.business = business;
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
        final ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_new_focused, null);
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
        }else {
            tvDelete.setText("删除");
        }
        MessageCountBean messageCountBean = getItemList().get(position);
        if (isShowSelect) {
            holder.chbSelect.setVisibility(View.VISIBLE);
        } else {
            holder.chbSelect.setVisibility(View.GONE);
        }
        holder.chbSelect.setChecked(messageCountBean.isSelect());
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
        StringUtil.setAttention(mContext, holder.tvAttention, getItemList().get(position).getFollowType());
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
        holder.tvAttention.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (UserData.getNowToken() != null) {
                    if (getItemList().get(position) != null && business != null) {
                        business.attention(getItemList().get(position).getFromMediaId(), getItemList().get(position).getFromPgcId(), getItemList().get(position).getFollowType(), getItemList().get(position).getFromMediaType(), -1, new AttentionListener() {
                            @Override
                            public void attention(int position, String type) {
                                if (getItemList().get(position) != null) {
                                    getItemList().get(position).setFollowType(type);
                                    StringUtil.setAttention(mContext, holder.tvAttention, getItemList().get(position).getFollowType());
                                    notifyDataSetChanged();
                                }

                            }
                        });
                    }
                } else {
                    TransitIntent.intentLoginActivity(mContext,null);
                }
            }
        });
//        holder.llReceivedPraise.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                TransitIntent.intentDetailsActivity(messageCountBean.getSourceContentType(), messageCountBean.getSourceContentCode(), messageCountBean);
//            }
//        });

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

        if ("pgc".equals(StringUtil.setStrText(messageCountBean.getFromMediaType())) && "1".equals(StringUtil.setStrText(messageCountBean.getFromIsIdentification()))) {
            holder.ivVip.setVisibility(View.VISIBLE);
        } else {
            holder.ivVip.setVisibility(View.GONE);
        }
        return convertView;
    }


    class ViewHolder {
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
        @BindView(R.id.tv_attention)
        TextView tvAttention;
        @BindView(R.id.ll_received_praise)
        LinearLayout llReceivedPraise;

        public ViewHolder(View rootView) {
            ButterKnife.bind(this, rootView);
        }

    }
}
