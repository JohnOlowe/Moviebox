package com.transsion.baseui.music;

import android.text.TextUtils;
import com.blankj.utilcode.util.o;
import com.transsion.baselib.report.launch.b;
import com.transsion.player.mediasession.i;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.baseui.music.MusicReport$saveLocal$1", f = "MusicReport.kt", l = {}, m = "invokeSuspend")
/* compiled from: source */
final class MusicReport$saveLocal$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ n $musicPlayDurationBean;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MusicReport$saveLocal$1(n nVar, Continuation<? super MusicReport$saveLocal$1> continuation) {
        super(2, continuation);
        this.$musicPlayDurationBean = nVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MusicReport$saveLocal$1(this.$musicPlayDurationBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.f();
        if (this.label == 0) {
            ResultKt.b(obj);
            n nVar = this.$musicPlayDurationBean;
            try {
                Result.Companion companion = Result.Companion;
                List<n> a11 = MusicReport.f52668a.b();
                for (n nVar2 : a11) {
                    if (TextUtils.equals(nVar2.d(), nVar.d())) {
                        nVar2.m(nVar2.c() + nVar.c());
                        nVar2.l(nVar2.b() + nVar.b());
                        nVar2.o(nVar2.f() + nVar.f());
                    }
                }
                if (a11.isEmpty()) {
                    a11.add(nVar);
                }
                b.f1681a.b().putString("music_play_duration", o.j(a11));
                obj2 = Result.m1constructorimpl(Unit.f74408a);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
            Throwable r82 = Result.m4exceptionOrNullimpl(obj2);
            if (r82 != null) {
                i iVar = i.f57297a;
                iVar.b("MusicReport --> saveLocal() --> it = " + r82);
            }
            return Unit.f74408a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MusicReport$saveLocal$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
