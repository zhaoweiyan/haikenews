package com.lcworld.haiwainet.ui.huodong;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.PopupWindow;

import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.SDcardUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Created by admin on 2017/3/30.
 */

public class ImageWindow extends PopupWindow {

    private ViewPager mViewPager;
    private Activity mContext;

    public ImageWindow(Context context) {

        mContext = (Activity) context;

        View view = View.inflate(mContext,
                R.layout.view_image_popuwindow, null);
        mViewPager = (ViewPager) view.findViewById(R.id.viewFlipper1);

        setWidth(ViewGroup.LayoutParams.FILL_PARENT);
        setHeight(ViewGroup.LayoutParams.FILL_PARENT);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new BitmapDrawable());
        setContentView(view);

    }

    public void showFile(View parent, List<File> shopFaceList, int position) {
        if (parent == null) {
            return;
        }
        List<View> list = new ArrayList<View>();

        for (int i = 0; i < shopFaceList.size(); i++) {
            ImageView img = new ImageView(mContext);
            img.setBackgroundColor(img.getResources().getColor(R.color.black));
//            img.setScaleType(ImageView.ScaleType.FIT_XY);
            Bitmap bitmap = BitmapFactory.decodeFile(shopFaceList.get(i).getAbsolutePath());
            img.setImageBitmap(bitmap);
            list.add(img);
        }
        ViewPagerGuideAdapter adapter = new ViewPagerGuideAdapter(list);
        mViewPager.setAdapter(adapter);
        mViewPager.setCurrentItem(position);
        showAtLocation(parent, Gravity.CENTER, 0, 0);
    }

    public void showStr(View parent, List<String> shopFaceList, int position) {
        if (parent == null) {
            return;
        }
        if (shopFaceList == null || shopFaceList.size() <= 0) {
            return;
        }
        List<View> list = new ArrayList<View>();
        //WEbview实现
        for (int i = 0; i < shopFaceList.size(); i++) {
            View view = LayoutInflater.from(mContext).inflate(R.layout.image_popu, null);
            final WebView img = view.findViewById(R.id.scroll_view);
            WebViewUtils.WebViewSetting(mContext, img, true, null);

            if (!TextUtils.isEmpty(shopFaceList.get(i))) {
//                图片居中显示
                  loadurl(img,shopFaceList.get(i)) ;

//                img.loadUrl(shopFaceList.get(i));
            }
            list.add(view);
        }
        ViewPagerGuideAdapter adapter = new ViewPagerGuideAdapter(list);
        mViewPager.setAdapter(adapter);
        mViewPager.setCurrentItem(position);
        showAtLocation(parent, Gravity.CENTER, 0, 0);
    }

    private void loadurl(WebView v,String s) {
        StringBuffer sb = new StringBuffer();
        sb.append("<html>")
                .append("<head>")
                .append("<meta http-equiv='Content-Type' content='text/html'; charset='UTF-8'>")
                .append("<style type='text/css'>")
                .append(".response-img {max-width: 100%;}")
                .append("#box {width: 100%;height: 100%;display: table;text-align: center;background: #fff;}")
                .append("#box span {display: table-cell;vertical-align: middle;}")
                .append("</style>")
                .append("<title>")
                .append("</title>")
                .append("</head>")
                .append("<body style='text-align: center;' onClick='window.myInterfaceName.showToast(\"finish Activity\")'>")
                .append("<div id='box'>")
                .append("<span>")
                .append("<img src='" + s + "' class='response-img' style='width: 100%'/>")
                .append("</span>")
                .append("</div>")
                .append("</body>")
                .append("</html>");
        v.loadDataWithBaseURL(null, sb.toString(),  "text/html", "UTF-8", null);
        v.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {
                final WebView.HitTestResult hitTestResult = ((WebView)v).getHitTestResult();
                // 如果是图片类型或者是带有图片链接的类型
                if (hitTestResult.getType() == WebView.HitTestResult.IMAGE_TYPE || hitTestResult.getType() == WebView.HitTestResult.SRC_IMAGE_ANCHOR_TYPE) {
                    return savePic(v, hitTestResult);
                }
                return false;
            }
        });
    }

    @Override
    public void dismiss() {
        super.dismiss();
    }


    public static class ViewPagerGuideAdapter extends PagerAdapter {

        // 界面列表
        private List<View> views;

        public ViewPagerGuideAdapter(List<View> views) {
            this.views = views;
        }

        // 销毁position位置的界面
        @Override
        public void destroyItem(View container, int position, Object object) {
            ((ViewPager) container).removeView(views.get(position));
        }

        // 获得当前界面数
        @Override
        public int getCount() {
            if (views != null) {
                return views.size();
            }
            return 0;
        }

        // 初始化position位置的界面
        @Override
        public Object instantiateItem(View view, int position) {

            ((ViewPager) view).addView(views.get(position), 0);

            return views.get(position);
        }

        @Override
        public boolean isViewFromObject(View view, Object object) {
            return (view == object);
        }
    }


    private Boolean savePic(View v, final WebView.HitTestResult hitTestResult) {
        // 弹出保存图片的对话框
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle("提示");
        builder.setMessage("保存图片到本地");
        builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                String picUrl = hitTestResult.getExtra();
                //获取图片链接 //保存图片到相册
                SDcardUtil.url2bitmap(mContext, picUrl,"");
            }
        });
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
            // 自动dismiss
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
        return true;
    }
}
