/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ga;

import android.os.Bundle;
import com.transsion.ga.i;

public class anateh
extends Exception {
    public static final /* synthetic */ int a;
    private final String b;
    private final Bundle c;

    public anateh(String string2, Bundle bundle) {
        super(string2, null);
        this.b = string2;
        this.c = bundle;
    }

    public anateh(String string2, Throwable throwable) {
        super(string2, throwable);
        this.b = string2;
        this.c = null;
    }

    public static void a(String string2, Throwable throwable) {
        i i8 = i.a();
        anateh anateh2 = new anateh(string2, throwable);
        i8.c(anateh2);
    }

    String a() {
        return this.b;
    }

    Bundle b() {
        return this.c;
    }
}

