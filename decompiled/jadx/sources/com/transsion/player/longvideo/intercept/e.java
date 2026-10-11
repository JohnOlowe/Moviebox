package com.transsion.player.longvideo.intercept;

import com.therouter.TheRouter;
import com.transsion.baselib.report.launch.b;
import com.transsion.memberapi.IPremiumApi;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import ti.p;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f57012a = new e();

    private e() {
    }

    public final void a() {
        b bVar = b.f1681a;
        bVar.b().putString("Nxib7sg2tb5K4j6W", p.f63667a.c());
        bVar.b().putInt("wq7I447J58315o5d", bVar.b().getInt("wq7I447J58315o5d", 0) + 1);
    }

    public final int b() {
        b bVar = b.f1681a;
        if (Intrinsics.c(bVar.b().getString("Nxib7sg2tb5K4j6W", ""), p.f63667a.c())) {
            return bVar.b().getInt("wq7I447J58315o5d", 0);
        }
        bVar.b().putInt("wq7I447J58315o5d", 0);
        return 0;
    }

    public final boolean c() {
        int i11;
        int b11 = b();
        IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
        if (iPremiumApi != null) {
            i11 = iPremiumApi.x();
        } else {
            i11 = 0;
        }
        a.C0299a.f(a.f27369a, "premium_p", "PlaybackFreeTimesManager --> hasFreePlaybackTimes() --> freeTimesCount = " + b11 + " --> freePlaybackTimes = " + i11, false, 4, (Object) null);
        if (i11 > b11) {
            return true;
        }
        return false;
    }
}
