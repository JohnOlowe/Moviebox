package com.transsion.player.longvideo.member;

import com.transsion.baselib.db.member.MemberResolutionBean;
import com.transsion.baselib.db.member.MemberResolutionDao;
import go.a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)Z"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.member.ResolutionMemberManager$isVipResolutionTip$2", f = "ResolutionMemberManager.kt", l = {44}, m = "invokeSuspend")
/* compiled from: source */
final class ResolutionMemberManager$isVipResolutionTip$2 extends SuspendLambda implements Function2<n0, Continuation<? super Boolean>, Object> {
    final /* synthetic */ a $curBean;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ResolutionMemberManager$isVipResolutionTip$2(a aVar, Continuation<? super ResolutionMemberManager$isVipResolutionTip$2> continuation) {
        super(2, continuation);
        this.$curBean = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResolutionMemberManager$isVipResolutionTip$2(this.$curBean, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        boolean z10;
        Boolean vipResolutionTip;
        Object f11 = IntrinsicsKt.f();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.b(obj);
            MemberResolutionDao c11 = ResolutionMemberManager.f57094a.e();
            String o11 = this.$curBean.o();
            int l11 = this.$curBean.l();
            int e11 = this.$curBean.e();
            this.label = 1;
            obj = c11.b(o11, l11, e11, this);
            if (obj == f11) {
                return f11;
            }
        } else if (i11 == 1) {
            ResultKt.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        MemberResolutionBean memberResolutionBean = (MemberResolutionBean) obj;
        if (memberResolutionBean == null || (vipResolutionTip = memberResolutionBean.getVipResolutionTip()) == null) {
            z10 = false;
        } else {
            z10 = vipResolutionTip.booleanValue();
        }
        return Boxing.a(z10);
    }

    public final Object invoke(n0 n0Var, Continuation<? super Boolean> continuation) {
        return ((ResolutionMemberManager$isVipResolutionTip$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
