/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.helper;

import android.content.Context;
import androidx.core.app.t;
import com.blankj.utilcode.util.Utils;
import hj.i;
import java.util.Calendar;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

public final class g {
    public static final g a;

    static {
        g g9;
        a = g9 = new g();
    }

    private g() {
    }

    public final void a(String string2) {
        Intrinsics.h(string2, "eventSource");
        boolean bl = this.b();
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string3 = String.valueOf(Calendar.getInstance().get(11));
        linkedHashMap.put("time", string3);
        String string4 = String.valueOf(bl);
        linkedHashMap.put("notify_enable", string4);
        linkedHashMap.put("event_source", string2);
        linkedHashMap.put("type", "success");
        i.a.s("notification", "fsnpost", linkedHashMap);
    }

    public final boolean b() {
        boolean bl;
        Object object = Utils.a();
        object = t.d((Context)object);
        try {
            bl = ((t)object).a();
        }
        catch (Exception exception) {
            bl = true;
        }
        return bl;
    }
}

