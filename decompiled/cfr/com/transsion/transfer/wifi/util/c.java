/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class c {
    public static final c a;

    static {
        c c9;
        a = c9 = new c();
    }

    private c() {
    }

    public final long a() {
        String string2 = Environment.getExternalStorageDirectory().getPath();
        StatFs statFs = new StatFs(string2);
        long l8 = statFs.getBlockSizeLong();
        return statFs.getAvailableBlocksLong() * l8;
    }

    public final String b() {
        float f9 = this.a();
        float f10 = 1024.0f;
        f9 = f9 / f10 / f10 / f10;
        f10 = 10;
        f9 = (float)((int)(f9 * f10)) / 10.0f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(f9);
        stringBuilder.append("GB");
        return stringBuilder.toString();
    }

    public final String c(Context context) {
        Intrinsics.h(context, "context");
        float f9 = this.d(context);
        float f10 = 1024.0f;
        f9 = f9 / f10 / f10;
        f10 = 10;
        f9 = (float)((int)(f9 * f10)) / 10.0f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(f9);
        stringBuilder.append("GB");
        return stringBuilder.toString();
    }

    public final long d(Context object) {
        Exception exception2;
        long l8;
        block8: {
            long l9;
            block7: {
                String string2 = "context";
                Intrinsics.h(object, string2);
                l8 = 0L;
                Object object2 = "activity";
                try {
                    object = ((Context)object).getSystemService((String)object2);
                    object2 = "null cannot be cast to non-null type android.app.ActivityManager";
                }
                catch (Exception exception2) {}
                Intrinsics.f(object, (String)object2);
                object = (ActivityManager)object;
                object2 = new ActivityManager.MemoryInfo();
                ((ActivityManager)object).getMemoryInfo((ActivityManager.MemoryInfo)object2);
                l9 = ((ActivityManager.MemoryInfo)object2).totalMem;
                long l10 = l9 == l8 ? 0 : (l9 < l8 ? -1 : 1);
                if (l10 <= 0) break block7;
                l10 = 1024;
                long l11 = l10;
                l9 /= l11;
                break block8;
            }
            return l9;
        }
        exception2.printStackTrace();
        return l8;
    }

    public final boolean e() {
        boolean bl;
        String string2 = Build.MODEL;
        Intrinsics.g(string2, "MODEL");
        Object object = Locale.getDefault();
        Intrinsics.g(object, "getDefault(...)");
        string2 = string2.toLowerCase((Locale)object);
        Intrinsics.g(string2, "toLowerCase(...)");
        object = "itel";
        boolean bl2 = false;
        int n8 = 2;
        boolean bl3 = StringsKt.W(string2, (String)object, false, n8, null);
        if (bl3 || (bl3 = StringsKt.W(string2, (String)(object = "tecno"), false, n8, null)) || (bl3 = StringsKt.W(string2, (String)(object = "infinix"), false, n8, null)) || (bl = StringsKt.W(string2, (String)(object = "spice"), false, n8, null))) {
            bl2 = true;
        }
        return bl2;
    }
}

