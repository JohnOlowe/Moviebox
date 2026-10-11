/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.utils;

import ak.a;
import com.transsion.baselib.utils.ActivityPermissionUtil$PermissionTransActivityImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class ActivityPermissionUtil {
    public static final ActivityPermissionUtil a;
    private static Function0 b;

    static {
        ActivityPermissionUtil activityPermissionUtil;
        a = activityPermissionUtil = new ActivityPermissionUtil();
    }

    private ActivityPermissionUtil() {
    }

    public static /* synthetic */ Unit a(Function0 function0) {
        return ActivityPermissionUtil.e(function0);
    }

    public static final /* synthetic */ Function0 b() {
        return b;
    }

    private static final Unit e(Function0 function0) {
        function0.invoke();
        b = null;
        return Unit.a;
    }

    public final void c(String string2, int n8, Function0 function0) {
        Intrinsics.h(string2, "action");
        Intrinsics.h(function0, "callback");
        this.d(string2, null, n8, function0);
    }

    public final void d(String string2, String string3, int n8, Function0 function0) {
        Intrinsics.h(string2, "action");
        Intrinsics.h(function0, "callback");
        a a9 = new a(function0);
        b = a9;
        ActivityPermissionUtil$PermissionTransActivityImpl.Companion.c(string2, string3, n8);
    }
}

