/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import com.transsion.shorttv_pugc.bean.Subject;
import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class b {
    public static /* synthetic */ void b(b b9, String string2, String string3, String string4, String string5, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            string5 = "minitv_download";
        }
        b9.a(string2, string3, string4, string5);
    }

    public static /* synthetic */ void d(b b9, String string2, String string3, String string4, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            string4 = "minitv_download";
        }
        b9.c(string2, string3, string4);
    }

    public static /* synthetic */ void g(b b9, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = "minitv_download";
        }
        b9.f(string2, string3);
    }

    public static /* synthetic */ void i(b b9, Subject subject, String string2, String string3, String string4, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            string4 = "minitv_download";
        }
        b9.h(subject, string2, string3, string4);
    }

    public final void a(String string2, String string3, String string4, String string5) {
        Intrinsics.h(string3, "optType");
        String string6 = "position";
        Intrinsics.h(string4, string6);
        Intrinsics.h(string5, "pageName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string7 = "module_name";
        String string8 = "watch_ad";
        hashMap.put(string7, string8);
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("subject_id", string2);
        hashMap.put("opt_type", string3);
        hashMap.put(string6, string4);
        i.a.p(string5, hashMap);
    }

    public final void c(String string2, String string3, String string4) {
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

    public final void e(String string2, String string3, boolean bl, String string4) {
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

    public final void f(String string2, String string3) {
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

    public final void h(Subject object, String string2, String string3, String string4) {
        int n8;
        String string5;
        Intrinsics.h(string2, "unlockType");
        Intrinsics.h(string3, "unlockEp");
        Intrinsics.h(string4, "pageName");
        HashMap<Object, Object> hashMap = new HashMap<Object, Object>();
        Object object2 = "";
        if (object == null || (string5 = ((Subject)object).getSubjectId()) == null) {
            string5 = object2;
        }
        String string6 = "subject_id";
        hashMap.put(string6, string5);
        string5 = "unlock_ep";
        hashMap.put(string5, string3);
        string3 = "unlock_type";
        hashMap.put(string3, string2);
        if (object != null && (string2 = ((Subject)object).getOps()) != null && (n8 = string2.length()) > 0) {
            if ((object = ((Subject)object).getOps()) != null) {
                object2 = object;
            }
            object = "ops";
            hashMap.put(object, object2);
        }
        i.a.s(string4, "minitv_unlock", hashMap);
    }
}

