package com.lcworld.haiwainet.ui.home.fragment;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.fragment.app.Fragment;

import com.lcworld.haiwainet.framework.util.GlideUtil;

public class EnlargeFragment extends Fragment {


	public static EnlargeFragment newInstance(String  imgResId) {

		EnlargeFragment fragment = new EnlargeFragment();

		Bundle bundle = new Bundle();

		bundle.putString("url", imgResId);
		fragment.setArguments(bundle);

		return fragment;

	}

	@Override
	public View onCreateView(LayoutInflater inflater, ViewGroup container,
			Bundle savedInstanceState) {
//		ZoomImageView  img = new ZoomImageView(getActivity());
		ImageView  img = new ImageView(getActivity());
		String resId = getArguments().getString("url");
		GlideUtil.showHkImage(resId,img);
		img.setTag(resId);
		return img;
	}

}
