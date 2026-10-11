package com.transsion.ad.bidding.nativead;

import com.transsion.ad.monopoly.manager.AdPlansStorageManager;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.strategy.d;
import java.util.ArrayList;
import java.util.Collection;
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
import oi.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.bidding.nativead.BiddingHiSavanaNativeProvider$preLoadAd$2", f = "BiddingHiSavanaNativeProvider.kt", l = {247}, m = "invokeSuspend")
/* compiled from: source */
final class BiddingHiSavanaNativeProvider$preLoadAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, Object> $ctxMap;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingHiSavanaNativeProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingHiSavanaNativeProvider$preLoadAd$2(String str, BiddingHiSavanaNativeProvider biddingHiSavanaNativeProvider, Map<String, ? extends Object> map, Continuation<? super BiddingHiSavanaNativeProvider$preLoadAd$2> continuation) {
        super(2, continuation);
        this.$sceneId = str;
        this.this$0 = biddingHiSavanaNativeProvider;
        this.$ctxMap = map;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BiddingHiSavanaNativeProvider$preLoadAd$2(this.$sceneId, this.this$0, this.$ctxMap, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            this.label = 1;
            obj = AdPlansStorageManager.i(AdPlansStorageManager.f51511a, this.$sceneId, d.f51589a.a((String) null), (String) null, new AdPlanSourceManager.AdPlanEnum[0], this, 4, (Object) null);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        a aVar = a.f62864a;
        String c11 = this.this$0.getClassTag();
        String c12 = this.this$0.getClassTag();
        String str = this.$sceneId;
        Map<String, Object> map = this.$ctxMap;
        int size = list.size();
        Iterable<AdPlans> iterable = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (AdPlans name : iterable) {
            arrayList.add(name.getName());
        }
        a.o(aVar, c11, c12 + " --> sceneId = " + str + " preload --> ctxMap: " + map + ", 可用广告计划：" + size + " --> " + arrayList, 0, false, 4, (Object) null);
        if (list.isEmpty()) {
            return Unit.f74408a;
        }
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (AdPlans e11 : iterable) {
                if (AdPlanSourceManager.f51524a.e(e11)) {
                    a aVar2 = a.f62864a;
                    String c13 = this.this$0.getClassTag();
                    String e12 = this.this$0.n();
                    a.o(aVar2, "ad_n", c13 + " --> preLoadAd() --> " + e12, 0, false, 4, (Object) null);
                    BiddingHiSavanaNativeProvider.r(this.this$0, (String) null, 1, (Object) null);
                    return Unit.f74408a;
                }
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BiddingHiSavanaNativeProvider$preLoadAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
