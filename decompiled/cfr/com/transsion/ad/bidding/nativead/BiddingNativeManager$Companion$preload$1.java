/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$a;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class BiddingNativeManager$Companion$preload$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;

    BiddingNativeManager$Companion$preload$1(String string2, Map map2, Continuation continuation) {
        this.$sceneId = string2;
        this.$ctxMap = map2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        Map map2 = this.$ctxMap;
        object = new BiddingNativeManager$Companion$preload$1(string2, map2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingNativeManager$Companion$preload$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingNativeManager$Companion$preload$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = BiddingHiSavanaNativeProvider.j;
            String string2 = this.$sceneId;
            object = ((BiddingHiSavanaNativeProvider$a)object).b(string2);
            if (object == null) return Unit.a;
            string2 = this.$sceneId;
            Map map2 = this.$ctxMap;
            this.label = n9;
            if ((object = ((BiddingHiSavanaNativeProvider)object).u(string2, map2, this)) != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

