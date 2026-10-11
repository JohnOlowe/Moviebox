package com.transsion.player.longvideo.member;

import go.a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import zx.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.player.longvideo.member.ResolutionMemberManager$showRewardDialog$1$1$onActivate$1", f = "ResolutionMemberManager.kt", l = {157, 160}, m = "invokeSuspend")
/* compiled from: source */
final class ResolutionMemberManager$showRewardDialog$1$1$onActivate$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isActivate;
    final /* synthetic */ e $listener;
    final /* synthetic */ a $longVdPlayerBean;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    ResolutionMemberManager$showRewardDialog$1$1$onActivate$1(boolean z10, a aVar, e eVar, Continuation<? super ResolutionMemberManager$showRewardDialog$1$1$onActivate$1> continuation) {
        super(2, continuation);
        this.$isActivate = z10;
        this.$longVdPlayerBean = aVar;
        this.$listener = eVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ResolutionMemberManager$showRewardDialog$1$1$onActivate$1(this.$isActivate, this.$longVdPlayerBean, this.$listener, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0041  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x001e
            if (r1 == r3) goto L_0x001a
            if (r1 != r2) goto L_0x0012
            kotlin.ResultKt.b(r5)
            goto L_0x003d
        L_0x0012:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x001a:
            kotlin.ResultKt.b(r5)
            goto L_0x0032
        L_0x001e:
            kotlin.ResultKt.b(r5)
            boolean r5 = r4.$isActivate
            if (r5 == 0) goto L_0x0032
            com.transsion.player.longvideo.member.ResolutionMemberManager r5 = com.transsion.player.longvideo.member.ResolutionMemberManager.f57094a
            go.a r1 = r4.$longVdPlayerBean
            r4.label = r3
            java.lang.Object r5 = r5.i(r1, r4)
            if (r5 != r0) goto L_0x0032
            return r0
        L_0x0032:
            r4.label = r2
            r1 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r5 = kotlinx.coroutines.u0.a(r1, r4)
            if (r5 != r0) goto L_0x003d
            return r0
        L_0x003d:
            zx.e r5 = r4.$listener
            if (r5 == 0) goto L_0x0046
            boolean r0 = r4.$isActivate
            r5.a(r0)
        L_0x0046:
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.player.longvideo.member.ResolutionMemberManager$showRewardDialog$1$1$onActivate$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((ResolutionMemberManager$showRewardDialog$1$1$onActivate$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
