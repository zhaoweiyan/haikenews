package com.lcworld.haiwainet.ui.video.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import butterknife.BindView
import butterknife.ButterKnife
import com.airbnb.lottie.LottieAnimationView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.widget.itface.IitemClick
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.item_audio.*

class AudioAdapter(
    mContext: Context?,
    lists: List<BaseSearchBean>?,
    baseSearchBean: BaseSearchBean?
) :
    RecyclerView.Adapter<AudioAdapter.AudioHolder>() {

    val mContext = mContext
    var mList = lists
    var mBaseSearchBean = baseSearchBean
    private var itemClick: IitemClick? = null

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AudioAdapter.AudioHolder {
        return AudioHolder(
            LayoutInflater.from(mContext).inflate(R.layout.item_audio, parent, false)
        )
    }

    override fun onBindViewHolder(holder: AudioHolder, position: Int) {
        holder.setData(mList?.get(position), position)
    }

    override fun getItemCount(): Int {
        return if (mList?.isNotEmpty() == true) {
            mList!!.size
        } else 0
    }

    fun setOnItemClick(itemClick: IitemClick) {
        this.itemClick = itemClick
    }

    inner class AudioHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

        @JvmField
        @BindView(R.id.tv_title)
        var tvTitle: TextView? = null

        @JvmField
        @BindView(R.id.tv_line)
        var tvLine: View? = null

        @JvmField
        @BindView(R.id.tv_all)
        var tvAll: TextView? = null

        @JvmField
        @BindView(R.id.audio_ing)
        var audioIng: LottieAnimationView? = null

        init {
            ButterKnife.bind(this, itemView)
        }

        fun setData(itemBaseSearchBean: BaseSearchBean?, position: Int) {
            if(position== (mList?.size ?: return) -1){
                tvAll?.visibility=View.VISIBLE
                tvLine?.visibility=View.GONE
            }else{
                tvAll?.visibility=View.GONE
                tvLine?.visibility=View.VISIBLE
            }
            tvTitle?.text = itemBaseSearchBean?.title
            if (mBaseSearchBean?.id == itemBaseSearchBean?.id) {
                mContext?.resources?.let { tvTitle?.setTextColor(it.getColor(R.color.color_F0454C)) }
                audioIng?.visibility = View.VISIBLE
                audioIng?.imageAssetsFolder = "images"
                audioIng?.playAnimation()
            } else {
                mContext?.resources?.let { tvTitle?.setTextColor(it.getColor(R.color.a19191B)) }
                audioIng?.visibility = View.GONE
            }
            itemView.setOnClickListener { itemClick?.onItemClick(itemBaseSearchBean) }
        }

    }
}