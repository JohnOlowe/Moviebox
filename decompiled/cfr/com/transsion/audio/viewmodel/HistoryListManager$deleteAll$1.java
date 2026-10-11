/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class HistoryListManager$deleteAll$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$deleteAll$1(HistoryListManager historyListManager, Continuation continuation) {
        this.this$0 = historyListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoryListManager historyListManager = this.this$0;
        object = new HistoryListManager$deleteAll$1(historyListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$deleteAll$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$deleteAll$1)object).invokeSuspend(object2);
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
            object = HistoryListManager.f(this.this$0);
            if (object != null) {
                this.label = n9;
                if ((object = object.a(this)) == object2) {
                    return object2;
                }
            }
        }
        a$a.g(a.a, "audio deleteAll ok", false, 2, null);
        return Unit.a;
    }
}

