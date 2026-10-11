/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv;

import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class k {
    public static final k a;

    static {
        k k8;
        a = k8 = new k();
    }

    private k() {
    }

    public static /* synthetic */ void b(k k8, String string2, String string3, String string4, String string5, String string6, int n8, Object object) {
        if ((n8 &= 0x10) != 0) {
            string6 = "minitv_play";
        }
        k8.a(string2, string3, string4, string5, string6);
    }

    public static /* synthetic */ void d(k k8, String string2, String string3, String string4, boolean bl, String string5, String string6, int n8, Object object) {
        int n9 = n8 & 0x10;
        if (n9 != 0) {
            string5 = "minitv_play";
        }
        String string7 = string5;
        int n10 = n8 & 0x20;
        if (n10 != 0) {
            string6 = null;
        }
        k8.c(string2, string3, string4, bl, string7, string6);
    }

    public final void a(String string2, String string3, String string4, String string5, String string6) {
        Intrinsics.h(string4, "optType");
        String string7 = "position";
        Intrinsics.h(string5, string7);
        Intrinsics.h(string6, "pageName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string8 = "watch_ad";
        hashMap.put("module_name", string8);
        String string9 = "";
        if (string2 == null) {
            string2 = string9;
        }
        string8 = "subject_id";
        hashMap.put(string8, string2);
        if (string3 == null) {
            string3 = string9;
        }
        hashMap.put("ops", string3);
        hashMap.put("opt_type", string4);
        hashMap.put(string7, string5);
        i.a.p(string6, hashMap);
    }

    public final void c(String string2, String string3, String string4, boolean bl, String string5, String string6) {
        int n8;
        int n9;
        Intrinsics.h(string4, "optType");
        Intrinsics.h(string5, "pageName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string7 = "module_name";
        String string8 = "favorite";
        hashMap.put(string7, string8);
        if (string2 != null && (n9 = string2.length()) != 0) {
            string7 = "subject_id";
            hashMap.put(string7, string2);
        }
        if (string3 != null && (n8 = string3.length()) != 0) {
            string2 = "ops";
            hashMap.put(string2, string3);
        }
        hashMap.put("opt_type", string4);
        n8 = bl ^ 1;
        string2 = String.valueOf(n8 != 0);
        hashMap.put(string8, string2);
        if (string6 != null && (n8 = string6.length()) != 0) {
            string2 = "page_from";
            hashMap.put(string2, string6);
        }
        i.a.p(string5, hashMap);
    }
}

