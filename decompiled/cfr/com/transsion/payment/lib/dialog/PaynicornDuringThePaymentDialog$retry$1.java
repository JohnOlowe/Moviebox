/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.dialog;

import android.os.SystemClock;
import com.transsion.payment.lib.dialog.PaynicornDuringThePaymentDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class PaynicornDuringThePaymentDialog$retry$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ long $startTime;
    int label;
    final /* synthetic */ PaynicornDuringThePaymentDialog this$0;

    PaynicornDuringThePaymentDialog$retry$1(PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog, long l8, Continuation continuation) {
        this.this$0 = paynicornDuringThePaymentDialog;
        this.$startTime = l8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PaynicornDuringThePaymentDialog paynicornDuringThePaymentDialog = this.this$0;
        long l8 = this.$startTime;
        object = new PaynicornDuringThePaymentDialog$retry$1(paynicornDuringThePaymentDialog, l8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PaynicornDuringThePaymentDialog$retry$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PaynicornDuringThePaymentDialog$retry$1)object).invokeSuspend(object2);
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
            object = this.this$0;
            long l8 = PaynicornDuringThePaymentDialog.u0((PaynicornDuringThePaymentDialog)object);
            long l9 = SystemClock.elapsedRealtime();
            long l10 = this.$startTime;
            l8 -= (l9 -= l10);
            l9 = 0L;
            l8 = RangesKt.g(l8, l9);
            PaynicornDuringThePaymentDialog.E0((PaynicornDuringThePaymentDialog)object, l8);
            l8 = PaynicornDuringThePaymentDialog.t0(this.this$0);
            this.label = n9;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        PaynicornDuringThePaymentDialog.z0(this.this$0);
        return Unit.a;
    }
}

