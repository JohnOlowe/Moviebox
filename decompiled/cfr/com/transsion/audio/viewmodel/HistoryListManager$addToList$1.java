/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.viewmodel;

import com.transsion.audio.viewmodel.HistoryListManager;
import com.transsion.audio.viewmodel.HistoryListManager$addToList$1$1;
import com.transsion.baselib.db.audio.AudioBean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;

final class HistoryListManager$addToList$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ AudioBean $audioBean;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    HistoryListManager$addToList$1(AudioBean audioBean, HistoryListManager historyListManager, Continuation continuation) {
        this.$audioBean = audioBean;
        this.this$0 = historyListManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        AudioBean audioBean = this.$audioBean;
        HistoryListManager historyListManager = this.this$0;
        object = new HistoryListManager$addToList$1(audioBean, historyListManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (HistoryListManager$addToList$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((HistoryListManager$addToList$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = y0.b();
            AudioBean audioBean = this.$audioBean;
            HistoryListManager historyListManager = this.this$0;
            HistoryListManager$addToList$1$1 historyListManager$addToList$1$1 = new HistoryListManager$addToList$1$1(audioBean, historyListManager, null);
            this.label = n9;
            object = i.g((CoroutineContext)object, historyListManager$addToList$1$1, this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

