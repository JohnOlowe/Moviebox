package com.transsion.ad.monopoly;

import com.transsion.ad.strategy.c;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final class MonopolyAdManager {

    /* renamed from: a  reason: collision with root package name */
    public static final MonopolyAdManager f51481a = new MonopolyAdManager();

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicBoolean f51482b = new AtomicBoolean(false);

    private MonopolyAdManager() {
    }

    public static /* synthetic */ Object c(MonopolyAdManager monopolyAdManager, String str, Function1 function1, Continuation continuation, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            function1 = null;
        }
        return monopolyAdManager.b(str, function1, continuation);
    }

    /* access modifiers changed from: private */
    public static final Unit d(Function1 function1, boolean z10) {
        if (z10) {
            c.f51588a.b();
        }
        if (function1 == null) {
            return null;
        }
        function1.invoke(Boolean.valueOf(z10));
        return Unit.f74408a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x009d A[Catch:{ all -> 0x0039 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ab A[Catch:{ all -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c6 A[Catch:{ all -> 0x0039 }] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.lang.String r17, kotlin.jvm.functions.Function1 r18, kotlin.coroutines.Continuation r19) {
        /*
            r16 = this;
            r0 = r18
            r1 = r19
            boolean r2 = r1 instanceof com.transsion.ad.monopoly.MonopolyAdManager$init$1
            if (r2 == 0) goto L_0x0019
            r2 = r1
            com.transsion.ad.monopoly.MonopolyAdManager$init$1 r2 = (com.transsion.ad.monopoly.MonopolyAdManager$init$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L_0x0019
            int r3 = r3 - r4
            r2.label = r3
            r3 = r16
            goto L_0x0020
        L_0x0019:
            com.transsion.ad.monopoly.MonopolyAdManager$init$1 r2 = new com.transsion.ad.monopoly.MonopolyAdManager$init$1
            r3 = r16
            r2.<init>(r3, r1)
        L_0x0020:
            java.lang.Object r1 = r2.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r5 = r2.label
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r5 == 0) goto L_0x005c
            if (r5 == r8) goto L_0x0050
            if (r5 == r7) goto L_0x0044
            if (r5 != r6) goto L_0x003c
            kotlin.ResultKt.b(r1)     // Catch:{ all -> 0x0039 }
            goto L_0x00c0
        L_0x0039:
            r0 = move-exception
            goto L_0x00e2
        L_0x003c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0044:
            java.lang.Object r0 = r2.L$1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r5 = r2.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r1)     // Catch:{ all -> 0x0039 }
            goto L_0x009e
        L_0x0050:
            java.lang.Object r0 = r2.L$1
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r5 = r2.L$0
            java.lang.String r5 = (java.lang.String) r5
            kotlin.ResultKt.b(r1)     // Catch:{ all -> 0x0039 }
            goto L_0x008f
        L_0x005c:
            kotlin.ResultKt.b(r1)
            java.util.concurrent.atomic.AtomicBoolean r1 = f51482b
            boolean r1 = r1.compareAndSet(r9, r8)
            if (r1 != 0) goto L_0x007e
            oi.a r10 = oi.a.f62864a
            r14 = 6
            r15 = 0
            java.lang.String r11 = "MonopolyAdManager --> init{} --> 正在初始化中，跳过"
            r12 = 0
            r13 = 0
            oi.a.c(r10, r11, r12, r13, r14, r15)
            if (r0 == 0) goto L_0x007b
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r9)
            r0.invoke(r1)
        L_0x007b:
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x007e:
            com.transsion.ad.monopoly.manager.AdPlansAssetsManager r1 = com.transsion.ad.monopoly.manager.AdPlansAssetsManager.f51507b     // Catch:{ all -> 0x0039 }
            r5 = r17
            r2.L$0 = r5     // Catch:{ all -> 0x0039 }
            r2.L$1 = r0     // Catch:{ all -> 0x0039 }
            r2.label = r8     // Catch:{ all -> 0x0039 }
            java.lang.Object r1 = r1.a(r2)     // Catch:{ all -> 0x0039 }
            if (r1 != r4) goto L_0x008f
            return r4
        L_0x008f:
            com.transsion.ad.monopoly.manager.AdSceneAssetsManager r1 = com.transsion.ad.monopoly.manager.AdSceneAssetsManager.f51516b     // Catch:{ all -> 0x0039 }
            r2.L$0 = r5     // Catch:{ all -> 0x0039 }
            r2.L$1 = r0     // Catch:{ all -> 0x0039 }
            r2.label = r7     // Catch:{ all -> 0x0039 }
            java.lang.Object r1 = r1.a(r2)     // Catch:{ all -> 0x0039 }
            if (r1 != r4) goto L_0x009e
            return r4
        L_0x009e:
            com.transsion.ad.ps.attribution.AttributionConsumeManager r1 = com.transsion.ad.ps.attribution.AttributionConsumeManager.f51535c     // Catch:{ all -> 0x0039 }
            r1.n()     // Catch:{ all -> 0x0039 }
            com.transsion.ad.strategy.c r1 = com.transsion.ad.strategy.c.f51588a     // Catch:{ all -> 0x0039 }
            boolean r1 = r1.a()     // Catch:{ all -> 0x0039 }
            if (r1 == 0) goto L_0x00c6
            com.transsion.ad.monopoly.manager.AdPlansRequestManager r1 = com.transsion.ad.monopoly.manager.AdPlansRequestManager.f51508a     // Catch:{ all -> 0x0039 }
            com.transsion.ad.monopoly.a r7 = new com.transsion.ad.monopoly.a     // Catch:{ all -> 0x0039 }
            r7.<init>(r0)     // Catch:{ all -> 0x0039 }
            r0 = 0
            r2.L$0 = r0     // Catch:{ all -> 0x0039 }
            r2.L$1 = r0     // Catch:{ all -> 0x0039 }
            r2.label = r6     // Catch:{ all -> 0x0039 }
            java.lang.Object r0 = r1.t(r5, r7, r2)     // Catch:{ all -> 0x0039 }
            if (r0 != r4) goto L_0x00c0
            return r4
        L_0x00c0:
            com.transsion.ad.ps.activate.PSActivateManager r0 = com.transsion.ad.ps.activate.PSActivateManager.f51529a     // Catch:{ all -> 0x0039 }
            r0.e()     // Catch:{ all -> 0x0039 }
            goto L_0x00da
        L_0x00c6:
            oi.a r10 = oi.a.f62864a     // Catch:{ all -> 0x0039 }
            java.lang.String r11 = "MonopolyAdManager --> init{} --> 未满足间隔，不请求ad/config接口"
            r14 = 6
            r15 = 0
            r12 = 0
            r13 = 0
            oi.a.c(r10, r11, r12, r13, r14, r15)     // Catch:{ all -> 0x0039 }
            if (r0 == 0) goto L_0x00da
            java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.a(r9)     // Catch:{ all -> 0x0039 }
            r0.invoke(r1)     // Catch:{ all -> 0x0039 }
        L_0x00da:
            java.util.concurrent.atomic.AtomicBoolean r0 = f51482b
            r0.set(r9)
            kotlin.Unit r0 = kotlin.Unit.f74408a
            return r0
        L_0x00e2:
            java.util.concurrent.atomic.AtomicBoolean r1 = f51482b
            r1.set(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.monopoly.MonopolyAdManager.b(java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
