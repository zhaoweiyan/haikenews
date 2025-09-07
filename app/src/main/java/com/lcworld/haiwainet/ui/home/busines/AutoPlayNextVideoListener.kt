package com.lcworld.haiwainet.ui.home.busines

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.SCROLL_STATE_IDLE
import com.aliyun.svideo.common.utils.ScreenUtils
import com.lcworld.haiwainet.framework.widget.AutoProgress
import com.lcworld.haiwainet.ui.home.adapter.DetailRecommendVideoAdapter
import kotlin.math.abs

class AutoPlayNextVideoListener : RecyclerView.OnScrollListener() {
    private var lastProgress: AutoProgress? = null
    override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
        super.onScrollStateChanged(recyclerView, newState)
//        if (newState == SCROLL_STATE_IDLE) {
//            val linearLayoutManager = recyclerView.layoutManager as LinearLayoutManager
//            val firstVisible = linearLayoutManager.findFirstVisibleItemPosition()
//            val lastVisible = linearLayoutManager.findLastVisibleItemPosition()
//            if (firstVisible != -1 && lastVisible != -1) {
//                val count = lastVisible - firstVisible + 1
//                var progress: AutoProgress? = null
//                var distance = Int.MAX_VALUE
//                val screenWidth = ScreenUtils.getRealWidth(recyclerView.context)
//                for (i in 0 until count) {
//                    val pg = (recyclerView.getChildViewHolder(recyclerView.getChildAt(i)) as DetailRecommendVideoAdapter.VideoHolder).getProgress()
//                    val a = intArrayOf(0, 0)
//                    pg.getLocationOnScreen(a)
//                    val localDistance = abs(a[0] + pg.width / 2 - screenWidth / 2)
//                    if (a[0] >= 0 && (a[0] + pg.width) <= screenWidth && localDistance < distance) {
//                        progress = pg
//                        distance = localDistance
//                    }
//                }
//                if (progress != lastProgress) {
//                    lastProgress?.cancel()
//                    progress?.start()
//                    lastProgress = progress
//                }
//            }
//        }
    }

    fun reset() {
        lastProgress?.cancel()
        lastProgress = null
    }
}