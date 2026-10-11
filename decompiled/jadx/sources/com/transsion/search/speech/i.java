package com.transsion.search.speech;

import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizerDialog f61021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizerVolumeCircleView f61022b;

    public /* synthetic */ i(SpeechRecognizerDialog speechRecognizerDialog, SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        this.f61021a = speechRecognizerDialog;
        this.f61022b = speechRecognizerVolumeCircleView;
    }

    public final void run() {
        SpeechRecognizerDialog.E0(this.f61021a, this.f61022b);
    }
}
