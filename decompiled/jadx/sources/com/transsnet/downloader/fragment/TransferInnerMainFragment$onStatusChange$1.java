package com.transsnet.downloader.fragment;

import com.transsnet.downloader.widget.TransferBottomToolsView;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import py.l0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.TransferInnerMainFragment$onStatusChange$1", f = "TransferInnerMainFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class TransferInnerMainFragment$onStatusChange$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $failCount;
    final /* synthetic */ int $transmittingCount;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransferInnerMainFragment$onStatusChange$1(TransferInnerMainFragment transferInnerMainFragment, int i11, int i12, Continuation<? super TransferInnerMainFragment$onStatusChange$1> continuation) {
        super(2, continuation);
        this.this$0 = transferInnerMainFragment;
        this.$transmittingCount = i11;
        this.$failCount = i12;
    }

    /* access modifiers changed from: private */
    public static final void d(TransferInnerMainFragment transferInnerMainFragment, int i11, int i12) {
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        l0 l0Var = (l0) transferInnerMainFragment.getMViewBinding();
        if (!(l0Var == null || (transferBottomToolsView2 = l0Var.f76547d) == null)) {
            transferBottomToolsView2.changeStatus(TransferBottomToolsView.STATUS_SEND);
        }
        l0 l0Var2 = (l0) transferInnerMainFragment.getMViewBinding();
        if (!(l0Var2 == null || (transferBottomToolsView = l0Var2.f76547d) == null)) {
            transferBottomToolsView.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_SEND);
        }
        a.C0299a aVar = a.f27369a;
        String O0 = transferInnerMainFragment.f71153m;
        a.C0299a.v(aVar, TransferBottomToolsView.TAG, O0 + " ====== onStatusChange ,连接成功onTaskStateChange, transmittingCount：" + i11 + ",failCount:" + i12 + " ", false, 4, (Object) null);
        transferInnerMainFragment.g1(i11, i12);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferInnerMainFragment$onStatusChange$1(this.this$0, this.$transmittingCount, this.$failCount, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        TransferBottomToolsView transferBottomToolsView;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            l0 l0Var = (l0) this.this$0.getMViewBinding();
            if (!(l0Var == null || (transferBottomToolsView = l0Var.f76547d) == null)) {
                Boxing.a(transferBottomToolsView.post(new j7(this.this$0, this.$transmittingCount, this.$failCount)));
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TransferInnerMainFragment$onStatusChange$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
