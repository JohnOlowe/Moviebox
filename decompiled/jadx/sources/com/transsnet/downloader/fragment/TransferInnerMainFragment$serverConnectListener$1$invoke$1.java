package com.transsnet.downloader.fragment;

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

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.TransferInnerMainFragment$serverConnectListener$1$invoke$1", f = "TransferInnerMainFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class TransferInnerMainFragment$serverConnectListener$1$invoke$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isConnect;
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransferInnerMainFragment$serverConnectListener$1$invoke$1(TransferInnerMainFragment transferInnerMainFragment, boolean z10, Continuation<? super TransferInnerMainFragment$serverConnectListener$1$invoke$1> continuation) {
        super(2, continuation);
        this.this$0 = transferInnerMainFragment;
        this.$isConnect = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferInnerMainFragment$serverConnectListener$1$invoke$1(this.this$0, this.$isConnect, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            a.C0299a aVar = a.f27369a;
            String O0 = this.this$0.f71153m;
            boolean z10 = this.$isConnect;
            a.C0299a.v(aVar, TransferBottomToolsView.TAG, O0 + " TransferConnect listener, isConnect:" + z10, false, 4, (Object) null);
            this.this$0.f71158r = this.$isConnect;
            if (this.$isConnect) {
                this.this$0.b1();
            } else {
                this.this$0.d1();
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TransferInnerMainFragment$serverConnectListener$1$invoke$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
