package com.transsion.rewardscenter.utils;

import hj.i;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public abstract class q {
    public static final void a(String str, Map map) {
        Intrinsics.h(str, "module");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        if (map != null) {
            hashMap.putAll(map);
        }
        i.f61672a.p("rewards_center", hashMap);
    }

    public static final void b(String str, Map map) {
        Intrinsics.h(str, "module");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str);
        if (map != null) {
            hashMap.putAll(map);
        }
        i.f61672a.D("rewards_center", hashMap);
    }

    public static /* synthetic */ void c(String str, Map map, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = null;
        }
        b(str, map);
    }
}
