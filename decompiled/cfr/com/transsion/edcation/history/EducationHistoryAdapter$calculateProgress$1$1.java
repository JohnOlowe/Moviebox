/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.history;

import android.content.Context;
import android.widget.TextView;
import com.transsion.edcation.R$string;
import com.transsion.edcation.history.EducationHistoryAdapter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class EducationHistoryAdapter$calculateProgress$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ String $percentStr;
    final /* synthetic */ TextView $textView;
    int label;
    final /* synthetic */ EducationHistoryAdapter this$0;

    EducationHistoryAdapter$calculateProgress$1$1(TextView textView, EducationHistoryAdapter educationHistoryAdapter, String string2, Continuation continuation) {
        this.$textView = textView;
        this.this$0 = educationHistoryAdapter;
        this.$percentStr = string2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TextView textView = this.$textView;
        EducationHistoryAdapter educationHistoryAdapter = this.this$0;
        String string2 = this.$percentStr;
        object = new EducationHistoryAdapter$calculateProgress$1$1(textView, educationHistoryAdapter, string2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (EducationHistoryAdapter$calculateProgress$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((EducationHistoryAdapter$calculateProgress$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$textView;
            Object object2 = this.this$0.getContext();
            int n9 = R$string.course_learn_progress;
            String string2 = this.$percentStr;
            Object[] objectArray = new Object[]{string2};
            object2 = ((Context)object2).getString(n9, objectArray);
            ((TextView)object).setText((CharSequence)object2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

