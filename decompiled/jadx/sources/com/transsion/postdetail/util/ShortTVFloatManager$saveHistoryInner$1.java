package com.transsion.postdetail.util;

import com.transsion.baselib.db.video.ShortTVPlayDao;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import px.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.postdetail.util.ShortTVFloatManager$saveHistoryInner$1", f = "ShortTVFloatManager.kt", l = {62, 63}, m = "invokeSuspend")
/* compiled from: source */
final class ShortTVFloatManager$saveHistoryInner$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ a $floatBean;
    Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ShortTVFloatManager$saveHistoryInner$1(a aVar, Function0<Unit> function0, Continuation<? super ShortTVFloatManager$saveHistoryInner$1> continuation) {
        super(2, continuation);
        this.$floatBean = aVar;
        this.$callback = function0;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShortTVFloatManager$saveHistoryInner$1(this.$floatBean, this.$callback, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            a aVar = this.$floatBean;
            if (aVar != null) {
                function0 = this.$callback;
                a.C0299a aVar2 = lg.a.f27369a;
                int c11 = aVar.c();
                long n11 = aVar.n();
                a.C0299a.f(aVar2, "VideoFloat", "shorttv-----saveHistory, ep:" + c11 + ", progress:" + n11, false, 4, (Object) null);
                ShortTVPlayDao g11 = ShortTVFloatManager.f59037b.l();
                String r11 = aVar.r();
                int c12 = aVar.c();
                long n12 = aVar.n();
                this.L$0 = function0;
                this.label = 1;
                if (g11.h(r11, c12, n12, this) == f11) {
                    return f11;
                }
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            function0 = (Function0) this.L$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a2 c13 = y0.c();
        ShortTVFloatManager$saveHistoryInner$1$1$1 shortTVFloatManager$saveHistoryInner$1$1$1 = new ShortTVFloatManager$saveHistoryInner$1$1$1(function0, (Continuation<? super ShortTVFloatManager$saveHistoryInner$1$1$1>) null);
        this.L$0 = null;
        this.label = 2;
        if (i.g(c13, shortTVFloatManager$saveHistoryInner$1$1$1, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ShortTVFloatManager$saveHistoryInner$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
