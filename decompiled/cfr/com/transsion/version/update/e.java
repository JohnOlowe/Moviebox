/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update;

import com.blankj.utilcode.util.c;
import com.tencent.mmkv.MMKV;
import com.transsion.version.update.d;
import hj.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

public final class e {
    public static final e a;

    static {
        e e9;
        a = e9 = new e();
    }

    private e() {
    }

    public static /* synthetic */ void d(e e9, String string2, boolean bl, String string3, String string4, int n8, Object object) {
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        e9.c(string2, bl, string3, string4);
    }

    public final void a(String object, boolean bl, String string2) {
        Intrinsics.h(object, "fromPage");
        Intrinsics.h(string2, "dialogType");
        Object object2 = new LinkedHashMap();
        String string3 = String.valueOf(bl);
        object2.put("is_upgrade", string3);
        object2.put("dialog_type", string2);
        object2.put("action", "click");
        object2.put("page_from", object);
        object = i.a;
        String string4 = "update_page";
        string3 = "update";
        ((i)object).F(string4, string3, (Map)object2);
        if (bl) {
            object = d.a;
            Object object3 = ((d)object).b();
            object2 = "key_user_clicked_dialog_type";
            ((MMKV)object3).putString((String)object2, string2);
            object = ((d)object).b();
            object3 = "key_last_installed_version_v2";
            int n8 = c.f();
            ((MMKV)object).putInt((String)object3, n8);
        }
    }

    public final void b(Map map2) {
        Intrinsics.h(map2, "map");
        i.a.F("update_page", "update", map2);
    }

    public final void c(String string2, boolean bl, String string3, String string4) {
        Intrinsics.h(string2, "fromPage");
        Intrinsics.h(string3, "dialogType");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("show diffUpdateDialog from page:");
        stringBuilder.append(string2);
        stringBuilder.append(", ");
        stringBuilder.append(linkedHashMap);
        linkedHashMap.put("action", "show_dialog");
        linkedHashMap.put("page_from", string2);
        String string5 = String.valueOf(bl);
        linkedHashMap.put("manual", string5);
        linkedHashMap.put("dialog_type", string3);
        string2 = String.valueOf(string4);
        linkedHashMap.put("ps_error_msg", string2);
        i.a.F("update_page", "update", linkedHashMap);
    }
}

