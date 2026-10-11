/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import com.tencent.mmkv.MMKV;
import com.transsion.ad.strategy.AppManager$AppEnum;
import com.transsion.ad.strategy.f;
import kotlin.jvm.internal.Intrinsics;

public final class AppManager {
    public static final AppManager a;
    private static AppManager$AppEnum b;

    static {
        AppManager appManager;
        a = appManager = new AppManager();
    }

    private AppManager() {
    }

    public final String a() {
        Object object = b;
        if (object == null || (object = object.getValue()) == null) {
            object = f.a.c();
            String string2 = "mmkv_key_app_name";
            String string3 = "none";
            if ((object = ((MMKV)object).getString(string2, string3)) == null) {
                object = "default_null";
            }
        }
        return object;
    }

    public final void b(AppManager$AppEnum object) {
        Intrinsics.h(object, "app");
        b = object;
        MMKV mMKV = f.a.c();
        object = object.getValue();
        mMKV.putString("mmkv_key_app_name", (String)object);
    }
}

