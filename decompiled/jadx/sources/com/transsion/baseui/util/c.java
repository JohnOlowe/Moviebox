package com.transsion.baseui.util;

import android.os.SystemClock;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f52699a = new c();

    /* renamed from: b  reason: collision with root package name */
    private static long f52700b;

    /* renamed from: c  reason: collision with root package name */
    private static int f52701c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f52702d = 8;

    private c() {
    }

    public final boolean a(int i11, long j11) {
        if (f52701c != i11) {
            f52701c = i11;
            f52700b = SystemClock.elapsedRealtime();
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - f52700b <= j11) {
            return true;
        }
        f52701c = i11;
        f52700b = elapsedRealtime;
        return false;
    }
}
