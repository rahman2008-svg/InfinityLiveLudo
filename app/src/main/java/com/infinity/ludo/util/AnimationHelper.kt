package com.infinity.ludo.util

import android.view.View
import android.view.animation.AnimationUtils
import com.infinity.ludo.R

object AnimationHelper {
    fun fadeIn(view: View) {
        val anim = AnimationUtils.loadAnimation(view.context, R.anim.fade_in)
        view.startAnimation(anim)
    }

    fun fadeOut(view: View) {
        val anim = AnimationUtils.loadAnimation(view.context, R.anim.fade_out)
        view.startAnimation(anim)
    }
}
