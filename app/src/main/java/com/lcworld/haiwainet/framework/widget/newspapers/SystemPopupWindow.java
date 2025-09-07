package com.lcworld.haiwainet.framework.widget.newspapers;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;

/**
 * 报系pop
 */
public class SystemPopupWindow extends PopupWindow implements OnClickListener{

	private View mView;
	private ImageView mLeftIv,mRightIv;
	private RelativeLayout mLeftRelative,mRightRelative;
	private MyCallBack callback;

	public SystemPopupWindow(Activity context, MyCallBack callback) {
		super(context);
		LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
		mView = inflater.inflate(R.layout.dialog_newspaper_system, null);
		mLeftRelative=(RelativeLayout) mView.findViewById(R.id.newspaper_system_left);
		mLeftRelative.setOnClickListener(this);
		mRightRelative=(RelativeLayout) mView.findViewById(R.id.newspaper_system_right);
		mRightRelative.setOnClickListener(this);
		mLeftIv=(ImageView) mView.findViewById(R.id.newspaper_system_iv_left);
		mRightIv=(ImageView) mView.findViewById(R.id.newspaper_system_iv_right);

		this.callback=callback;

		this.setContentView(mView);
		this.setWidth(LayoutParams.MATCH_PARENT);
		this.setHeight(DensityUtils.getHeight(context)/4);
		this.setFocusable(true);
//		this.setAnimationStyle(R.style.AnimTop);
		ColorDrawable dw = new ColorDrawable(0xb0000000);
		this.setBackgroundDrawable(dw);
		
	}
	
	@Override
	public void onClick(View v) {
		switch (v.getId()) {
			case R.id.newspaper_system_left:
				mLeftIv.setVisibility(View.VISIBLE);
				mRightIv.setVisibility(View.INVISIBLE);
				callback.callback(false);
				dismiss();
				break;
			case R.id.newspaper_system_right:
				mLeftIv.setVisibility(View.INVISIBLE);
				mRightIv.setVisibility(View.VISIBLE);
				callback.callback(true);
				dismiss();
				break;
		}
	}

	public interface MyCallBack{
		void callback(boolean isHw);
	}

	public void showPopWindow(View view) {
		showAsDropDown(view, 0, 0);
	}

}
