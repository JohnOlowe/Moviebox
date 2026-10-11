package com.transsion.ad.strategy;

import android.os.SystemClock;
import com.transsion.ad.scene.b;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f51588a = new c();

    private c() {
    }

    public final boolean a() {
        int a11 = b.f51560a.a();
        if (a11 <= 0) {
            return true;
        }
        long j11 = f.f51590a.c().getLong("ad_config_last_request_time", -1);
        if (j11 > 0 && SystemClock.elapsedRealtime() - j11 < ((long) a11) * 1000) {
            return false;
        }
        return true;
    }

    public final void b() {
        f.f51590a.c().putLong("ad_config_last_request_time", SystemClock.elapsedRealtime());
    }
}
