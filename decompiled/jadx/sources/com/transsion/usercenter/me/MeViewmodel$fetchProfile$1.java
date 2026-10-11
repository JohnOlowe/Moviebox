package com.transsion.usercenter.me;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.me.MeViewmodel$fetchProfile$1", f = "MeViewmodel.kt", l = {119, 121}, m = "invokeSuspend")
/* compiled from: source */
final class MeViewmodel$fetchProfile$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MeViewmodel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeViewmodel$fetchProfile$1(MeViewmodel meViewmodel, Continuation<? super MeViewmodel$fetchProfile$1> continuation) {
        super(2, continuation);
        this.this$0 = meViewmodel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MeViewmodel$fetchProfile$1 meViewmodel$fetchProfile$1 = new MeViewmodel$fetchProfile$1(this.this$0, continuation);
        meViewmodel$fetchProfile$1.L$0 = obj;
        return meViewmodel$fetchProfile$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0097 A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00b1 A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00b6 A[Catch:{ all -> 0x0016 }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0029
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r0 = r10.L$0
            com.transsion.usercenter.me.MeViewmodel r0 = (com.transsion.usercenter.me.MeViewmodel) r0
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0016 }
            goto L_0x006e
        L_0x0016:
            r11 = move-exception
            goto L_0x00c4
        L_0x0019:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0021:
            java.lang.Object r0 = r10.L$0
            com.transsion.usercenter.me.MeViewmodel r0 = (com.transsion.usercenter.me.MeViewmodel) r0
            kotlin.ResultKt.b(r11)     // Catch:{ all -> 0x0016 }
            goto L_0x0055
        L_0x0029:
            kotlin.ResultKt.b(r11)
            java.lang.Object r11 = r10.L$0
            kotlinx.coroutines.n0 r11 = (kotlinx.coroutines.n0) r11
            com.transsion.usercenter.me.MeViewmodel r11 = r10.this$0
            kotlin.Result$Companion r1 = kotlin.Result.Companion     // Catch:{ all -> 0x0016 }
            r11.J()     // Catch:{ all -> 0x0016 }
            ak.g r1 = ak.g.f50097a     // Catch:{ all -> 0x0016 }
            boolean r1 = r1.b()     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x0058
            com.transsion.usercenter.profile.b r4 = r11.G()     // Catch:{ all -> 0x0016 }
            r10.L$0 = r11     // Catch:{ all -> 0x0016 }
            r10.label = r3     // Catch:{ all -> 0x0016 }
            r5 = 0
            r6 = 0
            r8 = 3
            r9 = 0
            r7 = r10
            java.lang.Object r1 = com.transsion.usercenter.profile.b.a.j(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0016 }
            if (r1 != r0) goto L_0x0053
            return r0
        L_0x0053:
            r0 = r11
            r11 = r1
        L_0x0055:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0016 }
            goto L_0x0070
        L_0x0058:
            com.transsion.usercenter.profile.b r1 = r11.G()     // Catch:{ all -> 0x0016 }
            r10.L$0 = r11     // Catch:{ all -> 0x0016 }
            r10.label = r2     // Catch:{ all -> 0x0016 }
            r2 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r4 = r10
            java.lang.Object r1 = com.transsion.usercenter.profile.b.a.c(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x0016 }
            if (r1 != r0) goto L_0x006c
            return r0
        L_0x006c:
            r0 = r11
            r11 = r1
        L_0x006e:
            com.tn.lib.net.bean.BaseDto r11 = (com.tn.lib.net.bean.BaseDto) r11     // Catch:{ all -> 0x0016 }
        L_0x0070:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x0016 }
            r1.<init>()     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "fetchProfile, result:"
            r1.append(r2)     // Catch:{ all -> 0x0016 }
            r1.append(r11)     // Catch:{ all -> 0x0016 }
            java.lang.String r1 = r11.getCode()     // Catch:{ all -> 0x0016 }
            java.lang.String r2 = "0"
            boolean r1 = kotlin.jvm.internal.Intrinsics.c(r1, r2)     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x00bd
            java.lang.Object r11 = r11.getData()     // Catch:{ all -> 0x0016 }
            com.transsion.usercenter.profile.bean.MinePageInfo r11 = (com.transsion.usercenter.profile.bean.MinePageInfo) r11     // Catch:{ all -> 0x0016 }
            if (r11 == 0) goto L_0x00bd
            com.transsnet.loginapi.bean.UserInfo r1 = r11.getUserInfo()     // Catch:{ all -> 0x0016 }
            if (r1 == 0) goto L_0x00a6
            com.transsion.usercenter.profile.e0 r2 = com.transsion.usercenter.profile.e0.f69239a     // Catch:{ all -> 0x0016 }
            com.tencent.mmkv.MMKV r2 = r2.b()     // Catch:{ all -> 0x0016 }
            java.lang.String r3 = "PROFILE_JSON"
            java.lang.String r1 = com.blankj.utilcode.util.o.j(r1)     // Catch:{ all -> 0x0016 }
            r2.putString(r3, r1)     // Catch:{ all -> 0x0016 }
        L_0x00a6:
            r0.f69043p = r11     // Catch:{ all -> 0x0016 }
            qw.c r1 = qw.c.f76958a     // Catch:{ all -> 0x0016 }
            com.transsnet.loginapi.bean.UserInfo r11 = r11.getUserInfo()     // Catch:{ all -> 0x0016 }
            if (r11 == 0) goto L_0x00b6
            java.lang.String r11 = r11.getUsername()     // Catch:{ all -> 0x0016 }
            goto L_0x00b7
        L_0x00b6:
            r11 = 0
        L_0x00b7:
            r1.d(r11)     // Catch:{ all -> 0x0016 }
            r0.T()     // Catch:{ all -> 0x0016 }
        L_0x00bd:
            kotlin.Unit r11 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0016 }
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)     // Catch:{ all -> 0x0016 }
            goto L_0x00ce
        L_0x00c4:
            kotlin.Result$Companion r0 = kotlin.Result.Companion
            java.lang.Object r11 = kotlin.ResultKt.a(r11)
            java.lang.Object r11 = kotlin.Result.m1constructorimpl(r11)
        L_0x00ce:
            java.lang.Throwable r11 = kotlin.Result.m4exceptionOrNullimpl(r11)
            if (r11 == 0) goto L_0x00e1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "fetchProfile, error:"
            r0.append(r1)
            r0.append(r11)
        L_0x00e1:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.MeViewmodel$fetchProfile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MeViewmodel$fetchProfile$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
