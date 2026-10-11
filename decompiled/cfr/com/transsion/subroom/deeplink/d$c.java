/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.deeplink;

import bg.c;
import com.therouter.router.Navigator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class d$c
extends c {
    final /* synthetic */ Function0 a;

    d$c(Function0 function0) {
        this.a = function0;
    }

    public void b(Navigator object) {
        String string2 = "navigator";
        Intrinsics.h(object, string2);
        object = this.a;
        if (object != null) {
            object.invoke();
        }
    }

    public void c(Navigator navigator) {
        Intrinsics.h(navigator, "navigator");
    }

    public void d(Navigator object, int n8) {
        String string2 = "navigator";
        Intrinsics.h(object, string2);
        object = this.a;
        if (object != null) {
            object.invoke();
        }
    }
}

