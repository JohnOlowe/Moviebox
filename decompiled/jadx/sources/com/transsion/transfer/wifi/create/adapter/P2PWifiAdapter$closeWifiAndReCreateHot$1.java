package com.transsion.transfer.wifi.create.adapter;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.n0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$closeWifiAndReCreateHot$1", f = "P2PWifiAdapter.kt", l = {311, 313, 317, 327, 328, 330}, m = "invokeSuspend")
/* compiled from: source */
final class P2PWifiAdapter$closeWifiAndReCreateHot$1 extends SuspendLambda implements Function2<n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $retryCount;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ P2PWifiAdapter this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    P2PWifiAdapter$closeWifiAndReCreateHot$1(Ref.IntRef intRef, P2PWifiAdapter p2PWifiAdapter, Continuation<? super P2PWifiAdapter$closeWifiAndReCreateHot$1> continuation) {
        super(2, continuation);
        this.$retryCount = intRef;
        this.this$0 = p2PWifiAdapter;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new P2PWifiAdapter$closeWifiAndReCreateHot$1(this.$retryCount, this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0073, code lost:
        com.transsion.transfer.wifi.util.WifiUtils.f68095a.m().setWifiEnabled(true);
        r11.L$0 = r7;
        r11.L$1 = r1;
        r11.label = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0088, code lost:
        if (kotlinx.coroutines.u0.a(100, r11) != r0) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008a, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008b, code lost:
        r12 = com.transsion.transfer.wifi.util.WifiUtils.f68095a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0097, code lost:
        if (r12.m().isWifiEnabled() != false) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x009b, code lost:
        if (r7.element > 5) goto L_0x00ba;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x009d, code lost:
        r11.L$0 = r7;
        r11.L$1 = r1;
        r11.label = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00a8, code lost:
        if (kotlinx.coroutines.u0.a(200, r11) != r0) goto L_0x00ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00aa, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ab, code lost:
        com.transsion.transfer.wifi.util.WifiUtils.f68095a.m().setWifiEnabled(true);
        r7.element++;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ba, code lost:
        com.transsion.transfer.wifi.util.g.b(com.transsion.transfer.wifi.util.g.f68105a, r1.b() + " --> 关闭wifi，重启wifi后重新创建WIFI热点 -- wifiEnable = " + r12.m().isWifiEnabled(), false, 2, (java.lang.Object) null);
        r11.L$0 = r1;
        r11.L$1 = null;
        r11.label = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ea, code lost:
        if (kotlinx.coroutines.u0.a(200, r11) != r0) goto L_0x00ed;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00ec, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ed, code lost:
        r11.L$0 = null;
        r11.label = 5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00f5, code lost:
        if (r1.a(r11) != r0) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00f7, code lost:
        return r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f8, code lost:
        r12 = kotlin.Result.m1constructorimpl(kotlin.Unit.f74408a);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r1 = r11.label
            r2 = 5
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 0
            switch(r1) {
                case 0: goto L_0x0051;
                case 1: goto L_0x0045;
                case 2: goto L_0x0039;
                case 3: goto L_0x002c;
                case 4: goto L_0x0023;
                case 5: goto L_0x001b;
                case 6: goto L_0x0016;
                default: goto L_0x000e;
            }
        L_0x000e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0016:
            kotlin.ResultKt.b(r12)
            goto L_0x0120
        L_0x001b:
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0020 }
            goto L_0x00f8
        L_0x0020:
            r12 = move-exception
            goto L_0x00ff
        L_0x0023:
            java.lang.Object r1 = r11.L$0
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter r1 = (com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter) r1
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0020 }
            goto L_0x00ed
        L_0x002c:
            java.lang.Object r1 = r11.L$1
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter r1 = (com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter) r1
            java.lang.Object r7 = r11.L$0
            kotlin.jvm.internal.Ref$IntRef r7 = (kotlin.jvm.internal.Ref.IntRef) r7
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0020 }
            goto L_0x00ab
        L_0x0039:
            java.lang.Object r1 = r11.L$1
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter r1 = (com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter) r1
            java.lang.Object r7 = r11.L$0
            kotlin.jvm.internal.Ref$IntRef r7 = (kotlin.jvm.internal.Ref.IntRef) r7
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0020 }
            goto L_0x008b
        L_0x0045:
            java.lang.Object r1 = r11.L$1
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter r1 = (com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter) r1
            java.lang.Object r7 = r11.L$0
            kotlin.jvm.internal.Ref$IntRef r7 = (kotlin.jvm.internal.Ref.IntRef) r7
            kotlin.ResultKt.b(r12)     // Catch:{ all -> 0x0020 }
            goto L_0x0073
        L_0x0051:
            kotlin.ResultKt.b(r12)
            kotlin.jvm.internal.Ref$IntRef r12 = r11.$retryCount
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter r1 = r11.this$0
            kotlin.Result$Companion r7 = kotlin.Result.Companion     // Catch:{ all -> 0x0020 }
            com.transsion.transfer.wifi.util.WifiUtils r7 = com.transsion.transfer.wifi.util.WifiUtils.f68095a     // Catch:{ all -> 0x0020 }
            android.net.wifi.WifiManager r7 = r7.m()     // Catch:{ all -> 0x0020 }
            r7.setWifiEnabled(r4)     // Catch:{ all -> 0x0020 }
            r11.L$0 = r12     // Catch:{ all -> 0x0020 }
            r11.L$1 = r1     // Catch:{ all -> 0x0020 }
            r11.label = r5     // Catch:{ all -> 0x0020 }
            r7 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r7 = kotlinx.coroutines.u0.a(r7, r11)     // Catch:{ all -> 0x0020 }
            if (r7 != r0) goto L_0x0072
            return r0
        L_0x0072:
            r7 = r12
        L_0x0073:
            com.transsion.transfer.wifi.util.WifiUtils r12 = com.transsion.transfer.wifi.util.WifiUtils.f68095a     // Catch:{ all -> 0x0020 }
            android.net.wifi.WifiManager r12 = r12.m()     // Catch:{ all -> 0x0020 }
            r12.setWifiEnabled(r5)     // Catch:{ all -> 0x0020 }
            r11.L$0 = r7     // Catch:{ all -> 0x0020 }
            r11.L$1 = r1     // Catch:{ all -> 0x0020 }
            r11.label = r3     // Catch:{ all -> 0x0020 }
            r8 = 100
            java.lang.Object r12 = kotlinx.coroutines.u0.a(r8, r11)     // Catch:{ all -> 0x0020 }
            if (r12 != r0) goto L_0x008b
            return r0
        L_0x008b:
            com.transsion.transfer.wifi.util.WifiUtils r12 = com.transsion.transfer.wifi.util.WifiUtils.f68095a     // Catch:{ all -> 0x0020 }
            android.net.wifi.WifiManager r8 = r12.m()     // Catch:{ all -> 0x0020 }
            boolean r8 = r8.isWifiEnabled()     // Catch:{ all -> 0x0020 }
            r9 = 200(0xc8, double:9.9E-322)
            if (r8 != 0) goto L_0x00ba
            int r8 = r7.element     // Catch:{ all -> 0x0020 }
            if (r8 > r2) goto L_0x00ba
            r11.L$0 = r7     // Catch:{ all -> 0x0020 }
            r11.L$1 = r1     // Catch:{ all -> 0x0020 }
            r12 = 3
            r11.label = r12     // Catch:{ all -> 0x0020 }
            java.lang.Object r12 = kotlinx.coroutines.u0.a(r9, r11)     // Catch:{ all -> 0x0020 }
            if (r12 != r0) goto L_0x00ab
            return r0
        L_0x00ab:
            com.transsion.transfer.wifi.util.WifiUtils r12 = com.transsion.transfer.wifi.util.WifiUtils.f68095a     // Catch:{ all -> 0x0020 }
            android.net.wifi.WifiManager r12 = r12.m()     // Catch:{ all -> 0x0020 }
            r12.setWifiEnabled(r5)     // Catch:{ all -> 0x0020 }
            int r12 = r7.element     // Catch:{ all -> 0x0020 }
            int r12 = r12 + r5
            r7.element = r12     // Catch:{ all -> 0x0020 }
            goto L_0x008b
        L_0x00ba:
            com.transsion.transfer.wifi.util.g r5 = com.transsion.transfer.wifi.util.g.f68105a     // Catch:{ all -> 0x0020 }
            java.lang.String r7 = r1.b()     // Catch:{ all -> 0x0020 }
            android.net.wifi.WifiManager r12 = r12.m()     // Catch:{ all -> 0x0020 }
            boolean r12 = r12.isWifiEnabled()     // Catch:{ all -> 0x0020 }
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0020 }
            r8.<init>()     // Catch:{ all -> 0x0020 }
            r8.append(r7)     // Catch:{ all -> 0x0020 }
            java.lang.String r7 = " --> 关闭wifi，重启wifi后重新创建WIFI热点 -- wifiEnable = "
            r8.append(r7)     // Catch:{ all -> 0x0020 }
            r8.append(r12)     // Catch:{ all -> 0x0020 }
            java.lang.String r12 = r8.toString()     // Catch:{ all -> 0x0020 }
            com.transsion.transfer.wifi.util.g.b(r5, r12, r4, r3, r6)     // Catch:{ all -> 0x0020 }
            r11.L$0 = r1     // Catch:{ all -> 0x0020 }
            r11.L$1 = r6     // Catch:{ all -> 0x0020 }
            r12 = 4
            r11.label = r12     // Catch:{ all -> 0x0020 }
            java.lang.Object r12 = kotlinx.coroutines.u0.a(r9, r11)     // Catch:{ all -> 0x0020 }
            if (r12 != r0) goto L_0x00ed
            return r0
        L_0x00ed:
            r11.L$0 = r6     // Catch:{ all -> 0x0020 }
            r11.label = r2     // Catch:{ all -> 0x0020 }
            java.lang.Object r12 = r1.a(r11)     // Catch:{ all -> 0x0020 }
            if (r12 != r0) goto L_0x00f8
            return r0
        L_0x00f8:
            kotlin.Unit r12 = kotlin.Unit.f74408a     // Catch:{ all -> 0x0020 }
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)     // Catch:{ all -> 0x0020 }
            goto L_0x0109
        L_0x00ff:
            kotlin.Result$Companion r1 = kotlin.Result.Companion
            java.lang.Object r12 = kotlin.ResultKt.a(r12)
            java.lang.Object r12 = kotlin.Result.m1constructorimpl(r12)
        L_0x0109:
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter r1 = r11.this$0
            java.lang.Throwable r12 = kotlin.Result.m4exceptionOrNullimpl(r12)
            if (r12 != 0) goto L_0x0112
            goto L_0x0120
        L_0x0112:
            r11.L$0 = r6
            r11.L$1 = r6
            r12 = 6
            r11.label = r12
            java.lang.Object r12 = r1.a(r11)
            if (r12 != r0) goto L_0x0120
            return r0
        L_0x0120:
            kotlin.Unit r12 = kotlin.Unit.f74408a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$closeWifiAndReCreateHot$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(n0 n0Var, Continuation<? super Unit> continuation) {
        return ((P2PWifiAdapter$closeWifiAndReCreateHot$1) create(n0Var, continuation)).invokeSuspend(Unit.f74408a);
    }
}
