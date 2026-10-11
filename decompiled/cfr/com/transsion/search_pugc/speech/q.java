/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.speech;

import com.blankj.utilcode.util.k;
import com.transsion.baselib.helper.a;
import com.transsion.search_pugc.speech.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

public final class q {
    public static final q a;
    private static String b;

    static {
        q q8;
        a = q8 = new q();
    }

    private q() {
    }

    public final void a() {
        a a9 = com.transsion.baselib.helper.a.a;
        Map map2 = MapsKt.h();
        a9.b("sr_dialog_cancel_btn", map2);
    }

    public final void b() {
        a a9 = com.transsion.baselib.helper.a.a;
        Map map2 = MapsKt.h();
        a9.b("sr_mic_btn", map2);
    }

    public final void c(String string2, int n8) {
        String string3 = "msg";
        Intrinsics.h(string2, string3);
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "fail");
        linkedHashMap.put(string3, string2);
        String string4 = String.valueOf(n8);
        linkedHashMap.put("code", string4);
        string2 = String.valueOf(b);
        linkedHashMap.put("trigger_id", string2);
        com.transsion.baselib.helper.a.a.a("sr_dialog_sr", linkedHashMap);
        b = null;
    }

    public final void d() {
        String string2;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "trigger");
        b = string2 = d.a.a(10);
        string2 = String.valueOf(string2);
        linkedHashMap.put("trigger_id", string2);
        com.transsion.baselib.helper.a.a.a("sr_dialog_sr", linkedHashMap);
    }

    public final void e() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "success");
        String string2 = String.valueOf(b);
        linkedHashMap.put("trigger_id", string2);
        com.transsion.baselib.helper.a.a.a("sr_dialog_sr", linkedHashMap);
        b = null;
    }

    public final void f() {
        Object object = new LinkedHashMap();
        object.put("action", "strategy");
        object.put("value", "two");
        Object object2 = k.a();
        object.put("model", object2);
        object = com.transsion.baselib.helper.a.a;
        object2 = MapsKt.h();
        ((a)object).b("sr_dialog_sr", (Map)object2);
    }
}

