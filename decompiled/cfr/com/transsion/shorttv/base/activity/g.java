/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.activity;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public abstract class g {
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
        g.a(string2, activity);
    }

    public static final void c(String string2, Fragment stringArray, boolean bl, String string3) {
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

    public static /* synthetic */ void d(String string2, Fragment fragment, boolean bl, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "CommonInfo";
        }
        if ((n8 &= 8) != 0) {
            string3 = "";
        }
        g.c(string2, fragment, bl, string3);
    }

    public static final void e(String string2, Activity stringArray) {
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

    public static final void f(String string2, Fragment stringArray, String string3) {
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

    public static /* synthetic */ void g(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        g.e(string2, activity);
    }

    public static /* synthetic */ void h(String string2, Fragment fragment, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "CommonInfo";
        }
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        g.f(string2, fragment, string3);
    }

    public static final void i(String string2, Activity stringArray) {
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

    public static final void j(String string2, Fragment stringArray, String string3) {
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

    public static /* synthetic */ void k(String string2, Activity activity, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            string2 = "CommonInfo";
        }
        g.i(string2, activity);
    }

    public static /* synthetic */ void l(String string2, Fragment fragment, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = "CommonInfo";
        }
        if ((n8 &= 4) != 0) {
            string3 = "";
        }
        g.j(string2, fragment, string3);
    }
}

