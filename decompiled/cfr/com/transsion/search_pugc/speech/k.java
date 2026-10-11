/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import com.transsion.search_pugc.speech.SpeechRecognizerDialog;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;

public final class k
implements Runnable {
    public final /* synthetic */ SpeechRecognizerDialog a;
    public final /* synthetic */ SpeechRecognizerVolumeCircleView b;

    public /* synthetic */ k(SpeechRecognizerDialog speechRecognizerDialog, SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView) {
        this.a = speechRecognizerDialog;
        this.b = speechRecognizerVolumeCircleView;
    }

    public final void run() {
        SpeechRecognizerDialog speechRecognizerDialog = this.a;
        SpeechRecognizerVolumeCircleView speechRecognizerVolumeCircleView = this.b;
        SpeechRecognizerDialog.q0(speechRecognizerDialog, speechRecognizerVolumeCircleView);
    }
}

