/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class HistoryListManager$deleteItem$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AudioBean $audioItem;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$deleteItem$1(HistoryListManager historyListManager, AudioBean audioBean, Continuation continuation) {
        this.this$0 = historyListManager;
        this.$audioItem = audioBean;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        HistoryListManager historyListManager = this.this$0;
        AudioBean audioBean = this.$audioItem;
        object = new HistoryListManager$deleteItem$1(historyListManager, audioBean, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$deleteItem$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$deleteItem$1)object).invokeSuspend(object2);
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
                AudioBean audioBean = this.$audioItem;
                this.label = n9;
                if ((object = object.b(audioBean, this)) == object2) {
                    return object2;
                }
            }
        }
        a$a.g(a.a, "audio deleteItem ok", false, 2, null);
        return Unit.a;
    }
}

