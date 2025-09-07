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
import androidx.databinding.DataBindingUtil
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.editor.util.ActivitiesAdd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.databinding.ActivityInputVerificationCodeLayoutBinding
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
import org.greenrobot.eventbus.EventBus
import org.greenrobot.eventbus.Subscribe
import org.greenrobot.eventbus.ThreadMode
import org.json.JSONException
import org.json.JSONObject
import java.util.*

@Route(path = ConstantUtils.ACTIVITY_VERIFICATION_CODE)
class InputVerificationCodeActivity :
    BaseActivity<InputVerificationModel?, InputVerificationCodeView?, InputVerificationCodePresenter?>(),
    InputVerificationCodeView, View.OnClickListener {
    var dataBinding: ActivityInputVerificationCodeLayoutBinding? = null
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
        dataBinding =
            DataBindingUtil.setContentView<ActivityInputVerificationCodeLayoutBinding>(
                this,
                R.layout.activity_input_verification_code_layout
            )
        initWebSetting()
        getVerCode()
        dataBinding!!.ivBack.setOnClickListener {
            finish()
        }
        StringUtil.setTypeFaceBold(dataBinding!!.tvTitle, this)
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
        dataBinding!!.tvPhoneno.text = "验证码已发送至您的手机号+$countryCode$phoneNum"
        var keyBoardListenerHelper = KeyBoardListenerHelper(this)
        keyBoardListenerHelper!!.setOnKeyBoardChangeListener(object :
            KeyBoardListenerHelper.OnKeyBoardChangeListener {

            override fun OnKeyBoardShow() {
                if (!isKeyBoardShow) {
                    isKeyBoardShow = true
                    if (dataBinding!!.etVerifyCode1.text.isBlank()) {
                        dataBinding!!.etVerifyCode1.requestFocus()
                        return
                    } else {
                        dataBinding!!.etVerifyCode1.clearFocus()
                    }
                    if (dataBinding!!.etVerifyCode2.text.isBlank()) {
                        dataBinding!!.etVerifyCode2.requestFocus()
                        return
                    } else {
                        dataBinding!!.etVerifyCode2.clearFocus()
                    }
                    if (dataBinding!!.etVerifyCode3.text.isBlank()) {
                        dataBinding!!.etVerifyCode3.requestFocus()
                        return
                    } else {
                        dataBinding!!.etVerifyCode3.clearFocus()
                    }
                    if (dataBinding!!.etVerifyCode4.text.isBlank()) {
                        dataBinding!!.etVerifyCode4.requestFocus()
                        return
                    } else {
                        dataBinding!!.etVerifyCode4.clearFocus()
                    }
                    if (dataBinding!!.etVerifyCode5.text.isBlank()) {
                        dataBinding!!.etVerifyCode5.requestFocus()
                        return
                    } else {
                        dataBinding!!.etVerifyCode5.clearFocus()
                    }
                    dataBinding!!.etVerifyCode6.requestFocus()
                    dataBinding!!.etVerifyCode6.setSelection(dataBinding!!.etVerifyCode5.text.length)
                }
            }

            override fun OnKeyBoardHide() {
                if (isKeyBoardShow) {
                    isKeyBoardShow = false
                    dataBinding!!.etVerifyCode1.isEnabled = true
                    dataBinding!!.etVerifyCode2.isEnabled = true
                    dataBinding!!.etVerifyCode3.isEnabled = true
                    dataBinding!!.etVerifyCode4.isEnabled = true
                    dataBinding!!.etVerifyCode5.isEnabled = true
                    dataBinding!!.etVerifyCode6.isEnabled = true
                    dataBinding!!.etVerifyCode1.clearFocus()
                    dataBinding!!.etVerifyCode2.clearFocus()
                    dataBinding!!.etVerifyCode3.clearFocus()
                    dataBinding!!.etVerifyCode4.clearFocus()
                    dataBinding!!.etVerifyCode5.clearFocus()
                    dataBinding!!.etVerifyCode6.clearFocus()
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
        dataBinding!!.tvResend.setOnClickListener(this)
        dataBinding!!.etVerifyCode1.setOnClickListener(this)
        dataBinding!!.etVerifyCode2.setOnClickListener(this)
        dataBinding!!.etVerifyCode3.setOnClickListener(this)
        dataBinding!!.etVerifyCode4.setOnClickListener(this)
        dataBinding!!.etVerifyCode5.setOnClickListener(this)
        dataBinding!!.etVerifyCode6.setOnClickListener(this)
        dataBinding!!.etVerifyCode1.addTextChangedListener(
            VerifyCodeTextWatcher(
                dataBinding!!.etVerifyCode1,
                dataBinding!!.etVerifyCode2
            )
        )
        dataBinding!!.etVerifyCode2.addTextChangedListener(
            VerifyCodeTextWatcher(
                dataBinding!!.etVerifyCode2,
                dataBinding!!.etVerifyCode3
            )
        )
        dataBinding!!.etVerifyCode3.addTextChangedListener(
            VerifyCodeTextWatcher(
                dataBinding!!.etVerifyCode3,
                dataBinding!!.etVerifyCode4
            )
        )
        dataBinding!!.etVerifyCode4.addTextChangedListener(
            VerifyCodeTextWatcher(
                dataBinding!!.etVerifyCode4,
                dataBinding!!.etVerifyCode5
            )
        )
        dataBinding!!.etVerifyCode5.addTextChangedListener(
            VerifyCodeTextWatcher(
                dataBinding!!.etVerifyCode5,
                dataBinding!!.etVerifyCode6
            )
        )
        dataBinding!!.etVerifyCode6.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if (s.toString().isEmpty()) {
                    return
                }
                verCode =
                    dataBinding!!.etVerifyCode1.text.toString() + dataBinding!!.etVerifyCode2.text.toString() + dataBinding!!.etVerifyCode3.text.toString() + dataBinding!!.etVerifyCode4.text.toString() + dataBinding!!.etVerifyCode5.text.toString() + dataBinding!!.etVerifyCode6.text.toString()
                dataBinding!!.etVerifyCode6.isEnabled = false
                hideKeyboard(dataBinding!!.etVerifyCode6)
                /**
                 * 20231225  经和张威宇鹏沟通，最终决定只对登录接口做验证码一次性失效处理。验证码校验不做处理
                 */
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
                }
            }
        })
        dataBinding!!.etVerifyCode2.setOnKeyListener(
            VerifyCodeOnKeyListener(
                dataBinding!!.etVerifyCode1,
                dataBinding!!.etVerifyCode2,
                dataBinding!!
            )
        )
        dataBinding!!.etVerifyCode3.setOnKeyListener(
            VerifyCodeOnKeyListener(
                dataBinding!!.etVerifyCode2,
                dataBinding!!.etVerifyCode3,
                dataBinding!!
            )
        )
        dataBinding!!.etVerifyCode4.setOnKeyListener(
            VerifyCodeOnKeyListener(
                dataBinding!!.etVerifyCode3,
                dataBinding!!.etVerifyCode4,
                dataBinding!!
            )
        )
        dataBinding!!.etVerifyCode5.setOnKeyListener(
            VerifyCodeOnKeyListener(
                dataBinding!!.etVerifyCode4,
                dataBinding!!.etVerifyCode5,
                dataBinding!!
            )
        )
        dataBinding!!.etVerifyCode6.setOnKeyListener(
            VerifyCodeOnKeyListener(
                dataBinding!!.etVerifyCode5,
                dataBinding!!.etVerifyCode6,
                dataBinding!!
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

    private class VerifyCodeOnKeyListener(
        var lastEditText: EditText,
        var editText: EditText,
        dataBinding: ActivityInputVerificationCodeLayoutBinding
    ) :
        View.OnKeyListener {
        var dataBinding: ActivityInputVerificationCodeLayoutBinding = dataBinding
        override fun onKey(v: View, keyCode: Int, event: KeyEvent): Boolean {
            if (keyCode == KeyEvent.KEYCODE_DEL && event.action == KeyEvent.ACTION_UP) {
                if (isLast == true) {
                    isLast = false
                    dataBinding!!.etVerifyCode1.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    dataBinding!!.etVerifyCode2.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    dataBinding!!.etVerifyCode3.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    dataBinding!!.etVerifyCode4.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    dataBinding!!.etVerifyCode5.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    dataBinding!!.etVerifyCode6.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
                    return true
                }
                lastEditText.setText("")
                lastEditText.isEnabled = true
                editText.clearFocus()
                lastEditText.requestFocus()
                lastEditText.findFocus()
                showKeyboard(lastEditText)
                editText.isEnabled = false
                if (dataBinding!!.etVerifyCode1.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode1.isEnabled = false
                }
                if (dataBinding!!.etVerifyCode2.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode2.isEnabled = false
                }
                if (dataBinding!!.etVerifyCode3.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode3.isEnabled = false
                }
                if (dataBinding!!.etVerifyCode4.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode4.isEnabled = false
                }
                if (dataBinding!!.etVerifyCode5.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode5.isEnabled = false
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
        dataBinding!!.webview.visibility = View.VISIBLE
        dataBinding!!.webview.loadUrl("file:///android_asset/tcaptcha.html")
    }

    private fun initWebSetting() {
        dataBinding!!.webview.setBackgroundColor(0)
        dataBinding!!.webview.visibility = View.VISIBLE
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

    class JsBridge(
        dataBinding: ActivityInputVerificationCodeLayoutBinding,
        inputVerificationCodeActivity: InputVerificationCodeActivity
    ) {
        var dataBinding: ActivityInputVerificationCodeLayoutBinding = dataBinding
        var inputVerificationCodeActivity: InputVerificationCodeActivity =
            inputVerificationCodeActivity

        @JavascriptInterface
        fun getData(data: String?) {
            try {
                val jsonObject = JSONObject(data)
                val ticket = jsonObject.getString("ticket")
                val randstr = jsonObject.getString("randstr")
                ThreadUtils.runOnUiThread {
                    dataBinding!!.tvPhoneno.visibility = View.VISIBLE
                    dataBinding!!.etVerifyCode1.isEnabled = true
                    dataBinding!!.etVerifyCode1.requestFocus()
                    showKeyboard(dataBinding!!.etVerifyCode1)
                    TimeCountUtil(
                        inputVerificationCodeActivity,
                        60000,
                        1000,
                        dataBinding.tvResend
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
                        2 -> inputVerificationCodeActivity!!.getPresenter()!!.getCode(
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
                    dataBinding!!.webview.visibility = View.GONE

                }

            } catch (e: JSONException) {
                e.printStackTrace()
            }
        }

        @JavascriptInterface
        fun cancelCaptcha() {
            ThreadUtils.runOnUiThread {
                dataBinding!!.webview.visibility = View.GONE
            }
        }

        @JavascriptInterface
        fun captchaError() {
            inputVerificationCodeActivity.runOnUiThread(Runnable {
                ToastUtil.showShort("发生错误，请重试")
                dataBinding!!.webview.visibility = View.GONE
            })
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
        dataBinding!!.etVerifyCode1.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        dataBinding!!.etVerifyCode2.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        dataBinding!!.etVerifyCode3.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        dataBinding!!.etVerifyCode4.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        dataBinding!!.etVerifyCode5.setBackgroundResource(R.drawable.verification_code_et_bg_error)
        dataBinding!!.etVerifyCode6.setBackgroundResource(R.drawable.verification_code_et_bg_error)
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
                ActivitiesAdd.addActivity(this@InputVerificationCodeActivity)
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
    }

    override fun withDrawFail(meg: String?) {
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

    override fun onClick(v: View?) {
        when (v!!.id) {
            R.id.et_verify_code_1 -> {
                if (dataBinding!!.etVerifyCode1.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode1.isEnabled = false
                    dataBinding!!.etVerifyCode1.clearFocus()
                }
            }
            R.id.et_verify_code_2 -> {
                if (dataBinding!!.etVerifyCode2.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode2.isEnabled = false
                    dataBinding!!.etVerifyCode2.clearFocus()
                }
            }
            R.id.et_verify_code_3 -> {
                if (dataBinding!!.etVerifyCode3.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode3.isEnabled = false
                    dataBinding!!.etVerifyCode3.clearFocus()
                }
            }
            R.id.et_verify_code_4 -> {
                if (dataBinding!!.etVerifyCode4.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode4.isEnabled = false
                    dataBinding!!.etVerifyCode4.clearFocus()
                }
            }
            R.id.et_verify_code_5 -> {
                if (dataBinding!!.etVerifyCode5.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode5.isEnabled = false
                    dataBinding!!.etVerifyCode5.clearFocus()
                }
            }
            R.id.et_verify_code_6 -> {
                if (dataBinding!!.etVerifyCode6.text.isNotBlank()) {
                    dataBinding!!.etVerifyCode6.isEnabled = false
                    dataBinding!!.etVerifyCode6.clearFocus()
                }
            }

            R.id.tv_resend -> {
                hideKeyboard(dataBinding!!.tvResend)
                getVerCode()
                dataBinding!!.etVerifyCode1.setText("")
                dataBinding!!.etVerifyCode2.setText("")
                dataBinding!!.etVerifyCode3.setText("")
                dataBinding!!.etVerifyCode4.setText("")
                dataBinding!!.etVerifyCode5.setText("")
                dataBinding!!.etVerifyCode6.setText("")
                setBackgroundNormal()
            }
        }
    }

    private fun setBackgroundNormal() {
        dataBinding!!.etVerifyCode1.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        dataBinding!!.etVerifyCode2.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        dataBinding!!.etVerifyCode3.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        dataBinding!!.etVerifyCode4.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        dataBinding!!.etVerifyCode5.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
        dataBinding!!.etVerifyCode6.setBackgroundResource(R.drawable.verification_code_et_bg_normal)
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