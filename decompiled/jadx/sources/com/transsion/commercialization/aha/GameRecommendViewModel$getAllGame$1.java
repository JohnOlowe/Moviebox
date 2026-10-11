package com.transsion.commercialization.aha;

import bh.b;
import com.transsion.bean.AhaGameResponse;
import java.util.Map;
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
import okhttp3.RequestBody;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.commercialization.aha.GameRecommendViewModel$getAllGame$1", f = "GameRecommendViewModel.kt", l = {37}, m = "invokeSuspend")
/* compiled from: source */
final class GameRecommendViewModel$getAllGame$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ GameRecommendViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    GameRecommendViewModel$getAllGame$1(GameRecommendViewModel gameRecommendViewModel, Continuation<? super GameRecommendViewModel$getAllGame$1> continuation) {
        super(2, continuation);
        this.this$0 = gameRecommendViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GameRecommendViewModel$getAllGame$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        GameRecommendViewModel gameRecommendViewModel;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            GameRecommendViewModel gameRecommendViewModel2 = this.this$0;
            Result.Companion companion = Result.Companion;
            g f12 = gameRecommendViewModel2.k();
            Map a11 = g.f52953a.a();
            RequestBody a12 = b.f21719a.a(new AhaGameRequest(new AhaGameQuery(gameRecommendViewModel2.f52941c, 10)));
            this.L$0 = gameRecommendViewModel2;
            this.label = 1;
            Object a13 = f12.a(a11, a12, this);
            if (a13 == f11) {
                return f11;
            }
            gameRecommendViewModel = gameRecommendViewModel2;
            obj = a13;
        } else if (i11 == 1) {
            gameRecommendViewModel = (GameRecommendViewModel) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AhaGameResponse ahaGameResponse = (AhaGameResponse) obj;
        Integer code = ahaGameResponse.getCode();
        if (code != null) {
            if (code.intValue() == 1000) {
                gameRecommendViewModel.f52941c = gameRecommendViewModel.f52941c + 1;
            }
        }
        gameRecommendViewModel.f52939a.n(ahaGameResponse);
        a.C0299a aVar = a.f27369a;
        String d11 = gameRecommendViewModel.j();
        String d12 = gameRecommendViewModel.j();
        aVar.c(d11, d12 + " --> getAllGame() --> postAhaGameRecommendList = " + ahaGameResponse, true);
        obj2 = Result.m1constructorimpl(Unit.f74408a);
        GameRecommendViewModel gameRecommendViewModel3 = this.this$0;
        Throwable r102 = Result.m4exceptionOrNullimpl(obj2);
        if (r102 != null) {
            a.C0299a aVar2 = a.f27369a;
            String d13 = gameRecommendViewModel3.j();
            String d14 = gameRecommendViewModel3.j();
            aVar2.c(d13, d14 + " --> getAllGame() --> 加载失败了 it = " + r102, true);
            gameRecommendViewModel3.f52939a.n((Object) null);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((GameRecommendViewModel$getAllGame$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
