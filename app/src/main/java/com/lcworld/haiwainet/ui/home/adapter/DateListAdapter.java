package com.lcworld.haiwainet.ui.home.adapter;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.target.Target;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.cache.LitePalUtils;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.Md5Util;
import com.lcworld.haiwainet.framework.util.ToastUtil;
import com.lcworld.haiwainet.ui.home.bean.newspapers.TitleBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.DirectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDirectoryBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDirectoryItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.directory.HWDriectoryResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutResponse;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutResponse;
import com.lcworld.haiwainet.ui.home.view.NumberProgressBar;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import rx.Subscriber;

/**
 * 读报-日期选择的适配器
 */
public class DateListAdapter extends BaseAdapter {
    private static final String TAG = "DateListAdapter";
    private List<TitleBean> mList;
    private Context mContext;
    private Handler mHandler;
    private Handler mHandlerson;
    private boolean mSysFlag = false;
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");
    private int show_width = 0;// 可显示区域的宽度
    private int show_height = 0;// 可显示区域的高度

    public boolean isDownloading = false;//判断是否有任务在下载
    private boolean isDownLoadLyoutSucceed = false;
    private boolean isDownloadDirSucceed = false;
    private boolean isDownLoadLayoutPicSucceed = false;
    private boolean isDownLoadDirPicSucceed = false;

    public DateListAdapter(Context context, Handler handler, Handler handler1, List<TitleBean> list, boolean bool, int [] metrics) {
        this.mContext = context;
        this.mHandler = handler;
        this.mHandlerson = handler1;
        this.mList = list;
        this.mSysFlag = bool;
        show_width = metrics[0];
        show_height = metrics[1];
    }

    public void refreshList(ArrayList<TitleBean> list) {
        this.mList = list;
        this.notifyDataSetChanged();
    }

    public void setIsDownloading(boolean bool) {
        isDownloading = bool;
    }

    public boolean getIsDownloading() {
        return isDownloading;
    }

    @Override
    public int getCount() {
        return mList.size();
    }

