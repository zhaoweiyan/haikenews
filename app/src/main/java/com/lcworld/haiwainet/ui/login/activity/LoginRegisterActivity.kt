package com.lcworld.haiwainet.ui.login.activity

import android.animation.ObjectAnimator
import android.annotation.SuppressLint
import android.app.Activity
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.provider.Settings
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.MotionEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.webkit.JavascriptInterface
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.databinding.DataBindingUtil
import cn.sharesdk.framework.Platform
import cn.sharesdk.framework.PlatformActionListener
import cn.sharesdk.framework.ShareSDK
import cn.sharesdk.sina.weibo.SinaWeibo
import cn.sharesdk.tencent.qq.QQ
import cn.sharesdk.wechat.friends.Wechat
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.common.utils.PermissionUtils
import com.aliyun.svideo.editor.util.ActivitiesAdd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.databinding.ActLoginRegisterBinding
import com.lcworld.haiwainet.framework.application.SoftApplication
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.*
import com.lcworld.haiwainet.framework.widget.bigpic.SendDongTaiDialog
import com.lcworld.haiwainet.framework.widget.bigpic.SendDongTaiDialog.DialogClickListener
import com.lcworld.haiwainet.framework.widget.dialog.AppealDailog
import com.lcworld.haiwainet.framework.widget.dialog.FiveToSixDailog
import com.lcworld.haiwainet.framework.widget.itface.IResult
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.login.bean.LoginBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.login.model.LoginModel
import com.lcworld.haiwainet.ui.login.modelimpl.LoginImpl
import com.lcworld.haiwainet.ui.login.presenter.LoginPresenter
import com.lcworld.haiwainet.ui.login.view.KeyBoardListenerHelper
import com.lcworld.haiwainet.ui.login.view.LoginView
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.luck.picture.lib.tools.ScreenUtils
import com.luck.picture.lib.tools.ThreadUtils.runOnUiThread
//import com.sensorsdata.analytics.android.sdk.SensorsDataAPI
import com.tencent.mm.opensdk.modelmsg.SendAuth
import com.tencent.mm.opensdk.openapi.WXAPIFactory
import com.zaaach.citypicker.citycode.AddressDictionaryBean
import com.zaaach.citypicker.citycode.CityCodePicker
import com.zaaach.citypicker.citycode.OnCodePickListener
import com.zaaach.citypicker.model.CountryBean
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import org.json.JSONException
import org.json.JSONObject
import java.util.*

