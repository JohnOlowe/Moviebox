/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import androidx.lifecycle.b0;
import com.transsion.transfer.impl.TaskState;
import com.transsnet.downloader.fragment.TransferInnerMainFragment;
import com.transsnet.downloader.viewmodel.HistoricalPlayRecordViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class TransferInnerMainFragment$onTaskStateChange$3
extends SuspendLambda
implements Function2 {
    final /* synthetic */ TaskState $state;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    TransferInnerMainFragment$onTaskStateChange$3(TaskState taskState, TransferInnerMainFragment transferInnerMainFragment, Continuation continuation) {
        this.$state = taskState;
        this.this$0 = transferInnerMainFragment;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        TaskState taskState = this.$state;
        TransferInnerMainFragment transferInnerMainFragment = this.this$0;
        object = new TransferInnerMainFragment$onTaskStateChange$3(taskState, transferInnerMainFragment, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (TransferInnerMainFragment$onTaskStateChange$3)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((TransferInnerMainFragment$onTaskStateChange$3)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int bl = this.label;
        if (bl == 0) {
            CharSequence charSequence;
            Object object2;
            ResultKt.b(object);
            object = this.$state;
            Object object3 = TaskState.FINISH;
            if (object == object3) {
                object2 = a.a;
                object = TransferInnerMainFragment.O0(this.this$0);
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object);
                ((StringBuilder)object3).append(" \u5ba2\u6237\u7aef \u6709\u4f20\u8f93\u5b8c\u6210\uff0c\u5237\u65b0\u6570\u636e");
                String string2 = ((StringBuilder)object3).toString();
                int n8 = 4;
                charSequence = "Transfer_d";
                a$a.f(object2, (String)charSequence, string2, false, n8, null);
                object = this.this$0.j0().d0();
                boolean bl2 = true;
                object3 = Boxing.a(bl2);
                ((b0)object).q(object3);
                object = this.this$0.k0();
                ((HistoricalPlayRecordViewModel)object).N();
            }
            object3 = a.a;
            object = TransferInnerMainFragment.O0(this.this$0);
            object2 = this.$state;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append((String)object);
            ((StringBuilder)charSequence).append("  \u5ba2\u6237\u7aef state:");
            ((StringBuilder)charSequence).append(object2);
            charSequence = ((StringBuilder)charSequence).toString();
            a$a.f((a$a)object3, "Transfer_d", (String)charSequence, false, 4, null);
            TransferInnerMainFragment.T0(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

