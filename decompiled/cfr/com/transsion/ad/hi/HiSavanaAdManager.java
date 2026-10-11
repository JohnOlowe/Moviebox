/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.hi;

import android.app.ActivityManager;
import android.app.Application;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.MBAd;
import com.transsion.ad.hi.HiSavanaAdManager$initHiAdSdk$2;
import com.transsion.ad.hi.HiSavanaAdManager$onInitSuccess$1;
import com.transsion.ad.hi.a;
import ih.b;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.u0;
import kotlinx.coroutines.y0;

public final class HiSavanaAdManager {
    public static final HiSavanaAdManager a;
    private static AtomicBoolean b;
    private static AtomicBoolean c;
    private static final Set d;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        a = linkedHashSet;
        linkedHashSet = new LinkedHashSet(false);
        b = linkedHashSet;
        linkedHashSet = new LinkedHashSet(false);
        c = linkedHashSet;
        d = linkedHashSet = new LinkedHashSet();
    }

    private HiSavanaAdManager() {
    }

    public static final /* synthetic */ String a(HiSavanaAdManager hiSavanaAdManager) {
        return hiSavanaAdManager.f();
    }

    public static final /* synthetic */ AtomicBoolean b() {
        return c;
    }

    public static final /* synthetic */ AtomicBoolean c() {
        return b;
    }

    public static final /* synthetic */ Object d(HiSavanaAdManager hiSavanaAdManager, Continuation continuation) {
        return hiSavanaAdManager.j(continuation);
    }

    private final String f() {
        String string2 = HiSavanaAdManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final boolean h() {
        Object object = ih.b.a;
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        object = ((b)object).k(application);
        long l8 = ((ActivityManager.MemoryInfo)object).totalMem;
        com.transsion.ad.scene.b b9 = com.transsion.ad.scene.b.a;
        float f9 = b9.d();
        double d9 = l8;
        int n8 = 0x40000000;
        double d10 = n8;
        double d11 = f9;
        double d12 = d9 - (d10 *= d11);
        double d13 = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
        if (d13 <= 0) {
            d13 = 1.0;
        } else {
            d13 = 0.0;
            object = null;
        }
        return (boolean)d13;
    }

    /*
     * Unable to fully structure code
     */
    private final Object j(Continuation var1_1) {
        var2_2 = var1_1 instanceof HiSavanaAdManager$onInitSuccess$1;
        if (!var2_2) ** GOTO lbl-1000
        var3_3 = var1_1;
        var3_3 = (HiSavanaAdManager$onInitSuccess$1)var1_1;
        var4_4 = var3_3.label;
        var5_5 = -1 << -1;
        var6_6 = var4_4 & var5_5;
        if (var6_6 != 0) {
            var3_3.label = var4_4 -= var5_5;
        } else lbl-1000:
        // 2 sources

        {
            var3_3 = new HiSavanaAdManager$onInitSuccess$1(this, (Continuation)var1_1);
        }
        var1_1 = var3_3.result;
        var7_7 = IntrinsicsKt.f();
        var5_5 = var3_3.label;
        var6_6 = 1;
        if (var5_5 == 0) ** GOTO lbl22
        if (var5_5 == var6_6) {
            ResultKt.b(var1_1);
        } else {
            var1_1 = new Object("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl22:
            // 1 sources

            ResultKt.b(var1_1);
            var1_1 = MBAd.a.c();
            if (var1_1 != null && !(var8_8 = var1_1.k())) {
                var3_3.label = var6_6;
                var9_9 = 5000L;
                var1_1 = u0.a(var9_9, (Continuation)var3_3);
                if (var1_1 == var7_7) {
                    return var7_7;
                }
            } else {
                var11_10 = oi.a.a;
                var1_1 = this.f();
                var3_3 = new StringBuilder();
                var3_3.append((String)var1_1);
                var1_1 = " --> initHiAdSdk() --> complete -- \u5a92\u4f53\u53d6\u6d88\u5ef6\u65f6";
                var3_3.append((String)var1_1);
                var12_11 = var3_3.toString();
                var13_12 = 6;
                oi.a.c(var11_10, var12_11, 0, false, var13_12, null);
            }
        }
        HiSavanaAdManager.c.set((boolean)var6_6);
        var11_10 = oi.a.a;
        var1_1 = this.f();
        var3_3 = HiSavanaAdManager.c;
        var2_2 = var3_3.get();
        var7_7 = new StringBuilder();
        var7_7.append((String)var1_1);
        var7_7.append(" --> initHiAdSdk() --> complete -- isInitialized = ");
        var7_7.append(var2_2);
        var12_11 = var7_7.toString();
        var13_12 = 6;
        oi.a.c(var11_10, var12_11, 0, false, var13_12, null);
        var1_1 = ((Iterable)HiSavanaAdManager.d).iterator();
        while (var2_2 = var1_1.hasNext()) {
            var3_3 = (a)var1_1.next();
            var3_3.onInitSuccess();
        }
        return Unit.a;
    }

    public final void e(a a9) {
        Intrinsics.h(a9, "listener");
        d.add(a9);
    }

    public final Object g(String object, boolean bl, boolean bl2, Continuation continuation) {
        Object object2;
        boolean bl3 = this.h();
        if (bl3) {
            oi.a a9 = oi.a.a;
            object = this.f();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> initHiAdSdk() --> 2g & \u5f00\u5173\u4e0d\u6253\u5f00\u76f4\u63a5\u5173\u95edsdk\u521d\u59cb\u5316");
            String string2 = stringBuilder.toString();
            oi.a.c(a9, string2, 6, false, 4, null);
            return Unit.a;
        }
        Object object3 = b;
        Object object4 = null;
        boolean bl4 = true;
        bl3 = ((AtomicBoolean)object3).compareAndSet(false, bl4);
        if (!bl3) {
            object4 = oi.a.a;
            object = this.f();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(" --> initHiAdSdk() --> isInitializing == true");
            String string3 = stringBuilder.toString();
            oi.a.c((oi.a)object4, string3, 6, false, 4, null);
            return Unit.a;
        }
        object3 = y0.b();
        bl4 = false;
        Object var8_13 = null;
        object4 = new HiSavanaAdManager$initHiAdSdk$2((String)object, bl2, bl, null);
        if ((object = i.g((CoroutineContext)object3, (Function2)object4, continuation)) == (object2 = IntrinsicsKt.f())) {
            return object;
        }
        return Unit.a;
    }

    public final boolean i() {
        return c.get();
    }

    public final void k(a a9) {
        Intrinsics.h(a9, "listener");
        Set set = d;
        boolean bl = set.isEmpty();
        if (bl) {
            return;
        }
        bl = set.contains(a9);
        if (bl) {
            set.remove(a9);
        }
    }
}

