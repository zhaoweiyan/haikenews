package com.lcworld.haiwainet.framework.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ListView;

/**
 * 自适应高度的ListView
 */
public class ShowListView extends ListView {

        public ShowListView(Context context) {
            super(context);
        }

        public ShowListView(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        public ShowListView(Context context, AttributeSet attrs,
                            int defStyle) {
            super(context, attrs, defStyle);
        }


        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int expandSpec = MeasureSpec.makeMeasureSpec(Integer.MAX_VALUE >> 2,
                    MeasureSpec.AT_MOST);
            super.onMeasure(widthMeasureSpec, expandSpec);
        }

}
