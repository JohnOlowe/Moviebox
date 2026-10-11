/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import android.widget.TextView;
import com.transsion.search_pugc.speech.SpeechRecognizerDialog;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView;
import com.transsion.search_pugc.speech.SpeechRecognizerVolumeCircleView$MicState;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;
import rq.b;

final class SpeechRecognizerDialog$onResult$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $resultStr;
    int label;
    final /* synthetic */ SpeechRecognizerDialog this$0;

    SpeechRecognizerDialog$onResult$1(SpeechRecognizerDialog speechRecognizerDialog, String string2, Continuation continuation) {
        this.this$0 = speechRecognizerDialog;
        this.$resultStr = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SpeechRecognizerDialog speechRecognizerDialog = this.this$0;
        String string2 = this.$resultStr;
        object = new SpeechRecognizerDialog$onResult$1(speechRecognizerDialog, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SpeechRecognizerDialog$onResult$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SpeechRecognizerDialog$onResult$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 != n9) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object = SpeechRecognizerDialog.s0(this.this$0);
            if (object != null && (object = ((b)object).g) != null) {
                SpeechRecognizerVolumeCircleView$MicState speechRecognizerVolumeCircleView$MicState = SpeechRecognizerVolumeCircleView$MicState.LOADING;
                ((SpeechRecognizerVolumeCircleView)object).setMicState(speechRecognizerVolumeCircleView$MicState);
            }
            if ((object = SpeechRecognizerDialog.s0(this.this$0)) != null && (object = ((b)object).e) != null) {
                String string2 = "";
                ((TextView)object).setText(string2);
            }
            this.label = n9;
            long l8 = 1500L;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = SpeechRecognizerDialog.u0(this.this$0);
        if (object != null) {
            object2 = this.$resultStr;
            object = (Unit)object.invoke(object2);
        }
        SpeechRecognizerDialog.z0(this.this$0, null);
        this.this$0.dismissAllowingStateLoss();
        return Unit.a;
    }
}

