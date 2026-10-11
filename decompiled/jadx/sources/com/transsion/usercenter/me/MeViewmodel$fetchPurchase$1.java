package com.transsion.usercenter.me;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.usercenter.me.MeViewmodel$fetchPurchase$1", f = "MeViewmodel.kt", l = {223}, m = "invokeSuspend")
/* compiled from: source */
final class MeViewmodel$fetchPurchase$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ MeViewmodel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MeViewmodel$fetchPurchase$1(MeViewmodel meViewmodel, Continuation<? super MeViewmodel$fetchPurchase$1> continuation) {
        super(2, continuation);
        this.this$0 = meViewmodel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MeViewmodel$fetchPurchase$1 meViewmodel$fetchPurchase$1 = new MeViewmodel$fetchPurchase$1(this.this$0, continuation);
        meViewmodel$fetchPurchase$1.L$0 = obj;
        return meViewmodel$fetchPurchase$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x008b A[Catch:{ all -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x008d A[Catch:{ all -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00a9 A[Catch:{ all -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00ac A[Catch:{ all -> 0x0018 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r1.label
            r3 = 1
            if (r2 == 0) goto L_0x0023
            if (r2 != r3) goto L_0x001b
            java.lang.Object r0 = r1.L$0
            com.transsion.usercenter.me.MeViewmodel r0 = (com.transsion.usercenter.me.MeViewmodel) r0
            kotlin.ResultKt.b(r18)     // Catch:{ all -> 0x0018 }
            r3 = r18
            goto L_0x00d2
        L_0x0018:
            r0 = move-exception
            goto L_0x0129
        L_0x001b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0023:
            kotlin.ResultKt.b(r18)
            java.lang.Object r2 = r1.L$0
            kotlinx.coroutines.n0 r2 = (kotlinx.coroutines.n0) r2
            com.transsion.usercenter.me.MeViewmodel r2 = r1.this$0
            kotlin.Result$Companion r4 = kotlin.Result.Companion     // Catch:{ all -> 0x0018 }
            java.util.TimeZone r4 = java.util.TimeZone.getDefault()     // Catch:{ all -> 0x0018 }
            java.lang.String r4 = r4.getID()     // Catch:{ all -> 0x0018 }
            java.lang.String r10 = r4.toString()     // Catch:{ all -> 0x0018 }
            com.transsnet.loginapi.ILoginApi r4 = r2.F()     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x004c
            com.transsnet.loginapi.bean.UserInfo r4 = r4.i()     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x004c
            java.lang.String r4 = r4.getPhone()     // Catch:{ all -> 0x0018 }
            r7 = r4
            goto L_0x004d
        L_0x004c:
            r7 = 0
        L_0x004d:
            com.transsnet.loginapi.ILoginApi r4 = r2.F()     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x005f
            com.transsnet.loginapi.bean.UserInfo r4 = r4.i()     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x005f
            java.lang.String r4 = r4.getUserId()     // Catch:{ all -> 0x0018 }
            r8 = r4
            goto L_0x0060
        L_0x005f:
            r8 = 0
        L_0x0060:
            ih.b r4 = ih.b.f2362a     // Catch:{ all -> 0x0018 }
            java.lang.String r9 = r4.i()     // Catch:{ all -> 0x0018 }
            bh.a$a r4 = bh.a.f21717a     // Catch:{ all -> 0x0018 }
            com.tencent.mmkv.MMKV r4 = r4.c()     // Catch:{ all -> 0x0018 }
            java.lang.String r5 = ""
            if (r4 == 0) goto L_0x0084
            java.lang.String r6 = "custom_local_iso"
            java.lang.String r4 = r4.getString(r6, r5)     // Catch:{ all -> 0x0018 }
            if (r4 == 0) goto L_0x0084
            java.util.Locale r6 = java.util.Locale.ROOT     // Catch:{ all -> 0x0018 }
            java.lang.String r4 = r4.toUpperCase(r6)     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r6)     // Catch:{ all -> 0x0018 }
            goto L_0x0085
        L_0x0084:
            r4 = 0
        L_0x0085:
            bh.b$a r14 = bh.b.f21719a     // Catch:{ all -> 0x0018 }
            com.transsion.usercenter.profile.bean.ZeroBody r16 = new com.transsion.usercenter.profile.bean.ZeroBody     // Catch:{ all -> 0x0018 }
            if (r4 != 0) goto L_0x008d
            r6 = r5
            goto L_0x008e
        L_0x008d:
            r6 = r4
        L_0x008e:
            r13 = 96
            r4 = 0
            r11 = 0
            r12 = 0
            r5 = r16
            r15 = r14
            r14 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch:{ all -> 0x0018 }
            java.lang.String r4 = com.blankj.utilcode.util.o.j(r16)     // Catch:{ all -> 0x0018 }
            java.lang.String r5 = "toJson(...)"
            kotlin.jvm.internal.Intrinsics.g(r4, r5)     // Catch:{ all -> 0x0018 }
            okhttp3.RequestBody r4 = r15.a(r4)     // Catch:{ all -> 0x0018 }
            if (r4 != 0) goto L_0x00ac
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0018 }
            return r0
        L_0x00ac:
            com.transsion.usercenter.profile.bean.ZeroConfig r5 = r2.f69034g     // Catch:{ all -> 0x0018 }
            if (r5 == 0) goto L_0x00b7
            java.lang.String r15 = r5.getUrlPath()     // Catch:{ all -> 0x0018 }
            goto L_0x00b8
        L_0x00b7:
            r15 = 0
        L_0x00b8:
            if (r15 == 0) goto L_0x00c0
            int r5 = r15.length()     // Catch:{ all -> 0x0018 }
            if (r5 != 0) goto L_0x00c2
        L_0x00c0:
            java.lang.String r15 = "campaign/v1/freebuy/campaign/recent"
        L_0x00c2:
            com.transsion.usercenter.profile.d r5 = r2.H()     // Catch:{ all -> 0x0018 }
            r1.L$0 = r2     // Catch:{ all -> 0x0018 }
            r1.label = r3     // Catch:{ all -> 0x0018 }
            java.lang.Object r3 = r5.a(r4, r15, r1)     // Catch:{ all -> 0x0018 }
            if (r3 != r0) goto L_0x00d1
            return r0
        L_0x00d1:
            r0 = r2
        L_0x00d2:
            com.tn.lib.net.bean.BaseDto r3 = (com.tn.lib.net.bean.BaseDto) r3     // Catch:{ all -> 0x0018 }
            lg.a$a r4 = lg.a.f27369a     // Catch:{ all -> 0x0018 }
            java.lang.String r5 = "MeViewmodel"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0018 }
            r2.<init>()     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = "zero entrance:"
            r2.append(r6)     // Catch:{ all -> 0x0018 }
            r2.append(r3)     // Catch:{ all -> 0x0018 }
            java.lang.String r6 = r2.toString()     // Catch:{ all -> 0x0018 }
            r8 = 4
            r9 = 0
            r7 = 0
            lg.a.C0299a.f(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0018 }
            java.lang.String r2 = r3.getCode()     // Catch:{ all -> 0x0018 }
            java.lang.String r4 = "0"
            boolean r2 = kotlin.jvm.internal.Intrinsics.c(r2, r4)     // Catch:{ all -> 0x0018 }
            if (r2 == 0) goto L_0x0122
            java.util.List r2 = r0.f69033f     // Catch:{ all -> 0x0018 }
            r2.clear()     // Catch:{ all -> 0x0018 }
            java.util.List r2 = r0.f69033f     // Catch:{ all -> 0x0018 }
            java.lang.Object r3 = r3.getData()     // Catch:{ all -> 0x0018 }
            com.transsion.usercenter.profile.bean.ZeroResponse r3 = (com.transsion.usercenter.profile.bean.ZeroResponse) r3     // Catch:{ all -> 0x0018 }
            if (r3 == 0) goto L_0x0117
            java.util.List r3 = r3.getItems()     // Catch:{ all -> 0x0018 }
            if (r3 == 0) goto L_0x0117
        L_0x0114:
            java.util.Collection r3 = (java.util.Collection) r3     // Catch:{ all -> 0x0018 }
            goto L_0x011c
        L_0x0117:
            java.util.List r3 = kotlin.collections.CollectionsKt.l()     // Catch:{ all -> 0x0018 }
            goto L_0x0114
        L_0x011c:
            r2.addAll(r3)     // Catch:{ all -> 0x0018 }
            r0.T()     // Catch:{ all -> 0x0018 }
        L_0x0122:
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0018 }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x0018 }
            goto L_0x0133
        L_0x0129:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x0133:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 == 0) goto L_0x0146
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "error:"
            r2.append(r3)
            r2.append(r0)
        L_0x0146:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.me.MeViewmodel$fetchPurchase$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MeViewmodel$fetchPurchase$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
