package com.transsion.ad.bidding.nativead;

import com.transsion.ad.scene.a;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.bidding.nativead.BiddingSspNativeManager$Companion$preload$1", f = "BiddingSspNativeManager.kt", l = {38}, m = "invokeSuspend")
/* compiled from: source */
final class BiddingSspNativeManager$Companion$preload$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, Object> $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingSspNativeManager$Companion$preload$1(String str, Map<String, ? extends Object> map, Continuation<? super BiddingSspNativeManager$Companion$preload$1> continuation) {
        super(2, continuation);
        this.$sceneId = str;
        this.$ctxMap = map;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BiddingSspNativeManager$Companion$preload$1(this.$sceneId, this.$ctxMap, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            int g11 = a.f51559a.g(this.$sceneId);
            BiddingHiSspNativeProvider b11 = BiddingHiSspNativeProvider.f51349h.b(this.$sceneId);
            if (b11 != null) {
                String str = this.$sceneId;
                Map<String, Object> map = this.$ctxMap;
                this.label = 1;
                if (b11.q(str, g11, map, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BiddingSspNativeManager$Companion$preload$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
