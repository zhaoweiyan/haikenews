package com.lcworld.haiwainet.ui.login.activity

import android.text.TextUtils
import android.view.View
import android.webkit.WebView
import android.widget.ImageView
import android.widget.TextView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import com.alibaba.android.arouter.facade.annotation.Route
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.network.ServerConstants
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.huodong.WebViewUtils
import com.lcworld.haiwainet.ui.login.bean.ProtocolBean
import com.lcworld.haiwainet.ui.login.model.ProtocolModel
import com.lcworld.haiwainet.ui.login.modelimpl.ProtocolImpl
import com.lcworld.haiwainet.ui.login.presenter.ProtocolPresenter
import com.lcworld.haiwainet.ui.login.view.ProtocolView
import com.lcworld.haiwainet.ui.utils.ConstantUtils

@Route(path = ConstantUtils.ACTIVITY_LOGIN_PROTOCOLACTIVITY)
class ProtocolActivity : BaseActivity<ProtocolModel?, ProtocolView?, ProtocolPresenter?>(),
    ProtocolView {

    private var isPrivacy: Boolean = true

    @JvmField
    @BindView(R.id.wv_protocol)
    var wvProtocol: WebView? = null

    @JvmField
    @BindView(R.id.img_back)
    var imgBack: ImageView? = null

    @JvmField
    @BindView(R.id.tv_title)
    var tvTitle: TextView? = null
    override fun createPresenter(): ProtocolPresenter? {
        return ProtocolPresenter()
    }


    override fun createModel(): ProtocolModel? {
        return ProtocolImpl()
    }

    override fun onCreate() {
        setContentView(R.layout.act_protocol);
        ButterKnife.bind(this);
        showMusicControl()
    }

    override fun initView() {
        val bundle = intent.extras
        StringUtil.setTypeFaceBold(tvTitle, this)
        if (bundle != null) {
            if (!TextUtils.isEmpty(bundle.getString("privacy"))) {
                tvTitle!!.text = "隐私政策"
                isPrivacy = true
            } else if (!TextUtils.isEmpty(bundle.getString("protocol"))) {
                tvTitle!!.text == "用户协议"
                isPrivacy = false
            }
        }
        WebViewUtils.WebViewSetting(this, wvProtocol, true, null)
        getPresenter()?.getProtocol()
        wvProtocol!!.setOnLongClickListener { true }
    }

    @OnClick(R.id.img_back)
    fun onClick(v: View) {
        when (v.id) {
            R.id.img_back -> finish()
        }
    }

    override fun dealLogicAfterInits() {
    }

    override fun getProtocolSucc(protocolBean: ProtocolBean?) {
        if (isPrivacy) {
            var downloadChannel = StringUtil.getChannelName(this);

            if (downloadChannel != null && downloadChannel.contains("Google")) {
                try {
                    wvProtocol!!.loadUrl(StringUtil.setStrText(protocolBean?.PRIVACY_GOOGLE))
                } catch (e: Exception) {
                    wvProtocol!!.loadUrl(ServerConstants.USER_PRIVACY_GOOGLE)
                    e.printStackTrace()
                }
            } else {
                wvProtocol!!.loadUrl(StringUtil.setStrText(protocolBean?.privacyPolicy))
            }
        } else {
            wvProtocol!!.loadUrl(StringUtil.setStrText(protocolBean?.videoAgreement))
        }

    }
}