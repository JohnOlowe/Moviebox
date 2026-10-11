/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.utils;

import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public abstract class q {
    public static final void a(String string2, Map map2) {
        Intrinsics.h(string2, "module");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "module_name";
        hashMap.put(string3, string2);
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        i.a.p("rewards_center", hashMap);
    }

    public static final void b(String string2, Map map2) {
        Intrinsics.h(string2, "module");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = "module_name";
        hashMap.put(string3, string2);
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        i.a.D("rewards_center", hashMap);
    }

    public static /* synthetic */ void c(String string2, Map map2, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            map2 = null;
        }
        q.b(string2, map2);
    }
}

