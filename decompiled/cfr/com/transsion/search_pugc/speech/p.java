/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.animation.ValueAnimator;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;

public final class p
implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ SpeechRecognizerVolumeCircleView a;

    public /* synthetic */ p(SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        this.a = speechRecognizerVolumeCircleView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SpeechRecognizerVolumeCircleView.a(this.a, valueAnimator);
    }
}

