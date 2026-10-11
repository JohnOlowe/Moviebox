package com.transsion.member.premium;

import com.transsion.member.promotion.PromotionManager;
import com.transsion.memberapi.MemberPriceData;
import com.transsion.memberapi.SkuPromotionDto;
import com.transsion.memberapi.SkuPromotionItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.n0;
import lg.a;

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.premium.PremiumContentController$loadInitialData$1", f = "PremiumContentController.kt", l = {201}, m = "invokeSuspend")
/* compiled from: source */
final class PremiumContentController$loadInitialData$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PremiumContentController this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PremiumContentController$loadInitialData$1(PremiumContentController premiumContentController, Continuation<? super PremiumContentController$loadInitialData$1> continuation) {
        super(2, continuation);
        this.this$0 = premiumContentController;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PremiumContentController$loadInitialData$1 premiumContentController$loadInitialData$1 = new PremiumContentController$loadInitialData$1(this.this$0, continuation);
        premiumContentController$loadInitialData$1.L$0 = obj;
        return premiumContentController$loadInitialData$1;
    }

    public final Object invokeSuspend(Object obj) {
        List<SkuPromotionItem> list;
        PremiumContentController premiumContentController;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            PremiumContentController premiumContentController2 = this.this$0;
            Result.Companion companion = Result.Companion;
            PromotionManager o11 = premiumContentController2.w();
            this.L$0 = premiumContentController2;
            this.label = 1;
            Object o12 = o11.o(this);
            if (o12 == f11) {
                return f11;
            }
            premiumContentController = premiumContentController2;
            obj = o12;
        } else if (i11 == 1) {
            premiumContentController = (PremiumContentController) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        premiumContentController.f55522h = (SkuPromotionDto) obj;
        Result.m1constructorimpl(Unit.f74408a);
        this.this$0.f55523i = true;
        a.C0299a aVar = a.f27369a;
        MemberPriceData m11 = this.this$0.f55521g;
        a.C0299a.f(aVar, "liyang", "promotion返回！pendingGoodsData ->" + m11, false, 4, (Object) null);
        MemberPriceData m12 = this.this$0.f55521g;
        if (m12 != null) {
            PremiumContentController premiumContentController3 = this.this$0;
            SkuPromotionDto n11 = premiumContentController3.f55522h;
            if (n11 != null) {
                list = n11.getItems();
            } else {
                list = null;
            }
            premiumContentController3.s(m12, list);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((PremiumContentController$loadInitialData$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
