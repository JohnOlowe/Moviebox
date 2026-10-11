/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui.longvideo;

import ao.e;
import bo.d;
import com.transsion.player.enum.ScaleMode;
import com.transsion.player.orplayer.g$b;
import com.transsion.player.ui.longvideo.a;
import ko.e0;
import kotlin.jvm.internal.Intrinsics;

public abstract class a$a {
    public static boolean a(a a9, e e9) {
        Intrinsics.h(e9, "mediaSource");
        return g$b.a(a9, e9);
    }

    public static void b(a a9) {
        g$b.d(a9);
    }

    public static e c(a a9) {
        return g$b.f(a9);
    }

    public static int d(a a9) {
        return g$b.k(a9);
    }

    public static int e(a a9) {
        return g$b.l(a9);
    }

    public static boolean f(a a9) {
        return g$b.m(a9);
    }

    public static boolean g(a a9) {
        return g$b.n(a9);
    }

    public static void h(a a9, String string2) {
        g$b.o(a9, string2);
    }

    public static boolean i(a a9, e e9) {
        Intrinsics.h(e9, "mediaSource");
        return g$b.p(a9, e9);
    }

    public static void j(a a9, String string2, long l8) {
        Intrinsics.h(string2, "uuid");
        g$b.s(a9, string2, l8);
    }

    public static void k(a a9) {
        g$b.t(a9);
    }

    public static void l(a a9, e0 e02) {
        Intrinsics.h(e02, "listener");
        g$b.u(a9, e02);
    }

    public static void m(a a9, boolean bl) {
        g$b.v(a9, bl);
    }

    public static void n(a a9, d d9) {
        Intrinsics.h(d9, "vodConfig");
        g$b.w(a9, d9);
    }

    public static void o(a a9, ScaleMode scaleMode) {
        Intrinsics.h((Object)scaleMode, "scaleMode");
        g$b.x(a9, scaleMode);
    }
}

