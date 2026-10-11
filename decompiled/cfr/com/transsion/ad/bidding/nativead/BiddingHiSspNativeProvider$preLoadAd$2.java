/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.strategy.d;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.a;

final class BiddingHiSspNativeProvider$preLoadAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ int $reqCount;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingHiSspNativeProvider this$0;

    BiddingHiSspNativeProvider$preLoadAd$2(String string2, BiddingHiSspNativeProvider biddingHiSspNativeProvider, Map map2, int n8, Continuation continuation) {
        this.$sceneId = string2;
        this.this$0 = biddingHiSspNativeProvider;
        this.$ctxMap = map2;
        this.$reqCount = n8;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        BiddingHiSspNativeProvider biddingHiSspNativeProvider = this.this$0;
        Map map2 = this.$ctxMap;
        int n8 = this.$reqCount;
        object = new BiddingHiSspNativeProvider$preLoadAd$2(string2, biddingHiSspNativeProvider, map2, n8, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingHiSspNativeProvider$preLoadAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingHiSspNativeProvider$preLoadAd$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        int n8;
        boolean bl;
        Serializable serializable;
        Object object2;
        Object object3;
        int n9;
        Map map2;
        Object object4;
        Object object5;
        Object object6 = IntrinsicsKt.f();
        int n10 = this.label;
        int n11 = 1;
        if (n10 != 0) {
            if (n10 != n11) {
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
        } else {
            ResultKt.b(object);
            object5 = AdPlansStorageManager.a;
            object = this.$sceneId;
            object4 = d.a.a(null);
            AdPlanSourceManager$AdPlanEnum[] adPlanSourceManager$AdPlanEnumArray = new AdPlanSourceManager$AdPlanEnum[]{};
            this.label = n11;
            map2 = null;
            int n12 = 4;
            n9 = 0;
            object3 = null;
            object2 = object;
            serializable = this;
            object = AdPlansStorageManager.i((AdPlansStorageManager)object5, (String)object, (Map)object4, null, adPlanSourceManager$AdPlanEnumArray, this, n12, null);
            if (object == object6) {
                return object6;
            }
        }
        object = (List)object;
        object6 = a.a;
        object5 = BiddingHiSspNativeProvider.d(this.this$0);
        object2 = BiddingHiSspNativeProvider.d(this.this$0);
        object4 = this.$sceneId;
        map2 = this.$ctxMap;
        int n13 = object.size();
        Iterator iterator = object;
        iterator = (Iterable)object;
        n9 = CollectionsKt.v((Iterable)((Object)iterator), 10);
        serializable = new ArrayList(n9);
        object3 = iterator.iterator();
        while (bl = object3.hasNext()) {
            String string2 = ((AdPlans)object3.next()).getName();
            serializable.add(string2);
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> sceneId = ");
        ((StringBuilder)object3).append((String)object4);
        ((StringBuilder)object3).append(" preload --> ctxMap: ");
        ((StringBuilder)object3).append(map2);
        ((StringBuilder)object3).append(", \u53ef\u7528\u5e7f\u544a\u8ba1\u5212\uff1a");
        ((StringBuilder)object3).append(n13);
        ((StringBuilder)object3).append(" --> ");
        ((StringBuilder)object3).append(serializable);
        object2 = ((StringBuilder)object3).toString();
        n13 = 4;
        serializable = null;
        object4 = null;
        map2 = null;
        a.o((a)object6, (String)object5, (String)object2, 0, false, n13, null);
        int n14 = object.isEmpty();
        if (n14 != 0) {
            return Unit.a;
        }
        n14 = iterator instanceof Collection;
        if (n14 != 0) {
            object = iterator;
            object = (Collection)((Object)iterator);
            n14 = object.isEmpty();
            if (n14 != 0) {
                return Unit.a;
            }
        }
        object = ((Iterable)((Object)iterator)).iterator();
        do {
            if ((n8 = object.hasNext()) == 0) return Unit.a;
        } while ((n8 = ((AdPlanSourceManager)(object5 = AdPlanSourceManager.a)).e((AdPlans)(object6 = (AdPlans)object.next()))) == 0);
        n14 = this.$reqCount;
        object6 = this.this$0;
        n8 = BiddingHiSspNativeProvider.c((BiddingHiSspNativeProvider)object6);
        if (n14 > n8) {
            object = this.this$0;
            n8 = this.$reqCount;
            BiddingHiSspNativeProvider.g((BiddingHiSspNativeProvider)object, n8);
        }
        object5 = a.a;
        object = BiddingHiSspNativeProvider.d(this.this$0);
        n8 = this.$reqCount;
        object2 = BiddingHiSspNativeProvider.f(this.this$0);
        object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object);
        ((StringBuilder)object4).append(" --> preLoadAd(");
        ((StringBuilder)object4).append(n8);
        ((StringBuilder)object4).append(") --> ");
        ((StringBuilder)object4).append((String)object2);
        object4 = ((StringBuilder)object4).toString();
        a.o((a)object5, "ad_n", (String)object4, 0, false, 4, null);
        this.this$0.n();
        return Unit.a;
    }
}

