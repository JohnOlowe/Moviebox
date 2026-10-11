/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.interstitial;

import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider;
import com.transsion.ad.bidding.interstitial.BiddingH5InterstitialProvider$Companion;
import com.transsion.ad.bidding.interstitial.l;
import com.transsion.ad.bidding.interstitial.l$a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingInterstitialManager$Companion$preLoadAd$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;

    BiddingInterstitialManager$Companion$preLoadAd$1(String string2, Map map2, Continuation continuation) {
        this.$sceneId = string2;
        this.$ctxMap = map2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        Map map2 = this.$ctxMap;
        object = new BiddingInterstitialManager$Companion$preLoadAd$1(string2, map2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingInterstitialManager$Companion$preLoadAd$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingInterstitialManager$Companion$preLoadAd$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block6: {
            String string2;
            int n8;
            Object object2;
            block7: {
                int n9;
                block3: {
                    block4: {
                        block5: {
                            object2 = IntrinsicsKt.f();
                            int n10 = this.label;
                            n8 = 2;
                            n9 = 1;
                            if (n10 == 0) break block3;
                            if (n10 == n9) break block4;
                            if (n10 != n8) break block5;
                            ResultKt.b(object);
                            break block6;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block7;
                }
                ResultKt.b(object);
                object = l.j;
                string2 = this.$sceneId;
                object = ((l$a)object).b(string2);
                if (object != null) {
                    string2 = this.$sceneId;
                    Map map2 = this.$ctxMap;
                    this.label = n9;
                    if ((object = ((AbsBiddingInterceptHiSavanaAdManager)object).m(string2, map2, this)) == object2) {
                        return object2;
                    }
                }
            }
            object = BiddingH5InterstitialProvider.a;
            string2 = this.$sceneId;
            this.label = n8;
            object = ((BiddingH5InterstitialProvider$Companion)object).a(string2, this);
            if (object == object2) {
                return object2;
            }
        }
        return Unit.a;
    }
}

