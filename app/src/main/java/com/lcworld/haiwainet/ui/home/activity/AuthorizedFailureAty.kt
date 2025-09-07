package com.lcworld.haiwainet.ui.home.activity

import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import com.alibaba.android.arouter.facade.annotation.Route
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.ui.main.model.TestModel
import com.lcworld.haiwainet.ui.main.modelimpl.TestImpl
import com.lcworld.haiwainet.ui.main.presenter.TestPresenter
import com.lcworld.haiwainet.ui.main.view.TestView
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent

@Route(path = ConstantUtils.ACTIVITY_HOME_AUTHORIZEDFAILUREATY)
class AuthorizedFailureAty : BaseActivity<TestModel?, TestView?, TestPresenter?>() {
    @JvmField
    @BindView(R.id.img_cancel)
    var imgCancel: ImageView? = null

    @JvmField
    @BindView(R.id.img_failure)
    var imgFailure: ImageView? = null

    @JvmField
    @BindView(R.id.tv_failure)
    var tvFailure: TextView? = null

    @JvmField
    @BindView(R.id.tv_notice)
    var tvNotice: TextView? = null

    @JvmField
    @BindView(R.id.tv_ensure)
    var tvEnsure: TextView? = null
    override fun createPresenter(): TestPresenter? {
        return TestPresenter()
    }

    override fun initView() {
    }

    override fun createModel(): TestModel? {
        return TestImpl()
    }

    override fun onCreate() {
        setContentView(R.layout.act_authorized_failure);
        ButterKnife.bind(this);
        StringUtil.setTypeFaceBold(tvFailure, this);
        StringUtil.setTypeFaceBold(tvEnsure, this);
        val bundle = intent.extras;

        if (bundle != null) {
            var type = bundle.getString("type", "");
            if (!TextUtils.isEmpty(type)) {
                if (type=="scan") {
                    tvNotice!!.visibility = View.GONE;
                    tvFailure!!.text=="扫描失败";
                } else if (type=="scan003"||type=="authorize") {
                    tvFailure!!.text=="身份验证失败，请重新扫描";
                    tvNotice!!.text=="需确保扫描账户为当前海客号的管理员"
                }
            }
        }
    }

    override fun dealLogicAfterInits() {
    }
    @OnClick(R.id.img_cancel, R.id.tv_ensure)
    fun onClick(v : View) {
        when (v.id) {
            R.id.img_cancel->finish()
            R.id.tv_ensure->{
                TransitIntent.intentScanAty();
                finish();
            }
        }
    }
}