@Route(path = ConstantUtils.ACTIVITY_LOGIN_REGISTER)
class LoginRegisterActivity : BaseActivity<LoginModel?, LoginView?, LoginPresenter?>(),
    LoginView, View.OnClickListener {
    var dataBinding: ActLoginRegisterBinding? = null
    private var webSettings: WebSettings? = null
    val instance by lazy { this }
    private var thirdpartmap: HashMap<String, String>? = null
    private val isFromMainActivty = false
    var isThirdPatyLogin = false
    var contentType = ""
    private var fiveToSixDialog: FiveToSixDailog? = null
    var agreement = false
    private var sendDongTaiDialog: SendDongTaiDialog? = null
    private val alertDialog: AlertDialog? = null
    var isHasFocus = false
    var isKeyBoardShow = false
    private var countryBean: CountryBean? = null
    var appealY: Float = 0f
    var protocolPrivacyY: Float = 0f
    var keyBoardListenerHelper: KeyBoardListenerHelper? = null

    /**fromPage
     * -1代表正常的登录注册
     * 1代表修改账号需要设置旧手机号
     * 2代表是未绑定手机号需要新绑定手机号
     * 3代表输入修改手机号输入旧手机号验证之后需要输入修改的新手机号
     * 不管重置还是修改，都用重置密码的类型
     * 4 忘记密码  Constants.Verify_Find_Pwd
     */
    private var fromPage = -1
    private var phoneNum: String? = ""


    companion object {
        var contentType: String? = ""
        var countryCode: String? = ""
        var verifyType: String? = null
        const val PERMISSION_REQUEST_CODE = 1001
    }

    var mHandler: Handler = object : Handler() {
        override fun handleMessage(msg: Message) {
            when (msg.what) {
                Constants.MSG_QQ_LOGIN_SUCCESS -> {
                    showToast(getString(R.string.qqauthorizsuccess))
                    if (msg.obj != null) {
                        val plat = msg.obj as Platform
                        thirdpartmap = HashMap()
                        thirdpartmap!!["nickName"] = plat.db.userName
                        thirdpartmap!!["avatar"] = plat.db.userIcon
                        thirdpartmap!!["gender"] = plat.db.userGender
                        getPresenter()!!.thirdpartlogin(Constants.Login_QQ, null, plat.db.token)
                    }
                }

                Constants.MSG_SINA_LOGIN_SUCCESS -> {
                    showToast(getString(R.string.weiboauthorizsuccess))
                    if (msg.obj != null) {
                        val plat = msg.obj as Platform
                        thirdpartmap = HashMap()
                        thirdpartmap!!["nickName"] = plat.db.userName
                        thirdpartmap!!["avatar"] = plat.db.userIcon
                        thirdpartmap!!["gender"] = plat.db.userGender
                        getPresenter()!!.thirdpartlogin(
                            Constants.Login_WeiBo,
                            plat.db.userId,
                            plat.db.token
                        )
                    }
                }

                Constants.MSG_WEIXIN_LOGIN_SUCCESS -> {
                    showToast(getString(R.string.wechatauthorizsuccess))
                    if (msg.obj != null) {
                        val plat = msg.obj as Platform
                        thirdpartmap = HashMap()
                        thirdpartmap!!["nickName"] = plat.db.userName
                        thirdpartmap!!["avatar"] = plat.db.userIcon
                        thirdpartmap!!["gender"] = plat.db.userGender
                    }
                }

                Constants.MSG_SHARE_CANCLE -> {
                    showToast(resources.getString(R.string.login_cancle))
                    if (msg.obj != null) {
                        showToast(resources.getString(R.string.login_cancle))
                    }
                }

                Constants.MSG_WEIXIN_LOGIN_FAIL -> if (Constants.NO_CLIENT) {
                    Constants.NO_CLIENT = false
                    showToast(resources.getString(R.string.no_wechat_client))
                } else {
                    showToast(resources.getString(R.string.login_error))
                }

                Constants.MSG_QQ_LOGIN_FAIL -> if (Constants.NO_CLIENT) {
                    Constants.NO_CLIENT = false
                    showToast(resources.getString(R.string.no_qq_client))
                } else {
                    showToast(resources.getString(R.string.login_error))
                }

                Constants.MSG_SINA_LOGIN_FAIL -> if (Constants.NO_CLIENT) {
                    Constants.NO_CLIENT = false
                    showToast(resources.getString(R.string.no_weibo_client))
                } else {
                    showToast(resources.getString(R.string.login_error))
                }

                else -> {
                }
            }
        }
    }

    /**
     * Activity生命周期中，onStart, onResume, onCreate都不是真正visible的时间点，真正的visible时间点是onWindowFocusChanged()函数被执行时。
    译注：从onWindowFocusChanged被执行起，用户可以与应用进行交互了，而这之前，对用户的操作需要做一点限制。
    我们就是在这onWindowFocusChanged来获取主按键的具体位置和宽高的,
    而在其他标准生命周期的接口中调用都是获取不到的，比如在onResume，onStart中都获取不到信息
     */
    override fun onWindowFocusChanged(hasFocus: Boolean) {
        if (hasFocus && !isHasFocus) {
            isHasFocus = true
            val location = IntArray(2)
            dataBinding!!.llAppeal.getLocationInWindow(location) //获取在当前窗口内的绝对坐标，含toolBar
            dataBinding!!.llAppeal.getLocationOnScreen(location)
            appealY = location[1].toFloat()
            val location1 = IntArray(2)
            dataBinding!!.llProtocolPrivacy.getLocationInWindow(location1) //获取在当前窗口内的绝对坐标，含toolBar
            dataBinding!!.llProtocolPrivacy.getLocationOnScreen(location1)
            protocolPrivacyY = location1[1].toFloat()
            if (!isKeyBoardShow) {
                objectAnimal()
            }
            when (fromPage) {
                -1, 2, 3, 5 -> {
                    dataBinding!!.etPhone.requestFocus()
                }
            }
        }

    }

    override fun onCreate() {
        dataBinding = DataBindingUtil.setContentView<ActLoginRegisterBinding>(
            this,
            R.layout.act_login_register
        )
        EventBus.getDefault().register(this)
        StringUtil.setTypeFaceBold(dataBinding!!.tvTitle, this)
        initWebSetting()
        keyBoardListenerHelper = KeyBoardListenerHelper(this)
        keyBoardListenerHelper!!.setOnKeyBoardChangeListener(object :
            KeyBoardListenerHelper.OnKeyBoardChangeListener {

            override fun OnKeyBoardShow() {
                if (!isKeyBoardShow) {
                    isKeyBoardShow = true
                }
            }

            override fun OnKeyBoardHide() {
                if (isKeyBoardShow) {
                    isKeyBoardShow = false
                    ObjectAnimator.ofFloat(
                        dataBinding!!.llProtocolPrivacy,
                        View.TRANSLATION_Y,
                        appealY - protocolPrivacyY,
                        0f
                    ).start()
                }
            }

        })

        dataBinding!!.etPhone.setOnTouchListener(View.OnTouchListener { v, event ->
            if (event.action == MotionEvent.ACTION_DOWN) {
                if (!isKeyBoardShow) {
                    objectAnimal()
                }
            }
            false
        })
    }

    fun objectAnimal() {
        var obj = ObjectAnimator.ofFloat(
            dataBinding!!.llProtocolPrivacy,
            View.Y,
            ScreenUtils.getScreenHeight(this).toFloat() - ScreenUtils.dip2px(this, 100f),
            appealY - AppUtils.getMeasureHeight(dataBinding!!.llAppeal)+ ScreenUtils.dip2px(this, 6f)
        )
        obj.duration = 300
        obj.start()
    }

    override fun initView() {
        getPre()
        initListner()
        protocol()
        val intent = intent
        if (intent != null) {
            fromPage = intent.getIntExtra("fromPage", -1)
            verifyType = intent.getStringExtra("verifyType")
            countryCode = intent.getStringExtra("countryCode")
            phoneNum = intent.getStringExtra("phoneNum")
//            agreement = intent.getBooleanExtra("agreement", false)
        }
        if (countryCode == null || countryCode!!.isEmpty()) {
            countryCode = "86"
        }
        if (phoneNum != null && phoneNum!!.isNotBlank()) {
            dataBinding!!.etPhone.setText(phoneNum)
        }
        if (countryCode != null && countryCode!!.isNotBlank()) {
            dataBinding!!.loginCountrycode.text = "+$countryCode"
        }
        dataBinding!!.ivAgreement.setImageDrawable(
            if (agreement) resources.getDrawable(R.mipmap.icon_agreement) else resources.getDrawable(
                R.mipmap.icon_agreement_default
            )
        )
        when (fromPage) {
//            -1 -> {
//                dataBinding!!.etPhone.requestFocus()
//            }
            1 -> {
                dataBinding!!.tvTitle.text = "变更手机号"
                dataBinding!!.tvNotice.text = "原手机号码验证"
                dataBinding!!.llCountrycode.isEnabled = false
                dataBinding!!.etPhone.setText(StringUtil.setStarMyPhone())
                countryCode = UserData.getUgcLoginInfo().countryCode
                dataBinding!!.loginCountrycode.text = "+$countryCode"
                dataBinding!!.etPhone.setTextColor(Color.parseColor("#99999A"))
                dataBinding!!.etPhone.isEnabled = false
                dataBinding!!.llAppeal.visibility = View.GONE
                dataBinding!!.llThird.visibility = View.GONE
                dataBinding!!.llProtocolPrivacy.visibility = View.GONE
                dataBinding!!.loginBtn.background =
                    resources.getDrawable(R.drawable.shape_login_pwd_blue_btn)
                dataBinding!!.loginBtn.isEnabled = true
                dataBinding!!.loginBtn.setTextColor(Color.WHITE)
            }

            2, 5 -> {
                dataBinding!!.tvTitle.text = "绑定手机号"
                dataBinding!!.tvNotice.text = "请输入您的新手机号码"
                dataBinding!!.llAppeal.visibility = View.GONE
                dataBinding!!.llThird.visibility = View.GONE
                dataBinding!!.llProtocolPrivacy.visibility = View.GONE
            }

            3 -> {
                dataBinding!!.tvTitle.text = "变更手机号"
                dataBinding!!.tvNotice.text = "请输入您的新手机号码"
                dataBinding!!.llAppeal.visibility = View.GONE
                dataBinding!!.llThird.visibility = View.GONE
                dataBinding!!.llProtocolPrivacy.visibility = View.GONE
            }
        }
    }

    private fun getPre() {
        if (intent.extras != null) {
            val bundle = intent.extras
            val code = bundle!!.getString("code")
            val message = bundle.getString("message")
            if (code != null && (code == "1202" || code == "1205")) {
                loginOut()
                ToastUtil.showShort(StringUtil.setStrText(message))
            }
        }
    }

    private fun initListner() {
        dataBinding!!.ivBack.setOnClickListener(this)
        dataBinding!!.ivBack.setOnClickListener(this)
        dataBinding!!.tvRead.setOnClickListener(this)
//        dataBinding!!.loginPwdForget.setOnClickListener(this)
        dataBinding!!.loginBtn.setOnClickListener(this)
        dataBinding!!.relLoginRegister.setOnClickListener(this)
//        dataBinding!!.llProtocolPrivacy.setOnTouchListener { view: View, motionEvent: MotionEvent ->{
//            motionEvent.action==Dawn
//        }
//
//        }
        dataBinding!!.loginVerificationCode.setOnClickListener(this)
        dataBinding!!.loginWx.setOnClickListener(this)
        dataBinding!!.loginQq.setOnClickListener(this)
        dataBinding!!.loginSina.setOnClickListener(this)
        dataBinding!!.loginPwd.setOnClickListener(this)
        dataBinding!!.llCountrycode.setOnClickListener(this)
        dataBinding!!.ivAgreement.setOnClickListener(this)
        dataBinding!!.ivAgreementFast.setOnClickListener(this)
        dataBinding!!.tvProtocol.setOnClickListener(this)
        dataBinding!!.tvPrivacy.setOnClickListener(this)
        dataBinding!!.tvProtocolFast.setOnClickListener(this)
        dataBinding!!.loginAppeal.setOnClickListener(this)
        dataBinding!!.loginBtnFast.setOnClickListener(this)
        dataBinding!!.tvOtherLogin.setOnClickListener(this)
        dataBinding!!.etPhone.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence, start: Int, before: Int, count: Int) {
//                llname.setBackgroundResource(R.drawable.bg_login_gray_frame)
//                llPwd.setBackgroundResource(R.drawable.bg_login_gray_frame)
//                dataBinding!!.tvError.visibility = View.INVISIBLE
            }

            override fun afterTextChanged(editText: Editable) {
                if (editText.toString()
                        .isNotEmpty() && (fromPage == 1 || fromPage == 2 || fromPage == 3 || fromPage == 5)
                ) {
                    dataBinding!!.loginBtn.background =
                        resources.getDrawable(R.drawable.shape_login_pwd_blue_btn)
                    dataBinding!!.loginBtn.isEnabled = true
                    dataBinding!!.loginBtn.setTextColor(Color.WHITE)
                } else if (fromPage == 1 || fromPage == 2 || fromPage == 3 || fromPage == 5) {
                    dataBinding!!.loginBtn.background =
                        resources.getDrawable(R.drawable.shape_login_pwd_btn)
                    dataBinding!!.loginBtn.isEnabled = false
                    dataBinding!!.loginBtn.setTextColor(Color.parseColor("#8B8C8C"))
                } else {
                    setLoginBtnBackGround()
                }
            }
        })
    }

    override fun onClick(v: View?) {
        when (v!!.id) {
            R.id.iv_back -> {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(dataBinding!!.etPhone.windowToken, 0)
                finish()
            }

            R.id.tv_read -> {
            }

            R.id.ll_countrycode -> {
                val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                imm.hideSoftInputFromWindow(dataBinding!!.etPhone.windowToken, 0)
                if (PermissionUtils.checkPermissionLocation(this, PERMISSION_REQUEST_CODE)) {
                    showCountry()
                }
            }

            R.id.login_pwd -> {
                isThirdPatyLogin = false
                TransitIntent.getInstance().intentPasswordLogin(
                    fromPage,
                    verifyType,
                    countryCode,
                    dataBinding!!.etPhone.text.toString(),
                    agreement
                )
                finish()
            }

            R.id.rel_login_register -> {
                hideKeyboard(dataBinding!!.relLoginRegister.windowToken)
            }

            R.id.iv_agreement, R.id.iv_agreement_fast -> {
                agreement = !agreement
                protocol()
            }

            R.id.tv_protocol, R.id.tv_protocol_fast -> showProtocolPrivacy("protocol")
            R.id.tv_privacy -> showProtocolPrivacy("privacy")
            R.id.login_appeal -> showAppeal()
            R.id.login_wx -> {
                if (!agreement) {
                    ToastUtil.showShort("请先勾选同意《用户协议》和《隐私政策》")
                    return
                }
                isThirdPatyLogin = true
                Constants.isThirdPatyLogin = true
                //                Platform wechat = ShareSDK.getPlatform(Wechat.NAME);
//                authorize(wechat);
                val api =
                    WXAPIFactory.createWXAPI(this, Constants.WECHAT_APP_ID, false)
                if (api.isWXAppInstalled) {
                    val req = SendAuth.Req()
                    req.scope = "snsapi_userinfo"
                    req.state = "carjob_wx_login"
                    api.sendReq(req)
                } else {
                    ToastUtil.showShort("没有安装微信应用!")
                }
            }

            R.id.login_qq -> {
                if (!AppUtils.isFastClick()) {
                    return
                }
                if (!agreement) {
                    ToastUtil.showShort("请先勾选同意《用户协议》和《隐私政策》")
                    return
                }

                isThirdPatyLogin = true
                Constants.isThirdPatyLogin = true
                val qzone = ShareSDK.getPlatform(QQ.NAME)
                //                if (isAvilible("com.tencent.mobileqq")) {
                authorize(qzone)
            }

            R.id.login_sina -> {
                if (!AppUtils.isFastClick()) {
                    return
                }
                if (!agreement) {
                    ToastUtil.showShort("请先勾选同意《用户协议》和《隐私政策》")
                    return
                }

                isThirdPatyLogin = true
                Constants.isThirdPatyLogin = true
                val sina = ShareSDK.getPlatform(SinaWeibo.NAME)
                authorize(sina)
            }

            R.id.login_phone -> isThirdPatyLogin = false
            R.id.login_btn -> {
                isThirdPatyLogin = false
                Constants.isThirdPatyLogin = false
                ActivitiesAdd.addActivity(this)
                if (verifyType == null || verifyType!!.isEmpty()) {
                    verifyType = Constants.Verify_Login
                }
                val phoneNUm = dataBinding!!.etPhone.text.toString()
                if (countryCode.equals("86") && phoneNUm.length != 11) {
                    ToastUtil.showShort("请输入正确的手机号")
                } else {
                    val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(dataBinding!!.etPhone.windowToken, 0)
                    isHasFocus = true;
                    TransitIntent.getInstance()
                        .intentVerificationCode(
                            dataBinding!!.etPhone.text.toString(),
                            countryCode,
                            verifyType,
                            fromPage
                        )
                }
            }
        }
    }

    /**
     * 获取验证码
     */
    private fun getVerCode() {
        val name = dataBinding!!.etPhone.text.toString()
        if (TextUtils.isEmpty(name)) {
            showToast(getString(R.string.enter_phone))
            return
        }
        dataBinding!!.webview.visibility = View.VISIBLE
        dataBinding!!.webview.loadUrl("file:///android_asset/tcaptcha.html")
    }


    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebSetting() {
        dataBinding!!.webview.setBackgroundColor(0)
        // 设置填充透明度
        dataBinding!!.webview.background.alpha = 0
        webSettings = dataBinding!!.webview.settings
        webSettings!!.useWideViewPort = true
        webSettings!!.loadWithOverviewMode = true
        // 禁用缓存
        webSettings!!.cacheMode = WebSettings.LOAD_NO_CACHE
        dataBinding!!.webview.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                view.loadUrl(url)
                return true
            }
        }
        // 开启js支持
        webSettings!!.javaScriptEnabled = true
        dataBinding!!.webview.addJavascriptInterface(JsBridge(dataBinding!!, this), "jsBridge")
    }

    class JsBridge(binding: ActLoginRegisterBinding, loginRegisterActivity: LoginRegisterActivity) {
        var dataBinding: ActLoginRegisterBinding = binding
        var loginRegisterActivity: LoginRegisterActivity = loginRegisterActivity

        @JavascriptInterface
        fun getData(data: String?) {
            try {
                val jsonObject = JSONObject(data)
                val ticket = jsonObject.getString("ticket")
                val randstr = jsonObject.getString("randstr")
                runOnUiThread(Runnable {
                    TimeCountUtil(
                        loginRegisterActivity,
                        60000,
                        1000,
                        dataBinding.loginBtn
                    ).start()
                    loginRegisterActivity.getPresenter()!!.getCode(
                        ticket,
                        randstr,
                        dataBinding.etPhone.text.toString(),
                        countryCode.toString().trim { it <= ' ' },
                        Constants.Verify_Login
                    )
                    dataBinding.webview.visibility = View.GONE

                })

            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }

        @JavascriptInterface
        fun cancelCaptcha() {
            runOnUiThread(Runnable { dataBinding.webview.visibility = View.GONE })
        }
        @JavascriptInterface
        fun captchaError() {
            runOnUiThread {
                ToastUtil.showShort("发生错误，请重试")
                dataBinding.webview.visibility = View.GONE
            }
        }
    }

    private fun showCountry() {
        dataBinding!!.loginContainer.visibility = View.VISIBLE
        if (UNBDLocationUtil.getInstance().getLocations(this) != null) {
            val locations = UNBDLocationUtil.getInstance().getLocations(this)
            getPresenter()!!.getCountryCode(locations.latitude, locations.longitude)
        } else {
            countryBean!!.countryName = "中国"
            countryBean!!.countryCode2 = "CN"
            countryBean!!.phoneCode = "86"
            showCountryPop()
        }
    }

    /**
     * 去申诉
     */
    fun showAppeal() {
        if (sendDongTaiDialog == null) {
            sendDongTaiDialog = SendDongTaiDialog(this)
            sendDongTaiDialog!!.setButtonTextShow("个人账号", "海客号", "取消")
        }
        sendDongTaiDialog!!.setmDialogClickListener(DialogClickListener { id ->
            if (id == R.id.btn_take_photo) {
                TransitIntent.intentAppeal(true)
            } else if (id == R.id.btn_pick_photo) {
                TransitIntent.intentAppeal(false)
            }
            sendDongTaiDialog!!.dismiss()
        })
        sendDongTaiDialog!!.show()
    }

    /**
     * 查看用户协议
     */
    private fun showProtocolPrivacy(str: String) {
        val bundle = Bundle()
        bundle.putString(str, str)
        TransitIntent.intentProtocolActivity(bundle)
    }

    /**
     * 同意用户协议
     */
    private fun protocol() {
        dataBinding!!.loginBtn.isEnabled = agreement
        dataBinding!!.ivAgreement.setImageDrawable(
            if (agreement) resources.getDrawable(R.mipmap.icon_agreement) else resources.getDrawable(
                R.mipmap.icon_agreement_default
            )
        )
        dataBinding!!.ivAgreementFast.setImageDrawable(
            if (agreement) resources.getDrawable(R.mipmap.icon_agreement) else resources.getDrawable(
                R.mipmap.icon_agreement_default
            )
        )
        dataBinding!!.loginBtnFast.isEnabled = agreement
        dataBinding!!.loginBtnFast.background =
            if (agreement) resources.getDrawable(R.drawable.shape_login_pwd_blue_btn) else resources.getDrawable(
                R.drawable.shape_login_pwd_btn
            )
        setLoginBtnBackGround()
    }

    private fun setLoginBtnBackGround() {
        if (agreement && StringUtil.isNotNull(dataBinding!!.etPhone.text.toString())
        ) {
            dataBinding!!.loginBtn.background =
                resources.getDrawable(R.drawable.shape_login_pwd_blue_btn)
            dataBinding!!.loginBtn.isEnabled = true
            dataBinding!!.loginBtn.setTextColor(Color.WHITE)
        } else {
            dataBinding!!.loginBtn.background =
                resources.getDrawable(R.drawable.shape_login_pwd_btn)
            dataBinding!!.loginBtn.isEnabled = false
            dataBinding!!.loginBtn.setTextColor(Color.parseColor("#8B8C8C"))
        }
    }

    private fun authorize(plat: Platform?) {
        if (plat == null) {
            return
        }
        plat.removeAccount(true)
        //SSO授权，传false默认是客户端授权
        plat.SSOSetting(false)
        plat.platformActionListener = MyPlatformActionListener(mHandler)
        plat.showUser(null)
    }

    /**
     * 存储用户信息
     *
     * @param bean
     */
    override fun loginSucc(bean: LoginBean) {
        var schoolName: String? = null
        if (bean.school != null) {
            schoolName = bean.school.schoolName
        }
//        SensorsUtils.profileSet(
//            bean.gender,
//            bean.phone,
//            bean.longitude,
//            bean.latitude,
//            bean.email,
//            schoolName,
//            bean.createTime
//        )
        UserData.setUgcLoginInfo(bean) //用于pgc列表的add（0）
        UserData.setUgcToken(bean.tokenInfo) //用于pgc列表的获取--基本没用了，使用pgctoken也可以获取pgc列表
        UserData.setNowToken(bean.tokenInfo) //用于token头文件
        getPresenter()!!.getUserInfo(StringUtil.setStrText(bean.mediaId)) //用于用户信息的存储
    }

    override fun getUserInfoSucc(mList: List<UserBean>) {
        refreshuser(mList[0])
    }


    //更新用户信息
    private fun refreshuser(bean: UserBean) {
        UserData.setUserInfo(bean)
        val c = Calendar.getInstance() //
        val mYear = c[Calendar.YEAR] // 获取当前年份
        val age: Int = if (TextUtils.isEmpty(bean.age)) {
            0
        } else {
            Integer.valueOf(bean.age)
        }
//        SensorsUtils.profileSet(bean.mediaType, bean.name, bean.mediaId)
//        SensorsUtils.profileSet(mYear - age)
        refresh()
        showToast(resources.getString(R.string.login_succ))
        //        //登录成功后刷新所有需要刷新的页面
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_SUCC_))
        //
        if (isFromMainActivty) {
            setResult(Activity.RESULT_OK)
        }
        finish()
    }

    override fun unRegistError() {
//        loginPwd.setText("")
//        llPwd.setBackgroundResource(R.drawable.bg_login_red_frame)
        dataBinding!!.etPhone.setText("")
//        dataBinding!!.llname.setBackgroundResource(R.drawable.bg_login_red_frame)
        dataBinding!!.etPhone.requestFocus()
    }

    override fun getVerificationCodesucc() {
        ToastUtil.showShort(getString(R.string.getverificationcodesucc))
    }

    override fun getVerificationCodefail(message: String) {
        if ("" == message) {
            ToastUtil.showShort(getString(R.string.getverificationcodefail))
        } else {
            ToastUtil.showLong(message)
        }
    }

    override fun getCountryCode(countryCodeBean: CountryCodeBean) {
        countryBean!!.countryName = StringUtil.setStrText(countryCodeBean.countryName)
        countryBean!!.countryCode2 = StringUtil.setStrText(countryCodeBean.countryCode2)
        countryBean!!.phoneCode = StringUtil.setStrText(countryCodeBean.phoneCode)
        showCountryPop()
    }

    override fun loginError(message: String) {
        if (StringUtil.setStrText(message) == "1203") {
            if (fiveToSixDialog == null) {
                fiveToSixDialog = FiveToSixDailog(this)
            }
            if (fiveToSixDialog!!.isShowing) {
                fiveToSixDialog!!.show()
            }
        } else if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            showAppealDialog(message.split("@#%ABC").toTypedArray()[1])
        } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            ToastUtil.showShort(message.split("@#%ABC").toTypedArray()[1])
        }
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_FAIL_))
//        loginPwd.setText("")
//        loginPwd.requestFocus()
//        llPwd.setBackgroundResource(R.drawable.bg_login_red_frame)
    }

    override fun thirdpartloginSucc(loginBean: LoginBean?) {
        setNext(loginBean)
    }

    //显示国家列表
    private fun showCountryPop() {
        showProgressDialog()
        dataBinding!!.loginContainer.visibility = View.VISIBLE
        RetrofitUtils.getCountry()
            .subscribe(object : RxSubscriberCallBack<AddressResponse?>(mvpView) {
                override fun onFailed(message: String) {
                    dismissProgressDialog()
                }


                override fun onSuccess(addressResponse: AddressResponse?) {
                    CityCodePicker.getInstance()
                        .setFragmentManager(supportFragmentManager) //此方法必须调用
                        .setContainer(R.id.login_container)
                        .setLocalCountry(countryBean)
                        .setCountries(addressResponse!!.data)
                        .setOnPickListener(object : OnCodePickListener {
                            override fun onPick(position: Int, data: AddressDictionaryBean) {
                                countryCode = data.phoneCode
                                dataBinding!!.loginCountrycode.text = "+$countryCode"
                                dataBinding!!.loginContainer.visibility = View.GONE
                            }

                            override fun onBack() {
                                dataBinding!!.loginContainer.visibility = View.GONE
                            }

                            override fun pickLocationAddress() {}
                        })
                        .setLocationListener { null }
                        .show()
                }
            })
    }

    override fun thirdpartloginFail() {
        showToast(getString(R.string.login_error))
    }


    class MyPlatformActionListener(handler: Handler) : PlatformActionListener {
        val mHandler = handler
        override fun onComplete(platform: Platform, i: Int, hashMap: HashMap<String, Any>) {
            val thirdPartyType = platform.name
            val msg = Message()
            LogUtils.d("i==$i  thirdPartyType==$thirdPartyType")
            if (i == Platform.ACTION_USER_INFOR) {
                if (thirdPartyType == Constants.LOGIN_DWECHAT) {
                    msg.what = Constants.MSG_WEIXIN_LOGIN_SUCCESS
                    msg.obj = platform
                } else if (thirdPartyType == Constants.LOGIN_QQ) {
                    msg.what = Constants.MSG_QQ_LOGIN_SUCCESS
                    msg.obj = platform
                    val b = Bundle()
                    b.putSerializable("map", hashMap)
                    msg.data = b
                } else {
                    msg.what = Constants.MSG_SINA_LOGIN_SUCCESS
                    msg.obj = platform
                }
                mHandler.sendMessage(msg)
            }
        }

        override fun onError(platform: Platform, i: Int, throwable: Throwable) {
            // TODO Auto-generated method stub
            LogUtils.d("error i==" + i + "  thirdPartyType==" + platform.name)
            if (platform.name == Wechat.NAME) {
                if (!platform.isClientValid) {
                    Constants.NO_CLIENT = true
                }
            }
            val msg = Message()

            // TODO Auto-generated method stub
            if (platform.name == Wechat.NAME) {
                if (!platform.isClientValid) {
                    Constants.NO_CLIENT = true
                    msg.what = Constants.MSG_WEIXIN_LOGIN_FAIL
                }
            }

            // TODO Auto-generated method stub
            if (platform.name == QQ.NAME) {
                if (!platform.isClientValid) {
                    Constants.NO_CLIENT = true
                    msg.what = Constants.MSG_QQ_LOGIN_FAIL
                }
            }
            if (platform.name == SinaWeibo.NAME) {
                if (!platform.isClientValid) {
                    Constants.NO_CLIENT = true
                    msg.what = Constants.MSG_SINA_LOGIN_FAIL
                }
            }
            mHandler.sendMessage(msg)
        }

        override fun onCancel(platform: Platform, i: Int) {
            val msg = Message()
            msg.what = Constants.MSG_SHARE_CANCLE
            mHandler.sendMessage(msg)
        }
    }

    /**
     * @param event 微信授权成功开始登陆   10.16先注释
     */
    @Subscribe(threadMode = ThreadMode.MAIN)
    fun onMessage(event: MessageEvent<*>?) {
        if (event != null) {
            if (event.code == MessageEvent.LOGIN_WECHAT) {
                LogUtils.d("w微信第一步")
                if (event.data is LoginBean) {
                    val loginBean = event.data as LoginBean
                    loginBean.let { setNext(it) }
                } else {
                    val message = event.param1
                    if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
                        showAppealDialog(message.split("@#%ABC").toTypedArray()[1])
                    } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
                        ToastUtil.showShort(message.split("@#%ABC").toTypedArray()[1])
                    }
                }
            }
        }
    }

    private fun setNext(loginBean: LoginBean?) {
        UserData.setUgcLoginInfo(loginBean) //用于pgc列表的add（0）
        if (loginBean != null && loginBean.isGrant != null && loginBean.isGrant == "0") {
            //走注册流程
//            TransitIntent.getInstance().intentVerifyPhone(Constants.Verify_Register)
            TransitIntent.intentLoginRegister(2, Constants.Verify_Register, "")
            finish()
        } else {
            UserData.setUgcToken(loginBean!!.tokenInfo) //用于pgc列表的获取---不用了，用pgcToken也可以获取列表
            UserData.setNowToken(loginBean.tokenInfo) //用于token头文件
            getPresenter()!!.getUserInfo(
                StringUtil.setStrText(
                    loginBean.mediaId
                )
            ) //用于用户信息的存储
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        dismissProgressDialog()
        EventBus.getDefault().unregister(this)
        keyBoardListenerHelper!!.destroy()//避免内存泄漏，需要及时释放
        mHandler.removeCallbacksAndMessages(null)
    }

    fun refresh() {
        if (!TextUtils.isEmpty(LoginRegisterActivity.contentType)) {
            if (LoginRegisterActivity.contentType == Constants.TYPE_ARTICLE) {
                EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.ARTICLE_REFRESH))
            } else if (LoginRegisterActivity.contentType == Constants.TYPE_FREASH) {
                EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.FRESH_REFRESH))
            } else if (LoginRegisterActivity.contentType == Constants.TYPE_VIDEO) {
                EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.VIDEO_REFRESH))
            } else if (LoginRegisterActivity.contentType == Constants.TYPE_ALTAS) {
                EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.ALTAS_REFRESH))
            }
        }
    }

    /**
     * 如果因为禁用进入的登录页，那么需要先退出登录
     * 禁用的情况下，不记录最新登录状态，不走快捷登录
     */
    private fun loginOut() {
        //将保存的用户id置空
//        SensorsDataAPI.sharedInstance().logout()
        UserData.setUgcLoginInfo(null)
        UserData.setUserInfo(null)
        UserData.setUgcToken(null)
        UserData.setNowToken(null)
        UserData.setPgcTokenList(null)
        //退出登录后刷新附近的人
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_LOGOUT))
    }

    private fun showAppealDialog(message: String) {
        val appealDailog = AppealDailog(this, message, true)
        appealDailog.show()
        appealDailog.setOnResult(object :
            IResult {
            override fun sucess() {
                ActivitiesAdd.addActivity(this@LoginRegisterActivity)
            }

            override fun fail() {

            }

        })
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String?>,
        grantResults: IntArray,
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_REQUEST_CODE) {
            var isAllGranted = true
            // 判断是否所有的权限都已经授予了
            for (grant in grantResults) {
                if (grant != PackageManager.PERMISSION_GRANTED) {
                    isAllGranted = false
                    break
                }
            }
            if (isAllGranted) {
                // 如果所有的权限都授予了
                showCountry()
            } else {
                // 弹出对话框告诉用户需要权限的原因, 并引导用户去应用权限管理中手动打开权限按钮
                showPermissionDialog()
            }
        }
    }

    /**
     * 系统授权设置的弹框
     */
    var openAppDetDialog: AlertDialog? = null

    private fun showPermissionDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setMessage(getString(com.aliyun.apsara.alivclittlevideo.R.string.app_name) + "需要访问 \"位置读写权限\",否则会影响获取位置的功能使用, 请到 \"应用信息 -> 权限\" 中设置！")
        builder.setPositiveButton("去设置") { dialog, which ->
            val intent = Intent()
            intent.action = Settings.ACTION_APPLICATION_DETAILS_SETTINGS
            intent.addCategory(Intent.CATEGORY_DEFAULT)
            intent.data = Uri.parse("package:$packageName")
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            intent.addFlags(Intent.FLAG_ACTIVITY_NO_HISTORY)
            intent.addFlags(Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS)
            startActivity(intent)
        }
        builder.setCancelable(false)
        builder.setNegativeButton(
            "暂不设置"
        ) { _, _ ->
            countryBean!!.countryName = "中国"
            countryBean!!.countryCode2 = "CN"
            countryBean!!.phoneCode = "86"
            showCountryPop()
        }
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create()
        }
        if (null != openAppDetDialog && !openAppDetDialog!!.isShowing) {
            openAppDetDialog!!.show()
        }
    }

    override fun dealLogicAfterInits() {
        countryBean = CountryBean()
    }

    override fun createPresenter(): LoginPresenter? {
        return LoginPresenter()
    }

    override fun createModel(): LoginModel? {
        return LoginImpl()
    }

    override fun onBackPressed() {
        if (dataBinding!!.loginContainer != null && dataBinding!!.loginContainer.visibility == View.VISIBLE) {
            dataBinding!!.loginContainer.visibility = View.GONE
        } else {
            super.onBackPressed()
        }
    }
}