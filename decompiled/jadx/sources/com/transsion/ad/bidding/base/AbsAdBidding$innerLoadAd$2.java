package com.transsion.ad.bidding.base;

import android.os.SystemClock;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanSourceManager;
import com.transsion.ad.scene.c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import oi.b;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Ljava/lang/Object;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.bidding.base.AbsAdBidding$innerLoadAd$2", f = "AbsAdBidding.kt", l = {818, 879}, m = "invokeSuspend")
/* compiled from: source */
final class AbsAdBidding$innerLoadAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Object>, Object> {
    final /* synthetic */ int $fetchCount;
    final /* synthetic */ boolean $onlyHi;
    long J$0;
    int label;
    final /* synthetic */ AbsAdBidding this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AbsAdBidding$innerLoadAd$2(AbsAdBidding absAdBidding, boolean z10, int i11, Continuation<? super AbsAdBidding$innerLoadAd$2> continuation) {
        super(2, continuation);
        this.this$0 = absAdBidding;
        this.$onlyHi = z10;
        this.$fetchCount = i11;
    }

    /* access modifiers changed from: private */
    public static final void d(AbsAdBidding absAdBidding) {
        t1 unused = k.d(absAdBidding.f51171u, (CoroutineContext) null, (CoroutineStart) null, new AbsAdBidding$innerLoadAd$2$2$1(absAdBidding, (Continuation<? super AbsAdBidding$innerLoadAd$2$2$1>) null), 3, (Object) null);
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsAdBidding$innerLoadAd$2(this.this$0, this.$onlyHi, this.$fetchCount, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        long j11;
        Integer num;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            long elapsedRealtime = SystemClock.elapsedRealtime();
            AbsAdBidding absAdBidding = this.this$0;
            this.J$0 = elapsedRealtime;
            this.label = 1;
            obj = absAdBidding.b0(this);
            if (obj == f11) {
                return f11;
            }
            j11 = elapsedRealtime;
        } else if (i11 == 1) {
            j11 = this.J$0;
            ResultKt.b(obj);
        } else if (i11 == 2) {
            ResultKt.b(obj);
            return Unit.f74408a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        List list = (List) obj;
        b.a.c(this.this$0, 3, "innerLoadAd() --> 获取计划耗时 = " + (SystemClock.elapsedRealtime() - j11) + " --> availablePlanList = " + list.size(), (String) null, false, 4, (Object) null);
        if (list.isEmpty()) {
            this.this$0.i(new TAdErrorCode(1101, "there are currently no plans available"));
            return Unit.f74408a;
        }
        boolean P = this.this$0.q0(list);
        AbsAdBidding absAdBidding2 = this.this$0;
        if (this.$onlyHi) {
            ArrayList arrayList = new ArrayList();
            for (Object next : list) {
                if (Intrinsics.c(((AdPlans) next).getAdSource(), AdPlanSourceManager.AdPlanEnum.AD_PLAN_AD_SOURCE_HI.getValue())) {
                    arrayList.add(next);
                }
            }
            list = CollectionsKt.U0(arrayList);
        }
        absAdBidding2.f51166p = TypeIntrinsics.c(list);
        AbsAdBidding absAdBidding3 = this.this$0;
        String sceneId = absAdBidding3.getSceneId();
        Map g02 = this.this$0.g0();
        List J = this.this$0.f51166p;
        if (J != null) {
            num = Boxing.d(J.size());
        } else {
            num = null;
        }
        b.a.c(absAdBidding3, 3, "innerLoadAd() --> 开始加载广告 --> sceneId = " + sceneId + " --> ctxMap = " + g02 + " --> 可用广告计划 availablePlanList?.size = " + num + " --> hasHiAdPlan = " + P, (String) null, false, 4, (Object) null);
        this.this$0.f51161k = this.$fetchCount;
        this.this$0.f51165o.set(false);
        if (P) {
            String sceneId2 = this.this$0.getSceneId();
            if (!c.b(c.f51561a, sceneId2, false, 2, (Object) null)) {
                this.this$0.x0(sceneId2);
            }
        } else if (this.$onlyHi) {
            this.this$0.i(new TAdErrorCode(1101, "onlyHi == true ，但是没有Hi广告计划，不展示广告"));
            return Unit.f74408a;
        }
        if (P) {
            return Boxing.a(this.this$0.f51164n.postDelayed(new k(this.this$0), this.this$0.e0()));
        }
        AbsAdBidding absAdBidding4 = this.this$0;
        this.label = 2;
        if (absAdBidding4.Y("仅有包断，直接开始竞价", this) == f11) {
            return f11;
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<Object> continuation) {
        return ((AbsAdBidding$innerLoadAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
