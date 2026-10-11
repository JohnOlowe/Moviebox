/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.app.Activity;
import android.view.OrientationEventListener;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class o
extends OrientationEventListener {
    private final Activity a;
    private final Function1 b;
    private int c;

    public o(Activity activity, Function1 function1) {
        Intrinsics.h(activity, "activity");
        Intrinsics.h(function1, "callback");
        super(activity);
        this.a = activity;
        this.b = function1;
    }

    public final int a() {
        return this.c;
    }

    public final int b(Activity activity) {
        Intrinsics.h(activity, "activity");
        return activity.getWindowManager().getDefaultDisplay().getRotation();
    }

    public final void c(int n8) {
        int n9 = this.c;
        if (n9 == n8) {
            return;
        }
        this.c = n8;
        Function1 function1 = this.b;
        Integer n10 = n8;
        function1.invoke(n10);
    }

    public void onOrientationChanged(int n8) {
        int n9 = 71;
        if (n9 <= n8 && n8 < (n9 = 110)) {
            n8 = this.c;
            n9 = 3;
            if (n8 == n9) {
                return;
            }
            Activity activity = this.a;
            n8 = this.b(activity);
            if (n8 == n9) {
                this.c(n9);
            }
        } else {
            n9 = 251;
            if (n9 <= n8 && n8 < (n9 = 290)) {
                n8 = this.c;
                n9 = 1;
                if (n8 == n9) {
                    return;
                }
                Activity activity = this.a;
                n8 = this.b(activity);
                if (n8 == n9) {
                    this.c(n9);
                }
            }
        }
    }
}

