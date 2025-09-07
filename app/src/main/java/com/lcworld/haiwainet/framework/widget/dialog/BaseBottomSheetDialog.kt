package com.lcworld.haiwainet.framework.widget.dialog

import android.content.DialogInterface
import android.os.Bundle
import android.util.Log
import android.view.KeyEvent.KEYCODE_BACK
import android.view.View
import android.view.WindowManager
import android.widget.FrameLayout
import androidx.coordinatorlayout.widget.CoordinatorLayout
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.spfs.SharedPrefHelper
import com.lcworld.haiwainet.framework.util.LogUtils
import com.lcworld.haiwainet.ui.utils.Utils
import com.lcworld.haiwainet.ui.video.inteface.ISelectHuatiListner
import kotlinx.android.synthetic.main.dialog_huati.*
import kotlinx.android.synthetic.main.dialog_search.*
import kotlin.math.abs

open class BaseBottomSheetDialog : BottomSheetDialogFragment() {

    public var behavior: BottomSheetBehavior<FrameLayout>? = null
    private var bottomSheet: FrameLayout? = null
    protected var iSelectHuatiListner: ISelectHuatiListner? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setDayNight()
    }

    override fun onStart() {
        super.onStart()

        var dialogSheet = dialog as BottomSheetDialog?
        bottomSheet = dialogSheet!!.delegate.findViewById<FrameLayout>(R.id.design_bottom_sheet)
        dialogSheet!!.window?.addFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
        if (bottomSheet != null) {
            val layoutParams = bottomSheet!!.layoutParams as CoordinatorLayout.LayoutParams
            layoutParams.height = getHeight()
            bottomSheet!!.layoutParams = layoutParams
            behavior = BottomSheetBehavior.from(bottomSheet!!)
            behavior!!.peekHeight = getHeight()
            behavior!!.isHideable = true  //这里设置false则无法拖动
            behavior!!.skipCollapsed = true
            // 初始为展开状态
            behavior!!.state = BottomSheetBehavior.STATE_EXPANDED
            behavior!!.setBottomSheetCallback(
                MyBottomSheetCallback(
                    dialogSheet,
                    iSelectHuatiListner
                )
            )
        }

        dialog?.setCanceledOnTouchOutside(false)
        dialogSheet!!.setOnKeyListener(DialogInterface.OnKeyListener { _, keyCode, _ ->
            if (keyCode == KEYCODE_BACK) {
//                behavior!!.state = BottomSheetBehavior.STATE_HIDDEN
                this.dismiss()
                setTextClear()
                return@OnKeyListener true
            }
            false
            // 初始为展开状态
        })
    }

    public open fun setTextClear() {
    }


    override fun getTheme(): Int {
        return R.style.basedialog_anim_style
    }

    protected open fun getHeight(): Int {
        return resources.displayMetrics.heightPixels
    }

    public open fun setDayNight() {
        var mPreference = SharedPrefHelper.getInstance(context)
        val readMode: Int = mPreference.dayNightMode
        //是否是夜间模式
        if (view_day_night != null) {
            if (readMode == 1 && Utils.isIsDayNight()) {
                view_day_night.visibility = View.VISIBLE
            } else {
                view_day_night.visibility = View.GONE
            }
        }

    }

    fun setOnSelectHuati(iSelectHuatiListner: ISelectHuatiListner) {
        this.iSelectHuatiListner = iSelectHuatiListner
    }

    private class MyBottomSheetCallback(
        var dialogSheet: BottomSheetDialog,
        var iSelectHuatiListner: ISelectHuatiListner?
    ) :
        BottomSheetBehavior.BottomSheetCallback() {

        override fun onStateChanged(bottomSheet: View, newState: Int) {
            if (newState == BottomSheetBehavior.STATE_HIDDEN) {
                dialogSheet.cancel()
            }
        }

        override fun onSlide(bottomSheet: View, slideOffset: Float) {
            iSelectHuatiListner?.onSlide(abs(slideOffset))
        }
    }

    override fun onDismiss(dialog: DialogInterface) {
        super.onDismiss(dialog)
        iSelectHuatiListner?.onSlide(-1f)
    }

    override fun onCancel(dialog: DialogInterface) {
        super.onCancel(dialog)
        iSelectHuatiListner?.onSlide(-1f)
    }
}