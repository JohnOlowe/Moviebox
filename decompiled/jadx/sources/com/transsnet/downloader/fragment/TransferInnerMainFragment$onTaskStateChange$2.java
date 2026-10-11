package com.transsnet.downloader.fragment;

import com.transsion.transfer.impl.TaskState;
import com.transsnet.downloader.widget.TransferBottomToolsView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import mv.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.TransferInnerMainFragment$onTaskStateChange$2", f = "TransferInnerMainFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class TransferInnerMainFragment$onTaskStateChange$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ TaskState $state;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransferInnerMainFragment$onTaskStateChange$2(TransferInnerMainFragment transferInnerMainFragment, TaskState taskState, Continuation<? super TransferInnerMainFragment$onTaskStateChange$2> continuation) {
        super(2, continuation);
        this.this$0 = transferInnerMainFragment;
        this.$state = taskState;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferInnerMainFragment$onTaskStateChange$2(this.this$0, this.$state, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            b bVar = b.f76017a;
            int size = bVar.h().size();
            int size2 = bVar.g().size();
            int size3 = bVar.f().size();
            int size4 = bVar.e().size();
            a.C0299a aVar = a.f27369a;
            String O0 = this.this$0.f71153m;
            TaskState taskState = this.$state;
            a.C0299a.v(aVar, TransferBottomToolsView.TAG, O0 + " onTaskStateChange 服务端 state:" + taskState + ",waitingCount:" + size + ",transferCount:" + size2 + ", completeCount:" + size4, false, 4, (Object) null);
            this.this$0.g1(size + size2, size3);
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TransferInnerMainFragment$onTaskStateChange$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
