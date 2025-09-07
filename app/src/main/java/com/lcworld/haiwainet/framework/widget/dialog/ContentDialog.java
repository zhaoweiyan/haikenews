package com.lcworld.haiwainet.framework.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.TextView;

import com.lcworld.haiwainet.R;
import com.lcworld.haiwainet.framework.util.DensityUtils;

public class ContentDialog extends Dialog implements View.OnClickListener{

	private TextView tv_content;
	private TextView tv_confirm,tv_cancel;
	private View view;
	private String content;
	private MyCallBack callBack;
	private Context context;

	public ContentDialog(Context context, String content, MyCallBack callBack) {
		super(context, R.style.dialog_style);
		this.context=context;
		this.content = content;
		this.callBack = callBack;
		view = View.inflate(context, R.layout.dialog_content, null);
		init();
	}

	public ContentDialog(Context context, String content, String leftText, String rightText, MyCallBack callBack) {
		super(context, R.style.dialog_style);
		this.context = context;
		this.content = content;
		this.callBack = callBack;
		view = View.inflate(context, R.layout.dialog_content, null);
		init();
		tv_confirm.setText(leftText);
		tv_cancel.setText(rightText);
	}

	private void init() {
		setContentView(view, new LayoutParams(DensityUtils.dip2px(context,280), LayoutParams.WRAP_CONTENT));
		setCancelable(false);
		tv_content=(TextView) findViewById(R.id.tv_content);
		tv_confirm=(TextView) findViewById(R.id.tv_confirm);
		tv_cancel=(TextView) findViewById(R.id.tv_cancel);
		
		tv_confirm.setOnClickListener(this);
		tv_cancel.setOnClickListener(this);
		
		tv_content.setText(content);


	}

	@Override
	public void onClick(View v) {
		
		switch (v.getId()) {
		case R.id.tv_confirm:
			if (callBack != null) {
				callBack.onCommit();
			}
			dismiss();
			break;
		case R.id.tv_cancel:
			dismiss();
			break;
		}
		
	}

	public interface MyCallBack{
		void onCommit();
	}



}
