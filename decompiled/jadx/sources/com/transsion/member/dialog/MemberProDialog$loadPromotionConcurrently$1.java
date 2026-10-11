package com.transsion.member.dialog;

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

@SourceDebugExtension
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.member.dialog.MemberProDialog$loadPromotionConcurrently$1", f = "MemberProDialog.kt", l = {129}, m = "invokeSuspend")
/* compiled from: source */
final class MemberProDialog$loadPromotionConcurrently$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MemberProDialog this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MemberProDialog$loadPromotionConcurrently$1(MemberProDialog memberProDialog, Continuation<? super MemberProDialog$loadPromotionConcurrently$1> continuation) {
        super(2, continuation);
        this.this$0 = memberProDialog;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MemberProDialog$loadPromotionConcurrently$1 memberProDialog$loadPromotionConcurrently$1 = new MemberProDialog$loadPromotionConcurrently$1(this.this$0, continuation);
        memberProDialog$loadPromotionConcurrently$1.L$0 = obj;
        return memberProDialog$loadPromotionConcurrently$1;
    }

    public final Object invokeSuspend(Object obj) {
        List<SkuPromotionItem> list;
        MemberProDialog memberProDialog;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            n0 n0Var = (n0) this.L$0;
            MemberProDialog memberProDialog2 = this.this$0;
            Result.Companion companion = Result.Companion;
            PromotionManager u02 = memberProDialog2.z0();
            this.L$0 = memberProDialog2;
            this.label = 1;
            Object o11 = u02.o(this);
            if (o11 == f11) {
                return f11;
            }
            memberProDialog = memberProDialog2;
            obj = o11;
        } else if (i11 == 1) {
            memberProDialog = (MemberProDialog) this.L$0;
            try {
                ResultKt.b(obj);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        memberProDialog.f55394l = (SkuPromotionDto) obj;
        Result.m1constructorimpl(Unit.f74408a);
        this.this$0.f55395m = true;
        MemberPriceData s02 = this.this$0.f55393k;
        if (s02 != null) {
            MemberProDialog memberProDialog3 = this.this$0;
            SkuPromotionDto t02 = memberProDialog3.f55394l;
            if (t02 != null) {
                list = t02.getItems();
            } else {
                list = null;
            }
            memberProDialog3.x0(s02, list);
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MemberProDialog$loadPromotionConcurrently$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
