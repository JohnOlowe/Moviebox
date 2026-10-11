/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.locale;

import android.content.Context;
import com.transsion.shorttv_pugc.base.locale.d;
import com.transsion.shorttv_pugc.base.locale.d$a;
import java.util.Locale;

public final class c
implements Runnable {
    public final /* synthetic */ d a;
    public final /* synthetic */ Locale b;
    public final /* synthetic */ Locale c;
    public final /* synthetic */ Context d;

    public /* synthetic */ c(d d9, Locale locale, Locale locale2, Context context) {
        this.a = d9;
        this.b = locale;
        this.c = locale2;
        this.d = context;
    }

    public final void run() {
        d d9 = this.a;
        Locale locale = this.b;
        Locale locale2 = this.c;
        Context context = this.d;
        d$a.a(d9, locale, locale2, context);
    }
}

