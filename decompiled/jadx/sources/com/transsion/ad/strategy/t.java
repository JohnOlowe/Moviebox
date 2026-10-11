package com.transsion.ad.strategy;

/* compiled from: source */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f51606a = new t();

    /* renamed from: b  reason: collision with root package name */
    private static Boolean f51607b;

    private t() {
    }

    public final boolean a() {
        if (f51607b == null) {
            f51607b = Boolean.valueOf(f.f51590a.c().getBoolean("mmkv_key_teen_mode", false));
        }
        Boolean bool = f51607b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void b(boolean z10) {
        f.f51590a.c().putBoolean("mmkv_key_teen_mode", z10);
        f51607b = Boolean.valueOf(z10);
    }
}
