/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.activity;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public abstract class k {
    public static final void a(String string2) {
        Intrinsics.h(string2, "tag");
        a$a a$a = a.a;
        String[] stringArray = new String[]{"Application onCreate"};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void b(String string2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        k.a(string2);
    }

    public static final void c(String string2, Activity stringArray) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "activity");
        a$a a$a = a.a;
        stringArray = stringArray.getLocalClassName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" onCreate");
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void d(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        k.c(string2, activity);
    }

    public static final void e(String string2, Activity stringArray) {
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

    public static /* synthetic */ void f(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        k.e(string2, activity);
    }

    public static final void g(String string2, Fragment stringArray, boolean bl, String string3) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "fragment");
        Intrinsics.h(string3, "other");
        a$a a$a = a.a;
        stringArray = stringArray.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" hidden=");
        stringBuilder.append(bl);
        stringBuilder.append(" ");
        stringBuilder.append(string3);
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void h(String string2, Fragment fragment, boolean bl, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "CommonInfo";
        }
        if ((n8 &= 8) != 0) {
            string3 = "";
        }
        k.g(string2, fragment, bl, string3);
    }

    public static final void i(String string2, Activity stringArray) {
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

    public static final void j(String string2, Fragment stringArray, String string3) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "fragment");
        Intrinsics.h(string3, "other");
        a$a a$a = a.a;
        stringArray = stringArray.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" onPause ");
        stringBuilder.append(string3);
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void k(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        k.i(string2, activity);
    }

    public static /* synthetic */ void l(String string2, Fragment fragment, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "CommonInfo";
        }
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        k.j(string2, fragment, string3);
    }

    public static final void m(String string2, Activity stringArray) {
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

    public static final void n(String string2, Fragment stringArray, String string3) {
        Intrinsics.h(string2, "tag");
        Intrinsics.h(stringArray, "fragment");
        Intrinsics.h(string3, "other");
        a$a a$a = a.a;
        stringArray = stringArray.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)stringArray);
        stringBuilder.append(" onResume ");
        stringBuilder.append(string3);
        stringArray = stringBuilder.toString();
        stringArray = new String[]{stringArray};
        a$a.p(string2, stringArray, true);
    }

    public static /* synthetic */ void o(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        k.m(string2, activity);
    }

    public static /* synthetic */ void p(String string2, Fragment fragment, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "CommonInfo";
        }
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        k.n(string2, fragment, string3);
    }
}

