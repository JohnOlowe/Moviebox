/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.locale;

import com.transsion.baselib.locale.d;
import java.util.Locale;

public final class b
implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ Locale b;

    public /* synthetic */ b(d d9, Locale locale) {
        this.a = d9;
        this.b = locale;
    }

    public final void run() {
        d d9 = this.a;
        Locale locale = this.b;
        d.b(d9, locale);
    }
}

