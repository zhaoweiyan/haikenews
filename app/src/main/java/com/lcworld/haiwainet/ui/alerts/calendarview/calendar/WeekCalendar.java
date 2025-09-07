package com.lcworld.haiwainet.ui.alerts.calendarview.calendar;

import android.content.Context;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.lcworld.haiwainet.ui.alerts.calendarview.adapter.BasePagerAdapter;
import com.lcworld.haiwainet.ui.alerts.calendarview.adapter.WeekPagerAdapter;
import com.lcworld.haiwainet.ui.alerts.calendarview.utils.CalendarUtil;

import org.joda.time.LocalDate;


/**
 *
 * @author necer
 * @date 2018/9/11
 * qq群：127278900
 */
public class WeekCalendar extends BaseCalendar {

    public WeekCalendar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override
    protected BasePagerAdapter getPagerAdapter(Context context, BaseCalendar baseCalendar) {
        return new WeekPagerAdapter(context, baseCalendar);
    }

    @Override
    protected int getTwoDateCount(LocalDate startDate, LocalDate endDate, int type) {
        return CalendarUtil.getIntervalWeek(startDate, endDate, type);
    }

    @Override
    protected LocalDate getIntervalDate(LocalDate localDate, int count) {
        return localDate.plusWeeks(count);
    }

}
