package com.lcworld.haiwainet.ui.home.activity

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.os.Vibrator
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.TextView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import cn.bertsir.zbar.utils.QRUtils
import com.alibaba.android.arouter.facade.annotation.Route
import com.aliyun.svideo.common.utils.PermissionUtils
import com.google.gson.Gson
import com.google.zxing.CaptureFragment
import com.google.zxing.ScanCallback.AnalyzeCallback
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.contant.Constants
import com.lcworld.haiwainet.framework.base.BaseActivity
import com.lcworld.haiwainet.framework.spfs.UserData
import com.lcworld.haiwainet.ui.home.HomeFragment
import com.lcworld.haiwainet.ui.home.bean.ScanLoginBean
import com.lcworld.haiwainet.ui.home.bean.ScanResultBean
import com.lcworld.haiwainet.ui.home.busines.SensorViewWebNewsDetailEvent
import com.lcworld.haiwainet.ui.home.model.ScanModel
import com.lcworld.haiwainet.ui.home.modelimpl.ScanImpl
import com.lcworld.haiwainet.ui.home.presenter.ScanPresenter
import com.lcworld.haiwainet.ui.home.view.ScanView
import com.lcworld.haiwainet.ui.utils.ConstantUtils
import com.lcworld.haiwainet.ui.utils.TransitIntent
import com.luck.picture.lib.PictureSelector
import com.luck.picture.lib.config.PictureConfig
import com.luck.picture.lib.config.PictureMimeType

@Route(path = ConstantUtils.ACTIVITY_QRCODE_SCANATY)
class ScanAty : BaseActivity<ScanModel?, ScanView?, ScanPresenter?>(), ScanView {
    @JvmField
    @BindView(R.id.img_back)
    var imgBack: ImageView? = null

    @JvmField
    @BindView(R.id.tv_title)
    var tvTitle: TextView? = null
    val PERMISSION_REQUEST = 0x1001

    @JvmField
    @BindView(R.id.rel_title)
    var relTitle: RelativeLayout? = null
    private var captureFragment: CaptureFragment? = null
    private var scanResult: String? = null
    override fun onCreate() {
        setContentView(R.layout.act_scan)
        ButterKnife.bind(this)
        tvTitle!!.text = "扫一扫"
        captureFragment = CaptureFragment()
        captureFragment!!.analyzeCallback = analyzeCallback
        supportFragmentManager.beginTransaction()
            .replace(R.id.fl_zxing_container, captureFragment!!).commit()
        showMusicControl()
    }

    override fun onResume() {
        super.onResume()
        if (captureFragment != null) {
            captureFragment!!.doScan()
        }
    }

    override fun initView() {}
    override fun dealLogicAfterInits() {}
    var analyzeCallback: AnalyzeCallback = object : AnalyzeCallback {
        override fun onAnalyzeSuccess(mBitmap: Bitmap, result: String) {
            vibrate()
            scanResult = result
            handleResult(result)
        }

        override fun onAnalyzeFailed() {}
    }

    override fun onStart() {
        super.onStart()
    }

    override fun onStop() {
        super.onStop()
    }

    override fun createPresenter(): ScanPresenter {
        return ScanPresenter()
    }

    override fun onDestroy() {
        if (captureFragment != null) {
            captureFragment!!.stopScan()
        }
        super.onDestroy()
    }

    private fun vibrate() {
        val vibrator = getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
        vibrator.vibrate(200)
    }

