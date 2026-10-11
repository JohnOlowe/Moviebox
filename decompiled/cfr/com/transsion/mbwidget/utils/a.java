/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.utils;

import android.content.Intent;
import com.transsion.mbwidget.data.WidgetDataManager;
import com.transsion.moviedetailapi.bean.Subject;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class a {
    public static final a a;

    static {
        a a9;
        a = a9 = new a();
    }

    private a() {
    }

    public static /* synthetic */ void e(a a9, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = null;
        }
        a9.d(string2, string3);
    }

    public static /* synthetic */ void j(a a9, String string2, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string3 = null;
        }
        if ((n8 &= 4) != 0) {
            string4 = null;
        }
        a9.i(string2, string3, string4);
    }

    public static /* synthetic */ void l(a a9, String string2, boolean bl, String string3, int n8, Object object) {
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        a9.k(string2, bl, string3);
    }

    public final void a() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "exposure");
        i.a.D("add_widget_dialog", linkedHashMap);
    }

    public final void b() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        linkedHashMap.put("action", "click");
        i.a.p("add_widget_dialog", linkedHashMap);
    }

    public final void c(Intent object) {
        Intrinsics.h(object, "intent");
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string2 = ((Intent)object).getStringExtra("key_subject_id_widget");
        object = ((Intent)object).getStringExtra("key_module_name");
        String string3 = "history_desk_widget";
        linkedHashMap.put("widget_name", string3);
        String string4 = "";
        if (object == null) {
            object = string4;
        }
        String string5 = "module_name";
        linkedHashMap.put(string5, object);
        if (string2 == null) {
            string2 = string4;
        }
        linkedHashMap.put("subject_id", string2);
        linkedHashMap.put("action", "click");
        i.a.s(string3, "desk_widget", linkedHashMap);
    }

    public final void d(String string2, String string3) {
        Intrinsics.h(string2, "moduleName");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string4 = "history_desk_widget";
        linkedHashMap.put("widget_name", string4);
        String string5 = "module_name";
        linkedHashMap.put(string5, string2);
        if (string3 == null) {
            string3 = "";
        }
        linkedHashMap.put("subject_id", string3);
        linkedHashMap.put("action", "exposure");
        i.a.s(string4, "desk_widget", linkedHashMap);
    }

    public final void f(Intent object) {
        Intrinsics.h(object, "intent");
        LinkedHashMap<String, Object> linkedHashMap = new LinkedHashMap<String, Object>();
        String string2 = "sport_desk_widget";
        linkedHashMap.put("widget_name", string2);
        String string3 = ((Intent)object).getStringExtra("key_module_name");
        Object object2 = "";
        if (string3 == null) {
            string3 = object2;
        }
        String string4 = "module_name";
        linkedHashMap.put(string4, string3);
        string3 = ((Intent)object).getStringExtra("key_match_id_widget");
        if (string3 == null) {
            string3 = object2;
        }
        string4 = "id";
        linkedHashMap.put(string4, string3);
        string3 = "key_deeplink_widget";
        object = ((Intent)object).getStringExtra(string3);
        if (object != null) {
            object2 = object;
        }
        linkedHashMap.put("deeplink", object2);
        linkedHashMap.put("action", "click");
        i.a.s(string2, "desk_widget", linkedHashMap);
    }

    public final void g(String string2, String string3, String string4) {
        Intrinsics.h(string2, "moduleName");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string5 = "sport_desk_widget";
        linkedHashMap.put("widget_name", string5);
        String string6 = "module_name";
        linkedHashMap.put(string6, string2);
        string2 = "";
        if (string3 == null) {
            string3 = string2;
        }
        string6 = "id";
        linkedHashMap.put(string6, string3);
        if (string4 == null) {
            string4 = string2;
        }
        linkedHashMap.put("deeplink", string4);
        linkedHashMap.put("action", "exposure");
        i.a.s(string5, "desk_widget", linkedHashMap);
    }

    public final void h(Intent object) {
        Intrinsics.h(object, "intent");
        LinkedHashMap<Object, Object> linkedHashMap = new LinkedHashMap<Object, Object>();
        String string2 = ((Intent)object).getStringExtra("key_subject_id_widget");
        object = ((Intent)object).getStringExtra("key_module_name");
        Subject subject = WidgetDataManager.a.h(string2);
        String string3 = "hot_desk_widget";
        linkedHashMap.put("widget_name", string3);
        Object object2 = "";
        if (object == null) {
            object = object2;
        }
        String string4 = "module_name";
        linkedHashMap.put(string4, object);
        if (string2 == null) {
            string2 = object2;
        }
        object = "subject_id";
        linkedHashMap.put(object, string2);
        if (subject != null && (object = subject.getOps()) != null) {
            object2 = object;
        }
        linkedHashMap.put("ops", object2);
        linkedHashMap.put("action", "click");
        i.a.s(string3, "desk_widget", linkedHashMap);
    }

    public final void i(String string2, String string3, String string4) {
        Intrinsics.h(string2, "moduleName");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string5 = "hot_desk_widget";
        linkedHashMap.put("widget_name", string5);
        String string6 = "module_name";
        linkedHashMap.put(string6, string2);
        string2 = "";
        if (string3 == null) {
            string3 = string2;
        }
        string6 = "subject_id";
        linkedHashMap.put(string6, string3);
        if (string4 == null) {
            string4 = string2;
        }
        linkedHashMap.put("ops", string4);
        linkedHashMap.put("action", "exposure");
        i.a.s(string5, "desk_widget", linkedHashMap);
    }

    public final void k(String string2, boolean bl, String string3) {
        Intrinsics.h(string2, "widgetName");
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string4 = "widget_name";
        linkedHashMap.put(string4, string2);
        if (string3 == null) {
            string3 = bl ? "add" : "remove";
        }
        linkedHashMap.put("action", string3);
        i.a.s(string2, "desk_widget", linkedHashMap);
    }
}

