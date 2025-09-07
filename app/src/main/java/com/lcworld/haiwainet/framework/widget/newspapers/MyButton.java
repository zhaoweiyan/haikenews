package com.lcworld.haiwainet.framework.widget.newspapers;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.widget.Button;

import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.HWLayoutItemBean;
import com.lcworld.haiwainet.ui.home.bean.newspapers.layout.LayoutItemBean;

import java.util.ArrayList;

public class MyButton extends Button{
	private final int TURN_BUTTON_BACKGROUND_TO_TRANSLUTE = 0;
    private int color = 0x00000000;
    private ArrayList<PointF> areas;
    private HWLayoutItemBean beanHW;
    private LayoutItemBean bean;


	public MyButton(Context context) {
		super(context);
	}


    public void init(ArrayList<PointF> areas, HWLayoutItemBean bean) {
        this.areas = areas;
        this.beanHW = bean;
    }
    public void init(ArrayList<PointF> areas, LayoutItemBean bean) {
        this.areas = areas;
        this.bean = bean;
    }
    public HWLayoutItemBean getItemBeanHW(){
        return this.beanHW;
    }
    public LayoutItemBean getItemBean(){
        return this.bean;
    }
    public void setPaintColor(int color){
        this.color = color;
    }
    public ArrayList<PointF> getPs() {
        return areas;
    }
	@Override
	protected void onDraw(Canvas canvas) {
		super.onDraw(canvas);
        Path path = new Path();
        for (int i = 0; i < areas.size(); i++) {
            PointF p = areas.get(i);
            if (p == null) {
                continue;
            }

            if (i == 0) {
                path.moveTo(p.x, p.y);
            } else {
                path.lineTo(p.x, p.y);
            }
        }
        path.close();
        Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        paint.setColor(color);
        canvas.drawPath(path, paint);
	}
}
