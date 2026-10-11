/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.util;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class i {
    public static final i a;
    private static String b;
    private static long c;
    private static boolean d;
    private static boolean e;
    private static boolean f;
    private static String g;
    private static final ConcurrentHashMap h;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        concurrentHashMap = "";
        b = concurrentHashMap;
        g = concurrentHashMap;
        h = concurrentHashMap = new ConcurrentHashMap();
    }

    private i() {
    }

    public final Map a() {
        LinkedHashMap linkedHashMap;
        boolean bl = d;
        if (bl) {
            linkedHashMap = "6";
            this.c((String)((Object)linkedHashMap));
        }
        linkedHashMap = new LinkedHashMap();
        ConcurrentHashMap concurrentHashMap = h;
        linkedHashMap.putAll(concurrentHashMap);
        concurrentHashMap.clear();
        e = false;
        f = false;
        return linkedHashMap;
    }

    public final void b(String string2) {
        CharSequence charSequence = "step";
        Intrinsics.h(string2, (String)charSequence);
        boolean bl = d;
        if (!bl) {
            return;
        }
        charSequence = g;
        bl = Intrinsics.c(charSequence, string2);
        if (bl) {
            return;
        }
        charSequence = "4";
        bl = Intrinsics.c(string2, charSequence);
        boolean bl2 = true;
        if (bl) {
            bl = e;
            if (bl) {
                return;
            }
            e = bl2;
        }
        if (bl = Intrinsics.c(string2, charSequence = "3")) {
            bl = f;
            if (bl) {
                return;
            }
            f = bl2;
        }
        g = string2;
        Object object = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("logPoint, step = ");
        ((StringBuilder)charSequence).append(string2);
        Object object2 = ((StringBuilder)charSequence).toString();
        a$a.f((a$a)object, "DownloadProxyLog", (String)object2, false, 4, null);
        long l8 = System.currentTimeMillis();
        object = h;
        String string3 = b;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("delay_step_");
        ((StringBuilder)object2).append(string3);
        ((StringBuilder)object2).append("_");
        ((StringBuilder)object2).append(string2);
        string3 = ((StringBuilder)object2).toString();
        long l9 = c;
        object2 = l8 - l9;
        object.put(string3, object2);
        b = string2;
        c = l8;
    }

    public final void c(String string2) {
        Intrinsics.h(string2, "step");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onFinish, step = ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.v(a$a, "DownloadProxyLog", string3, false, 4, null);
        this.b(string2);
        d = false;
        c = 0L;
    }

    public final void d(String string2) {
        Intrinsics.h(string2, "step");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("onStart, step = ");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        a$a.v(a$a, "DownloadProxyLog", string3, false, 4, null);
        d = true;
        b = string2;
        c = System.currentTimeMillis();
        h.clear();
    }
}

