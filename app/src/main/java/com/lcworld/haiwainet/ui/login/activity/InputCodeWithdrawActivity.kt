package com.lcworld.haiwainet.ui.login.activity

import android.content.Context
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.webkit.JavascriptInterface
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText
import butterknife.ButterKnife
import butterknife.OnClick
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.editor.util.ActivitiesAdd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.application.SoftApplication
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.SensorsUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.TimeCountUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.framework.widget.MyEditText.showKeyboard
import com.lcworld.haiwainet.framework.widget.dialog.AppealDailog
import com.lcworld.haiwainet.framework.widget.dialog.FiveToSixDailog
import com.lcworld.haiwainet.framework.widget.itface.IResult
import com.lcworld.haiwainet.receiver.MessageEvent
import com.lcworld.haiwainet.ui.login.bean.LoginBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.login.model.InputVerificationModel
import com.lcworld.haiwainet.ui.login.modelimpl.InputVerificationCodeImpl
import com.lcworld.haiwainet.ui.login.presenter.InputVerificationCodePresenter
import com.lcworld.haiwainet.ui.login.view.InputVerificationCodeView
import com.lcworld.haiwainet.ui.login.view.KeyBoardListenerHelper
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.luck.picture.lib.tools.ThreadUtils
//import com.sensorsdata.analytics.android.sdk.SensorsDataAPI
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.et_verify_code_1
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.et_verify_code_2
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.et_verify_code_3
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.et_verify_code_4
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.et_verify_code_5
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.et_verify_code_6
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.tv_phoneno
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.tv_resend
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.tv_title
import kotlinx.android.synthetic.main.activity_input_withdraw_code_layout.webview
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import org.json.JSONException
import org.json.JSONObject
import java.util.Calendar

