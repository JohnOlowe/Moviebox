/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import ce.b;
import com.transsion.ad.bidding.icon.BiddingHisavanaIconProvider;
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

final class BiddingHisavanaIconProvider$preloadAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingHisavanaIconProvider this$0;

    BiddingHisavanaIconProvider$preloadAd$2(String string2, BiddingHisavanaIconProvider biddingHisavanaIconProvider, Map map2, Continuation continuation) {
        this.$sceneId = string2;
        this.this$0 = biddingHisavanaIconProvider;
        this.$ctxMap = map2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        BiddingHisavanaIconProvider biddingHisavanaIconProvider = this.this$0;
        Map map2 = this.$ctxMap;
        object = new BiddingHisavanaIconProvider$preloadAd$2(string2, biddingHisavanaIconProvider, map2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingHisavanaIconProvider$preloadAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingHisavanaIconProvider$preloadAd$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        boolean bl;
        Object object2;
        Object object3;
        String string2;
        boolean bl2;
        int n8;
        int n9;
        AdPlanSourceManager$AdPlanEnum[] adPlanSourceManager$AdPlanEnumArray;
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
            adPlanSourceManager$AdPlanEnumArray = new AdPlanSourceManager$AdPlanEnum[]{};
            this.label = n11;
            n9 = 0;
            n8 = 4;
            bl2 = false;
            string2 = null;
            object3 = object;
            object2 = this;
            object = AdPlansStorageManager.i((AdPlansStorageManager)object5, (String)object, (Map)object4, null, adPlanSourceManager$AdPlanEnumArray, this, n8, null);
            if (object == object6) {
                return object6;
            }
        }
        object = (List)object;
        object6 = a.a;
        object5 = this.this$0.getClassTag();
        object3 = this.$sceneId;
        object4 = this.$ctxMap;
        n9 = object.size();
        Iterator iterator = object;
        iterator = (Iterable)object;
        int n12 = CollectionsKt.v((Iterable)((Object)iterator), 10);
        adPlanSourceManager$AdPlanEnumArray = new ArrayList(n12);
        object2 = iterator.iterator();
        while (bl2 = object2.hasNext()) {
            string2 = ((AdPlans)object2.next()).getName();
            adPlanSourceManager$AdPlanEnumArray.add(string2);
        }
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object5);
        ((StringBuilder)object2).append(" --> sceneId = ");
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(" preload --> ctxMap: ");
        ((StringBuilder)object2).append(object4);
        ((StringBuilder)object2).append(", \u53ef\u7528\u5e7f\u544a\u8ba1\u5212\uff1a");
        ((StringBuilder)object2).append(n9);
        ((StringBuilder)object2).append(" --> ");
        ((StringBuilder)object2).append(adPlanSourceManager$AdPlanEnumArray);
        object3 = ((StringBuilder)object2).toString();
        int n13 = 4;
        n12 = 0;
        object2 = null;
        object5 = "ad_ic";
        object4 = null;
        n9 = 0;
        a.o((a)object6, (String)object5, (String)object3, 0, false, n13, null);
        boolean bl3 = object.isEmpty();
        if (bl3) {
            return Unit.a;
        }
        bl3 = iterator instanceof Collection;
        if (bl3) {
            object = iterator;
            object = (Collection)((Object)iterator);
            bl3 = object.isEmpty();
            if (bl3) {
                return Unit.a;
            }
        }
        object = ((Iterable)((Object)iterator)).iterator();
        do {
            if (!(bl = object.hasNext())) return Unit.a;
        } while (!(bl = ((AdPlanSourceManager)(object5 = AdPlanSourceManager.a)).e((AdPlans)(object6 = (AdPlans)object.next()))));
        object5 = a.a;
        object = this.this$0.getClassTag();
        object6 = BiddingHisavanaIconProvider.d(this.this$0);
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(" --> preLoadAd() --> ");
        ((StringBuilder)object3).append((String)object6);
        object4 = ((StringBuilder)object3).toString();
        n12 = 4;
        n8 = 0;
        iterator = null;
        object3 = "ad_ic";
        n9 = 0;
        n13 = 0;
        adPlanSourceManager$AdPlanEnumArray = null;
        a.o((a)object5, (String)object3, (String)object4, 0, false, n12, null);
        object = BiddingHisavanaIconProvider.b(this.this$0);
        if (object == null) return Unit.a;
        ((b)object).preload();
        return Unit.a;
    }
}

