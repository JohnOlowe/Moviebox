package com.transsion.search_pugc.speech;

import android.animation.ValueAnimator;

/* compiled from: source */
public final /* synthetic */ class p implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizerVolumeCircleView f64744a;

    public /* synthetic */ p(SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        this.f64744a = speechRecognizerVolumeCircleView;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SpeechRecognizerVolumeCircleView.c(this.f64744a, valueAnimator);
    }
}
