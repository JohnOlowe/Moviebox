/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import com.transsion.transfer.impl.TaskState;
import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;
import mv.b;

final class TransferInnerMainFragment$onTaskStateChange$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TaskState $state;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    TransferInnerMainFragment$onTaskStateChange$2(TransferInnerMainFragment transferInnerMainFragment, TaskState taskState, Continuation continuation) {
        this.this$0 = transferInnerMainFragment;
        this.$state = taskState;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TransferInnerMainFragment transferInnerMainFragment = this.this$0;
        TaskState taskState = this.$state;
        object = new TransferInnerMainFragment$onTaskStateChange$2(transferInnerMainFragment, taskState, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferInnerMainFragment$onTaskStateChange$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferInnerMainFragment$onTaskStateChange$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = b.a;
            n8 = ((b)object).h().size();
            int n9 = ((b)object).g().size();
            int n10 = ((b)object).f().size();
            int n11 = ((b)object).e().size();
            int n12 = n8 + n9;
            a$a a$a = a.a;
            String string2 = TransferInnerMainFragment.O0(this.this$0);
            Object object2 = this.$state;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" onTaskStateChange \u670d\u52a1\u7aef state:");
            stringBuilder.append(object2);
            stringBuilder.append(",waitingCount:");
            stringBuilder.append(n8);
            stringBuilder.append(",transferCount:");
            stringBuilder.append(n9);
            stringBuilder.append(", completeCount:");
            stringBuilder.append(n11);
            object2 = stringBuilder.toString();
            a$a.v(a$a, "Transfer_d", (String)object2, false, 4, null);
            TransferInnerMainFragment.U0(this.this$0, n12, n10);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

