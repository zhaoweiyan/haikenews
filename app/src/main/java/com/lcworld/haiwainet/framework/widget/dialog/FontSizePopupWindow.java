package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RadioGroup.OnCheckedChangeListener;

import androidx.annotation.IdRes;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.contant.Constants;
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper;
import com.lcworld.haiwainet.framework.util.AppUtils;

/**
 * 字体大小
 */
public class FontSizePopupWindow extends PopupWindow {

	private View mView;
	private Activity context;
	private RadioGroup mRGMain;
	private RadioButton mRBLarge, mRBMiddle, mRBSmall;
	private MyOnCheckedChangeListener itemsOnClick;

	public FontSizePopupWindow(Activity context,MyOnCheckedChangeListener itemsOnClick) {
		super(context);
		LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		mView = inflater.inflate(R.layout.dialog_fontsize, null);
		this.context=context;
		this.itemsOnClick=itemsOnClick;
		init();
	}

	public void init(){
		mRGMain = (RadioGroup) mView.findViewById(R.id.fontsize_rg);
		mRBLarge = (RadioButton) mView.findViewById(R.id.fontsize_rb_1);
		mRBMiddle = (RadioButton) mView.findViewById(R.id.fontsize_rb_2);
		mRBSmall = (RadioButton) mView.findViewById(R.id.fontsize_rb_3);

		this.setContentView(mView);
		this.setWidth(LayoutParams.MATCH_PARENT);
		this.setHeight(AppUtils.getScreenHeight(context) / 4);
		this.setFocusable(true);
		ColorDrawable dw = new ColorDrawable(0xb0000000);
		this.setBackgroundDrawable(dw);

		// 获取本地保存的字体大小，进行初始化显示
		if (!TextUtils.isEmpty(SharedPrefHelper.getInstance(context).getFontMode())) {
			if (SharedPrefHelper.getInstance(context).getFontMode().equals(Constants.MODE_FONT_LARGE)) {
				mRBLarge.setChecked(true);
			} else if (SharedPrefHelper.getInstance(context).getFontMode().equals(
					Constants.MODE_FONT_MIDDLE)) {
				mRBMiddle.setChecked(true);
			} else if (SharedPrefHelper.getInstance(context).getFontMode().equals(
					Constants.MODE_FONT_SMALL)) {
				mRBSmall.setChecked(true);
			}
		}else{
			mRBMiddle.setChecked(true);
		}

		mRGMain.setOnCheckedChangeListener(new OnCheckedChangeListener() {

			@Override
			public void onCheckedChanged(RadioGroup group, @IdRes int checkedId) {
				dismiss();
				switch (checkedId) {
					case R.id.fontsize_rb_1:
						if (itemsOnClick!=null){
							itemsOnClick.onCheckedChanged(1);
						}
						break;
					case R.id.fontsize_rb_2:
						if (itemsOnClick!=null){
							itemsOnClick.onCheckedChanged(2);
						}
						break;
					case R.id.fontsize_rb_3:
						if (itemsOnClick!=null){
							itemsOnClick.onCheckedChanged(3);
						}
						break;
				}
			}
		});

	}

	public interface MyOnCheckedChangeListener{
		void onCheckedChanged(int type);
	}

}
