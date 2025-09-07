package com.lcworld.haiwainet.framework.widget.dialog

import android.app.Dialog
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import com.sirit.android.support.lib.extention.createShapeDrawable
import com.sirit.android.support.lib.extention.dp2px
import com.sirit.android.support.lib.extention.color
import butterknife.ButterKnife
import butterknife.OnClick
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.widget.itface.IResult
import com.lcworld.haiwainet.framework.util.AppUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.utils.TransitIntent
import kotlinx.android.synthetic.main.dialog_appeal.*

class WithdrawDailog(val mContext: Context) : Dialog(
    mContext, R.style.dialog_update
) {


    private var iResult: IResult? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    private fun initView() {
        val view = LayoutInflater.from(mContext).inflate(R.layout.dialog_appeal, null)
        ButterKnife.bind(this, view)
        setContentView(view)
        val drawable01 = mContext.createShapeDrawable(
            mContext.dp2px(2f).toFloat(), mContext.color(
                R.color.white
            )
        )
        rk_background!!.background = drawable01
        StringUtil.setTypeFaceBold(tv_title, mContext)
        setCanceledOnTouchOutside(true) // 设置点击屏幕Dialog不消失
        setCancelable(true)
        tv_title.text="注销账号提示"
        tv_appeal_message.text = "账号注销操作提交成功后，当前账号将完成注销，账号信息及数据将被清空！"
        tv_appeal.text="确认注销"

        val dialogWindow = window
        val params = dialogWindow!!.attributes
        val statusBarHeight = AppUtils.getStatusBarHeight(mContext)
        params.y = -(statusBarHeight / 2)
        dialogWindow.attributes = params
        dialogWindow.setGravity(Gravity.CENTER)
    }

    @OnClick(R.id.tv_giveup, R.id.tv_appeal)
    fun onClick(v: View) {
        when (v.id) {
            R.id.tv_giveup -> backMineFragment()
            R.id.tv_appeal -> {
                IntentProtocolActivity()
                dismiss()
            }
        }
    }

    private fun backMineFragment() {
        iResult?.fail()
        dismiss()
    }

    fun IntentProtocolActivity() {
        TransitIntent.getInstance().intentWithdrawPhone()
        iResult?.sucess()
    }

    fun setOnResult(iResult: IResult?) {
        this.iResult = iResult
    }

    init {
        initView()
    }
}