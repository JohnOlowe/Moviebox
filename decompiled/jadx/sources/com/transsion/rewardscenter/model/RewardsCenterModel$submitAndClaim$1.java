package com.transsion.rewardscenter.model;

import com.transsion.rewardscenter.utils.RewardsCenterApiHelper;
import com.transsion.rewardscenterapi.ClaimReceiverRequest;
import com.transsion.rewardscenterapi.ClaimReceiverResponse;
import com.transsion.rewardscenterapi.PhoneInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.rewardscenter.model.RewardsCenterModel$submitAndClaim$1", f = "RewardsCenterModel.kt", l = {185}, m = "invokeSuspend")
/* compiled from: source */
final class RewardsCenterModel$submitAndClaim$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $cc;
    final /* synthetic */ String $drawResultId;
    final /* synthetic */ String $iso;
    final /* synthetic */ String $number;
    int label;
    final /* synthetic */ RewardsCenterModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    RewardsCenterModel$submitAndClaim$1(RewardsCenterModel rewardsCenterModel, String str, String str2, String str3, String str4, Continuation<? super RewardsCenterModel$submitAndClaim$1> continuation) {
        super(2, continuation);
        this.this$0 = rewardsCenterModel;
        this.$drawResultId = str;
        this.$cc = str2;
        this.$number = str3;
        this.$iso = str4;
    }

    /* access modifiers changed from: private */
    public static final Unit g(RewardsCenterModel rewardsCenterModel, String str, String str2) {
        rewardsCenterModel.o().n(Boolean.FALSE);
        rewardsCenterModel.A((String) null);
        rewardsCenterModel.m().n(new Pair(str, str2));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit h(RewardsCenterModel rewardsCenterModel, String str, ClaimReceiverResponse claimReceiverResponse) {
        rewardsCenterModel.e(str);
        return Unit.f74408a;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardsCenterModel$submitAndClaim$1(this.this$0, this.$drawResultId, this.$cc, this.$number, this.$iso, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            String str = this.$cc;
            String str2 = this.$number;
            String str3 = this.$iso;
            List c11 = CollectionsKt.c();
            c11.add(new PhoneInfo(str, str2, str3));
            List a11 = CollectionsKt.a(c11);
            this.this$0.o().q(Boxing.a(true));
            RewardsCenterApiHelper rewardsCenterApiHelper = RewardsCenterApiHelper.f60147a;
            ClaimReceiverRequest claimReceiverRequest = new ClaimReceiverRequest(this.$drawResultId, (String) null, a11, (String) null, (String) null, (String) null, 58, (DefaultConstructorMarker) null);
            j jVar = new j(this.this$0);
            k kVar = new k(this.this$0, this.$drawResultId);
            this.label = 1;
            if (rewardsCenterApiHelper.w(claimReceiverRequest, jVar, kVar, this) == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f74408a;
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((RewardsCenterModel$submitAndClaim$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
