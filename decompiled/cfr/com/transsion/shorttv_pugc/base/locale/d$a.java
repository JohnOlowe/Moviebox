/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.locale;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.h;
import com.blankj.utilcode.util.ThreadUtils;
import com.transsion.shorttv_pugc.base.locale.c;
import com.transsion.shorttv_pugc.base.locale.d;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class d$a
implements ComponentCallbacks2 {
    final /* synthetic */ d a;
    final /* synthetic */ Context b;

    d$a(d d9, Context context) {
        this.a = d9;
        this.b = context;
    }

    public static /* synthetic */ void a(d d9, Locale locale, Locale locale2, Context context) {
        d$a.b(d9, locale, locale2, context);
    }

    private static final void b(d object, Locale object2, Locale locale, Context object3) {
        Object object4 = ((d)object).h();
        if (object4 == object2) {
            object2 = locale.getCountry();
            object3 = "getCountry(...)";
            Intrinsics.g(object2, (String)object3);
            boolean bl = true;
            object4 = null;
            d.e((d)object, null, (String)object2, bl);
        } else {
            Intrinsics.e(object3);
            object2 = ((d)object).h();
            d.g((d)object, (Context)object3, (Locale)object2);
        }
        object4 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("onConfigurationChanged()-> locale = ");
        ((StringBuilder)object).append(locale);
        String string2 = ((StringBuilder)object).toString();
        a$a.f((a$a)object4, "LocaleManager", string2, false, 4, null);
    }

    public void onConfigurationChanged(Configuration object) {
        Object object2 = "newConfig";
        Intrinsics.h(object, (String)object2);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            object = h.a((Configuration)object);
            n8 = 0;
            object2 = null;
            object = n0.d.a((LocaleList)object, 0);
        } else {
            object = ((Configuration)object).locale;
        }
        object2 = d.d(this.a);
        n9 = Intrinsics.c(object, object2) ? 1 : 0;
        if (n9 != 0) {
            return;
        }
        d d9 = this.a;
        Intrinsics.e(object);
        d.f(d9, (Locale)object);
        d9 = this.a;
        Context context = this.b;
        c c9 = new c(d9, (Locale)object2, (Locale)object, context);
        ThreadUtils.k(c9);
    }

    public void onLowMemory() {
    }

    public void onTrimMemory(int n8) {
    }
}

