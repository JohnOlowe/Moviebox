package com.transsion.audio.viewmodel;

import com.transsion.baselib.db.audio.AudioBean;
import jj.a;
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
@DebugMetadata(c = "com.transsion.audio.viewmodel.HistoryListManager$deleteItem$1", f = "HistoryListManager.kt", l = {86}, m = "invokeSuspend")
/* compiled from: source */
final class HistoryListManager$deleteItem$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ AudioBean $audioItem;
    int label;
    final /* synthetic */ HistoryListManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    HistoryListManager$deleteItem$1(HistoryListManager historyListManager, AudioBean audioBean, Continuation<? super HistoryListManager$deleteItem$1> continuation) {
        super(2, continuation);
        this.this$0 = historyListManager;
        this.$audioItem = audioBean;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryListManager$deleteItem$1(this.this$0, this.$audioItem, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a f12 = this.this$0.q();
            if (f12 != null) {
                AudioBean audioBean = this.$audioItem;
                this.label = 1;
                if (f12.b(audioBean, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.C0299a.g(lg.a.f27369a, "audio deleteItem ok", false, 2, (Object) null);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((HistoryListManager$deleteItem$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
