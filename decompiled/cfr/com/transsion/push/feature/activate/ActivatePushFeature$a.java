/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.activate;

import android.content.Context;
import com.blankj.utilcode.util.c0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class ActivatePushFeature$a {
    private ActivatePushFeature$a() {
    }

    public /* synthetic */ ActivatePushFeature$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final boolean a(Context object) {
        Intrinsics.h(object, "context");
        boolean bl = false;
        object = ((Context)object).getSharedPreferences("activate_push_prefs", 0);
        String string2 = "key_activate_show_time";
        long l8 = 0L;
        long l9 = object.getLong(string2, l8);
        long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
        if (l10 != false && (l10 = (long)c0.f(l9)) != false) {
            bl = true;
        }
        return bl;
    }

    public final void b(Context object) {
        Intrinsics.h(object, "context");
        a$a.f(a.a, "PushRegisterManager", "\u3010\u6fc0\u6d3b\u5e7f\u544a\u63a8\u9001\u3011\u8bb0\u5f55\u5c55\u793a\u65f6\u95f4", false, 4, null);
        object = ((Context)object).getSharedPreferences("activate_push_prefs", 0);
        Intrinsics.g(object, "getSharedPreferences(...)");
        object = object.edit();
        long l8 = System.currentTimeMillis();
        object.putLong("key_activate_show_time", l8);
        object.apply();
    }
}

