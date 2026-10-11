/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.helper;

import hj.i;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;
    private static final ConcurrentHashMap b;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        a = concurrentHashMap;
        b = concurrentHashMap = new ConcurrentHashMap();
    }

    private a() {
    }

    public static /* synthetic */ void j(a a9, String string2, String string3, String string4, String string5, String string6, String string7, int n8, Object object) {
        String string8;
        int n9 = n8 & 4;
        String string9 = "";
        String string10 = n9 != 0 ? string9 : string4;
        n9 = n8 & 8;
        String string11 = n9 != 0 ? string9 : string5;
        n9 = n8 & 0x10;
        String string12 = n9 != 0 ? string9 : string6;
        n9 = n8 & 0x20;
        if (n9 != 0) {
            n9 = 0;
            string8 = null;
        } else {
            string8 = string7;
        }
        a9.h(string2, string3, string10, string11, string12, string8);
    }

    public final void a(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.D(string2, map2);
    }

    public final void b(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.p(string2, map2);
    }

    public final void c(String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "dialogName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("dialog_name", string3);
        i.a.r(string2, hashMap);
    }

    public final void d(Map map2) {
        Intrinsics.h(map2, "map");
        i.a.t("download_app", map2);
    }

    public final void e(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.D(string2, map2);
    }

    public final void f(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.p(string2, map2);
    }

    public final void g(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.p(string2, map2);
    }

    public final void h(String string2, String string3, String string4, String string5, String string6, String string7) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "moduleName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string8 = "module_name";
        hashMap.put(string8, string3);
        if (string4 != null) {
            string3 = "group_id";
            hashMap.put(string3, string4);
        }
        if (string5 != null) {
            string3 = "subject_id";
            hashMap.put(string3, string5);
        }
        if (string6 != null) {
            string3 = "post_id";
            hashMap.put(string3, string6);
        }
        if (string7 != null) {
            string3 = "ops";
            hashMap.put(string3, string7);
        }
        i.a.p(string2, hashMap);
    }

    public final void i(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.p(string2, map2);
    }

    public final void k(String string2, String string3, String string4) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "pageFrom");
        String string5 = "duration";
        Intrinsics.h(string4, string5);
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_from", string3);
        hashMap.put(string5, string4);
        i.a.s(string2, "pt", hashMap);
    }

    public final void l(String string2, Map map2) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(map2, "map");
        i.a.p(string2, map2);
    }

    public final void m(String string2, List object, boolean bl) {
        Object object2;
        Intrinsics.h(string2, "pageName");
        AbstractMap abstractMap = "pageTabNameList";
        Intrinsics.h(object, (String)((Object)abstractMap));
        if (bl) {
            object2 = b;
            ((ConcurrentHashMap)object2).clear();
        }
        object = ((Iterable)object).iterator();
        while (bl = object.hasNext()) {
            abstractMap = b;
            object2 = (String)object.next();
            boolean bl2 = ((ConcurrentHashMap)abstractMap).containsKey(object2);
            if (bl2) continue;
            Object object3 = Boolean.TRUE;
            abstractMap.put(object2, (Boolean)object3);
            abstractMap = new AbstractMap();
            object3 = "page_tab_name";
            abstractMap.put(object3, (Boolean)object2);
            object2 = i.a;
            ((i)object2).D(string2, abstractMap);
        }
    }

    public final void n(String string2, String string3) {
        Intrinsics.h(string2, "pageName");
        Intrinsics.h(string3, "pageTabName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        hashMap.put("page_tab_name", string3);
        i.a.p(string2, hashMap);
    }
}

