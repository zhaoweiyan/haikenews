package com.lcworld.haiwainet.ui.home.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;

import com.gyf.immersionbar.ImmersionBar;
import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.application.SoftApplication;
import com.lcworld.haiwainet.framework.util.AppUtils;
import com.lcworld.haiwainet.framework.util.StringUtil;
import com.lcworld.haiwainet.ui.home.view.calendar.CalendarItemProperty;
import com.lcworld.haiwainet.ui.home.view.calendar.CustomCalendarView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class ScrollerCalendarActivity extends Activity {

    private View viewTop;

    /**
     * 最大的日历期限
     * 当天的前12个月
     * 当天所在年份所剩下的月数
     */
    private int MAX_SPAN_TOP = 12 * 30;
    private int MAX_SPAN_BOTTOM = 20;

    private List<CalendarItemProperty> mCalendarData;
    private String currDate;
    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);
        setViewGray();
        initTop();
        initView();
    }

    private void initTop() {
        ImmersionBar.with(this).fitsSystemWindows(false)
                .statusBarColor(R.color.transparent)
                .statusBarDarkFont(true)
                .init();

        viewTop = findViewById(R.id.view_top);
        if (Build.VERSION.SDK_INT >= 19) {
            viewTop.setLayoutParams(new RelativeLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                    AppUtils.getStatusBarHeight(this)));
        }

        currDate = getIntent().getStringExtra("currDate");


    }


    private void setViewGray(){
        /**
         * 全局灰度模式
         * setSaturation  //0 正常 1飘红  2置灰    但其实用不到1，因为彩色的话，直接注释这整段代码即可
         */
        if( SoftApplication.THEME_STYLE ==2){
            Paint paint = new Paint();
            ColorMatrix matrix = new ColorMatrix();
            matrix.setSaturation(0);
            paint.setColorFilter(new ColorMatrixColorFilter(matrix));
            getWindow().getDecorView().setLayerType(View.LAYER_TYPE_HARDWARE, paint);
        }
    }
    private void initView() {

        ImageView iv_close = (ImageView) findViewById(R.id.iv_close);
        iv_close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        CustomCalendarView calendarView = (CustomCalendarView) findViewById(R.id.calendar_view);
        calendarView.setOnDayClickListener(new CustomCalendarView.OnDayClickListener() {
            @Override
            public void onClick(Date date) {
                Intent intent = new Intent();
                intent.putExtra("selectDate", sdf.format(date));
                setResult(RESULT_OK, intent);
                finish();
            }
        });

        // 此处设置2天后为选中日期
        int choosedYear = 2021;
        int choosedMonth = 6;
        int choosedDay = 5;
        if (!StringUtil.isNotNull(currDate)) {
            currDate = sdf.format(new Date());
        }

        String[] split = currDate.split("-");
        if (split.length == 3) {
            choosedYear = Integer.parseInt(split[0]);
            choosedMonth = Integer.parseInt(split[1]);
            choosedDay = Integer.parseInt(split[2]);
        }
        // 组装数据
        initData(choosedYear, choosedMonth, choosedDay);
        calendarView.setData(mCalendarData);
    }

    /**
     * by  weiyan
     * 组装日历需要的数据集
     *
     * @param choosedYear  当前选中年
     * @param choosedMonth 当前选中月
     * @param choosedDay   当前选中日
     *                     <p>
     *                     因为不知道一年前到现在共有几天，所以先 calendar.add(Calendar.YEAR, -1); 年份减1
     *                     然后再年份减一的基础上再倒退从1号开始的天数，获取一年前的同样月份的1号
     *                     然后根据这个1号开始  calendar.add(Calendar.DATE, +1);每天增加日期，确保不丢失从前页带来的报纸的月份
     */
    private void initData(int choosedYear, int choosedMonth, int choosedDay) {
        mCalendarData = new ArrayList<>();
        Calendar calendar = Calendar.getInstance();
        calendar.clear();
        calendar.setTime(new Date()); //设置时间为当前时间
        long nowTimeInMillis = calendar.getTimeInMillis();


        calendar.add(Calendar.YEAR, -1); //年份减1

        int dayMonthBefore = calendar.get(Calendar.DAY_OF_MONTH);  //获取当前月份的当天

        for (int i = 0; i < dayMonthBefore - 1; i++) {
            calendar.add(Calendar.DATE, -1);
        }
        /**
         * 1.设置时间是从12个月前开始增加天数,从一年前开始加
         */
        long baforeTimeInMillis = calendar.getTimeInMillis();
        MAX_SPAN_TOP = (int) ((nowTimeInMillis - baforeTimeInMillis) / (24 * 60 * 60 * 1000));
        for (int i = 0; i < MAX_SPAN_TOP; i++) {
            addDateList(calendar, choosedYear, choosedMonth, choosedDay, true);
        }

        /**
         * 2.当前月剩余的天数加满
         */
        int dayCountMonthLeft = calendar.getActualMaximum(Calendar.DAY_OF_MONTH) - calendar.get(Calendar.DAY_OF_MONTH);
        for (int i = 0; i <= dayCountMonthLeft; i++) {
            addDateList(calendar, choosedYear, choosedMonth, choosedDay, false);
        }

        /**
         * 3.当前年剩余的月数加满
         *
         * 新增来年两个月份，为了防止滑到当前11月份滑不动了-----产品和新闻中心20211210
         *
         */
        int nowMonth = calendar.get(Calendar.MONTH) + 1;
        MAX_SPAN_BOTTOM = 12 - nowMonth + 1 +2;
        for (int i = 0; i < MAX_SPAN_BOTTOM; i++) {
            for (int j = 0; j < calendar.getActualMaximum(Calendar.DAY_OF_MONTH); j++) {
                if (!(calendar.get(Calendar.MONTH) == 2)) {
                    addDateList(calendar, choosedYear, choosedMonth, choosedDay, false);
                }
            }
        }

    }

    private void addDateList(Calendar calendar, int choosedYear, int choosedMonth, int choosedDay, boolean isCanChoose) {
        CalendarItemProperty item = new CalendarItemProperty();
        item.date = calendar.getTime();
        item.isCanBeChoose = isCanChoose;
        if (calendar.get(Calendar.YEAR) == choosedYear && (calendar.get(Calendar.MONTH) + 1) == choosedMonth && calendar.get(Calendar.DATE) == choosedDay) {
            item.isChecked = true;
        } else {
            item.isChecked = false;
        }
        mCalendarData.add(item);
        calendar.add(Calendar.DATE, +1);
    }

    @Override
    public void finish() {
        super.finish();
        this.overridePendingTransition(0, R.anim.top_end);
    }
}
