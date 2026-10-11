package com.transsion.baseui.util;

import oh.b;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f52711a = new i();

    /* renamed from: b  reason: collision with root package name */
    private static long f52712b;

    /* renamed from: c  reason: collision with root package name */
    private static long f52713c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f52714d = 8;

    private i() {
    }

    public final String a(long j11) {
        long currentTimeMillis = (System.currentTimeMillis() - f52713c) / ((long) 1000);
        if (currentTimeMillis <= 0) {
            currentTimeMillis = 1;
        }
        f52713c = System.currentTimeMillis();
        long j12 = (j11 - f52712b) / currentTimeMillis;
        f52712b = j11;
        if (j12 <= 0) {
            return "0KB/s";
        }
        String a11 = b.a(j12, 1);
        return a11 + "/s";
    }
}
