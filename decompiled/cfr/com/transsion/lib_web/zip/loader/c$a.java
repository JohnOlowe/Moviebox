/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.loader;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt;

public final class c$a {
    static final /* synthetic */ c$a a;
    private static final HashMap b;
    private static final String c;

    static {
        Object object = new c$a();
        a = object;
        Pair[] pairArray = "*";
        object = new Pair("Access-Control-Allow-Origin", pairArray);
        Pair pair = new Pair("Access-Control-Allow-Credentials", pairArray);
        pairArray = new Pair[]{object, pair};
        b = MapsKt.j(pairArray);
        c = "versionCode";
    }

    private c$a() {
    }

    public final HashMap a() {
        return b;
    }
}

