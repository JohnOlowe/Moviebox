/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.speech;

import android.view.View;
import com.transsion.search.speech.SpeechRecognizerDialog;

public final class k
implements View.OnClickListener {
    public final /* synthetic */ SpeechRecognizerDialog a;

    public /* synthetic */ k(SpeechRecognizerDialog speechRecognizerDialog) {
        this.a = speechRecognizerDialog;
    }

    public final void onClick(View view) {
        SpeechRecognizerDialog.n0(this.a, view);
    }
}

