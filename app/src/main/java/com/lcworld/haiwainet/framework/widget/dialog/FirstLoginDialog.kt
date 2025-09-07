package com.lcworld.haiwainet.framework.widget.dialog

import android.app.Dialog
import android.content.Context
import android.graphics.Paint
import android.os.Bundle
import android.text.TextUtils
import android.util.DisplayMetrics
import android.view.*
import butterknife.ButterKnife
import butterknife.OnClick
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.network.BaseDataResponse
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.*
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.login.bean.LoginBean
import com.lcworld.haiwainet.ui.login.bean.TokenBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.utils.TransitIntent
import kotlinx.android.synthetic.main.dialog_first_login.*
import kotlinx.android.synthetic.main.include_confirm_protocol.*
import org.greenrobot.eventbus.EventBus
import java.util.*

class FirstLoginDialog(context: Context, contentType: String?) :
    Dialog(context, R.style.dialog_style) {

    private var contentType: String?
    var mContext: Context? = null
    var agreement = false

    init {
        this.mContext = context
        this.contentType = contentType
        initView()
    }


    fun initView() {
        val view = View.inflate(mContext, R.layout.dialog_first_login, null)
        ButterKnife.bind(this, view)
        setContentView(view)
        window!!.setGravity(Gravity.BOTTOM)
        setCanceledOnTouchOutside(true) // 设置点击屏幕Dialog不消失
        //        setCancelable(false);
        val dm2: DisplayMetrics = mContext!!.resources!!.displayMetrics
        val lp = window!!.attributes
        lp.width = dm2.widthPixels //设置宽度
        window!!.attributes = lp
        initFont()
    }


    private fun initFont() {
        StringUtil.setTypeFaceBold(tv_title, mContext)
        StringUtil.setTypeFaceBold(tv_nickname, mContext)
        val loginBean = UserData.getUgcLoginInfo()
        if(loginBean!=null)   {
            tv_nickname.text=StringUtil.setStrText(loginBean.mediaName)
            GlideUtil.showHkCircleImage(StringUtil.setStrText(loginBean.icon), iv_avatar)
        }
        tv_protocol.paint.flags=Paint.UNDERLINE_TEXT_FLAG
        tv_privacy.paint.flags=Paint.UNDERLINE_TEXT_FLAG
    }

    @OnClick(
        R.id.login_btn_fast,
        R.id.tv_other_login,
        R.id.lin_protocol,
        R.id.tv_protocol,
        R.id.tv_privacy,
        R.id.iv_close
    )
    fun click(view: View) {
        when (view.id) {
            R.id.login_btn_fast -> fastLogin()
            R.id.tv_other_login -> intentLoginRegiste()
            R.id.lin_protocol -> protocol()
            R.id.tv_protocol ->showProtocolPrivacy("protocol")
            R.id.tv_privacy -> showProtocolPrivacy("privacy")
            R.id.iv_close->{
                dismiss()

//                showAppealDialog("序列算算算序列算算算序列算算算序列算算算序列算算算序列算算算序列算算算序列算算算序列算算算序列算算算")
            }
        }
    }

    private fun intentLoginRegiste() {
        TransitIntent.intentLoginRegister(-1)
        dismiss()
    }

    /**
     * 查看用户协议
     */
    private fun showProtocolPrivacy(str: String) {
        val bundle = Bundle()
        bundle.putString(str, str)
        TransitIntent.intentProtocolActivity(bundle)
    }

    private fun fastLogin() {
        if (agreement) {
            val loginBean = UserData.getUgcLoginInfo()
            refreshToken(loginBean)
        }else{
            ToastUtil.showShort("请先勾选同意《用户协议》和《隐私政策》")
        }

    }

    private fun refreshToken(loginBean: LoginBean) {
        if(loginBean.tokenInfo!=null&&loginBean.tokenInfo.refreshToken!=null){
            RetrofitUtils.getBaseAppInstance().refreshToken(loginBean.tokenInfo.refreshToken).subscribe(object: RxSubscriberCallBack<BaseDataResponse<TokenBean>>(null) {
                override fun onFailed(message: String?) {
                    if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
                        showAppealDialog(message!!.split("@#%ABC").toTypedArray()[1])
                    } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
                        ToastUtil.showShort(message!!.split("@#%ABC").toTypedArray()[1])
                    }else{
                        ToastUtil.showShort(message)
                    }
                }

                override fun onSuccess(t: BaseDataResponse<TokenBean>?) {
                    getMeadiaSearchinfo(t!!.data,loginBean);
                }

            });
        }else{
            ToastUtil.showShort("本地token为空，请使用其他方式登录")
        }


    }

    private fun showAppealDialog(message: String) {
        val appealDailog = AppealDailog(mContext!!, message,true)
        appealDailog.show()
    }
    fun getMeadiaSearchinfo(token: TokenBean, loginBean: LoginBean){
        UserData.setUgcToken(token)
        UserData.setNowToken(token)
        RetrofitUtils.getBaseAppInstance().searchMediainfo(
            "ugc",
            StringUtil.setStrText(loginBean.mediaId)
        ).subscribe(object :
            RxSubscriberCallBack<BaseDataResponse<List<UserBean>>>(null) {
            override fun onFailed(message: String?) {
                ToastUtil.showShort(message)
                EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_FAIL_))
            }

            override fun onSuccess(t: BaseDataResponse<List<UserBean>>?) {
                if (t != null) {
                    val data = t.data
                    refreshuser(data[0])
                    dismiss()
                }
            }
        })
    }

    /**
     * 同意用户协议
     */
    private fun protocol() {
        agreement = !agreement
        if (agreement) {
            iv_agreement.setImageDrawable(mContext!!.resources.getDrawable(R.mipmap.icon_agreement))
        } else {
            iv_agreement.setImageDrawable(mContext!!.resources.getDrawable(R.mipmap.icon_agreement_default))
        }

    }

    //更新用户信息
    private fun refreshuser(bean: UserBean) {
        UserData.setUserInfo(bean)
        val c = Calendar.getInstance() //
        val mYear = c[Calendar.YEAR] // 获取当前年份
        val age: Int = if (TextUtils.isEmpty(bean.age)) {
            0
        } else {
            Integer.valueOf(StringUtil.setIntText(bean.age))
        }
//        SensorsUtils.profileSet(bean.mediaType, bean.name, bean.mediaId)
//        SensorsUtils.profileSet(mYear - age)
        refresh()

        ToastUtil.showShort(mContext?.resources?.getString(R.string.login_succ))
        //        //登录成功后刷新所有需要刷新的页面
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_SUCC_))
        dismiss()
    }

    fun refresh() {
        if (!TextUtils.isEmpty(contentType)) {
            when (contentType) {
                Constants.TYPE_ARTICLE -> {
                    EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.ARTICLE_REFRESH))
                }
                Constants.TYPE_FREASH -> {
                    EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.FRESH_REFRESH))
                }
                Constants.TYPE_VIDEO -> {
                    EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.VIDEO_REFRESH))
                }
                Constants.TYPE_ALTAS -> {
                    EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.ALTAS_REFRESH))
                }
            }
        }
    }

}