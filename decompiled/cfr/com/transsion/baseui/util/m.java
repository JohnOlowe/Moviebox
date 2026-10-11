/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.content.Context;
import com.blankj.utilcode.util.Utils;
import com.transsion.baseui.R$layout;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public abstract class m {
    public static final void a(int n8) {
        Object object = Result.Companion;
        b$a b$a = b.a;
        int n9 = R$layout.base_layout_new_info_toast;
        object = Utils.a();
        String string2 = ((Context)object).getString(n8);
        Object object2 = "getString(...)";
        Intrinsics.g(string2, (String)object2);
        int n10 = 28;
        b$a.h(b$a, n9, string2, 0, 0, 0, n10, null);
        object2 = Unit.a;
        try {
            Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static final void b(String object) {
        Object object2 = "<this>";
        Intrinsics.h(object, (String)object2);
        object2 = Result.Companion;
        b$a b$a = b.a;
        int n8 = R$layout.base_layout_new_info_toast;
        int n9 = 28;
        b$a.h(b$a, n8, (CharSequence)object, 0, 0, 0, n9, null);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static final void c(int n8) {
        Object object = Result.Companion;
        b$a b$a = b.a;
        int n9 = R$layout.base_layout_new_success_toast;
        object = Utils.a();
        String string2 = ((Context)object).getString(n8);
        Object object2 = "getString(...)";
        Intrinsics.g(string2, (String)object2);
        int n10 = 28;
        b$a.h(b$a, n9, string2, 0, 0, 0, n10, null);
        object2 = Unit.a;
        try {
            Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static final void d(String object) {
        Object object2 = "<this>";
        Intrinsics.h(object, (String)object2);
        object2 = Result.Companion;
        b$a b$a = b.a;
        int n8 = R$layout.base_layout_new_success_toast;
        int n9 = 28;
        b$a.h(b$a, n8, (CharSequence)object, 0, 0, 0, n9, null);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static final void e(int n8) {
        Object object = Result.Companion;
        b$a b$a = b.a;
        int n9 = R$layout.base_layout_new_warn_toast;
        object = Utils.a();
        String string2 = ((Context)object).getString(n8);
        Object object2 = "getString(...)";
        Intrinsics.g(string2, (String)object2);
        int n10 = 28;
        b$a.h(b$a, n9, string2, 0, 0, 0, n10, null);
        object2 = Unit.a;
        try {
            Result.constructor-impl(object2);
        }
        catch (Throwable throwable) {
            object = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }

    public static final void f(String object) {
        Object object2 = "<this>";
        Intrinsics.h(object, (String)object2);
        object2 = Result.Companion;
        b$a b$a = b.a;
        int n8 = R$layout.base_layout_new_warn_toast;
        int n9 = 28;
        b$a.h(b$a, n8, (CharSequence)object, 0, 0, 0, n9, null);
        object = Unit.a;
        try {
            Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            Object object3 = ResultKt.a(throwable);
            Result.constructor-impl(object3);
        }
    }
}

