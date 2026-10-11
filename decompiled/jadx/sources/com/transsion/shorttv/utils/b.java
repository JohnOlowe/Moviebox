package com.transsion.shorttv.utils;

import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class b {
    public static /* synthetic */ void b(b bVar, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            str3 = "minitv_download";
        }
        bVar.a(str, str2, str3);
    }

    public static /* synthetic */ void e(b bVar, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = "minitv_download";
        }
        bVar.d(str, str2);
    }

    public final void a(String str, String str2, String str3) {
        Intrinsics.h(str2, "dialogName");
        Intrinsics.h(str3, "pageName");
        HashMap hashMap = new HashMap();
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        hashMap.put("dialog_name", str2);
        i.f61672a.s(str3, "dialog_show", hashMap);
    }

    public final void c(String str, String str2, boolean z10, String str3) {
        Intrinsics.h(str2, "optType");
        Intrinsics.h(str3, "pageName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "favorite");
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        hashMap.put("opt_type", str2);
        hashMap.put("favorite", String.valueOf(!z10));
        i.f61672a.p(str3, hashMap);
    }

    public final void d(String str, String str2) {
        Intrinsics.h(str2, "pageName");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "share");
        if (str == null) {
            str = "";
        }
        hashMap.put("subject_id", str);
        i.f61672a.p(str2, hashMap);
    }
}
