/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.nativead;

import com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.strategy.d;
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

final class BiddingHiSavanaNativeProvider$preLoadAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingHiSavanaNativeProvider this$0;

    BiddingHiSavanaNativeProvider$preLoadAd$2(String string2, BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, Map map2, Continuation continuation) {
        this.$sceneId = string2;
        this.this$0 = biddingHiSavanaNativeProvider;
        this.$ctxMap = map2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider = this.this$0;
        Map map2 = this.$ctxMap;
        object = new BiddingHiSavanaNativeProvider$preLoadAd$2(string2, biddingHiSavanaNativeProvider, map2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingHiSavanaNativeProvider$preLoadAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingHiSavanaNativeProvider$preLoadAd$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        String string2;
        Object object2;
        Iterator iterator;
        int n8;
        int n9;
        Object object3;
        boolean bl2;
        Object object4;
        String string3;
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
            string3 = this.$sceneId;
            object4 = d.a.a(null);
            bl2 = false;
            object3 = new AdPlanSourceManager$AdPlanEnum[]{};
            this.label = n11;
            n9 = 0;
            n8 = 4;
            iterator = null;
            object2 = this;
            object = AdPlansStorageManager.i((AdPlansStorageManager)object5, string3, (Map)object4, null, (AdPlanSourceManager$AdPlanEnum[])object3, this, n8, null);
            if (object == object6) {
                return object6;
            }
        }
        object = (List)object;
        object5 = a.a;
        string3 = BiddingHiSavanaNativeProvider.c(this.this$0);
        object6 = BiddingHiSavanaNativeProvider.c(this.this$0);
        Object object7 = this.$sceneId;
        object4 = this.$ctxMap;
        n9 = object.size();
        iterator = object;
        iterator = (Iterable)object;
        int n12 = CollectionsKt.v((Iterable)((Object)iterator), 10);
        object3 = new ArrayList(n12);
        object2 = iterator.iterator();
        while ((n8 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
            string2 = ((AdPlans)object2.next()).getName();
            object3.add(string2);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object6);
        ((StringBuilder)object2).append(" --> sceneId = ");
        ((StringBuilder)object2).append((String)object7);
        ((StringBuilder)object2).append(" preload --> ctxMap: ");
        ((StringBuilder)object2).append(object4);
        ((StringBuilder)object2).append(", \u53ef\u7528\u5e7f\u544a\u8ba1\u5212\uff1a");
        ((StringBuilder)object2).append(n9);
        object6 = " --> ";
        ((StringBuilder)object2).append((String)object6);
        ((StringBuilder)object2).append(object3);
        object4 = ((StringBuilder)object2).toString();
        n12 = 4;
        n8 = 0;
        string2 = null;
        n9 = 0;
        object3 = null;
        a.o((a)object5, string3, (String)object4, 0, false, n12, null);
        bl2 = object.isEmpty();
        if (bl2) {
            return Unit.a;
        }
        bl2 = iterator instanceof Collection;
        if (bl2) {
            object = iterator;
            object = (Collection)((Object)iterator);
            bl2 = object.isEmpty();
            if (bl2) {
                return Unit.a;
            }
        }
        object = ((Iterable)((Object)iterator)).iterator();
        do {
            if (!(bl = object.hasNext())) return Unit.a;
        } while (!(bl = ((AdPlanSourceManager)(object7 = AdPlanSourceManager.a)).e((AdPlans)(object6 = (AdPlans)object.next()))));
        object5 = a.a;
        object = BiddingHiSavanaNativeProvider.c(this.this$0);
        object6 = BiddingHiSavanaNativeProvider.e(this.this$0);
        object7 = new StringBuilder();
        ((StringBuilder)object7).append((String)object);
        ((StringBuilder)object7).append(" --> preLoadAd() --> ");
        ((StringBuilder)object7).append((String)object6);
        object4 = ((StringBuilder)object7).toString();
        a.o((a)object5, "ad_n", (String)object4, 0, false, 4, null);
        BiddingHiSavanaNativeProvider.r(this.this$0, null, n11, null);
        return Unit.a;
    }
}

