package com.transsion.ad.bidding.interstitial;

import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider;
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
@DebugMetadata(c = "com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion$preLoadAd$1", f = "BiddingInterstitialManager.kt", l = {27, 30}, m = "invokeSuspend")
/* compiled from: source */
final class BiddingInterstitialManager$Companion$preLoadAd$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, Object> $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingInterstitialManager$Companion$preLoadAd$1(String str, Map<String, ? extends Object> map, Continuation<? super BiddingInterstitialManager$Companion$preLoadAd$1> continuation) {
        super(2, continuation);
        this.$sceneId = str;
        this.$ctxMap = map;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BiddingInterstitialManager$Companion$preLoadAd$1(this.$sceneId, this.$ctxMap, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            l b11 = l.f51338j.b(this.$sceneId);
            if (b11 != null) {
                String str = this.$sceneId;
                Map<String, Object> map = this.$ctxMap;
                this.label = 1;
                if (b11.m(str, map, this) == f11) {
                    return f11;
                }
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BiddingH5InterstitialProvider.Companion companion = BiddingH5InterstitialProvider.f51322a;
        String str2 = this.$sceneId;
        this.label = 2;
        if (companion.a(str2, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BiddingInterstitialManager$Companion$preLoadAd$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
