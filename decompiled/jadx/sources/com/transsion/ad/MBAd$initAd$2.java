package com.transsion.ad;

import com.transsion.ad.MBAd;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.ad.MBAd$initAd$2", f = "MBAd.kt", l = {173, 185, 209, 209}, m = "invokeSuspend")
/* compiled from: source */
final class MBAd$initAd$2 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ MBAd.a $params;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    MBAd$initAd$2(MBAd.a aVar, Continuation<? super MBAd$initAd$2> continuation) {
        super(2, continuation);
        this.$params = aVar;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MBAd$initAd$2 mBAd$initAd$2 = new MBAd$initAd$2(this.$params, continuation);
        mBAd$initAd$2.L$0 = obj;
        return mBAd$initAd$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x0162 A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x01b9 A[Catch:{ all -> 0x002c }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x01ba A[Catch:{ all -> 0x002c }] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x01ca A[Catch:{ all -> 0x002c }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01cb A[Catch:{ all -> 0x002c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            r19 = this;
            r1 = r19
            java.lang.String r0 = " ================= "
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r3 = r1.label
            r4 = 4
            r5 = 3
            r6 = 2
            r7 = 1
            if (r3 == 0) goto L_0x006c
            if (r3 == r7) goto L_0x005c
            if (r3 == r6) goto L_0x004d
            if (r3 == r5) goto L_0x0037
            if (r3 != r4) goto L_0x002f
            java.lang.Object r2 = r1.L$2
            java.lang.Object r3 = r1.L$1
            oi.a r3 = (oi.a) r3
            java.lang.Object r4 = r1.L$0
            java.lang.String r4 = (java.lang.String) r4
            kotlin.ResultKt.b(r20)     // Catch:{ all -> 0x002c }
            r5 = r20
            r17 = r0
        L_0x0029:
            r6 = r3
            goto L_0x01ce
        L_0x002c:
            r0 = move-exception
            goto L_0x0200
        L_0x002f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0037:
            java.lang.Object r3 = r1.L$2
            oi.a r3 = (oi.a) r3
            java.lang.Object r5 = r1.L$1
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r6 = r1.L$0
            kotlinx.coroutines.r0 r6 = (kotlinx.coroutines.r0) r6
            kotlin.ResultKt.b(r20)     // Catch:{ all -> 0x002c }
            r17 = r0
            r4 = r5
            r0 = r20
            goto L_0x01bb
        L_0x004d:
            java.lang.Object r3 = r1.L$1
            com.transsion.ad.MBAd$a r3 = (com.transsion.ad.MBAd.a) r3
            java.lang.Object r6 = r1.L$0
            kotlinx.coroutines.n0 r6 = (kotlinx.coroutines.n0) r6
            kotlin.ResultKt.b(r20)     // Catch:{ all -> 0x002c }
            r17 = r0
            goto L_0x017a
        L_0x005c:
            java.lang.Object r3 = r1.L$1
            com.transsion.ad.MBAd$a r3 = (com.transsion.ad.MBAd.a) r3
            java.lang.Object r7 = r1.L$0
            kotlinx.coroutines.n0 r7 = (kotlinx.coroutines.n0) r7
            kotlin.ResultKt.b(r20)     // Catch:{ all -> 0x002c }
            r17 = r0
            r6 = r7
            goto L_0x014a
        L_0x006c:
            kotlin.ResultKt.b(r20)
            java.lang.Object r3 = r1.L$0
            kotlinx.coroutines.n0 r3 = (kotlinx.coroutines.n0) r3
            com.transsion.ad.MBAd$a r9 = r1.$params
            kotlin.Result$Companion r10 = kotlin.Result.Companion     // Catch:{ all -> 0x002c }
            oi.a r11 = oi.a.f62864a     // Catch:{ all -> 0x002c }
            com.transsion.ad.MBAd r10 = com.transsion.ad.MBAd.f51109a     // Catch:{ all -> 0x002c }
            java.lang.String r10 = r10.d()     // Catch:{ all -> 0x002c }
            java.lang.String r12 = com.blankj.utilcode.util.c.e()     // Catch:{ all -> 0x002c }
            int r13 = com.blankj.utilcode.util.c.f()     // Catch:{ all -> 0x002c }
            java.lang.String r14 = com.blankj.utilcode.util.c.h()     // Catch:{ all -> 0x002c }
            hi.e r15 = hi.e.f88a     // Catch:{ all -> 0x002c }
            boolean r15 = r15.a()     // Catch:{ all -> 0x002c }
            com.transsion.ad.strategy.s r16 = com.transsion.ad.strategy.s.f51602a     // Catch:{ all -> 0x002c }
            boolean r4 = r16.c()     // Catch:{ all -> 0x002c }
            com.tn.lib.net.dns.or.CacheIpPool r16 = com.tn.lib.net.dns.or.CacheIpPool.f1506a     // Catch:{ all -> 0x002c }
            java.lang.String r5 = r16.l()     // Catch:{ all -> 0x002c }
            com.transsion.ad.scene.b r16 = com.transsion.ad.scene.b.f51560a     // Catch:{ all -> 0x002c }
            boolean r6 = r16.l()     // Catch:{ all -> 0x002c }
            boolean r8 = r16.i()     // Catch:{ all -> 0x002c }
            com.transsion.ad.strategy.NationalInformationManager r7 = com.transsion.ad.strategy.NationalInformationManager.f51582a     // Catch:{ all -> 0x002c }
            r17 = r0
            java.lang.String r0 = r7.e()     // Catch:{ all -> 0x002c }
            r18 = r2
            java.lang.String r2 = r9.m()     // Catch:{ all -> 0x002c }
            r20 = r7
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x002c }
            r7.<init>()     // Catch:{ all -> 0x002c }
            r7.append(r10)     // Catch:{ all -> 0x002c }
            java.lang.String r10 = " --> initAd() --> monopoly广告SDK 开始初始化 \n--> SDK_VERSION = 4.3.3_2 \n--> 当前包名 = "
            r7.append(r10)     // Catch:{ all -> 0x002c }
            r7.append(r12)     // Catch:{ all -> 0x002c }
            java.lang.String r10 = " \n--> 当前宿主版本号 = "
            r7.append(r10)     // Catch:{ all -> 0x002c }
            r7.append(r13)     // Catch:{ all -> 0x002c }
            java.lang.String r10 = " \n--> 当前宿主版本名 = "
            r7.append(r10)     // Catch:{ all -> 0x002c }
            r7.append(r14)     // Catch:{ all -> 0x002c }
            java.lang.String r10 = " \n--> 当前是否是会员 = "
            r7.append(r10)     // Catch:{ all -> 0x002c }
            r7.append(r15)     // Catch:{ all -> 0x002c }
            java.lang.String r10 = " \n --> 当前是否是新用户 = "
            r7.append(r10)     // Catch:{ all -> 0x002c }
            r7.append(r4)     // Catch:{ all -> 0x002c }
            java.lang.String r4 = "\n--> host = "
            r7.append(r4)     // Catch:{ all -> 0x002c }
            r7.append(r5)     // Catch:{ all -> 0x002c }
            java.lang.String r4 = "\n--> isOpenAd = "
            r7.append(r4)     // Catch:{ all -> 0x002c }
            r7.append(r6)     // Catch:{ all -> 0x002c }
            java.lang.String r4 = "\n--> adLinkOff = "
            r7.append(r4)     // Catch:{ all -> 0x002c }
            r7.append(r8)     // Catch:{ all -> 0x002c }
            java.lang.String r4 = "\n--> currentMcc = "
            r7.append(r4)     // Catch:{ all -> 0x002c }
            r7.append(r0)     // Catch:{ all -> 0x002c }
            java.lang.String r0 = "\n --> AdInitParams = "
            r7.append(r0)     // Catch:{ all -> 0x002c }
            r7.append(r2)     // Catch:{ all -> 0x002c }
            java.lang.String r12 = r7.toString()     // Catch:{ all -> 0x002c }
            r15 = 6
            r16 = 0
            r13 = 0
            r14 = 0
            oi.a.c(r11, r12, r13, r14, r15, r16)     // Catch:{ all -> 0x002c }
            com.transsion.ad.strategy.AppManager r0 = com.transsion.ad.strategy.AppManager.f51575a     // Catch:{ all -> 0x002c }
            com.transsion.ad.strategy.AppManager$AppEnum r2 = r9.d()     // Catch:{ all -> 0x002c }
            r0.b(r2)     // Catch:{ all -> 0x002c }
            hi.d r0 = hi.d.f61637a     // Catch:{ all -> 0x002c }
            java.lang.String r2 = r9.g()     // Catch:{ all -> 0x002c }
            r0.c(r2)     // Catch:{ all -> 0x002c }
            android.app.Application r0 = com.blankj.utilcode.util.Utils.a()     // Catch:{ all -> 0x002c }
            java.lang.String r2 = "getApp(...)"
            kotlin.jvm.internal.Intrinsics.g(r0, r2)     // Catch:{ all -> 0x002c }
            r1.L$0 = r3     // Catch:{ all -> 0x002c }
            r1.L$1 = r9     // Catch:{ all -> 0x002c }
            r2 = 1
            r1.label = r2     // Catch:{ all -> 0x002c }
            r2 = r20
            java.lang.Object r0 = r2.h(r0, r1)     // Catch:{ all -> 0x002c }
            r2 = r18
            if (r0 != r2) goto L_0x0148
            return r2
        L_0x0148:
            r6 = r3
            r3 = r9
        L_0x014a:
            ti.h r0 = ti.h.f63660a     // Catch:{ all -> 0x002c }
            com.transsion.ad.a r4 = com.transsion.ad.a.f51138a     // Catch:{ all -> 0x002c }
            java.lang.String r5 = r4.b()     // Catch:{ all -> 0x002c }
            r0.b(r5)     // Catch:{ all -> 0x002c }
            java.lang.String r4 = r4.a()     // Catch:{ all -> 0x002c }
            r0.b(r4)     // Catch:{ all -> 0x002c }
            boolean r0 = r3.h()     // Catch:{ all -> 0x002c }
            if (r0 != 0) goto L_0x017a
            kotlinx.coroutines.a2 r0 = kotlinx.coroutines.y0.c()     // Catch:{ all -> 0x002c }
            com.transsion.ad.MBAd$initAd$2$1$1 r4 = new com.transsion.ad.MBAd$initAd$2$1$1     // Catch:{ all -> 0x002c }
            r5 = 0
            r4.<init>(r5)     // Catch:{ all -> 0x002c }
            r1.L$0 = r6     // Catch:{ all -> 0x002c }
            r1.L$1 = r3     // Catch:{ all -> 0x002c }
            r5 = 2
            r1.label = r5     // Catch:{ all -> 0x002c }
            java.lang.Object r0 = kotlinx.coroutines.i.g(r0, r4, r1)     // Catch:{ all -> 0x002c }
            if (r0 != r2) goto L_0x017a
            return r2
        L_0x017a:
            r0 = r6
            com.transsion.ad.strategy.AdObserveNetworkState r4 = com.transsion.ad.strategy.AdObserveNetworkState.f51564a     // Catch:{ all -> 0x002c }
            java.lang.String r5 = r3.b()     // Catch:{ all -> 0x002c }
            r4.f(r5)     // Catch:{ all -> 0x002c }
            com.transsion.ad.MBAd$initAd$2$1$sdkHi$1 r7 = new com.transsion.ad.MBAd$initAd$2$1$sdkHi$1     // Catch:{ all -> 0x002c }
            r4 = 0
            r7.<init>(r3, r4)     // Catch:{ all -> 0x002c }
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            r4 = r0
            kotlinx.coroutines.r0 r10 = kotlinx.coroutines.k.b(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x002c }
            com.transsion.ad.MBAd$initAd$2$1$sdkMb$1 r7 = new com.transsion.ad.MBAd$initAd$2$1$sdkMb$1     // Catch:{ all -> 0x002c }
            r4 = 0
            r7.<init>(r3, r4)     // Catch:{ all -> 0x002c }
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            r4 = r0
            kotlinx.coroutines.r0 r0 = kotlinx.coroutines.k.b(r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x002c }
            oi.a r3 = oi.a.f62864a     // Catch:{ all -> 0x002c }
            com.transsion.ad.MBAd r4 = com.transsion.ad.MBAd.f51109a     // Catch:{ all -> 0x002c }
            java.lang.String r4 = r4.d()     // Catch:{ all -> 0x002c }
            r1.L$0 = r10     // Catch:{ all -> 0x002c }
            r1.L$1 = r4     // Catch:{ all -> 0x002c }
            r1.L$2 = r3     // Catch:{ all -> 0x002c }
            r5 = 3
            r1.label = r5     // Catch:{ all -> 0x002c }
            java.lang.Object r0 = r0.i(r1)     // Catch:{ all -> 0x002c }
            if (r0 != r2) goto L_0x01ba
            return r2
        L_0x01ba:
            r6 = r10
        L_0x01bb:
            r1.L$0 = r4     // Catch:{ all -> 0x002c }
            r1.L$1 = r3     // Catch:{ all -> 0x002c }
            r1.L$2 = r0     // Catch:{ all -> 0x002c }
            r5 = 4
            r1.label = r5     // Catch:{ all -> 0x002c }
            java.lang.Object r5 = r6.i(r1)     // Catch:{ all -> 0x002c }
            if (r5 != r2) goto L_0x01cb
            return r2
        L_0x01cb:
            r2 = r0
            goto L_0x0029
        L_0x01ce:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x002c }
            r0.<init>()     // Catch:{ all -> 0x002c }
            r3 = r17
            r0.append(r3)     // Catch:{ all -> 0x002c }
            r0.append(r4)     // Catch:{ all -> 0x002c }
            java.lang.String r4 = " --> initAd() --> "
            r0.append(r4)     // Catch:{ all -> 0x002c }
            r0.append(r2)     // Catch:{ all -> 0x002c }
            java.lang.String r2 = " -- "
            r0.append(r2)     // Catch:{ all -> 0x002c }
            r0.append(r5)     // Catch:{ all -> 0x002c }
            r0.append(r3)     // Catch:{ all -> 0x002c }
            java.lang.String r7 = r0.toString()     // Catch:{ all -> 0x002c }
            r10 = 4
            r11 = 0
            r8 = 6
            r9 = 0
            oi.a.c(r6, r7, r8, r9, r10, r11)     // Catch:{ all -> 0x002c }
            kotlin.Unit r0 = kotlin.Unit.f74408a     // Catch:{ all -> 0x002c }
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)     // Catch:{ all -> 0x002c }
            goto L_0x020a
        L_0x0200:
            kotlin.Result$Companion r2 = kotlin.Result.Companion
            java.lang.Object r0 = kotlin.ResultKt.a(r0)
            java.lang.Object r0 = kotlin.Result.m1constructorimpl(r0)
        L_0x020a:
            java.lang.Throwable r0 = kotlin.Result.m4exceptionOrNullimpl(r0)
            if (r0 != 0) goto L_0x0211
            goto L_0x023f
        L_0x0211:
            r0.printStackTrace()
            java.util.concurrent.atomic.AtomicReference r2 = com.transsion.ad.MBAd.f51110b
            r3 = 0
            r2.set(r3)
            oi.a r4 = oi.a.f62864a
            com.transsion.ad.MBAd r2 = com.transsion.ad.MBAd.f51109a
            java.lang.String r2 = r2.d()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r2)
            java.lang.String r2 = " --> initAd() --> 初始化异常，已重置状态，可重试 --> it = "
            r3.append(r2)
            r3.append(r0)
            java.lang.String r5 = r3.toString()
            r8 = 4
            r9 = 0
            r6 = 6
            r7 = 0
            oi.a.c(r4, r5, r6, r7, r8, r9)
        L_0x023f:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.MBAd$initAd$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((MBAd$initAd$2) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
