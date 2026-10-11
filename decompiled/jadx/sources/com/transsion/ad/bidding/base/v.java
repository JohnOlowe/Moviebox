package com.transsion.ad.bidding.base;

/* compiled from: source */
public final class v {

    /* renamed from: a  reason: collision with root package name */
    public static final v f51251a = new v();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f51252b;

    private v() {
    }

    public final boolean a(int i11) {
        if (i11 == 3 || i11 == 4 || i11 == 5) {
            return true;
        }
        return false;
    }

    public final boolean b() {
        return f51252b;
    }

    public final void c() {
        f51252b = false;
    }

    public final void d() {
        f51252b = true;
    }
}
