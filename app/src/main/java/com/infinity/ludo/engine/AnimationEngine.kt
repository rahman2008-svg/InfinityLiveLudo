package com.infinity.ludo.engine

import android.view.View
import android.view.animation.Animation
import android.view.animation.AnimationUtils
import com.infinity.ludo.R

class AnimationEngine {
    companion object {
        fun fadeIn(view: View) {
            val anim = AnimationUtils.loadAnimation(view.context, R.anim.fade_in)
            view.startAnimation(anim)
        }
        // etc.
    }
}
