package com.lcworld.haiwainet.ui.mine.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

import com.lcworld.haiwainet.R;

/**
 * 语言切换
 */
public class PanelPopupWindow extends PopupWindow {

	private LinearLayout ll_e, ll_t, ll_s;
	private View mView;

	public PanelPopupWindow(Activity context, OnClickListener itemsOnClick) {
		super(context);
		LayoutInflater inflater = (LayoutInflater) context
				.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		mView = inflater.inflate(R.layout.dialog_change_language, null);
		ll_e = (LinearLayout) mView.findViewById(R.id.ll_e);
		ll_t = (LinearLayout) mView.findViewById(R.id.ll_t);
		ll_s = (LinearLayout) mView.findViewById(R.id.ll_s);
		ll_e.setOnClickListener(itemsOnClick);
		ll_t.setOnClickListener(itemsOnClick);
		ll_s.setOnClickListener(itemsOnClick);
		this.setContentView(mView);
		this.setWidth(LayoutParams.WRAP_CONTENT);
		this.setHeight(LayoutParams.WRAP_CONTENT);
		this.setFocusable(true);
		this.setAnimationStyle(R.style.AnimBottom);
		ColorDrawable dw = new ColorDrawable(0xb0000000);
		this.setBackgroundDrawable(dw);

	}

}
