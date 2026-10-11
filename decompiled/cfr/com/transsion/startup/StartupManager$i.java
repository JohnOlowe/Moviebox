/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup;

import kotlin.jvm.functions.Function1;
import sg.a;

public final class StartupManager$i
extends a {
    final /* synthetic */ Function1 d;

    StartupManager$i(Function1 function1) {
        this.d = function1;
    }

    public void a(String object, String object2) {
        object = this.d;
        object2 = Boolean.FALSE;
        object.invoke(object2);
    }

    public void e(String object) {
        super.c(object);
        object = this.d;
        Boolean bl = Boolean.TRUE;
        object.invoke(bl);
    }
}

