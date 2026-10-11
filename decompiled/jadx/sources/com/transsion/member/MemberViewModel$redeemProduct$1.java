package com.transsion.member;

import com.tn.lib.net.bean.BaseDto;
import com.transsion.member.bean.RedeemResult;
import com.transsion.memberapi.SkuItem;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import lg.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.MemberViewModel$redeemProduct$1", f = "MemberViewModel.kt", l = {389}, m = "invokeSuspend")
/* compiled from: source */
final class MemberViewModel$redeemProduct$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ SkuItem $skuItem;
    int label;
    final /* synthetic */ MemberViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberViewModel$redeemProduct$1(MemberViewModel memberViewModel, SkuItem skuItem, Continuation<? super MemberViewModel$redeemProduct$1> continuation) {
        super(2, continuation);
        this.this$0 = memberViewModel;
        this.$skuItem = skuItem;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MemberViewModel$redeemProduct$1(this.this$0, this.$skuItem, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            MemberViewModel memberViewModel = this.this$0;
            SkuItem skuItem = this.$skuItem;
            this.label = 1;
            obj = memberViewModel.S(skuItem, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BaseDto baseDto = (BaseDto) obj;
        if (baseDto != null) {
            str = baseDto.getCode();
        } else {
            str = null;
        }
        if (!Intrinsics.c(str, "0") || baseDto.getData() == null) {
            a.C0299a aVar = a.f27369a;
            if (baseDto != null) {
                str2 = baseDto.getReason();
            } else {
                str2 = null;
            }
            if (baseDto != null) {
                str3 = baseDto.getCode();
            } else {
                str3 = null;
            }
            if (baseDto != null) {
                str4 = baseDto.getMsg();
            } else {
                str4 = null;
            }
            a.C0299a.l(aVar, "MemberViewModel", "RedeemProduct fail: " + str2 + " " + str3 + " " + str4, false, 4, (Object) null);
            if (baseDto != null) {
                str5 = baseDto.getReason();
            } else {
                str5 = null;
            }
            if (Intrinsics.c(str5, "EXCHANGE_FAIL")) {
                this.this$0.f55298p.remove(this.$skuItem.getSkuId());
                a.C0299a.f(aVar, "MemberViewModel", "Should remove the orderId for " + this.$skuItem.getSkuId(), false, 4, (Object) null);
            }
            this.this$0.f55289g.q((Object) null);
        } else {
            Object data = baseDto.getData();
            Intrinsics.e(data);
            RedeemResult redeemResult = (RedeemResult) data;
            if (Intrinsics.c(redeemResult.getOrderId(), this.this$0.f55298p.get(this.$skuItem.getSkuId()))) {
                a.C0299a.f(a.f27369a, "MemberViewModel", "RedeemProductSucceed: " + redeemResult.getOrderId() + "}", false, 4, (Object) null);
                this.this$0.f55298p.remove(this.$skuItem.getSkuId());
            } else {
                a.C0299a.f(a.f27369a, "MemberViewModel", "RedeemProductSucceed but orderId not match: " + redeemResult.getOrderId() + "}", false, 4, (Object) null);
            }
            this.this$0.f55289g.q(redeemResult);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberViewModel$redeemProduct$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
