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
@DebugMetadata(c = "com.transsion.ad.bidding.nativead.BiddingHiSspNativeProvider$preLoadAd$2", f = "BiddingHiSspNativeProvider.kt", l = {261}, m = "invokeSuspend")
/* compiled from: source */
final class BiddingHiSspNativeProvider$preLoadAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, Object> $ctxMap;
    final /* synthetic */ int $reqCount;
    final /* synthetic */ String $sceneId;
    int label;
    final /* synthetic */ BiddingHiSspNativeProvider this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BiddingHiSspNativeProvider$preLoadAd$2(String str, BiddingHiSspNativeProvider biddingHiSspNativeProvider, Map<String, ? extends Object> map, int i11, Continuation<? super BiddingHiSspNativeProvider$preLoadAd$2> continuation) {
        super(2, continuation);
        this.$sceneId = str;
        this.this$0 = biddingHiSspNativeProvider;
        this.$ctxMap = map;
        this.$reqCount = i11;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BiddingHiSspNativeProvider$preLoadAd$2(this.$sceneId, this.this$0, this.$ctxMap, this.$reqCount, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            AdPlansStorageManager adPlansStorageManager = AdPlansStorageManager.f51511a;
            String str = this.$sceneId;
            this.label = 1;
            obj = AdPlansStorageManager.i(adPlansStorageManager, str, d.f51589a.a((String) null), (String) null, new AdPlanSourceManager.AdPlanEnum[0], this, 4, (Object) null);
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
        String d11 = this.this$0.j();
        String d12 = this.this$0.j();
        String str2 = this.$sceneId;
        Map<String, Object> map = this.$ctxMap;
        int size = list.size();
        Iterable<AdPlans> iterable = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.v(iterable, 10));
        for (AdPlans name : iterable) {
            arrayList.add(name.getName());
        }
        a.o(aVar, d11, d12 + " --> sceneId = " + str2 + " preload --> ctxMap: " + map + ", 可用广告计划：" + size + " --> " + arrayList, 0, false, 4, (Object) null);
        if (list.isEmpty()) {
            return Unit.f74408a;
        }
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            for (AdPlans e11 : iterable) {
                if (AdPlanSourceManager.f51524a.e(e11)) {
                    if (this.$reqCount > this.this$0.f51356g) {
                        this.this$0.f51356g = this.$reqCount;
                    }
                    a aVar2 = a.f62864a;
                    String d13 = this.this$0.j();
                    int i12 = this.$reqCount;
                    String f12 = this.this$0.l();
                    a.o(aVar2, "ad_n", d13 + " --> preLoadAd(" + i12 + ") --> " + f12, 0, false, 4, (Object) null);
                    this.this$0.n();
                    return Unit.f74408a;
                }
            }
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((BiddingHiSspNativeProvider$preLoadAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
