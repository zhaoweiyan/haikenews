package com.lcworld.haiwainet.framework.widget;

import android.app.Dialog;
import android.content.Context;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.bean.ReportRequestBean;
import com.lcworld.haiwainet.framework.network.BaseResponse;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.framework.util.ToastUtil;

import java.util.Arrays;
import java.util.List;

/**
 * Created by gaoj on 2018/2/27.
 */

public class ReportDialog extends Dialog implements View.OnClickListener, AdapterView.OnItemClickListener {
    private Context context;
    private RelativeLayout bgAll;
    private TextView tvFinish;
    private ListView listView;
    private ReportAdapter adapter;
    /**
     * 被举报的内容类型 1新鲜事爆料 2评论 ,3活动,4小视频 5新闻(安卓端没举报)  6视觉
     */
    public static final int TYPE_COMMON = 1;
    public static final int TYPE_COMMENT = 2;
    public static final int TYPE_ACTIVITY = 3;
    public static final int TYPE_SMALL_VIDEO = 4;
    public static final int TYPE_VISION_VIDEO = 6;
    private String reportId;
    private int type = TYPE_COMMON;
    private List<String> reasonList;
    private String[] reasons = new String[]{"标题夸张", "低俗色情", "错别字多", "旧闻重复", "涉嫌违法犯罪", "内容不实", "侵权（抄袭、侵犯名誉等）", "我有话要说"};
    private ReportPop reportPop;
    private String contentId;
    private TextView report_dialog_title;
    private ReportRequestBean reportRequestBean;

    public ReportDialog(Context context) {
        super(context, R.style.report_dialog);
        this.context = context;
        setContentView(R.layout.report_dialog);
        setCanceledOnTouchOutside(true);
        init();

    }

    public void show(ReportRequestBean reportRequestBean) {
        this.reportRequestBean = reportRequestBean;
        show(type);
    }

    private void show(int type) {
        switch (type) {
            case TYPE_COMMON:
                setTitle(context.getString(R.string.report_title));
                break;
//            case TYPE_COMMENT:
//                setTitle(context.getString(R.string.report_comment));
//                break;
//            case TYPE_ACTIVITY:
//                setTitle(context.getString(R.string.report_act));
//                break;
        }
        show();
    }

    private void init() {
        bgAll = this.findViewById(R.id.report_dialog_all);
        bgAll.setOnClickListener(this);
        tvFinish = this.findViewById(R.id.report_dialog_finish);
        report_dialog_title = this.findViewById(R.id.report_dialog_title);
        tvFinish.setOnClickListener(this);
        listView = this.findViewById(R.id.report_dialog_list);
        reasonList = Arrays.asList(reasons);
        adapter = new ReportAdapter(context, reasonList);
        listView.setAdapter(adapter);
        listView.setOnItemClickListener(this);
        WindowManager.LayoutParams windowLp = this.getWindow().getAttributes();
        windowLp.width = WindowManager.LayoutParams.MATCH_PARENT;
        windowLp.height = WindowManager.LayoutParams.WRAP_CONTENT;
        this.onWindowAttributesChanged(windowLp);
        Window window = this.getWindow();
        window.setGravity(Gravity.BOTTOM);
        window.setWindowAnimations(R.style.report_dialog_animation);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()) {
            case R.id.report_dialog_finish:
                dismiss();
                break;
            case R.id.report_dialog_all:
                dismiss();
                break;
        }
    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        dismiss();
        if (position == reasonList.size() - 1) {
            if (reportPop == null) {
                reportPop = new ReportPop(context);
            }
            reportPop.show(reportRequestBean);
        } else {
            String reason = reasonList.get(position);
            /**
             * contentId  被举报的内容id ,
             contentType 被举报的内容类型
             mediaId当前登录用户媒体号 ,
             reportId举报id, 如果是新增操作则不填,
             reportReason 举报原因
             */
            if (reportRequestBean != null) {
                reportRequestBean.setReportReason(reason);
                if(reportRequestBean.getMaterialType()!=null&&"advert".equals(reportRequestBean.getMaterialType())){
                    RetrofitUtils.getBaseAppInstance().reportAd(reportRequestBean).subscribe(new RxSubscriberCallBack<BaseResponse>(null) {
                        @Override
                        public void onFailed(String message) {

                        }

                        @Override
                        public void onSuccess(BaseResponse baseResponse) {
                            ToastUtil.showShort("举报成功");
                        }
                    });
                }else{
                    RetrofitUtils.getBaseAppInstance().report(reportRequestBean).subscribe(new RxSubscriberCallBack<BaseResponse>(null) {
                        @Override
                        public void onFailed(String message) {

                        }

                        @Override
                        public void onSuccess(BaseResponse baseResponse) {
                            ToastUtil.showShort("举报成功");
                        }
                    });
                }

            }

        }

    }


    public void setTitle(String title) {
        if (report_dialog_title != null) {
            report_dialog_title.setText(title);
        }
    }

    class ReportAdapter extends BaseAdapter {
        private Context context;
        private List<String> list;
        private LayoutInflater inflater;

        public ReportAdapter(Context context, List<String> list) {
            this.context = context;
            this.list = list;
            inflater = LayoutInflater.from(context);
        }

        @Override
        public int getCount() {
            return list.size();
        }

        @Override
        public Object getItem(int position) {
            return list.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder = null;
            if (convertView == null) {
                convertView = inflater.inflate(R.layout.report_item, null);
                holder = new ViewHolder();
                holder.tvName = (TextView) convertView.findViewById(R.id.report_item_name);
                holder.toNext = (ImageView) convertView.findViewById(R.id.report_item_arrow);
                holder.line = convertView.findViewById(R.id.report_item_line);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }
            holder.tvName.setText(list.get(position));
            if (position == list.size() - 1) {
                holder.toNext.setVisibility(View.VISIBLE);
                holder.line.setVisibility(View.GONE);
            } else {
                holder.toNext.setVisibility(View.GONE);
                holder.line.setVisibility(View.VISIBLE);
            }
            return convertView;
        }
    }

    static class ViewHolder {
        TextView tvName;
        ImageView toNext;
        View line;
    }

}