    @OnClick(R.id.img_back, R.id.img_right)
    fun onClick(v: View) {
        when (v.id) {
            R.id.img_back -> finish()
            R.id.img_right -> {
                if (PermissionUtils.checkPermissionImage(this, PERMISSION_REQUEST)) {
                    PictureSelector.create(this@ScanAty)
                        .openGallery(PictureMimeType.ofImage()) //图片.ofImage()
                        .imageSpanCount(4)
                        .selectionMode(PictureConfig.SINGLE) //多选 or 单选 PictureConfig.MULTIPLE or PictureConfig.SINGLE
                        .theme(R.style.picture_white_style)
                        .compress(true)
                        .showCropGrid(true)
                        .enableCrop(false)
                        .withAspectRatio(353, 212)
                        .freeStyleCropEnabled(false) //裁剪框是否可拖拽 true or false  这里只有false，框内图片才能缩放
                        .isDragFrame(false) // 是否可拖动裁剪框(固定)
                        .isCamera(false)
                        .scaleEnabled(true) // 裁剪是否可放大缩小图片 true or false
                        .rotateEnabled(false) // 裁剪是否可旋转图片 true or false
                        .hideBottomControls(true)
                        .forResult(PictureConfig.CHOOSE_ACT_COVER_REQUEST)
                }
            }
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == Activity.RESULT_OK && requestCode == PictureConfig.CHOOSE_ACT_COVER_REQUEST) {
            val selectList01 = PictureSelector.obtainMultipleResult(data)
            if (!selectList01.isEmpty()) {
                val actCoverPath = selectList01[0].path
                try {
                    val url = QRUtils.getInstance().decodeQRcode(actCoverPath)
                    scanResult = url
                    handleResult(url)
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        } else {
            captureFragment = CaptureFragment()
            captureFragment!!.analyzeCallback = analyzeCallback
            supportFragmentManager.beginTransaction()
                .replace(R.id.fl_zxing_container, captureFragment!!).commit()
        }
    }

    override fun createModel(): ScanModel {
        return ScanImpl()
    }

    /**
     * 二维码类型(QR001:登录，QR002:授权，QR003:管理员变更)
     * @param result
     */
    fun handleResult(result: String?) {
        if (!TextUtils.isEmpty(result)) {
            if (result!!.contains("pgcId") && result!!.contains("qrCode") && result!!.contains("qrType")) {
                if (UserData.getNowToken() == null) {
                    TransitIntent.intentLoginActivity(this, null)
                    finish()
                } else {
                    if (result.contains("QR001")) {
                        TransitIntent.intentAuthorizedLoginAty(result)
                        finish()
                    } else if (result.contains("QR002")) {
                        TransitIntent.intentAuthorizedInviteActivity(result)
                        finish()
                    } else if (result.contains("QR003")) {
                        val gson = Gson()
                        val scanResultBean = gson.fromJson(result, ScanResultBean::class.java)
                        getPresenter()!!.getMediaMember(scanResultBean.pgcId.toLong())
                    }
                }
            } else if (result.contains("http") && result.contains("id") && result.contains("contentType")) {
                val uri = Uri.parse(result)
                val names = uri.queryParameterNames
                var contentType: String? = null
                var id: String? = null
                var mediaId: String? = null
                var pgcId: String? = null
                var mediaType: String? = null
                for (name in names) {
                    if (name == "contentType") {
                        contentType = uri.getQueryParameter(name)
                    }
                    if (name == "id") {
                        id = uri.getQueryParameter(name)
                    }
                    if (name == "mediaId") {
                        mediaId = uri.getQueryParameter(name)
                    }
                    if (name == "pgcId") {
                        pgcId = uri.getQueryParameter(name)
                    }
                    if (name == "mediaType") {
                        mediaType = uri.getQueryParameter(name)
                    }
                }
                if (TextUtils.isEmpty(contentType)) {
                    val bundle = Bundle()
                    bundle.putString("outLinkUrl", result)
                    SensorViewWebNewsDetailEvent.getInstance().newsDetailsEvent(
                        id, null, null, null, null,
                        contentType, null, mediaId, pgcId, mediaType, null
                    )
                    TransitIntent.intentH5Activity(bundle)
                    finish()
                    return
                }
                val bundle = Bundle()
                if (contentType == Constants.TYPE_PERSONALDETAILS) {
                    TransitIntent.intentPersonalActivity(false,pgcId, mediaId, mediaType)
                    finish()
                } else {
                    if (contentType == Constants.TYPE_SPECIAL) {
                        bundle.putString("scan", "scan")
                    }
                    bundle.putString("id", id)
                    bundle.putString("mediaId", mediaId)
                    bundle.putString("pgcId", pgcId)
                    bundle.putString("mediaType", mediaType)
                    TransitIntent.intentDetails(contentType, bundle)
                    finish()
                }
            } else if (result.contains("http")) {
                val bundle = Bundle()
                bundle.putString("outLinkUrl", result)
                TransitIntent.intentH5Activity(bundle)
                finish()
            } else {
                if (captureFragment != null) {
                    captureFragment!!.stopScan()
                }
                val bundle = Bundle()
                bundle.putString("type", "scan")
                TransitIntent.intentAuthorizedFailureAty(bundle)
                finish()
            }
        } else {
            if (captureFragment != null) {
                captureFragment!!.stopScan()
            }
            val bundle = Bundle()
            bundle.putString("type", "scan")
            TransitIntent.intentAuthorizedFailureAty(bundle)
            finish()
        }
    }

    override fun getMediaMemberSuccess(scanLoginBean: ScanLoginBean) {
        if (scanLoginBean.code == 200) {
            TransitIntent.intentAuthorizedInviteActivity(scanResult)
        } else {
            val bundle = Bundle()
            bundle.putString("type", "scan003")
            TransitIntent.intentAuthorizedFailureAty(bundle)
        }
        finish()
    }

    override fun getMediaMemberFail() {
        val bundle = Bundle()
        bundle.putString("type", "scan003")
        TransitIntent.intentAuthorizedFailureAty(bundle)
        finish()
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray,
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_REQUEST) {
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
                PictureSelector.create(this@ScanAty)
                    .openGallery(PictureMimeType.ofImage()) //图片.ofImage()
                    .imageSpanCount(4)
                    .selectionMode(PictureConfig.SINGLE) //多选 or 单选 PictureConfig.MULTIPLE or PictureConfig.SINGLE
                    .theme(R.style.picture_white_style)
                    .compress(true)
                    .showCropGrid(true)
                    .enableCrop(false)
                    .withAspectRatio(353, 212)
                    .freeStyleCropEnabled(false) //裁剪框是否可拖拽 true or false  这里只有false，框内图片才能缩放
                    .isDragFrame(false) // 是否可拖动裁剪框(固定)
                    .isCamera(false)
                    .scaleEnabled(true) // 裁剪是否可放大缩小图片 true or false
                    .rotateEnabled(false) // 裁剪是否可旋转图片 true or false
                    .hideBottomControls(true)
                    .forResult(PictureConfig.CHOOSE_ACT_COVER_REQUEST)
            }
        }
    }
}