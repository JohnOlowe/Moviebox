/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static /* synthetic */ void b(b b9, String string2, String string3, String string4, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            string4 = "minitv_download";
        }
        b9.a(string2, string3, string4);
    }

    public static /* synthetic */ void e(b b9, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = "minitv_download";
        }
        b9.d(string2, string3);
    }

    public final void a(String string2, String string3, String string4) {
        Intrinsics.h(string3, "dialogName");
        Intrinsics.h(string4, "pageName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("subject_id", string2);
        hashMap.put("dialog_name", string3);
        i.a.s(string4, "dialog_show", hashMap);
    }

    public final void c(String string2, String string3, boolean bl, String string4) {
        Intrinsics.h(string3, "optType");
        Intrinsics.h(string4, "pageName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string5 = "module_name";
        String string6 = "favorite";
        hashMap.put(string5, string6);
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("subject_id", string2);
        hashMap.put("opt_type", string3);
        string2 = String.valueOf(bl ^ true);
        hashMap.put(string6, string2);
        i.a.p(string4, hashMap);
    }

    public final void d(String string2, String string3) {
        Intrinsics.h(string3, "pageName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string4 = "module_name";
        String string5 = "share";
        hashMap.put(string4, string5);
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("subject_id", string2);
        i.a.p(string3, hashMap);
    }
}

