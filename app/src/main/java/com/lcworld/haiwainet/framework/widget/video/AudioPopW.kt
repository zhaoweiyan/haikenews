package com.lcworld.haiwainet.framework.widget.video

import android.content.Context
import android.graphics.drawable.ColorDrawable
import android.view.*
import android.widget.PopupWindow
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import butterknife.BindView
import butterknife.ButterKnife
import butterknife.OnClick
import cn.qqtheme.framework.util.ScreenUtils
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.RoundAngleImageView
import com.lcworld.haiwainet.framework.widget.itface.IitemClick
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomLoadMoreFooter
import com.lcworld.haiwainet.framework.widget.smartrefreash.CustomSmartRefreshLayout
import com.lcworld.haiwainet.ui.video.adapter.AudioAdapter
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.activity_audio.*

class AudioPopW(mContext: Context?) : PopupWindow(mContext) {

    private var ivImg: RoundAngleImageView?=null
    private var mIsMovingUp: Boolean = false;
    private var itemClick: IitemClick? = null
    private var poView: View

    @JvmField
    @BindView(R.id.recycler)
    var mRecycler: RecyclerView? = null

    @JvmField
    @BindView(R.id.tv_detail)
    var tvDetail: TextView? = null

    @JvmField
    @BindView(R.id.smart_refresh_layout)
    var smartRefreshLayout: CustomSmartRefreshLayout? = null
    @JvmField
    @BindView(R.id.more_footer)
    var moreFooter: CustomLoadMoreFooter? = null

    private var adapter: AudioAdapter? = null

    val mContext = mContext
    private var mLastY = 0
    private var mScreenHeight = 0

    init {
        poView = LayoutInflater.from(mContext).inflate(R.layout.popup_audio_list, null)
        ButterKnife.bind(this, poView)
        StringUtil.setViewGray(poView)
        this.contentView = poView
        this.width = ViewGroup.LayoutParams.MATCH_PARENT
        mScreenHeight = ScreenUtils.heightPixels(mContext);
        this.height = (mScreenHeight * 0.69f).toInt()
        this.isFocusable = true
        this.animationStyle = R.style.AnimBottom
        val dw = ColorDrawable(
            mContext!!.resources.getColor(R.color.transparent)
        )
        setBackgroundDrawable(dw)
        softInputMode = WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
        StringUtil.setTypeFaceBold(tvDetail, mContext)
        isTouchable = true;
//        poView.setOnTouchListener(this)
    }


    fun setData(baseSearchBeans: List<BaseSearchBean>?, baseSearchBean: BaseSearchBean?) {
        adapter = AudioAdapter(mContext, baseSearchBeans, baseSearchBean)
        mRecycler?.layoutManager = LinearLayoutManager(mContext)
        mRecycler?.adapter = adapter
        smartRefreshLayout?.isEnableRefresh = false
        smartRefreshLayout?.isEnableLoadMore = false
        adapter!!.setOnItemClick(object : IitemClick {
            override fun onItemClick(obj: Any?) {
                itemClick?.onItemClick(obj)
                dismiss()
            }
        })
        smartRefreshLayout?.setNoMoreData(true)
    }

    fun show(view: View) {
        showAtLocation(view, Gravity.BOTTOM, 0, 0)
    }

    override fun dismiss() {
        super.dismiss()
    }

    fun setOnItemClick(itemClick: IitemClick) {
        this.itemClick = itemClick
    }


    @OnClick(R.id.iv_close)
    fun click(view: View) {
        when (view.id) {
            R.id.iv_close -> dismiss()
        }
    }

    /**
     * 弹窗随手势滑动而滑动，注释掉，如果勇哥提出这个需求再放开 20230407
     */

    /**
    override fun onTouch(v: View?, event: MotionEvent?): Boolean {
        val action = event!!.action
        when (action) {
            MotionEvent.ACTION_DOWN -> {
                mLastY = event.rawY.toInt()
                mIsMovingUp = false
            }
            MotionEvent.ACTION_MOVE -> {
                val dy = event.rawY.toInt() - mLastY
                var newY = v!!.top + dy
                if (newY < 0) {
                    newY = 0
                }
                if (newY > mScreenHeight * 0.69) {
                    newY = (mScreenHeight * 0.69).toInt()
                }
                if (newY <= mScreenHeight * 0.69){
                    v.layout(v.left, newY, v.right, newY + v.height)
                    mLastY = event.rawY.toInt()
                    mIsMovingUp = dy < 0
                    // 计算缩放比例
                    var scale = (newY / (mScreenHeight * 0.69)).toFloat()
                    // 设置封面图的缩放比例
                    LogUtils.d("scale==$scale")
                    if(scale<0.5){
                        scale=0.5f
                    }
//                    ivImg?.scaleX = scale
//                    ivImg?.scaleY = scale
                }

            }
            MotionEvent.ACTION_UP -> if (mIsMovingUp) {
                animateToVisible()
            } else {
                animateToBottom()
            }
        }
        return true
    }

    private fun animateToVisible() {

        val currentY: Float = poView.y
        val visibleY: Float = 0f
        val duration = 300
        val animator: ObjectAnimator =
            ObjectAnimator.ofFloat(poView, "y", currentY.toFloat(), visibleY.toFloat())
        animator.duration = duration.toLong()
        animator.start()

    }

    private fun animateToBottom() {
        val currentY: Float = poView.y
        val bottomY: Float = mScreenHeight * 0.69f
        val duration = 300
        val animator: ObjectAnimator = ObjectAnimator.ofFloat(poView, "y", currentY, bottomY)
        animator.duration = duration.toLong()
        animator.addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationStart(animation: Animator?) {
            }

            override fun onAnimationEnd(animation: Animator?) {
                dismiss()
            }
        })
        animator.start()
    }
*/
    fun setImageView(ivImg: RoundAngleImageView?) {

        this.ivImg=ivImg

    }


}