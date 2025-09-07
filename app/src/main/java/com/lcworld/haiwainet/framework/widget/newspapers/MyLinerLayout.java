package com.lcworld.haiwainet.framework.widget.newspapers;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;

/**
 * 新闻栏目-自定义控件
 * 
 * @author David
 * 
 *         2016-10-20
 */
public class MyLinerLayout extends LinearLayout {


	public MyLinerLayout(Context context) {
		super(context);
	}

	public MyLinerLayout(Context context, AttributeSet attrs) {
		super(context, attrs);
	}

	@Override
	public boolean onInterceptTouchEvent(MotionEvent ev) {
		return true;
	}

}
