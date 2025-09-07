package com.lcworld.haiwainet.ui.mine.activity

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import android.text.Editable
import android.text.TextUtils
import android.text.TextWatcher
import android.view.View
import android.view.inputmethod.InputMethodManager
import butterknife.ButterKnife
import butterknife.OnClick
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.common.utils.PermissionUtils
import com.aliyun.svideo.editor.util.ActivitiesAdd
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.network.retrofit.RetrofitUtils
import com.lcworld.haiwainet.framework.network.retrofit.RxSubscriberCallBack
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.util.ToastUtil
import com.lcworld.haiwainet.framework.util.UNBDLocationUtil
import com.lcworld.haiwainet.ui.login.activity.LoginRegisterActivity
import com.lcworld.haiwainet.ui.login.bean.LoginBean
import com.lcworld.haiwainet.ui.login.bean.UserBean
import com.lcworld.haiwainet.ui.login.model.LoginModel
import com.lcworld.haiwainet.ui.login.modelimpl.LoginImpl
import com.lcworld.haiwainet.ui.login.presenter.LoginPresenter
import com.lcworld.haiwainet.ui.login.view.LoginView
import com.lcworld.haiwainet.ui.mine.bean.AddressResponse
import com.lcworld.haiwainet.ui.mine.bean.CountryCodeBean
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.zaaach.citypicker.citycode.AddressDictionaryBean
import com.zaaach.citypicker.citycode.CityCodePicker
import com.zaaach.citypicker.citycode.OnCodePickListener
import com.zaaach.citypicker.model.CountryBean
import kotlinx.android.synthetic.main.act_findpwd_inputphone.*


