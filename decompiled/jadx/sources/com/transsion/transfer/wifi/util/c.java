package com.transsion.transfer.wifi.util;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f68099a = new c();

    private c() {
    }

    public final long a() {
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
    }

    public final String b() {
        return (((float) ((int) ((((((float) a()) / 1024.0f) / 1024.0f) / 1024.0f) * ((float) 10)))) / 10.0f) + "GB";
    }

    public final String c(Context context) {
        Intrinsics.h(context, "context");
        return (((float) ((int) (((((float) d(context)) / 1024.0f) / 1024.0f) * ((float) 10)))) / 10.0f) + "GB";
    }

    public final long d(Context context) {
        Intrinsics.h(context, "context");
        try {
            Object systemService = context.getSystemService("activity");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            long j11 = memoryInfo.totalMem;
            if (j11 > 0) {
                return j11 / ((long) 1024);
            }
            return j11;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 0;
        }
    }

    public final boolean e() {
        String str = Build.MODEL;
        Intrinsics.g(str, "MODEL");
        Locale locale = Locale.getDefault();
        Intrinsics.g(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.g(lowerCase, "toLowerCase(...)");
        if (StringsKt.W(lowerCase, "itel", false, 2, (Object) null) || StringsKt.W(lowerCase, "tecno", false, 2, (Object) null) || StringsKt.W(lowerCase, "infinix", false, 2, (Object) null) || StringsKt.W(lowerCase, "spice", false, 2, (Object) null)) {
            return true;
        }
        return false;
    }
}
