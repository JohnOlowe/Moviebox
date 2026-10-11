/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.text.TextUtils;
import android.widget.TextView;
import com.blankj.utilcode.util.Utils;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.search.R$string;
import com.transsion.search_pugc.speech.SpeechRecognizerDialog;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView$MicState;
import com.transsion.search_pugc.speech.c;
import com.transsion.search_pugc.speech.e;
import com.transsion.search_pugc.speech.f;
import com.transsion.search_pugc.speech.q;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import rq.b;

public final class SpeechRecognizerDialog$a
implements RecognitionListener {
    final /* synthetic */ SpeechRecognizerDialog a;

    SpeechRecognizerDialog$a(SpeechRecognizerDialog speechRecognizerDialog) {
        this.a = speechRecognizerDialog;
    }

    public void onBeginningOfSpeech() {
        f f9 = f.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onBeginningOfSpeech() --> \u5f53\u5f00\u59cb\u8bf4\u8bdd\u65f6\u8c03\u7528");
        string2 = stringBuilder.toString();
        f9.a(string2);
    }

    public void onBufferReceived(byte[] object) {
        object = f.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onBufferReceived() --> \u5f53\u63a5\u6536\u5230\u97f3\u9891\u6570\u636e\u65f6\u8c03\u7528");
        string2 = stringBuilder.toString();
        ((f)object).a(string2);
    }

    public void onEndOfSpeech() {
        f f9 = f.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onEndOfSpeech() --> \u5f53\u8bf4\u8bdd\u7ed3\u675f\u65f6\u8c03\u7528");
        string2 = stringBuilder.toString();
        f9.a(string2);
    }

    public void onError(int n8) {
        int n9;
        Object object;
        Object object2 = SpeechRecognizerDialog.v0(this.a);
        boolean bl = TextUtils.isEmpty((CharSequence)object2);
        if (!bl) {
            SpeechRecognizerDialog speechRecognizerDialog = this.a;
            object2 = SpeechRecognizerDialog.v0(speechRecognizerDialog);
            SpeechRecognizerDialog.x0(speechRecognizerDialog, (String)object2);
            return;
        }
        SpeechRecognizerDialog.y0(this.a);
        object2 = e.a;
        String string2 = ((e)object2).a(n8);
        Object object3 = f.a;
        String string3 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> onError() --> \u5f53\u53d1\u751f\u9519\u8bef\u65f6\u8c03\u7528 --> error = ");
        stringBuilder.append(n8);
        stringBuilder.append(" -- msg = ");
        stringBuilder.append(string2);
        string3 = stringBuilder.toString();
        ((f)object3).a(string3);
        object3 = this.a;
        boolean bl2 = true;
        SpeechRecognizerDialog.B0((SpeechRecognizerDialog)object3, string2, bl2);
        object3 = this.a;
        boolean bl3 = SpeechRecognizerDialog.w0((SpeechRecognizerDialog)object3);
        if (!bl3) {
            object2 = q.a;
            ((q)object2).c(string2, n8);
        } else {
            object = q.a;
            n9 = 16;
            object2 = ((e)object2).a(n9);
            ((q)object).c((String)object2, n9);
        }
        object = SpeechRecognizerDialog.s0(this.a);
        if (object != null && (object = ((b)object).g) != null) {
            object2 = SpeechRecognizerVolumeCircleView$MicState.NORMAL;
            ((SpeechRecognizerVolumeCircleView)object).setMicState((SpeechRecognizerVolumeCircleView$MicState)((Object)object2));
        }
        if ((object = SpeechRecognizerDialog.s0(this.a)) != null && (object = ((b)object).e) != null) {
            object2 = ((Context)Utils.a()).getResources();
            n9 = R$string.search_sr_tap_microphone_try_again;
            object2 = ((Resources)object2).getString(n9);
            ((TextView)object).setText((CharSequence)object2);
        }
    }

    public void onEvent(int n8, Bundle bundle) {
        f f9 = f.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onEvent() --> \u5f53\u53d1\u751f\u5176\u4ed6\u4e8b\u4ef6\u65f6\u8c03\u7528 --> eventType = ");
        stringBuilder.append(n8);
        stringBuilder.append(" --> params = ");
        stringBuilder.append(bundle);
        String string3 = stringBuilder.toString();
        f9.a(string3);
    }

    public void onPartialResults(Bundle object) {
        Object object2;
        if (object != null && (object = ((Bundle)object).getStringArrayList((String)(object2 = "results_recognition"))) != null) {
            object2 = this.a;
            boolean bl = object.isEmpty();
            if (!bl) {
                bl = false;
                String string2 = (String)((ArrayList)object).get(0);
                SpeechRecognizerDialog.A0((SpeechRecognizerDialog)object2, string2);
                object = ((ArrayList)object).get(0);
                string2 = "get(...)";
                Intrinsics.g(object, string2);
                object = (String)object;
                int n8 = 2;
                SpeechRecognizerDialog.Q0((SpeechRecognizerDialog)object2, (String)object, false, n8, null);
            }
            long l8 = 0L;
            int n9 = 1;
            SpeechRecognizerDialog.N0((SpeechRecognizerDialog)object2, l8, n9, null);
        }
    }

    public void onReadyForSpeech(Bundle object) {
        f f9 = f.a;
        String string2 = this.a.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> onReadyForSpeech() --> \u5f53\u8bed\u97f3\u8bc6\u522b\u51c6\u5907\u597d\u65f6\u8c03\u7528 --> params = ";
        stringBuilder.append(string2);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        f9.a((String)object);
        q.a.d();
        object = SpeechRecognizerDialog.t0(this.a);
        if (object != null) {
            ((c)object).i();
        }
    }

    public void onResults(Bundle object) {
        Object object2;
        if (object != null && (object = ((Bundle)object).getStringArrayList((String)(object2 = "results_recognition"))) != null) {
            object2 = this.a;
            boolean bl = object.isEmpty();
            if (!bl) {
                bl = false;
                object = (String)((ArrayList)object).get(0);
                Intrinsics.e(object);
                int n8 = 2;
                SpeechRecognizerDialog.Q0((SpeechRecognizerDialog)object2, (String)object, false, n8, null);
                f f9 = f.a;
                String string2 = ((BaseDialog)object2).getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> onResults() --> \u5f53\u83b7\u5f97\u8bed\u97f3\u8bc6\u522b\u7ed3\u679c\u65f6\u8c03\u7528 = ");
                stringBuilder.append((String)object);
                string2 = stringBuilder.toString();
                f9.a(string2);
                SpeechRecognizerDialog.x0((SpeechRecognizerDialog)object2, (String)object);
            }
        }
    }

    public void onRmsChanged(float f9) {
    }
}

