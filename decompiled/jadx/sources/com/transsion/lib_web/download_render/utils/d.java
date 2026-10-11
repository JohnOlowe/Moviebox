package com.transsion.lib_web.download_render.utils;

import gm.i;
import nh.m;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f55145a = new d();

    /* renamed from: b  reason: collision with root package name */
    private static boolean f55146b;

    private d() {
    }

    public final boolean a() {
        return f55146b;
    }

    public final void b() {
        i.f61582a.a("DR_", "net connected");
        f55146b = true;
    }

    public final void c() {
        i.f61582a.a("DR_", "net disConnected");
        f55146b = false;
    }

    public final void d() {
        boolean z10;
        if (m.f34545a.b() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        f55146b = z10;
    }
}