    @Override
    public Object getItem(int arg0) {
        return mList.get(arg0);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(final int position, View convertView, ViewGroup parent) {
        ViewHolder vh = null;
        if (convertView == null) {
            vh = new ViewHolder();
            convertView = LayoutInflater.from(mContext).inflate(R.layout.newspaper_date_item, null);
            vh.newspaper_date_tv = (TextView) convertView.findViewById(R.id.newspaper_date_tv);
            vh.newspaper_date_off = (TextView) convertView.findViewById(R.id.newspaper_offline);
            vh.newspaper_download = (ImageView) convertView.findViewById(R.id.newspaper_download);
            vh.newspaper_number = (NumberProgressBar) convertView.findViewById(R.id.newspaper_numberprogressbar);
            convertView.setTag(vh);
        } else {
            vh = (ViewHolder) convertView.getTag();

        }

        final TitleBean bean = mList.get(position);
        vh.newspaper_date_tv.setText(bean.getTitle());

        vh.newspaper_download.setOnClickListener(new OnClickListener() {

            @Override
            public void onClick(View v) {
                if(!AppUtils.hasNetwork(mContext)) {
                    ToastUtil.showToast(mContext, "请检查网络！");
                } else {
                    try {
                        if (!isDownloading) {
                            isDownloading = true;
                            sendMessage(position, Constants.MSG_FRAGMENTDOWNLOAD_CLICK, 0);
                            // 开始下载
                            if(mSysFlag) {
                                downLoadHWDir(position, bean.getDate());
                                downLoadHwLayout(position, bean.getDate());
                            } else {
                                downLoadPeopleDir(position, bean.getDate());
                                downLoadPeopleLayout(position, bean.getDate());
                            }

                        } else {
                            ToastUtil.showToast(mContext, "当前有任务正在执行，请稍后...");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });

        // 根据是否离线下载过，显示对应ui
        boolean isDownload = false;
        if (mSysFlag) {
            isDownload = LitePalUtils.getInstance().isPaperDownLoaded("HW" + bean.getTitle());
        } else {
            isDownload = LitePalUtils.getInstance().isPaperDownLoaded("PEOPLE" + bean.getTitle());
        }
        if (isDownload) {
            vh.newspaper_date_off.setVisibility(View.VISIBLE);
            vh.newspaper_download.setVisibility(View.GONE);
            vh.newspaper_number.setVisibility(View.GONE);
        } else {
            vh.newspaper_date_off.setVisibility(View.GONE);
            vh.newspaper_download.setVisibility(View.VISIBLE);
            vh.newspaper_number.setVisibility(View.GONE);
        }
        return convertView;
    }

    static class ViewHolder {
        TextView newspaper_date_tv;
        TextView newspaper_date_off;
        ImageView newspaper_download;
        NumberProgressBar newspaper_number;

    }

    private void downLoadHWDir(final int position, final String currentDate){
        List<HWDirectoryBean> list = LitePalUtils.getInstance().getHWPaperDir(currentDate);
        if(list != null && list.size() > 0) {
            //下载海外网列表成功
            isDownloadDirSucceed = true;
            isDownLoadSucceed("HW" + currentDate);
            downLoadHwDirPic(position, list, "HW" + currentDate);
        } else {
            RetrofitUtils.getBaseAppInstance().downLoadHwDir(buildParam(currentDate, true)).subscribe(new Subscriber<HWDriectoryResponse>() {
                @Override
                public void onCompleted() {

                }

                @Override
                public void onError(Throwable e) {
                    String ee = e.toString();
                }

                @Override
                public void onNext(HWDriectoryResponse mResponse) {
                    if (mResponse != null && mResponse.getData() != null && mResponse.getData().size() > 0) {
                        //下载海外网列表成功
                        LitePalUtils.getInstance().saveHWPaperDir(mResponse.getData(), currentDate);
                        isDownloadDirSucceed = true;
                        isDownLoadSucceed("HW" + currentDate);
                        downLoadHwDirPic(position, mResponse.getData(), "HW" + currentDate);
                    }else {
                        sendMessage(position, Constants.MSG_FRAGMENTDOWNLOAD_CLICK_FAIL, 0);
                    }
                }
            });
        }
    }
    private void downLoadHwLayout(final int position, final String currentDate){
        List<HWLayoutBean> list= LitePalUtils.getInstance().getHWPaperLayout(currentDate);
        if(list != null && list.size() > 0) {
            //下载海外版版面成功
            isDownLoadLyoutSucceed = true;
            isDownLoadSucceed("HW" + currentDate);
            downLoadHwLayoutPic(position, list, "HW" + currentDate);
        } else {
            RetrofitUtils.getBaseAppInstance().downLoadHwLayout(buildParam(currentDate, false)).subscribe(new Subscriber<HWLayoutResponse>() {
                @Override
                public void onCompleted() {

                }

                @Override
                public void onError(Throwable e) {
                    String ee = e.toString();
                }

                @Override
                public void onNext(HWLayoutResponse list) {
                    if (list != null && list.getData().size() > 0) {
                        //下载海外网列表成功
                        isDownLoadLyoutSucceed = true;
                        isDownLoadSucceed("HW" + currentDate);
                        LitePalUtils.getInstance().saveHWPaperLayout(list.getData());
                        downLoadHwLayoutPic(position, list.getData(), "HW" + currentDate);
                    } else {
                        sendMessage(position, Constants.MSG_FRAGMENTDOWNLOAD_CLICK_FAIL, 0);
                    }
                }
            });
        }
    }

    private void downLoadPeopleDir(final int position, final String currentDate) {
        List<DirectoryBean> list = LitePalUtils.getInstance().getPeoplePaperDir(currentDate);
        if(list != null && list.size() > 0) {
            //下载人民日报目录成功
            isDownloadDirSucceed = true;
            isDownLoadSucceed("PEOPLE" + currentDate);
            downLoadPeopleDirPic(position, list, "PEOPLE" + currentDate);

        } else {
            RetrofitUtils.getBaseAppInstance().downLoadPeopleDir(buildParam(currentDate, true)).subscribe(new Subscriber<DirectoryResponse>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(Throwable e) {
                    String ee = e.toString();
                }

                @Override
                public void onNext(DirectoryResponse mResponse) {
                    if (mResponse != null && mResponse.getData().size() > 0) {
                        //下载人民日报目录成功
                        isDownloadDirSucceed = true;
                        LitePalUtils.getInstance().savePeoplePaperDir(mResponse.getData());
                        isDownLoadSucceed("PEOPLE" + currentDate);
                        downLoadPeopleDirPic(position, mResponse.getData(), "PEOPLE" + currentDate);
                    } else {
                        sendMessage(position, Constants.MSG_FRAGMENTDOWNLOAD_CLICK_FAIL, 0);
                    }
                }
            });
        }
    }
    private void downLoadPeopleLayout(final int position, final String currentDate){
        List<LayoutBean> list = LitePalUtils.getInstance().getPeoplePaperLayout(currentDate, false);
        if(list != null && list.size() > 0) {
            //下载人民日报版面成功
            isDownLoadLyoutSucceed = true;
            isDownLoadSucceed("PEOPLE" + currentDate);
            downLoadPeopleLayoutPic(position, list, "PEOPLE" + currentDate);

        } else {
            RetrofitUtils.getBaseAppInstance().downLoadPeopleLayout(buildParam(currentDate, false)).subscribe(new Subscriber<LayoutResponse>() {
                @Override
                public void onCompleted() {
                }

                @Override
                public void onError(Throwable e) {
                    String ee = e.toString();
                }

                @Override
                public void onNext(LayoutResponse mResponse) {
                    if (mResponse != null && mResponse.getData().size() > 0) {
                        //下载人民日报目录成功
                        isDownLoadLyoutSucceed = true;
                        isDownLoadSucceed("PEOPLE" + currentDate);
                        LitePalUtils.getInstance().savePeoplePaperLayout(mResponse.getData());
                        downLoadPeopleLayoutPic(position, mResponse.getData(), "PEOPLE" + currentDate);
                    } else {
                        sendMessage(position, Constants.MSG_FRAGMENTDOWNLOAD_CLICK_FAIL, 0);
                    }
                }
            });

        }
    }

    /**
     * 封装请求信息
     *
     * @return
     * @author David 2016-10-28
     */
    private Map<String, Object> buildParam(String currentDate, boolean isDir) {
        Map<String, Object> map = new HashMap<String, Object>();
        long time = System.currentTimeMillis();
        try {
            // 转化时间格式
            currentDate = sdf1.format(sdf.parse(currentDate));

            if (!mSysFlag) {
                map.put("paperName", "rmrb");
                map.put("pjCode", "rmrb_2_201803");
                map.put("time", time +"");
                map.put("securitykey", Md5Util.getMD5("rmrb_2_201803"+"rmrb"+time+"ujjkidafkjjie@!&^"));
                map.put("pagesSize", show_width+"x"+show_height);
                map.put("date", currentDate);
                map.put("sysCode", "paper");
            } else {
                map.put("paperName", "rmrbhwb");
                map.put("pjCode", "rmrbhwb_2_201803");
                map.put("time", time +"");
                map.put("securitykey", Md5Util.getMD5("rmrbhwb_2_201803"+"rmrbhwb"+time+"ujjkidafkjjie@!&^"));
                map.put("pagesSize", show_width+"x"+show_height);
                map.put("date", currentDate);
                map.put("sysCode", "paper");
            }

        } catch (ParseException e) {
            e.printStackTrace();
        }
        return map;
    }

    public void sendMessage(int position, int status, int step) {
        mHandlerson.obtainMessage(status, position, step).sendToTarget();
    }

    private void downLoadHwDirPic(int position, List<HWDirectoryBean> list, String periodnum) {
        for(HWDirectoryBean bean : list) {
            if(bean.getItems() != null) {
                for(HWDirectoryItemBean itemBean : bean.getItems()) {
                    if(itemBean.getImage() != null) {
                        for(String imgBean : itemBean.getImage()) {
                            Glide.with(mContext).load(imgBean).downloadOnly(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL);
                        }
                    }
                }
            }
        }
        isDownLoadDirPicSucceed = true;
        isDownLoadSucceed(periodnum);
    }

    private void downLoadHwLayoutPic(int position, List<HWLayoutBean> list, String periodnum) {
        for(HWLayoutBean bean : list) {
            if(!TextUtils.isEmpty(bean.getPagePic())) {
                Glide.with(mContext).load(bean.getPagePic()).downloadOnly(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL);
            }
        }
        isDownLoadLayoutPicSucceed = true;
        isDownLoadSucceed(periodnum);
    }

    private void downLoadPeopleDirPic(int position, List<DirectoryBean> list, String periodnum) {
        for(DirectoryBean bean : list) {
            if(bean.getItems() != null) {
                for(DirectoryItemBean itemBean : bean.getItems()) {
                    if(itemBean.getImage() != null) {
                        for(String url : itemBean.getImage()) {
                            Glide.with(mContext).load(url).downloadOnly(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL);
                        }
                    }
                }
            }
        }
        isDownLoadDirPicSucceed = true;
        isDownLoadSucceed(periodnum);
    }

    private void downLoadPeopleLayoutPic(int position, List<LayoutBean> list, String periodnum) {
        for(LayoutBean bean : list) {
            if(!TextUtils.isEmpty(bean.getPagePic())) {
                Glide.with(mContext).load(bean.getPagePic()).downloadOnly(Target.SIZE_ORIGINAL, Target.SIZE_ORIGINAL);
            }
        }
        isDownLoadLayoutPicSucceed = true;
        isDownLoadSucceed(periodnum);
    }

    private void isDownLoadSucceed(String periodnum){
        if(isDownLoadDirPicSucceed && isDownLoadLyoutSucceed && isDownloadDirSucceed && isDownLoadLayoutPicSucceed) {
            LitePalUtils.getInstance().savePaperDownLoad(periodnum);
            isDownLoadLayoutPicSucceed = false;
            isDownLoadLyoutSucceed = false;
            isDownloadDirSucceed = false;
            isDownLoadDirPicSucceed= false;
        }
    }
}
