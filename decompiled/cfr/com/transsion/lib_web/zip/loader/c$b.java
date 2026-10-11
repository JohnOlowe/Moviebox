/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.zip.loader;

import com.transsion.lib_web.zip.loader.c;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public abstract class c$b {
    public static Map a(c linkedHashMap, Map map2) {
        Intrinsics.h(map2, "headers");
        linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map2);
        map2 = c.a.a();
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }
}

