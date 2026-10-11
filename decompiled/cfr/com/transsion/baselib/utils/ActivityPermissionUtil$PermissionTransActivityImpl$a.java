/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.utils;

import ak.c;
import android.content.Intent;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.UtilsTransActivity$TransActivityDelegate;
import com.transsion.baselib.utils.ActivityPermissionUtil$PermissionTransActivityImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ActivityPermissionUtil$PermissionTransActivityImpl$a {
    private ActivityPermissionUtil$PermissionTransActivityImpl$a() {
    }

    public /* synthetic */ ActivityPermissionUtil$PermissionTransActivityImpl$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ void a(String string2, String string3, int n8, Intent intent) {
        ActivityPermissionUtil$PermissionTransActivityImpl$a.d(string2, string3, n8, intent);
    }

    private static final void d(String string2, String string3, int n8, Intent intent) {
        intent.putExtra("extra_action", string2);
        intent.putExtra("extra_action2", string3);
        intent.putExtra("extra_request_code", n8);
    }

    public final ActivityPermissionUtil$PermissionTransActivityImpl b() {
        return (ActivityPermissionUtil$PermissionTransActivityImpl)ActivityPermissionUtil$PermissionTransActivityImpl.access$getInstance$delegate$cp().getValue();
    }

    public final void c(String object, String string2, int n8) {
        Intrinsics.h(object, "action");
        c c9 = new c((String)object, string2, n8);
        object = this.b();
        UtilsTransActivity.T(c9, (UtilsTransActivity$TransActivityDelegate)object);
    }
}

