package com.transsion.baselib.helper;

import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f52514a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final ConcurrentHashMap f52515b = new ConcurrentHashMap();

    private a() {
    }

    public static /* synthetic */ void j(a aVar, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        if ((i11 & 4) != 0) {
            str7 = "";
        } else {
            str7 = str3;
        }
        if ((i11 & 8) != 0) {
            str8 = "";
        } else {
            str8 = str4;
        }
        if ((i11 & 16) != 0) {
            str9 = "";
        } else {
            str9 = str5;
        }
        if ((i11 & 32) != 0) {
            str10 = null;
        } else {
            str10 = str6;
        }
        aVar.h(str, str2, str7, str8, str9, str10);
    }

    public final void a(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.D(str, map);
    }

    public final void b(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.p(str, map);
    }

    public final void c(String str, String str2) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "dialogName");
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", str2);
        i.f61672a.r(str, hashMap);
    }

    public final void d(Map map) {
        Intrinsics.h(map, "map");
        i.f61672a.t("download_app", map);
    }

    public final void e(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.D(str, map);
    }

    public final void f(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.p(str, map);
    }

    public final void g(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.p(str, map);
    }

    public final void h(String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "moduleName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", str2);
        if (str3 != null) {
            hashMap.put("group_id", str3);
        }
        if (str4 != null) {
            hashMap.put("subject_id", str4);
        }
        if (str5 != null) {
            hashMap.put("post_id", str5);
        }
        if (str6 != null) {
            hashMap.put("ops", str6);
        }
        i.f61672a.p(str, hashMap);
    }

    public final void i(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.p(str, map);
    }

    public final void k(String str, String str2, String str3) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "pageFrom");
        Intrinsics.h(str3, "duration");
        HashMap hashMap = new HashMap();
        hashMap.put(WebConstants.PAGE_FROM, str2);
        hashMap.put("duration", str3);
        i.f61672a.s(str, "pt", hashMap);
    }

    public final void l(String str, Map map) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(map, "map");
        i.f61672a.p(str, map);
    }

    public final void m(String str, List list, boolean z10) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(list, "pageTabNameList");
        if (z10) {
            f52515b.clear();
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            ConcurrentHashMap concurrentHashMap = f52515b;
            if (!concurrentHashMap.containsKey(str2)) {
                concurrentHashMap.put(str2, Boolean.TRUE);
                HashMap hashMap = new HashMap();
                hashMap.put("page_tab_name", str2);
                i.f61672a.D(str, hashMap);
            }
        }
    }

    public final void n(String str, String str2) {
        Intrinsics.h(str, "pageName");
        Intrinsics.h(str2, "pageTabName");
        HashMap hashMap = new HashMap();
        hashMap.put("page_tab_name", str2);
        i.f61672a.p(str, hashMap);
    }
}
