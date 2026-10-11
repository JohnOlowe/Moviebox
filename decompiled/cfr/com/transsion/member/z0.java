/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member;

import androidx.recyclerview.widget.LinearLayoutManager;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class z0 {
    public static final z0 a;

    static {
        z0 z02;
        a = z02 = new z0();
    }

    private z0() {
    }

    public final boolean a(LinearLayoutManager linkedHashMap, int n8, String string2) {
        Intrinsics.h(string2, "pageName");
        if (linkedHashMap == null) {
            return false;
        }
        if (n8 <= 0) {
            return false;
        }
        int n9 = ((LinearLayoutManager)((Object)linkedHashMap)).findLastVisibleItemPosition();
        if (n9 < 0) {
            return false;
        }
        if (n9 >= (n8 /= 2)) {
            linkedHashMap = new LinkedHashMap<String, String>();
            linkedHashMap.put("type", "list");
            linkedHashMap.put("moduleName", "svip_features");
            i.a.s(string2, "feature_browser", linkedHashMap);
            return true;
        }
        return false;
    }
}

