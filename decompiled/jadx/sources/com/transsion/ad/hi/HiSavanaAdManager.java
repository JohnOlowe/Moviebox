package com.transsion.ad.hi;

import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import ih.b;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.y0;
import oi.a;

/* compiled from: source */
public final class HiSavanaAdManager {

    /* renamed from: a  reason: collision with root package name */
    public static final HiSavanaAdManager f51475a = new HiSavanaAdManager();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static AtomicBoolean f51476b = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static AtomicBoolean f51477c = new AtomicBoolean(false);

    /* renamed from: d  reason: collision with root package name */
    private static final Set f51478d = new LinkedHashSet();

    private HiSavanaAdManager() {
    }

    /* access modifiers changed from: private */
    public final String f() {
        String simpleName = HiSavanaAdManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    private final boolean h() {
        b bVar = b.f2362a;
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        if (((double) bVar.k(a11).totalMem) <= ((double) 1073741824) * ((double) com.transsion.ad.scene.b.f51560a.d())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x00a5 A[LOOP:0: B:21:0x009f->B:23:0x00a5, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object j(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.transsion.ad.hi.HiSavanaAdManager$onInitSuccess$1
            if (r0 == 0) goto L_0x0013
            r0 = r11
            com.transsion.ad.hi.HiSavanaAdManager$onInitSuccess$1 r0 = (com.transsion.ad.hi.HiSavanaAdManager$onInitSuccess$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.ad.hi.HiSavanaAdManager$onInitSuccess$1 r0 = new com.transsion.ad.hi.HiSavanaAdManager$onInitSuccess$1
            r0.<init>(r10, r11)
        L_0x0018:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0031
            if (r2 != r3) goto L_0x0029
            kotlin.ResultKt.b(r11)
            goto L_0x006b
        L_0x0029:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0031:
            kotlin.ResultKt.b(r11)
            com.transsion.ad.MBAd r11 = com.transsion.ad.MBAd.f51109a
            com.transsion.ad.MBAd$a r11 = r11.c()
            if (r11 == 0) goto L_0x004d
            boolean r11 = r11.k()
            if (r11 != 0) goto L_0x004d
            r0.label = r3
            r4 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r11 = kotlinx.coroutines.u0.a(r4, r0)
            if (r11 != r1) goto L_0x006b
            return r1
        L_0x004d:
            oi.a r4 = oi.a.f62864a
            java.lang.String r11 = r10.f()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r11)
            java.lang.String r11 = " --> initHiAdSdk() --> complete -- 媒体取消延时"
            r0.append(r11)
            java.lang.String r5 = r0.toString()
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            oi.a.c(r4, r5, r6, r7, r8, r9)
        L_0x006b:
            java.util.concurrent.atomic.AtomicBoolean r11 = f51477c
            r11.set(r3)
            oi.a r4 = oi.a.f62864a
            java.lang.String r11 = r10.f()
            java.util.concurrent.atomic.AtomicBoolean r0 = f51477c
            boolean r0 = r0.get()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r11)
            java.lang.String r11 = " --> initHiAdSdk() --> complete -- isInitialized = "
            r1.append(r11)
            r1.append(r0)
            java.lang.String r5 = r1.toString()
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            oi.a.c(r4, r5, r6, r7, r8, r9)
            java.util.Set r11 = f51478d
            java.lang.Iterable r11 = (java.lang.Iterable) r11
            java.util.Iterator r11 = r11.iterator()
        L_0x009f:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x00af
            java.lang.Object r0 = r11.next()
            com.transsion.ad.hi.a r0 = (com.transsion.ad.hi.a) r0
            r0.onInitSuccess()
            goto L_0x009f
        L_0x00af:
            kotlin.Unit r11 = kotlin.Unit.f74408a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ad.hi.HiSavanaAdManager.j(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void e(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        f51478d.add(aVar);
    }

    public final Object g(String str, boolean z10, boolean z11, Continuation continuation) {
        if (h()) {
            a aVar = a.f62864a;
            String f11 = f();
            a.c(aVar, f11 + " --> initHiAdSdk() --> 2g & 开关不打开直接关闭sdk初始化", 6, false, 4, (Object) null);
            return Unit.f74408a;
        } else if (!f51476b.compareAndSet(false, true)) {
            a aVar2 = a.f62864a;
            String f12 = f();
            a.c(aVar2, f12 + " --> initHiAdSdk() --> isInitializing == true", 6, false, 4, (Object) null);
            return Unit.f74408a;
        } else {
            Object g11 = i.g(y0.b(), new HiSavanaAdManager$initHiAdSdk$2(str, z11, z10, (Continuation<? super HiSavanaAdManager$initHiAdSdk$2>) null), continuation);
            if (g11 == IntrinsicsKt.f()) {
                return g11;
            }
            return Unit.f74408a;
        }
    }

    public final boolean i() {
        return f51477c.get();
    }

    public final void k(a aVar) {
        Intrinsics.h(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        Set set = f51478d;
        if (!set.isEmpty() && set.contains(aVar)) {
            set.remove(aVar);
        }
    }
}
