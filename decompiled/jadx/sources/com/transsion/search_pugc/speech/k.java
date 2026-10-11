package com.transsion.search_pugc.speech;

/* compiled from: source */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizerDialog f64737a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpeechRecognizerVolumeCircleView f64738b;

    public /* synthetic */ k(SpeechRecognizerDialog speechRecognizerDialog, SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        this.f64737a = speechRecognizerDialog;
        this.f64738b = speechRecognizerVolumeCircleView;
    }

    public final void run() {
        SpeechRecognizerDialog.E0(this.f64737a, this.f64738b);
    }
}
