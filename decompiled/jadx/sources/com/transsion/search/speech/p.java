package com.transsion.search.speech;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizerVolumeCircleView f61030a;

    public /* synthetic */ p(SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        this.f61030a = speechRecognizerVolumeCircleView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SpeechRecognizerVolumeCircleView.c(this.f61030a, valueAnimator);
    }
}
