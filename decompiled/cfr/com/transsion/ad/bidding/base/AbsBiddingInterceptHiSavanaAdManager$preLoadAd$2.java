/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import com.transsion.ad.bidding.base.AbsBiddingInterceptHiSavanaAdManager;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.strategy.d;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import oi.b;
import oi.b$a;

final class AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ AbsBiddingInterceptHiSavanaAdManager this$0;

    AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2(String string2, Map map2, AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager, Continuation continuation) {
        this.$sceneId = string2;
        this.$ctxMap = map2;
        this.this$0 = absBiddingInterceptHiSavanaAdManager;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        Map map2 = this.$ctxMap;
        AbsBiddingInterceptHiSavanaAdManager absBiddingInterceptHiSavanaAdManager = this.this$0;
        object = new AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2(string2, map2, absBiddingInterceptHiSavanaAdManager, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((AbsBiddingInterceptHiSavanaAdManager$preLoadAd$2)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2;
        int n8;
        Object object3;
        String string2;
        int n9;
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
            object4 = this.$ctxMap;
            if (object4 == null) {
                object4 = d.a;
                n9 = 0;
                string2 = null;
                object4 = ((d)object4).a(null);
            }
            object3 = new AdPlanSourceManager$AdPlanEnum[]{};
            this.label = n11;
            n9 = 0;
            string2 = null;
            n8 = 4;
            object2 = object;
            if ((object = AdPlansStorageManager.i((AdPlansStorageManager)object5, (String)object, (Map)object4, null, (AdPlanSourceManager$AdPlanEnum[])object3, this, n8, null)) == object6) {
                return object6;
            }
        }
        object = (List)object;
        object6 = this.this$0;
        object5 = ((AbsBiddingInterceptHiSavanaAdManager)object6).getClassTag();
        object2 = this.$sceneId;
        object4 = this.$ctxMap;
        n9 = object.size();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object5);
        ((StringBuilder)object3).append(" --> sceneId = ");
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" preload --> ctxMap: ");
        ((StringBuilder)object3).append(object4);
        ((StringBuilder)object3).append(", \u53ef\u7528\u5e7f\u544a\u8ba1\u5212\uff1a");
        ((StringBuilder)object3).append(n9);
        object2 = ((StringBuilder)object3).toString();
        int n12 = 5;
        n10 = 0;
        object5 = null;
        int n13 = 0;
        object4 = null;
        n9 = 0;
        string2 = null;
        b$a.c((b)object6, 0, (String)object2, null, false, n12, null);
        boolean bl = object.isEmpty();
        if (bl) {
            return Unit.a;
        }
        object6 = this.this$0;
        boolean bl2 = AbsBiddingInterceptHiSavanaAdManager.a((AbsBiddingInterceptHiSavanaAdManager)object6, (List)object);
        if (bl2) {
            object = this.this$0.i();
            object6 = new StringBuilder();
            object5 = "preLoadAd() --> hiId = ";
            ((StringBuilder)object6).append((String)object5);
            ((StringBuilder)object6).append((String)object);
            string2 = ((StringBuilder)object6).toString();
            object2 = this.this$0;
            n8 = 4;
            n13 = 3;
            n12 = 0;
            object3 = null;
            b$a.c((b)object2, n13, string2, null, false, n8, null);
            object = this.this$0.e();
            if (object != null) {
                ((ce.b)object).preload();
            }
        }
        return Unit.a;
    }
}

