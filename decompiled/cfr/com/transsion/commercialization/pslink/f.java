/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.pslink;

import com.transsion.baselib.helper.a;
import java.util.LinkedHashMap;

public final class f {
    public static final f a;

    static {
        f f9;
        a = f9 = new f();
    }

    private f() {
    }

    public final void a() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_dialog_click_member_guide");
        com.transsion.baselib.helper.a.a.b("download_intercept", linkedHashMap);
    }

    public final void b() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_dialog_click_rewarded");
        com.transsion.baselib.helper.a.a.b("download_intercept", linkedHashMap);
    }

    public final void c() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_dialog_click_try_another");
        com.transsion.baselib.helper.a.a.b("download_intercept", linkedHashMap);
    }

    public final void d() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_intercept_dialog_change_click");
        com.transsion.baselib.helper.a.a.b("download_intercept", linkedHashMap);
    }

    public final void e() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_intercept_dialog_member_click");
        com.transsion.baselib.helper.a.a.b("download_intercept", linkedHashMap);
    }

    public final void f() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_intercept_dialog_show");
        com.transsion.baselib.helper.a.a.a("download_intercept", linkedHashMap);
    }

    public final void g() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "download_dialog_show");
        com.transsion.baselib.helper.a.a.a("download_intercept", linkedHashMap);
    }

    public final void h(String string2, int n8) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        string2 = String.valueOf(string2);
        linkedHashMap.put("packageName", string2);
        String string3 = String.valueOf(n8);
        linkedHashMap.put("status", string3);
        com.transsion.baselib.helper.a.a.d(linkedHashMap);
    }
}

