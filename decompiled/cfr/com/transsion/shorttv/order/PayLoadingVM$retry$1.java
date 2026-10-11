/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.os.SystemClock;
import com.transsion.shorttv.order.PayLoadingVM;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.u0;

final class PayLoadingVM$retry$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ boolean $isDebug;
    final /* synthetic */ String $projectName;
    final /* synthetic */ long $startTime;
    final /* synthetic */ String $tradingOrderId;
    int label;
    final /* synthetic */ PayLoadingVM this$0;

    PayLoadingVM$retry$1(PayLoadingVM payLoadingVM, long l8, String string2, String string3, boolean bl, Continuation continuation) {
        this.this$0 = payLoadingVM;
        this.$startTime = l8;
        this.$tradingOrderId = string2;
        this.$projectName = string3;
        this.$isDebug = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        PayLoadingVM payLoadingVM = this.this$0;
        long l8 = this.$startTime;
        String string2 = this.$tradingOrderId;
        String string3 = this.$projectName;
        boolean bl = this.$isDebug;
        object = new PayLoadingVM$retry$1(payLoadingVM, l8, string2, string3, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (PayLoadingVM$retry$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((PayLoadingVM$retry$1)object).invokeSuspend(object2);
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
            long l8 = PayLoadingVM.e((PayLoadingVM)object);
            long l9 = SystemClock.elapsedRealtime();
            long l10 = this.$startTime;
            l8 -= (l9 -= l10);
            l9 = 0L;
            l8 = RangesKt.g(l8, l9);
            PayLoadingVM.h((PayLoadingVM)object, l8);
            l8 = PayLoadingVM.c(this.this$0);
            this.label = n9;
            object = u0.a(l8, this);
            if (object == object2) {
                return object2;
            }
        }
        object = this.this$0;
        object2 = this.$tradingOrderId;
        String string2 = this.$projectName;
        n9 = this.$isDebug ? 1 : 0;
        ((PayLoadingVM)object).i((String)object2, string2, n9 != 0);
        return Unit.a;
    }
}

