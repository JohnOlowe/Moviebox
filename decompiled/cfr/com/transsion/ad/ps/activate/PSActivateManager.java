/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.ad.db.MbAdDatabase;
import com.transsion.ad.db.pslink.AppInstalledBean;
import com.transsion.ad.ps.activate.PSActivateManager$getRecentTwoHoursOpenAdList$1;
import com.transsion.ad.ps.activate.PSActivateManager$requestActivateAd$1;
import com.transsion.ad.ps.activate.PSActivateManager$saveAdCache$1;
import com.transsion.ad.ps.activate.PSActivateManager$special$$inlined$compareByDescending$1;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.ad.ps.installed.AppInstallManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class PSActivateManager {
    public static final PSActivateManager a;
    private static final PriorityBlockingQueue b;

    static {
        PriorityBlockingQueue priorityBlockingQueue = new PriorityBlockingQueue();
        a = priorityBlockingQueue;
        PSActivateManager$special$$inlined$compareByDescending$1 pSActivateManager$special$$inlined$compareByDescending$1 = new PSActivateManager$special$$inlined$compareByDescending$1();
        b = priorityBlockingQueue = new PriorityBlockingQueue(11, pSActivateManager$special$$inlined$compareByDescending$1);
    }

    private PSActivateManager() {
    }

    public final void a(PsActivateBean psActivateBean) {
        Intrinsics.h(psActivateBean, "bean");
        b.offer(psActivateBean);
    }

    public final PsActivateBean b() {
        return (PsActivateBean)b.poll();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object c(Continuation var1_1) {
        var2_2 = var1_1 instanceof PSActivateManager$getRecentTwoHoursOpenAdList$1;
        if (var2_2) {
            var3_3 /* !! */  = var1_1;
            var3_3 /* !! */  = (PSActivateManager$getRecentTwoHoursOpenAdList$1)var1_1;
            var4_4 = var3_3 /* !! */ .label;
            var5_5 = -1 << -1;
            var6_6 = var4_4 & var5_5;
            if (var6_6 != 0) {
                var3_3 /* !! */ .label = var4_4 -= var5_5;
lbl10:
                // 2 sources

                while (true) {
                    continue;
                    break;
                }
            }
        }
        var3_3 /* !! */  = new ArrayList<ArrayList<E>>(this, (Continuation)var1_1);
        ** while (true)
        var7_7 = var3_3 /* !! */ ;
        var1_1 = var3_3 /* !! */ .result;
        var3_3 /* !! */  = IntrinsicsKt.f();
        var4_4 = var7_7.label;
        var5_5 = 1;
        if (var4_4 == 0) ** GOTO lbl25
        if (var4_4 == var5_5) {
            ResultKt.b(var1_1);
        } else {
            var1_1 = new Iterator<T>("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl25:
            // 1 sources

            ResultKt.b(var1_1);
            var8_8 = AppInstallManager.a;
            var1_1 = Utils.a();
            var9_9 = "getApp(...)";
            Intrinsics.g(var1_1, var9_9);
            var7_7.label = var5_5;
            var10_10 = 0L;
            var12_11 = 2;
            var13_12 = var1_1;
            var1_1 = AppInstallManager.c((AppInstallManager)var8_8, var1_1, var10_10, var7_7, var12_11, null);
            if (var1_1 == var3_3 /* !! */ ) {
                return var3_3 /* !! */ ;
            }
        }
        var1_1 = (Iterable)var1_1;
        var4_4 = CollectionsKt.v((Iterable)var1_1, 10);
        var3_3 /* !! */  = new ArrayList<ArrayList<E>>(var4_4);
        var1_1 = var1_1.iterator();
        while ((var4_4 = (int)var1_1.hasNext()) != 0) {
            var8_8 = ((AppInstalledBean)var1_1.next()).getPackageName();
            var3_3 /* !! */ .add(var8_8);
        }
        var13_12 = new ArrayList<ArrayList<ArrayList<E>>>();
        var1_1 = var3_3 /* !! */ .iterator();
        while (var2_2 = var1_1.hasNext()) {
            var3_3 /* !! */  = var1_1.next();
            var8_8 = var3_3 /* !! */ ;
            var8_8 = (String)var3_3 /* !! */ ;
            var4_4 = (int)StringsKt.q0((CharSequence)var8_8);
            if (var4_4 != 0) continue;
            var13_12.add(var3_3 /* !! */ );
        }
        return CollectionsKt.s0(var13_12, ",", null, null, 0, null, null, 62, null);
    }

    public final boolean d() {
        return b.isEmpty() ^ true;
    }

    public final void e() {
        this.f(false);
    }

    public final void f(boolean bl) {
        n0 n02 = o0.a(y0.b());
        PSActivateManager$requestActivateAd$1 pSActivateManager$requestActivateAd$1 = new PSActivateManager$requestActivateAd$1(bl, null);
        i.d(n02, null, null, pSActivateManager$requestActivateAd$1, 3, null);
    }

    /*
     * Unable to fully structure code
     */
    public final Object g(List var1_1, Continuation var2_2) {
        block8: {
            block6: {
                block7: {
                    var3_3 = var2_2 instanceof PSActivateManager$saveAdCache$1;
                    if (!var3_3) ** GOTO lbl-1000
                    var4_4 = var2_2;
                    var4_4 = (PSActivateManager$saveAdCache$1)var2_2;
                    var5_5 = var4_4.label;
                    var6_6 = -1 << -1;
                    var7_7 = var5_5 & var6_6;
                    if (var7_7 != 0) {
                        var4_4.label = var5_5 -= var6_6;
                    } else lbl-1000:
                    // 2 sources

                    {
                        var4_4 = new PSActivateManager$saveAdCache$1(this, (Continuation)var2_2);
                    }
                    var2_2 = var4_4.result;
                    var8_8 = IntrinsicsKt.f();
                    var6_6 = var4_4.label;
                    var7_7 = 1;
                    if (var6_6 == 0) break block6;
                    if (var6_6 != var7_7) break block7;
                    var1_1 = (PsActivateBean)var4_4.L$1;
                    var9_9 = (Iterator<T>)var4_4.L$0;
                    ResultKt.b(var2_2);
                    ** GOTO lbl-1000
                }
                var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw var1_1;
            }
            ResultKt.b(var2_2);
            var2_2 = PSActivateManager.b;
            var2_2.clear();
            if (var1_1 != null) {
                var1_1 = ((Iterable)var1_1).iterator();
                var9_9 = var1_1;
                while (var10_10 = var9_9.hasNext()) {
                    var1_1 = (PsActivateBean)var9_9.next();
                    var2_2 = MbAdDatabase.p;
                    var11_11 = Utils.a();
                    var12_12 = "getApp(...)";
                    Intrinsics.g(var11_11, var12_12);
                    var2_2 = var2_2.b((Context)var11_11).w0();
                    var11_11 = var1_1.getPackageName();
                    if (var11_11 == null) {
                        var11_11 = "";
                    }
                    var4_4.L$0 = var9_9;
                    var4_4.L$1 = var1_1;
                    var4_4.label = var7_7;
                    if ((var2_2 = var2_2.b((String)var11_11, var4_4)) == var8_8) {
                        return var8_8;
                    } else {
                        ** GOTO lbl-1000
                    }
                }
            }
            break block8;
lbl-1000:
            // 3 sources

            {
                var2_2 = (AppInstalledBean)var2_2;
                var2_2 = var2_2 != null ? var2_2.getECPM() : null;
                var1_1.setECPM((Double)var2_2);
                var2_2 = PSActivateManager.b;
                var2_2.add(var1_1);
                continue;
            }
        }
        return Unit.a;
    }
}

