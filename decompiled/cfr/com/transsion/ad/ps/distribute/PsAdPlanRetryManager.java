/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.distribute;

import android.os.SystemClock;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.ps.distribute.PsAdPlanRetryManager$retry$1;
import com.transsion.ad.scene.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oi.a;

public final class PsAdPlanRetryManager {
    public static final PsAdPlanRetryManager a;
    private static long b;

    static {
        PsAdPlanRetryManager psAdPlanRetryManager;
        a = psAdPlanRetryManager = new PsAdPlanRetryManager();
    }

    private PsAdPlanRetryManager() {
    }

    private final String a() {
        String string2 = PsAdPlanRetryManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void b(AdPlans adPlans2) {
        long l8 = SystemClock.elapsedRealtime();
        long l9 = b;
        Object object = com.transsion.ad.scene.b.a;
        int n8 = ((b)object).f();
        long l10 = (l8 -= l9) - (l9 = (long)n8);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            return;
        }
        b = SystemClock.elapsedRealtime();
        object = oi.a.a;
        String string2 = this.a();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(" --> retry() --> PS \u76f4\u6295\u7684\u865a\u62df\u8ba1\u5212 --> \u65e0\u5546\u5355\u91cd\u8bd5 --> \u8bf7\u6c42PS\u5546\u5355\u63a5\u53e3");
        String string3 = ((StringBuilder)object2).toString();
        oi.a.k((a)object, string3, 5, false, 4, null);
        object2 = o0.a(y0.b());
        PsAdPlanRetryManager$retry$1 psAdPlanRetryManager$retry$1 = new PsAdPlanRetryManager$retry$1(adPlans2, null);
        i.d((n0)object2, null, null, psAdPlanRetryManager$retry$1, 3, null);
    }
}

