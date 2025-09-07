package com.lcworld.haiwainet.ui.home.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.lcworld.haiwainet.R
import com.lcworld.haiwainet.framework.util.GlideUtil
import com.lcworld.haiwainet.framework.util.StringUtil
import com.lcworld.haiwainet.framework.widget.AutoProgress
import com.lcworld.haiwainet.ui.home.activity.VideoDetailsActivity
import com.lcworld.haiwainet.ui.video.bean.BaseSearchBean
import kotlinx.android.synthetic.main.recycler_item_video_recommend.view.*

class DetailRecommendVideoAdapter(var context: Context, var recommendVideos: MutableList<BaseSearchBean>) : RecyclerView.Adapter<DetailRecommendVideoAdapter.VideoHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoHolder {
        return VideoHolder(LayoutInflater.from(context).inflate(R.layout.recycler_item_video_recommend, parent, false), parent.height)
    }

    override fun onBindViewHolder(holder: VideoHolder, position: Int) {
        holder.setData(position)
    }

    override fun getItemCount(): Int {
        return recommendVideos.size
    }

    inner class VideoHolder(itemView: View, rvHeight: Int) : RecyclerView.ViewHolder(itemView) {

        private var pos = 0;

        init {
            itemView.iv_content.run {
                layoutParams.run {
                    height = rvHeight
                    width = (rvHeight.toFloat() / 66 * 117).toInt()
                }
            }
            itemView.progress.setEndListen {
                intoVideoDetails()
            }
            itemView.setOnClickListener {
                intoVideoDetails()
            }
        }

        fun setData(pos: Int) {
            this.pos = pos
            itemView.tv_title.text = recommendVideos[pos].title
            itemView.tv_time_length.text = StringUtil.getPlayTimeLength(recommendVideos[pos].video[0].length)
            GlideUtil.showImage(recommendVideos[pos].cover[0], itemView.iv_content)
        }

        private fun intoVideoDetails() {
            itemView.progress.cancel()
            (context as VideoDetailsActivity).updateVideo(recommendVideos[pos].getId());
        }

        fun getProgress(): AutoProgress {
            return itemView.progress
        }
    }
}