package com.transsnet.downloader.fragment;

import com.transsion.transfer.impl.e;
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
import py.l0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsnet.downloader.fragment.TransferInnerMainFragment$onClientDisconnect$1", f = "TransferInnerMainFragment.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class TransferInnerMainFragment$onClientDisconnect$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TransferInnerMainFragment this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    TransferInnerMainFragment$onClientDisconnect$1(TransferInnerMainFragment transferInnerMainFragment, Continuation<? super TransferInnerMainFragment$onClientDisconnect$1> continuation) {
        super(2, continuation);
        this.this$0 = transferInnerMainFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferInnerMainFragment$onClientDisconnect$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        TransferBottomToolsView transferBottomToolsView;
        TransferBottomToolsView transferBottomToolsView2;
        TransferBottomToolsView transferBottomToolsView3;
        TransferBottomToolsView transferBottomToolsView4;
        TransferBottomToolsView transferBottomToolsView5;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            e P0 = this.this$0.f71160t;
            if (P0 != null) {
                str = P0.j();
            } else {
                str = null;
            }
            if (str == null || str.length() == 0) {
                str = this.this$0.f71161u;
            }
            a.C0299a.v(a.f27369a, TransferBottomToolsView.TAG, this.this$0.f71153m + " TransferMainFragment 客户端 ,onSocketLost, 断开连接， serverInfo:" + str, false, 4, (Object) null);
            l0 l0Var = (l0) this.this$0.getMViewBinding();
            if (!(l0Var == null || (transferBottomToolsView5 = l0Var.f76547d) == null)) {
                transferBottomToolsView5.changeStatus(TransferBottomToolsView.STATUS_DEFAULT);
            }
            l0 l0Var2 = (l0) this.this$0.getMViewBinding();
            if (!(l0Var2 == null || (transferBottomToolsView4 = l0Var2.f76547d) == null)) {
                transferBottomToolsView4.setLeftIconStatus(TransferBottomToolsView.LEFT_STATUS_CLOSE);
            }
            l0 l0Var3 = (l0) this.this$0.getMViewBinding();
            if (!(l0Var3 == null || (transferBottomToolsView3 = l0Var3.f76547d) == null)) {
                TransferBottomToolsView.setSendIconStatus$default(transferBottomToolsView3, TransferBottomToolsView.SEND_STATUS_NONE, 0, 2, (Object) null);
            }
            l0 l0Var4 = (l0) this.this$0.getMViewBinding();
            if (!(l0Var4 == null || (transferBottomToolsView2 = l0Var4.f76547d) == null)) {
                transferBottomToolsView2.showConnectUI(true);
            }
            l0 l0Var5 = (l0) this.this$0.getMViewBinding();
            if (!(l0Var5 == null || (transferBottomToolsView = l0Var5.f76547d) == null)) {
                transferBottomToolsView.showConnectContent(false, str);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((TransferInnerMainFragment$onClientDisconnect$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
