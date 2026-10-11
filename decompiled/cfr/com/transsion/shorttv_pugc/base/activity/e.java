/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.activity;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public abstract class e {
    public static final void a(String string2, Activity stringArray) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "activity");
        a$a a$a = a.a;
        stringArray = stringArray.getLocalClassName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" onDestroy");
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void b(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        e.a(string2, activity);
    }

    public static final void c(String string2, Activity stringArray) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "activity");
        a$a a$a = a.a;
        stringArray = stringArray.getLocalClassName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" onPause");
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void d(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        e.c(string2, activity);
    }

    public static final void e(String string2, Activity stringArray) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "activity");
        a$a a$a = a.a;
        stringArray = stringArray.getLocalClassName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" onResume");
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void f(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        e.e(string2, activity);
    }
}