@Route(path = ConstantUtils.ACTIVITY_WITHDRAW_CODE)
class InputCodeWithdrawActivity :
    BaseActivity<InputVerificationModel?, InputVerificationCodeView?, InputVerificationCodePresenter?>(),
    InputVerificationCodeView, View.OnClickListener {
    var isKeyBoardShow = false
    private var webSettings: WebSettings? = null
    private var fiveToSixDialog: FiveToSixDailog? = null

    /**fromPage
     * -1代表正常的登录注册
     * 1代表修改账号需要设置旧手机号
     * 2代表是未绑定手机号需要新绑定手机号
     * 3代表输入修改手机号输入旧手机号验证之后需要输入修改的新手机号
     * 不管重置还是修改，都用重置密码的类型
     * 4 忘记密码、重置密码  Constants.Verify_Find_Pwd Constants.Verify_Modify_Pwd
     * 5、修改密码--更改手机号，没有旧手机号的情况
     * 6、注销账号的校验，单独类 InputCodeWithdrawActivity,这里只是做个说明
     */
    companion object {
        var phoneNum: String? = null
        var countryCode: String? = null
        var verifyType: String? = null
        var verCode: String? = null
        var isLast: Boolean? = false
        var fromPage = -1
    }

    override fun onCreate() {
        EventBus.getDefault().register(this)
        setContentView(R.layout.activity_input_withdraw_code_layout)
        ButterKnife.bind(this);
        initWebSetting()
        getVerCode()
        StringUtil.setTypeFaceBold(tv_title, this)
        setListener()
        countryCode = "86"
        val intent = intent
        if (intent != null) {
            phoneNum = intent.getStringExtra("phoneNum")
            countryCode = intent.getStringExtra("countryCode")
            verifyType = intent.getStringExtra("verifyType")
            fromPage = intent.getIntExtra("fromPage", -1)
        }
        if (phoneNum!!.contains("*")) {
            phoneNum = UserData.getUgcLoginInfo().phone
        }
        tv_phoneno.text = "验证码已发送至您的手机号+$countryCode$phoneNum"
        var keyBoardListenerHelper = KeyBoardListenerHelper(this)
        keyBoardListenerHelper!!.setOnKeyBoardChangeListener(object :
            KeyBoardListenerHelper.OnKeyBoardChangeListener {

            override fun OnKeyBoardShow() {
                if (!isKeyBoardShow) {
                    isKeyBoardShow = true
                    if (et_verify_code_1.text.isBlank()) {
                        et_verify_code_1.requestFocus()
                        return
                    } else {
                        et_verify_code_1.clearFocus()
                    }
                    if (et_verify_code_2.text.isBlank()) {
                        et_verify_code_2.requestFocus()
                        return
                    } else {
                        et_verify_code_2.clearFocus()
                    }
                    if (et_verify_code_3.text.isBlank()) {
                        et_verify_code_3.requestFocus()
                        return
                    } else {
                        et_verify_code_3.clearFocus()
                    }
                    if (et_verify_code_4.text.isBlank()) {
                        et_verify_code_4.requestFocus()
                        return
                    } else {
                        et_verify_code_4.clearFocus()
                    }
                    if (et_verify_code_5.text.isBlank()) {
                        et_verify_code_5.requestFocus()
                        return
                    } else {
                        et_verify_code_5.clearFocus()
                    }
                    et_verify_code_6.requestFocus()
                    et_verify_code_6.setSelection(et_verify_code_5.text.length)
                }
            }

            override fun OnKeyBoardHide() {
                if (isKeyBoardShow) {
                    isKeyBoardShow = false
                    et_verify_code_1.isEnabled = true
                    et_verify_code_2.isEnabled = true
                    et_verify_code_3.isEnabled = true
                    et_verify_code_4.isEnabled = true
                    et_verify_code_5.isEnabled = true
                    et_verify_code_6.isEnabled = true
                    et_verify_code_1.clearFocus()
                    et_verify_code_2.clearFocus()
                    et_verify_code_3.clearFocus()
                    et_verify_code_4.clearFocus()
                    et_verify_code_5.clearFocus()
                    et_verify_code_6.clearFocus()
                }
            }

        })
    }

    override fun initView() {
    }

    override fun dealLogicAfterInits() {
    }

    override fun createPresenter(): InputVerificationCodePresenter? {
        return InputVerificationCodePresenter()
    }

    override fun createModel(): InputVerificationModel? {
        return InputVerificationCodeImpl()
    }


    fun setListener() {
        et_verify_code_1.addTextChangedListener(
            VerifyCodeTextWatcher(
                et_verify_code_1,
                et_verify_code_2
            )
        )
        et_verify_code_2.addTextChangedListener(
            VerifyCodeTextWatcher(
                et_verify_code_2,
                et_verify_code_3
            )
        )
        et_verify_code_3.addTextChangedListener(
            VerifyCodeTextWatcher(
                et_verify_code_3,
                et_verify_code_4
            )
        )
        et_verify_code_4.addTextChangedListener(
            VerifyCodeTextWatcher(
                et_verify_code_4,
                et_verify_code_5
            )
        )
        et_verify_code_5.addTextChangedListener(
            VerifyCodeTextWatcher(
                et_verify_code_5,
                et_verify_code_6
            )
        )
        et_verify_code_6.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (s.toString().isEmpty()) {
                    return
                }
                verCode =
                    et_verify_code_1.text.toString() + et_verify_code_2.text.toString() + et_verify_code_3.text.toString() + et_verify_code_4.text.toString() + et_verify_code_5.text.toString() + et_verify_code_6.text.toString()
                et_verify_code_6.isEnabled = false
                hideKeyboard(et_verify_code_6)
                when (fromPage) {
                    -1 -> toLogin()
                    1 -> getPresenter()!!.testCode(
                        phoneNum,
                        verCode,
                        countryCode,
                        Constants.Verify_Login
                    )

                    2 -> {
                        val loginInfo = UserData.getUgcLoginInfo()
                        getPresenter()!!.bindThirdLogin(
                            loginInfo.loginType,
                            loginInfo.openId,
                            loginInfo.unionId,
                            loginInfo.mediaName,
                            loginInfo.icon,
                            phoneNum,
                            countryCode,
                            verCode,
                            ""
                        )
                    }

                    3 -> getPresenter()!!.changePhone(
                        UserData.getUgcLoginInfo().phone,
                        phoneNum,
                        countryCode,
                        verCode
                    )

                    4 -> getPresenter()!!.testCode(
                        phoneNum,
                        verCode,
                        countryCode,
                        Constants.Verify_Find_Pwd
                    )

                    5 -> {
                        getPresenter()!!.changePhone(
                            null,
                            phoneNum,
                            countryCode,
                            verCode
                        )
                    }

                    6 -> {
                        getPresenter()!!.withdraw(
                            phoneNum,
                            verCode
                        )
                    }
                }
            }
        })
        et_verify_code_2.setOnKeyListener(
            VerifyCodeOnKeyListener(
                et_verify_code_1,
                et_verify_code_2,
            )
        )
        et_verify_code_3.setOnKeyListener(
            VerifyCodeOnKeyListener(
                et_verify_code_2,
                et_verify_code_3,
            )
        )
        et_verify_code_4.setOnKeyListener(
            VerifyCodeOnKeyListener(
                et_verify_code_3,
                et_verify_code_4,
            )
        )
        et_verify_code_5.setOnKeyListener(
            VerifyCodeOnKeyListener(
                et_verify_code_4,
                et_verify_code_5,
            )
        )
        et_verify_code_6.setOnKeyListener(
            VerifyCodeOnKeyListener(
                et_verify_code_5,
                et_verify_code_6,
            )
        )
    }

    private class VerifyCodeTextWatcher(editText: EditText, nextEditText: EditText) :
        TextWatcher {
        var editText: EditText = editText
        var nextEditText: EditText = nextEditText
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
        }

        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
        }

        override fun afterTextChanged(s: Editable?) {
            if (editText?.text.toString().length == 1) {
                nextEditText?.isEnabled = true
                editText?.clearFocus()
                nextEditText?.requestFocus()
                nextEditText?.findFocus()
                showKeyboard(nextEditText)
                editText?.isEnabled = false
                isLast = true
            }
        }
    }

    inner class VerifyCodeOnKeyListener(
        var lastEditText: EditText,
        var editText: EditText,
    ) :
        View.OnKeyListener {
        override fun onKey(v: View, keyCode: Int, event: KeyEvent): Boolean {
            if (keyCode == KeyEvent.KEYCODE_DEL && event.action == KeyEvent.ACTION_UP) {
                if (isLast == true) {
                    isLast = false
                    et_verify_code_1.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    et_verify_code_2.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    et_verify_code_3.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    et_verify_code_4.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    et_verify_code_5.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    et_verify_code_6.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    return true
                }
                lastEditText.setText("")
                lastEditText.isEnabled = true
                editText.clearFocus()
                lastEditText.requestFocus()
                lastEditText.findFocus()
                showKeyboard(lastEditText)
                editText.isEnabled = false
                if (et_verify_code_1.text.isNotBlank()) {
                    et_verify_code_1.isEnabled = false
                }
                if (et_verify_code_2.text.isNotBlank()) {
                    et_verify_code_2.isEnabled = false
                }
                if (et_verify_code_3.text.isNotBlank()) {
                    et_verify_code_3.isEnabled = false
                }
                if (et_verify_code_4.text.isNotBlank()) {
                    et_verify_code_4.isEnabled = false
                }
                if (et_verify_code_5.text.isNotBlank()) {
                    et_verify_code_5.isEnabled = false
                }
                return true
            }
            return false
        }

    }

    fun hideKeyboard(view: View) {
        try {
            val imm: InputMethodManager = view.context
                .getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
            if (imm != null) {
                imm.hideSoftInputFromWindow(view.windowToken, 0);
            }
        } catch (e: NullPointerException) {
            e.printStackTrace();
        }
    }

    private fun showKeyboard(v: View) {
        val imm = v.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.showSoftInput(v, InputMethodManager.SHOW_FORCED)
    }

    /**
     * 获取验证码
     */
    private fun getVerCode() {
        webview.visibility = View.VISIBLE
        webview.loadUrl("file:///android_asset/tcaptcha.html")
    }

    private fun initWebSetting() {
        webview.setBackgroundColor(0)
        webview.visibility = View.VISIBLE
        // 设置填充透明度
        webview.background.alpha = 0
        webSettings = webview.settings
        webSettings!!.useWideViewPort = true
        webSettings!!.loadWithOverviewMode = true
        // 禁用缓存
        webSettings!!.cacheMode = WebSettings.LOAD_NO_CACHE
        webview.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                view.loadUrl(url)
                return true
            }
        }
        // 开启js支持
        webSettings!!.javaScriptEnabled = true
        webview.addJavascriptInterface(JsBridge(this), "jsBridge")
    }

    inner class JsBridge(
        inputVerificationCodeActivity: InputCodeWithdrawActivity,
    ) {
        var inputVerificationCodeActivity: InputCodeWithdrawActivity =
            inputVerificationCodeActivity

        @JavascriptInterface
        fun getData(data: String?) {
            try {
                val jsonObject = JSONObject(data)
                val ticket = jsonObject.getString("ticket")
                val randstr = jsonObject.getString("randstr")
                ThreadUtils.runOnUiThread {
                    tv_phoneno.visibility = View.VISIBLE
                    et_verify_code_1.isEnabled = true
                    et_verify_code_1.requestFocus()
                    showKeyboard(et_verify_code_1)
                    TimeCountUtil(
                        inputVerificationCodeActivity,
                        60000,
                        1000,
                        tv_resend
                    ).start()
//                    inputVerificationCodeActivity!!.getPresenter()!!.getCode(
//                        ticket,
//                        randstr,
//                        phoneNum,
//                        countryCode,
//                        verifyType
//                    )
                    when (fromPage) {
                        -1, 1, 3, 5 -> inputVerificationCodeActivity!!.getPresenter()!!.getCode(
                            ticket,
                            randstr,
                            phoneNum,
                            countryCode,
                            Constants.Verify_Login
                        )

                        2, 6 -> inputVerificationCodeActivity!!.getPresenter()!!.getCode(
                            ticket,
                            randstr,
                            phoneNum,
                            countryCode,
                            verifyType
                        )

                        4 -> inputVerificationCodeActivity!!.getPresenter()!!.getCode(
                            ticket,
                            randstr,
                            phoneNum,
                            countryCode,
                            Constants.Verify_Find_Pwd
                        )
                    }
                    webview.visibility = View.GONE

                }

            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }

        @JavascriptInterface
        fun cancelCaptcha() {
            ThreadUtils.runOnUiThread {
                webview.visibility = View.GONE
            }
        }

        @JavascriptInterface
        fun captchaError() {
            runOnUiThread {
                ToastUtil.showShort("发生错误，请重试")
                webview.visibility = View.GONE
            }
        }
    }

    override fun getVerificationCodesucc() {
        ToastUtil.showShort(getString(R.string.getverificationcodesucc))
    }

    override fun getVerificationCodefail(message: String?) {
        if ("" == message) {
            ToastUtil.showShort(getString(R.string.getverificationcodefail))
        } else {
            ToastUtil.showLong(message)
        }
    }

    override fun testCodesucc() {
        when (fromPage) {
            4 -> {
                TransitIntent.getInstance().intentSettingPwd(
                    verifyType,
                    phoneNum,
                    verCode,
                    countryCode
                )
                finish()
            }

            else -> toLogin()
        }
    }

    override fun testCodefail(message: String?) {
        ToastUtil.showShort(StringUtil.setStrText(message))
        codeError()
    }

    private fun codeError() {
        et_verify_code_1.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        et_verify_code_2.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        et_verify_code_3.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        et_verify_code_4.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        et_verify_code_5.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        et_verify_code_6.setBackgroundResource(R.drawable.verification_code_et_bg_error)
    }

    override fun loginSucc(bean: LoginBean?) {
        var schoolName: String? = null
        if (bean!!.school != null) {
            schoolName = bean!!.school.schoolName
        }
//        SensorsUtils.profileSet(
//            bean!!.gender,
//            bean!!.phone,
//            bean!!.longitude,
//            bean!!.latitude,
//            bean!!.email,
//            schoolName,
//            bean!!.createTime
//        )
        UserData.setUgcLoginInfo(bean) //用于pgc列表的add（0）

        UserData.setUgcToken(bean!!.tokenInfo) //用于pgc列表的获取--基本没用了，使用pgctoken也可以获取pgc列表

        UserData.setNowToken(bean!!.tokenInfo) //用于token头文件

        getPresenter()!!.getUserInfo(StringUtil.setStrText(bean!!.mediaId)) //用于用户信息的存储
    }

    override fun loginError(message: String?) {
        if (StringUtil.setStrText(message) == "1203") {
            if (fiveToSixDialog == null) {
                fiveToSixDialog = FiveToSixDailog(this)
            }
            if (fiveToSixDialog!!.isShowing) {
                fiveToSixDialog!!.show()
            }
        } else if (StringUtil.setStrText(message).contains("1202@#%ABC")) {
            showAppealDialog(message!!.split("@#%ABC").toTypedArray().get(1))
        } else if (StringUtil.setStrText(message).contains("1205@#%ABC")) {
            ToastUtil.showShort(message!!.split("@#%ABC").toTypedArray().get(1))
        }
        codeError()
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_FAIL_))
    }

    private fun showAppealDialog(message: String) {
        val appealDailog = AppealDailog(this, message, true)
        appealDailog.show()
        appealDailog.setOnResult(object :
            IResult {
            override fun sucess() {
                ActivitiesAdd.addActivity(this@InputCodeWithdrawActivity)
            }

            override fun fail() {
            }
        })
    }

    override fun getUserInfoSucc(mList: MutableList<UserBean>?) {
        refreshuser(mList!![0])
    }

    override fun changePhonesucc() {
        ToastUtil.showShort("手机号绑定成功")
        val loginInfo = UserData.getUgcLoginInfo()
        loginInfo.phone = phoneNum
        loginInfo.countryCode = countryCode
        UserData.setUgcLoginInfo(loginInfo)
        EventBus.getDefault().post(
            MessageEvent<Any?>(
                MessageEvent.CHHANGE_PHONE_SUCC,
                phoneNum,
                fromPage
            )
        )
        ActivitiesAdd.finishAllActivity()
        finish()
    }

    override fun changePhoneError(message: String?) {
        ToastUtil.showShort(StringUtil.setStrText(message))
        codeError()
    }

    override fun bindPhoneSucc(loginBean: LoginBean?) {
        UserData.setUgcLoginInfo(loginBean) //用于pgc列表的add（0）

        UserData.setUgcToken(loginBean!!.tokenInfo) //用于pgc列表的获取

        UserData.setNowToken(loginBean.tokenInfo) //用于token头文件

        getPresenter()!!.getUserInfo(
            StringUtil.setStrText(
                loginBean.mediaId
            )
        ) //用于用户信息的存储
    }

    override fun withDrawSucc() {
        //将保存的用户id置空
//        SensorsDataAPI.sharedInstance().logout()
        UserData.setUgcLoginInfo(null);
        UserData.setUserInfo(null)
        UserData.setUgcToken(null)
        UserData.setNowToken(null)
        UserData.setPgcTokenList(null)
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_LOGOUT))

        //推送设置下

        ActivitiesAdd.finishAllActivity()
        finish()
    }

    override fun withDrawFail(meg: String?) {
        ToastUtil.showShort(StringUtil.setStrText(meg))
        codeError()
    }

    //更新用户信息
    private fun refreshuser(bean: UserBean) {
        UserData.setUserInfo(bean)
        val c = Calendar.getInstance() //
        val mYear = c[Calendar.YEAR] // 获取当前年份
        val age: Int
        age = if (TextUtils.isEmpty(bean.age)) {
            0
        } else {
            Integer.valueOf(bean.age)
        }
//        SensorsUtils.profileSet(bean.mediaType, bean.name, bean.mediaId)
//        SensorsUtils.profileSet(mYear - age)
        refresh()
        if (fromPage == 2) {
            showToast("绑定成功")
        } else {
            showToast(resources.getString(R.string.login_succ))
        }
        //        //登录成功后刷新所有需要刷新的页面
        EventBus.getDefault().post(MessageEvent<Any?>(MessageEvent.LOGIN_SUCC_))
        ActivitiesAdd.finishAllActivity()
        finish()
    }


    @OnClick(
        R.id.et_verify_code_1,
        R.id.et_verify_code_2,
        R.id.et_verify_code_3,
        R.id.et_verify_code_4,
        R.id.et_verify_code_5,
        R.id.et_verify_code_6,
        R.id.tv_resend,
        R.id.iv_back
    )
    override fun onClick(v: View?) {
        when (v!!.id) {
            R.id.iv_back -> finish()
            R.id.et_verify_code_1 -> {
                if (et_verify_code_1.text.isNotBlank()) {
                    et_verify_code_1.isEnabled = false
                    et_verify_code_1.clearFocus()
                }
            }

            R.id.et_verify_code_2 -> {
                if (et_verify_code_2.text.isNotBlank()) {
                    et_verify_code_2.isEnabled = false
                    et_verify_code_2.clearFocus()
                }
            }

            R.id.et_verify_code_3 -> {
                if (et_verify_code_3.text.isNotBlank()) {
                    et_verify_code_3.isEnabled = false
                    et_verify_code_3.clearFocus()
                }
            }

            R.id.et_verify_code_4 -> {
                if (et_verify_code_4.text.isNotBlank()) {
                    et_verify_code_4.isEnabled = false
                    et_verify_code_4.clearFocus()
                }
            }

            R.id.et_verify_code_5 -> {
                if (et_verify_code_5.text.isNotBlank()) {
                    et_verify_code_5.isEnabled = false
                    et_verify_code_5.clearFocus()
                }
            }

            R.id.et_verify_code_6 -> {
                if (et_verify_code_6.text.isNotBlank()) {
                    et_verify_code_6.isEnabled = false
                    et_verify_code_6.clearFocus()
                }
            }

            R.id.tv_resend -> {
                hideKeyboard(tv_resend)
                getVerCode()
                et_verify_code_1.setText("")
                et_verify_code_2.setText("")
                et_verify_code_3.setText("")
                et_verify_code_4.setText("")
                et_verify_code_5.setText("")
                et_verify_code_6.setText("")
                setBackgroundNormal()
            }
        }
    }

    private fun setBackgroundNormal() {
        et_verify_code_1.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        et_verify_code_2.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        et_verify_code_3.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        et_verify_code_4.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        et_verify_code_5.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        et_verify_code_6.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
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
     * 验证码登录
     */
    private fun toLogin() {
        if (fromPage == 1) {
            ActivitiesAdd.finishAllActivity()
            TransitIntent.intentLoginRegister(3)
            finish()
        } else {
            Constants.isThirdPatyLogin = false
            if (TextUtils.isEmpty(phoneNum)) {
                showToast(getString(R.string.enter_phone))
                return
            }
            if (countryCode == "86" && phoneNum!!.length != 11) {
                ToastUtil.showShort("请输入正确的手机号")
                return
            }
            if (TextUtils.isEmpty(verCode)) {
                showToast(getString(R.string.enter_captcha))
                return
            }
//            SensorsUtils.loginButtonClick()
            getPresenter()!!.login(
                phoneNum,
                verCode,
                countryCode.toString().trim { it <= ' ' },
                Constants.Login_Sms
            )
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    fun onMessage(event: MessageEvent<*>?) {
    }

    override fun onDestroy() {
        super.onDestroy()
        EventBus.getDefault().unregister(this)
    }
}