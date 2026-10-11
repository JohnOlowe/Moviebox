package com.transsion.ad.bidding.icon;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.strategy.d;
import di.a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.bidding.icon.BiddingIconAdManager$loadIconAd$2", f = "BiddingIconAdManager.kt", l = {368, 386}, m = "invokeSuspend")
/* compiled from: source */
final class BiddingIconAdManager$loadIconAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, Object> $ctxMap;
    final /* synthetic */ boolean $isFilteringInstalled;
    final /* synthetic */ a $listener;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingIconAdManager this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingIconAdManager$loadIconAd$2(String str, Map<String, ? extends Object> map, BiddingIconAdManager biddingIconAdManager, a aVar, boolean z10, Continuation<? super BiddingIconAdManager$loadIconAd$2> continuation) {
        super(2, continuation);
        this.$sceneId = str;
        this.$ctxMap = map;
        this.this$0 = biddingIconAdManager;
        this.$listener = aVar;
        this.$isFilteringInstalled = z10;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BiddingIconAdManager$loadIconAd$2(this.$sceneId, this.$ctxMap, this.this$0, this.$listener, this.$isFilteringInstalled, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            AdPlansStorageManager adPlansStorageManager = AdPlansStorageManager.f51511a;
            String str = this.$sceneId;
            Map<String, Object> map = this.$ctxMap;
            if (map == null) {
                map = d.f51589a.a((String) null);
            }
            this.label = 1;
            obj = AdPlansStorageManager.i(adPlansStorageManager, str, map, (String) null, new AdPlanSourceManager.AdPlanEnum[0], this, 4, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        oi.a aVar = oi.a.f62864a;
        String B = this.this$0.getClassTag();
        String sceneId = this.this$0.getSceneId();
        Map<String, Object> map2 = this.$ctxMap;
        int size = list.size();
        Iterable<AdPlans> iterable = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (AdPlans name : iterable) {
            arrayList.add(name.getName());
        }
        oi.a.i(aVar, B + " --> sceneId = " + sceneId + " --> ctxMap: " + map2 + ", 可用广告计划：" + size + " --> " + arrayList, 0, false, 2, (Object) null);
        if (list.isEmpty()) {
            BiddingIconAdManager biddingIconAdManager = this.this$0;
            a aVar2 = this.$listener;
            String B2 = biddingIconAdManager.getClassTag();
            String str2 = this.$sceneId;
            biddingIconAdManager.U(aVar2, B2 + " --> sceneId = " + str2 + " --> there are currently no plans available");
            return Unit.f74408a;
        }
        BiddingIconAdManager biddingIconAdManager2 = this.this$0;
        String str3 = this.$sceneId;
        boolean z10 = this.$isFilteringInstalled;
        this.label = 2;
        if (biddingIconAdManager2.P(str3, z10, list, this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BiddingIconAdManager$loadIconAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
