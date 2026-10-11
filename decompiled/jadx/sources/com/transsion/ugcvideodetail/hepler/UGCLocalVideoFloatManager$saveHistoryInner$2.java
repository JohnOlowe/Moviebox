package com.transsion.ugcvideodetail.hepler;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import px.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ugcvideodetail.hepler.UGCLocalVideoFloatManager$saveHistoryInner$2", f = "UGCLocalVideoFloatManager.kt", l = {83}, m = "invokeSuspend")
/* compiled from: source */
final class UGCLocalVideoFloatManager$saveHistoryInner$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ a $floatBean;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    UGCLocalVideoFloatManager$saveHistoryInner$2(a aVar, Continuation<? super UGCLocalVideoFloatManager$saveHistoryInner$2> continuation) {
        super(2, continuation);
        this.$floatBean = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        UGCLocalVideoFloatManager$saveHistoryInner$2 uGCLocalVideoFloatManager$saveHistoryInner$2 = new UGCLocalVideoFloatManager$saveHistoryInner$2(this.$floatBean, continuation);
        uGCLocalVideoFloatManager$saveHistoryInner$2.L$0 = obj;
        return uGCLocalVideoFloatManager$saveHistoryInner$2;
    }

    public final Object invokeSuspend(Object obj) {
        String ugcVideoId;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            a aVar = this.$floatBean;
            if (aVar != null) {
                long currentTimeMillis = System.currentTimeMillis();
                a.C0299a aVar2 = lg.a.f27369a;
                String r11 = aVar.r();
                int q11 = aVar.q();
                int c11 = aVar.c();
                long n11 = aVar.n();
                aVar2.c("VideoFloat", "local-----saveHistory, subjectId:" + r11 + " time:" + currentTimeMillis + ",se:" + q11 + " ep:" + c11 + ", progress:" + n11, true);
                Result.Companion companion = Result.Companion;
                DownloadBean b11 = aVar.b();
                if (!(b11 == null || (ugcVideoId = b11.getUgcVideoId()) == null)) {
                    UGCVideoDetailPlayDao c12 = UGCLocalVideoFloatManager.f68422b.g();
                    String r12 = aVar.r();
                    long n12 = aVar.n();
                    this.label = 1;
                    if (c12.k(r12, ugcVideoId, currentTimeMillis, n12, this) == f11) {
                        return f11;
                    }
                }
            }
            return Unit.f74408a;
        } else if (i11 == 1) {
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.C0299a.f(lg.a.f27369a, "VideoFloat", "saveHistory--end", false, 4, (Object) null);
        Result.m1constructorimpl(Unit.f74408a);
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((UGCLocalVideoFloatManager$saveHistoryInner$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
