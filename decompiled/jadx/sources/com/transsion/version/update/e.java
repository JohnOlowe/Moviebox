package com.transsion.version.update;

import com.blankj.utilcode.util.c;
import com.cloud.tmc.integration.event.EventConstants;
import com.transsion.web.api.WebConstants;
import hj.i;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final e f69645a = new e();

    private e() {
    }

    public static /* synthetic */ void d(e eVar, String str, boolean z10, String str2, String str3, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            str3 = null;
        }
        eVar.c(str, z10, str2, str3);
    }

    public final void a(String str, boolean z10, String str2) {
        Intrinsics.h(str, "fromPage");
        Intrinsics.h(str2, "dialogType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_upgrade", String.valueOf(z10));
        linkedHashMap.put("dialog_type", str2);
        linkedHashMap.put(EventConstants.KEY_ACTION, "click");
        linkedHashMap.put(WebConstants.PAGE_FROM, str);
        i.f61672a.F("update_page", "update", linkedHashMap);
        if (z10) {
            d dVar = d.f69637a;
            dVar.b().putString("key_user_clicked_dialog_type", str2);
            dVar.b().putInt("key_last_installed_version_v2", c.f());
        }
    }

    public final void b(Map map) {
        Intrinsics.h(map, "map");
        i.f61672a.F("update_page", "update", map);
    }

    public final void c(String str, boolean z10, String str2, String str3) {
        Intrinsics.h(str, "fromPage");
        Intrinsics.h(str2, "dialogType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("show diffUpdateDialog from page:");
        sb2.append(str);
        sb2.append(", ");
        sb2.append(linkedHashMap);
        linkedHashMap.put(EventConstants.KEY_ACTION, "show_dialog");
        linkedHashMap.put(WebConstants.PAGE_FROM, str);
        linkedHashMap.put("manual", String.valueOf(z10));
        linkedHashMap.put("dialog_type", str2);
        linkedHashMap.put("ps_error_msg", String.valueOf(str3));
        i.f61672a.F("update_page", "update", linkedHashMap);
    }
}
