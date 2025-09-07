package com.lcworld.haiwainet.ui.mine.activity

import android.graphics.Paint
import android.os.Handler
import android.os.Message
import android.view.View
import butterknife.ButterKnife
import butterknife.OnClick
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.editor.util.ActivitiesAdd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.widget.itface.IResult
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.network.ServerConstants
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.dialog.WithdrawDailog
import com.lcworld.haiwainet.ui.main.model.TestModel
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter
import com.lcworld.haiwainet.ui.main.view.TestView
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import kotlinx.android.synthetic.main.activity_withdraw_explain.*

@Route(path = ConstantUtils.ACTIVITY_ACCOUNT_WITHDRAW)
class WithDrawActivity : BaseActivity<TestModel?, TestView?, TestPresenter?>() {
    var agreement = false

    var mHandler: Handler = object : Handler() {
        override fun handleMessage(msg: Message) {
            super.handleMessage(msg)
            lin_bottom.visibility=View.VISIBLE

        }
    }
    override fun onCreate() {
        setContentView(R.layout.activity_withdraw_explain)
        ButterKnife.bind(this)
        showMusicControl()
    }

    override fun initView() {
        StringUtil.setTypeFaceBold(tv_title, this)
        tv_protocol.paint.flags = Paint.UNDERLINE_TEXT_FLAG
        //设置存储模式
//        webView.getSettings().setCacheMode(WebSettings.LOAD_DEFAULT);
//        webview_withdraw.settings.cacheMode = WebSettings.LOAD_NO_CACHE //不支持缓存

        webview_withdraw.loadUrl(ServerConstants.USER_WITHDRAW_URL)
        mHandler.sendEmptyMessageDelayed(0, 1000)
    }

    override fun dealLogicAfterInits() {

    }

    @OnClick(R.id.ll_protocol_privacy, R.id.tv_close, R.id.img_back, R.id.tv_next)
    fun click(view: View) {
        when (view.id) {
            R.id.ll_protocol_privacy -> protocol()
            R.id.tv_close, R.id.img_back -> finish()
            R.id.tv_next -> withDrawDialog()
        }
    }

    private fun withDrawDialog() {
        val withdrawDailog = WithdrawDailog(this)
        withdrawDailog.show()
        withdrawDailog.setOnResult(object :
            IResult {
            override fun sucess() {
                ActivitiesAdd.addActivity(this@WithDrawActivity)
            }

            override fun fail() {
                finish()
                ActivitiesAdd.finishAllActivity()

            }

        })
    }

    private fun protocol() {

        agreement = !agreement
        if (agreement) {
            iv_agreement.setImageDrawable(resources.getDrawable(R.mipmap.icon_agreement))
            tv_next.setBackgroundDrawable(resources.getDrawable(R.drawable.shape_2_44a8fe))
            tv_next.isEnabled=true
        } else {
            iv_agreement.setImageDrawable(resources.getDrawable(R.mipmap.icon_agreement_default))
            tv_next.setBackgroundDrawable(resources.getDrawable(R.drawable.shape2_d8d8d8))
            tv_next.isEnabled=false
        }

    }


    override fun createPresenter(): TestPresenter? {
        return TestPresenter()
    }

    override fun createModel(): TestModel? {
        return TestImpl()
    }
}