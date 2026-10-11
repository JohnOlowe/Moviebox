/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import hj.i;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

public final class u {
    public static final u a;
    private static String b;

    static {
        u u8;
        a = u8 = new u();
    }

    private u() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "moduleName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = b;
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("user_id", string3);
        hashMap.put("user_status", "me");
        hashMap.put("module_name", string2);
        i.a.D("profiledetail", hashMap);
    }

    public final void b(String string2) {
        Intrinsics.h(string2, "moduleName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = b;
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("user_id", string3);
        hashMap.put("user_status", "me");
        hashMap.put("module_name", string2);
        i.a.p("profiledetail", hashMap);
    }

    public final void c(String string2, int n8) {
        Intrinsics.h(string2, "moduleName");
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string3 = b;
        if (string3 == null) {
            string3 = "";
        }
        hashMap.put("user_id", string3);
        hashMap.put("user_status", "me");
        hashMap.put("module_name", string2);
        String string4 = String.valueOf(n8);
        hashMap.put("position", string4);
        i.a.p("profiledetail", hashMap);
    }

    public final void d(String string2) {
        b = string2;
    }
}

