package com.transsion.rewardscenter.utils;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public static final o f60166a = new o();

    /* renamed from: b  reason: collision with root package name */
    private static Context f60167b;

    /* renamed from: c  reason: collision with root package name */
    public static final int f60168c = 8;

    private o() {
    }

    public final boolean a(Context context, String str) {
        Intrinsics.h(context, "context");
        Intrinsics.h(str, "packageName");
        if (f60167b == null) {
            b(context);
        }
        try {
            Context context2 = f60167b;
            if (context2 == null) {
                Intrinsics.z("applicationContext");
                context2 = null;
            }
            if (context2.getPackageManager().getApplicationInfo(str, 0) != null) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void b(Context context) {
        Intrinsics.h(context, "context");
        f60167b = context.getApplicationContext();
    }
}
