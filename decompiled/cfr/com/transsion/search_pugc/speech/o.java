/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import androidx.appcompat.app.AppCompatActivity;
import com.transsion.search_pugc.speech.SpeechRecognizerView;
import java.util.List;
import ze.c;

public final class o
implements c {
    public final /* synthetic */ SpeechRecognizerView a;
    public final /* synthetic */ AppCompatActivity b;

    public /* synthetic */ o(SpeechRecognizerView speechRecognizerView, AppCompatActivity appCompatActivity) {
        this.a = speechRecognizerView;
        this.b = appCompatActivity;
    }

    public final void a(boolean bl, List list2, List list3) {
        SpeechRecognizerView speechRecognizerView = this.a;
        AppCompatActivity appCompatActivity = this.b;
        SpeechRecognizerView.a(speechRecognizerView, appCompatActivity, bl, list2, list3);
    }
}

