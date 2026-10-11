/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import com.transsion.ad.bidding.icon.BiddingIconAdManager;
import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager$AdPlanEnum;
import com.transsion.ad.strategy.d;
import java.io.Serializable;
import java.util.ArrayList;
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

final class BiddingIconAdManager$loadIconAd$2
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Map $ctxMap;
    final /* synthetic */ boolean $isFilteringInstalled;
    final /* synthetic */ di.a $listener;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingIconAdManager this$0;

    BiddingIconAdManager$loadIconAd$2(String string2, Map map2, BiddingIconAdManager biddingIconAdManager, di.a a9, boolean bl, Continuation continuation) {
        this.$sceneId = string2;
        this.$ctxMap = map2;
        this.this$0 = biddingIconAdManager;
        this.$listener = a9;
        this.$isFilteringInstalled = bl;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        String string2 = this.$sceneId;
        Map map2 = this.$ctxMap;
        BiddingIconAdManager biddingIconAdManager = this.this$0;
        di.a a9 = this.$listener;
        boolean bl = this.$isFilteringInstalled;
        object = new BiddingIconAdManager$loadIconAd$2(string2, map2, biddingIconAdManager, a9, bl, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (BiddingIconAdManager$loadIconAd$2)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((BiddingIconAdManager$loadIconAd$2)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        block8: {
            Serializable serializable;
            Object object2;
            int n8;
            int n9;
            Object object3;
            Map map2;
            Object object4;
            CharSequence charSequence;
            int n10;
            int n11;
            Object object5;
            block9: {
                int n12;
                block5: {
                    block6: {
                        block7: {
                            object5 = IntrinsicsKt.f();
                            n12 = this.label;
                            n11 = 2;
                            n10 = 1;
                            if (n12 == 0) break block5;
                            if (n12 == n10) break block6;
                            if (n12 != n11) break block7;
                            ResultKt.b(object);
                            break block8;
                        }
                        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        throw object;
                    }
                    ResultKt.b(object);
                    break block9;
                }
                ResultKt.b(object);
                object = AdPlansStorageManager.a;
                charSequence = this.$sceneId;
                object4 = this.$ctxMap;
                if (object4 == null) {
                    object4 = d.a;
                    map2 = null;
                    object4 = ((d)object4).a(null);
                }
                map2 = object4;
                n12 = 0;
                object4 = null;
                object3 = new AdPlanSourceManager$AdPlanEnum[]{};
                this.label = n10;
                n9 = 0;
                n8 = 4;
                object2 = object;
                serializable = this;
                if ((object = AdPlansStorageManager.i((AdPlansStorageManager)object, (String)charSequence, map2, null, (AdPlanSourceManager$AdPlanEnum[])object3, this, n8, null)) == object5) {
                    return object5;
                }
            }
            object = (List)object;
            object2 = a.a;
            object4 = BiddingIconAdManager.B(this.this$0);
            charSequence = this.this$0.getSceneId();
            map2 = this.$ctxMap;
            n9 = object.size();
            object3 = object;
            object3 = (Iterable)object;
            n8 = CollectionsKt.v((Iterable)object3, 10);
            serializable = new ArrayList(n8);
            object3 = object3.iterator();
            while ((n8 = (int)(object3.hasNext() ? 1 : 0)) != 0) {
                String string2 = ((AdPlans)object3.next()).getName();
                serializable.add(string2);
            }
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object4);
            object4 = " --> sceneId = ";
            ((StringBuilder)object3).append((String)object4);
            ((StringBuilder)object3).append((String)charSequence);
            ((StringBuilder)object3).append(" --> ctxMap: ");
            ((StringBuilder)object3).append(map2);
            ((StringBuilder)object3).append(", \u53ef\u7528\u5e7f\u544a\u8ba1\u5212\uff1a");
            ((StringBuilder)object3).append(n9);
            ((StringBuilder)object3).append(" --> ");
            ((StringBuilder)object3).append(serializable);
            charSequence = ((StringBuilder)object3).toString();
            int n13 = 2;
            serializable = null;
            map2 = null;
            n9 = 0;
            a.i((a)object2, (String)charSequence, 0, false, n13, null);
            n10 = object.isEmpty() ? 1 : 0;
            if (n10 != 0) {
                object = this.this$0;
                object5 = this.$listener;
                String string3 = BiddingIconAdManager.B((BiddingIconAdManager)object);
                object2 = this.$sceneId;
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append(string3);
                ((StringBuilder)charSequence).append((String)object4);
                ((StringBuilder)charSequence).append((String)object2);
                ((StringBuilder)charSequence).append(" --> there are currently no plans available");
                object4 = ((StringBuilder)charSequence).toString();
                BiddingIconAdManager.D((BiddingIconAdManager)object, (di.a)object5, (String)object4);
                return Unit.a;
            }
            object4 = this.this$0;
            object2 = this.$sceneId;
            boolean bl = this.$isFilteringInstalled;
            this.label = n11;
            if ((object = BiddingIconAdManager.C((BiddingIconAdManager)object4, (String)object2, bl, (List)object, this)) == object5) {
                return object5;
            }
        }
        return Unit.a;
    }
}

