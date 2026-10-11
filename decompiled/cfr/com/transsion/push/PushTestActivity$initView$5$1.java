/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push;

import android.content.Context;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.widget.AppCompatButton;
import com.transsion.lib.push.R$string;
import com.transsion.push.PushTestActivity;
import com.transsion.push.f;
import com.transsion.pushapi.TriggerSource;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class PushTestActivity$initView$5$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AppCompatButton $showScheduleButton;
    int label;
    final /* synthetic */ PushTestActivity this$0;

    PushTestActivity$initView$5$1(AppCompatButton appCompatButton, PushTestActivity pushTestActivity, Continuation continuation) {
        this.$showScheduleButton = appCompatButton;
        this.this$0 = pushTestActivity;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AppCompatButton appCompatButton = this.$showScheduleButton;
        PushTestActivity pushTestActivity = this.this$0;
        object = new PushTestActivity$initView$5$1(appCompatButton, pushTestActivity, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PushTestActivity$initView$5$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PushTestActivity$initView$5$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            ((View)this.$showScheduleButton).setEnabled(false);
            object = f.a;
            Object object2 = TriggerSource.APP_INNER;
            ((f)object).l((TriggerSource)((Object)object2));
            object = this.this$0;
            int n9 = R$string.push_test_pull_done;
            object2 = ((Context)object).getString(n9);
            Toast.makeText((Context)object, (CharSequence)object2, 0).show();
            ((View)this.$showScheduleButton).setEnabled(true);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