@Route(path = ConstantUtils.ACTIVITY_WITHDRAW_INPUTPHONE)
class WithDrawInputPhoneActivity : BaseActivity<LoginModel?, LoginView?, LoginPresenter?>(),
    LoginView {

    companion object {
        var countryCode: String? = "86"
        const val PERMISSION_REQUEST_CODE = 1001
    }

    private var countryBean: CountryBean? = null


    override fun onCreate() {
        setContentView(R.layout.act_withdraw_inputphone);
        ButterKnife.bind(this);
        showMusicControl()
    }

    override fun initView() {
        StringUtil.setTypeFaceBold(tv_id_1, this)
        if(UserData.getUgcLoginInfo()!=null&& !TextUtils.isEmpty(UserData.getUgcLoginInfo().phone)){
            tv_id_2.text="已为您回填当前手机号码"
            et_phone.setText(StringUtil.setStarMyPhone())
            countryCode=StringUtil.setStrText(UserData.getUgcLoginInfo().countryCode)
            login_countrycode.text =  "+$countryCode"
            ll_countrycode.isClickable=false
            et_phone.isEnabled=false
            et_phone.setTextColor(resources.getColor(R.color.a99999A))
        }else{
            tv_id_2.text="请输入手机号完成验证"
            ll_countrycode.isClickable=true
            et_phone.isEnabled=true
            et_phone.setTextColor(resources.getColor(R.color.a434448))
        }

        if(StringUtil.isNotNull(et_phone.text.toString())){
            tv_getcode.background=resources.getDrawable(R.drawable.shape_2_44a8fe)
            tv_getcode.setTextColor(resources.getColor(R.color.white))
        }else{
            tv_getcode.background=resources.getDrawable(R.drawable.shape_2_solid_a_f6f6f7)
            tv_getcode.setTextColor(resources.getColor(R.color.a8B8C8C))
        }

    }

    override fun dealLogicAfterInits() {
        countryBean = CountryBean()

        et_phone.addTextChangedListener(object :TextWatcher{
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                if(StringUtil.isNotNull(et_phone.text.toString())){
                    tv_getcode.background=resources.getDrawable(R.drawable.shape_2_44a8fe)
                    tv_getcode.setTextColor(resources.getColor(R.color.white))
                }else{
                    tv_getcode.background=resources.getDrawable(R.drawable.shape_2_solid_a_f6f6f7)
                    tv_getcode.setTextColor(resources.getColor(R.color.a8B8C8C))
                }
            }

        })
    }

    @OnClick(R.id.iv_close, R.id.ll_countrycode, R.id.tv_getcode)
    fun click(view: View) {
        when (view.id) {
            R.id.iv_close -> finish()
            R.id.ll_countrycode -> getCountryCode()
            R.id.tv_getcode -> commitPhone()
        }
    }

    fun getCountryCode() {
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm.hideSoftInputFromWindow(et_phone.windowToken, 0)

        if(PermissionUtils.checkPermissionLocation(this,PERMISSION_REQUEST_CODE)){
            showCountry()
        }
    }


    fun commitPhone() {
        val etPhone = et_phone.text.toString()
        if (!StringUtil.isNotNull(etPhone)) {
            ToastUtil.showShort("请输入手机号")
            return
        }
        countryCode =login_countrycode.text.toString().replace("+","")
        if(countryCode =="86"&&etPhone.length!=11){
            ToastUtil.showShort("请输入正确的手机号")
            return
        }
        val imm = getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        imm?.hideSoftInputFromWindow(et_phone.windowToken, 0)
        TransitIntent.getInstance()
            .intentWithdrawCode(
                etPhone,
                countryCode,
                Constants.Verify_Login, 6
            )
        ActivitiesAdd.addActivity(this)
    }

    private fun showCountry() {
        login_container.visibility = View.VISIBLE
        if (UNBDLocationUtil.getInstance().getLocations(this) != null) {
            val locations = UNBDLocationUtil.getInstance().getLocations(this)
            getPresenter()!!.getCountryCode(locations.latitude, locations.longitude)
        } else {
            countryBean!!.countryName = "中国"
            countryBean!!.countryCode2 = "CN"
            countryBean!!.phoneCode = "86"
            LoginRegisterActivity.countryCode = "86"
            showCountryPop()
        }
    }


    fun showCountryPop() {
        login_container.visibility
        showProgressDialog()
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
                                login_countrycode.text = "+$countryCode"
                                login_container.visibility = View.GONE
                            }

                            override fun onBack() {
                                login_container.visibility = View.GONE
                            }

                            override fun pickLocationAddress() {}
                        })
                        .setLocationListener { null }
                        .show()
                }
            })
    }

    override fun createPresenter(): LoginPresenter? {
        return LoginPresenter()
    }

    override fun createModel(): LoginModel? {
        return LoginImpl()
    }

    override fun loginSucc(bean: LoginBean?) {
        TODO("Not yet implemented")
    }

    override fun getUserInfoSucc(mList: MutableList<UserBean>?) {
        TODO("Not yet implemented")
    }

    override fun loginError(msg: String?) {
        TODO("Not yet implemented")
    }

    override fun thirdpartloginSucc(bean: LoginBean?) {
        TODO("Not yet implemented")
    }

    override fun thirdpartloginFail() {
        TODO("Not yet implemented")
    }

    override fun unRegistError() {
        TODO("Not yet implemented")
    }

    override fun getVerificationCodesucc() {
        TODO("Not yet implemented")
    }

    override fun getVerificationCodefail(message: String?) {
        TODO("Not yet implemented")
    }

    override fun getCountryCode(countryCodeBean: CountryCodeBean?) {
        countryBean!!.countryName = StringUtil.setStrText(
            countryCodeBean!!.countryName
        )
        countryBean!!.countryCode2 = StringUtil.setStrText(
            countryCodeBean.countryCode2
        )
        countryBean!!.phoneCode = StringUtil.setStrText(
            countryCodeBean.phoneCode
        )
        showCountryPop()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int, permissions: Array<String?>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == LoginRegisterActivity.PERMISSION_REQUEST_CODE) {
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
            LoginRegisterActivity.countryCode = "86"
            showCountryPop()
        }
        if (null == openAppDetDialog) {
            openAppDetDialog = builder.create()
        }
        if (null != openAppDetDialog && !openAppDetDialog!!.isShowing) {
            openAppDetDialog!!.show()
        }
    }

    override fun onBackPressed() {
        if (login_container!= null &&login_container.visibility == View.VISIBLE) {
            login_container.visibility = View.GONE
        } else {
            super.onBackPressed()
        }
    }
}