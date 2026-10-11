package com.transsion.home.view;

import com.transsion.baselib.report.launch.b;
import hj.i;
import java.util.HashMap;

/* compiled from: source */
public final class g {

    /* renamed from: a  reason: collision with root package name */
    public static final g f54866a = new g();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f54867b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f54868c = 8;

    private g() {
    }

    private final void c() {
        HashMap hashMap = new HashMap();
        hashMap.put("click", "search");
        i.f61672a.p("guide", hashMap);
    }

    public final boolean a() {
        return f54867b;
    }

    public final void b(boolean z10) {
        b.f1681a.b().putBoolean("search_guide", true);
        if (z10) {
            c();
        }
    }

    public final void d() {
        f54867b = false;
    }

    public final void e(boolean z10) {
        f54867b = z10;
    }
}
