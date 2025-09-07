package com.luck.picture.lib.widget.bottomsheetbehavior;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.luck.picture.lib.R;

/**
 * 展示商品和商品种类的包装fragment
 *
 * @author admin on 2018/9/10.
 */
public class SelectPictureFragment extends BaseFragment implements View.OnClickListener {
    private TextView vTitle;
    private View vBack;

    protected PictureFragment pictureFragment;

    private OnCloseListener onCloseListener;

    public static SelectPictureFragment newInstance() {
        return new SelectPictureFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_select_picture, container, false);
    }

    @Override
    public void onViewCreated(View view, Bundle savedInstanceState) {
        vBack = view.findViewById(R.id.back);
        vTitle = view.findViewById(R.id.title);

        view.findViewById(R.id.close).setOnClickListener(this);
        vBack.setOnClickListener(this);
        vBack.setVisibility(View.INVISIBLE);
        pictureFragment = PictureFragment.newInstance();
        pictureFragment.show(getActivity(), R.id.goods_container);
    }


    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.close) {
            if (onCloseListener != null) {
                onCloseListener.onClose();
            } else {
                close();
            }
        }
    }


    @Override
    public void close() {
        if (pictureFragment != null && pictureFragment.isAdded()) {
            pictureFragment.close();
            if (closeListener != null) {
                closeListener.onBehaviorClose();
            }
        }
        super.close();
    }


    public void setOnCloseListener(OnCloseListener onCloseListener) {
        this.onCloseListener = onCloseListener;
    }

    public interface OnCloseListener {
        void onClose();
    }

    OnBehaviorCloseListener closeListener;

    public interface OnBehaviorCloseListener {
        void onBehaviorClose();

        void onStatuBarMaskShow();
    }

    public void setOnBehaviorCloseListener(OnBehaviorCloseListener listener) {
        this.closeListener = listener;
    }
}
