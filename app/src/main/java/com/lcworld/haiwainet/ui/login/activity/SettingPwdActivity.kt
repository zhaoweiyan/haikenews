package com.lcworld.haiwainet.ui.login.activity

import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import butterknife.ButterKnife
import butterknife.OnClick
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.editor.util.ActivitiesAdd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.network.BaseResponse
import com.lcworld.haiwainet.framework.util.LogUtils
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.ui.home.view.CountConstract
import com.lcworld.haiwainet.ui.login.bean.LoginBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.login.model.RegisterModel
import com.lcworld.haiwainet.ui.login.modelimpl.RegisterImpl
import com.lcworld.haiwainet.ui.login.presenter.RegistPresenter
import com.lcworld.haiwainet.ui.login.view.RegisterView
import com.lcworld.haiwainet.ui.utils.BiggerDotPasswordTransformationMethod
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent
import kotlinx.android.synthetic.main.act_pwd_setting.*


@Route(path = ConstantUtils.ACTIVITY_SETTING_PWD)
class SettingPwdActivity : BaseActivity<RegisterModel?, RegisterView?, RegistPresenter?>(),
    RegisterView {

    private var verifyType: String? = null
    private var phoneNo: String? = null
    private var phoneCode: String? = null
    private var verCode: String? = null

    override fun onCreate() {
        setContentView(R.layout.act_pwd_setting);
        ButterKnife.bind(this);
        showMusicControl()
    }

    override fun initView() {
        if (intent != null && intent.extras != null) {
            val bundle = intent.extras
            verifyType = bundle!!.getString("verifyType")
            phoneNo = bundle.getString("phoneNo")
            phoneCode = bundle.getString("phoneCode")
            verCode = bundle.getString("verCode")
        }
        StringUtil.setTypeFaceBold(tv_id_1,this)
        StringUtil.setTypeFaceBiao(et_input_pwd_one,this)
        StringUtil.setTypeFaceBiao(et_input_pwd_two,this)
    }

    @OnClick(R.id.tv_commit, R.id.iv_close)
    fun click(v: View) {
        when (v.id) {
            R.id.tv_commit -> commitSettingPwd()
            R.id.iv_close -> {
                ActivitiesAdd.finishAllActivity()
                finish()
            }
        }
    }


    override fun dealLogicAfterInits() {
        editTextLisnter()
    }

    private fun editTextLisnter() {
//        et_input_pwd_one.transformationMethod= BiggerDotPasswordTransformationMethod()
        et_input_pwd_one.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                setCommitBtnBackGround()
            }
        })

        et_input_pwd_two.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(
                s: CharSequence?, start: Int, count: Int, after: Int
            ) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                setCommitBtnBackGround()
            }
        })
    }

    override fun createPresenter(): RegistPresenter? {
        return RegistPresenter()
    }

    override fun createModel(): RegisterModel? {
        return RegisterImpl()
    }

    private fun setCommitBtnBackGround() {

        if (StringUtil.isNotNull(et_input_pwd_one.text.toString()) &&
            StringUtil.isNotNull(et_input_pwd_two.text.toString())
        ) {
            tv_commit.background = resources.getDrawable(R.drawable.shape_2_44a8fe)
            tv_commit.setTextColor(resources.getColor(R.color.white))
            tv_commit.isEnabled
        } else {
            tv_commit.background = resources.getDrawable(R.drawable.shape_2_solid_a_f6f6f7)
            tv_commit.setTextColor(resources.getColor(R.color.a8B8C8C))
            !tv_commit.isEnabled
        }
    }

    private fun commitSettingPwd() {
        val pwd1: String = et_input_pwd_one.text.toString()
        val pwd2: String = et_input_pwd_two.text.toString()

        if (TextUtils.isEmpty(pwd1)) {
            showToast(getString(R.string.login_pwd))
            return
        }

        if (pwd1 != pwd2) {
            ToastUtil.showShort("两次密码不一致")
            et_input_pwd_two.background=resources.getDrawable(R.drawable.shape2_ff3e35)
            return
        }

        getPresenter()?.resetpassword(phoneNo,pwd1,pwd2, verCode)

    }

    override fun loginSucc(bean: LoginBean?) {
    }

    override fun registSucc(bean: LoginBean?) {
    }

    override fun registError(message: String?) {
    }

    override fun getUserInfoSucc(mList: MutableList<UserBean>?) {
    }

    override fun loginError(msg: String?) {
    }

    override fun getVerificationCodesucc() {
    }

    override fun getVerificationCodefail(message: String?) {
    }

    override fun resetpasswordsucc(mResponse: BaseResponse?) {
        ToastUtil.showShort("密码设置成功")
        ActivitiesAdd.finishAllActivity()
        finish()
        if(verifyType.equals(Constants.Verify_Find_Pwd)){
            TransitIntent.getInstance().intentPasswordLogin(phoneNo)
        }
    }



    override fun resetpasswordfail() {

    }

    override fun bindPhoneSucc(loginBean: LoginBean?) {
    }
}