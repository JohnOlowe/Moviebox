/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.locale;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.appcompat.app.h;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.baselib.locale.a;
import com.transsion.baselib.locale.b;
import com.transsion.baselib.locale.d$a;
import com.transsion.baselib.locale.d$b;
import com.transsion.baselib.locale.f;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class d {
    public static final d$b f;
    private static final String[] g;
    private static final String[] h;
    private static final Lazy i;
    private Locale a;
    private Locale b;
    private String c;
    private final Context d;
    private final f e;

    static {
        Object object = new d$b(null);
        f = object;
        g = new String[]{null, "English", "Bahasa Indonesia", "Fran\u00e7ais", "Portugu\u00eas", "\u0627\u0644\u0639\u0631\u0628\u064a\u0629", "\u09ac\u09be\u0982\u09b2\u09be", "\u0420\u0443\u0441\u0441\u043a\u0438\u0439", "\u0a2a\u0a70\u0a1c\u0a3e\u0a2c\u0a40", "\u0627\u0631\u062f\u0648", "Filipino", "Bahasa Melayu", "Espa\u00f1ol"};
        String string2 = Locale.ENGLISH.getLanguage();
        h = new String[]{null, string2, "in", "fr", "pt", "ar", "bn", "ru", "pa", "ur", "fil", "ms", "es"};
        object = new a();
        i = LazyKt.b((Function0)object);
    }

    private d(Context object) {
        Object object2 = new f();
        this.e = object2;
        object = ((Context)object).getApplicationContext();
        Intrinsics.f(object, "null cannot be cast to non-null type android.app.Application");
        object = (Application)object;
        Context context = ((ContextWrapper)object).getBaseContext();
        Intrinsics.e(context);
        this.d = context;
        d$b d$b = f;
        Object object3 = d$b.d(context);
        this.b = object3;
        object3 = ((Locale)object3).getCountry();
        a$a a$a = lg.a.a;
        Locale locale = this.b;
        CharSequence charSequence = new StringBuilder();
        charSequence.append("LocaleManager()->  system locale =");
        charSequence.append(locale);
        charSequence.append(", countryCode = ");
        charSequence.append((String)object3);
        charSequence = charSequence.toString();
        a$a.f(a$a, "LocaleManager", (String)charSequence, false, 4, null);
        ((Application)object).registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)object2);
        object2 = new d$a(this, context);
        ((Application)object).registerComponentCallbacks((ComponentCallbacks)object2);
        object = d$b.b(d$b);
        Intrinsics.e(object3);
        this.o((String)object, (String)object3, true);
    }

    public static /* synthetic */ d a() {
        return com.transsion.baselib.locale.d.m();
    }

    public static /* synthetic */ void b(d d9, Locale locale) {
        com.transsion.baselib.locale.d.p(d9, locale);
    }

    public static final /* synthetic */ Lazy c() {
        return i;
    }

    public static final /* synthetic */ String[] d() {
        return h;
    }

    public static final /* synthetic */ String[] e() {
        return g;
    }

    public static final /* synthetic */ Locale f(d d9) {
        return d9.b;
    }

    public static final /* synthetic */ void g(d d9, String string2, String string3, boolean bl) {
        d9.o(string2, string3, bl);
    }

    public static final /* synthetic */ void h(d d9, Locale locale) {
        d9.b = locale;
    }

    public static final /* synthetic */ void i(d d9, Context context, Locale locale) {
        d9.r(context, locale);
    }

    private static final d m() {
        Application application = Utils.a();
        Intrinsics.g(application, "getApp(...)");
        d d9 = new d(application);
        return d9;
    }

    private final void o(String object, String object2, boolean bl) {
        Object object3;
        Object object4;
        int n8;
        int n9;
        int n10;
        String string2;
        String string3;
        int n11 = 1;
        yg.b.a.l((String)object);
        Context context = this.d;
        if (object != null) {
            int n12 = object.length() - n11;
            string3 = null;
            int n13 = 0;
            string2 = null;
            n10 = 0;
            while (n13 <= n12) {
                n9 = n10 == 0 ? n13 : n12;
                n9 = object.charAt(n9);
                n8 = 32;
                n9 = Intrinsics.j(n9, n8);
                n9 = n9 <= 0 ? n11 : 0;
                if (n10 == 0) {
                    if (n9 == 0) {
                        n10 = n11;
                        continue;
                    }
                    n13 += n11;
                    continue;
                }
                if (n9 == 0) break;
                n12 += -1;
            }
            if ((n11 = (object4 = ((Object)object.subSequence(n13, n12 += n11)).toString()).length()) == 0) {
                object = null;
            }
        }
        if (!bl && (bl = TextUtils.equals((CharSequence)object, (CharSequence)(object3 = this.c)))) {
            return;
        }
        object3 = f;
        if ((object2 = d$b.a((d$b)object3, (String)object, (String)object2)) == null) {
            object2 = this.b;
        }
        a$a a$a = lg.a.a;
        string3 = "LocaleManager";
        object4 = new StringBuilder();
        ((StringBuilder)object4).append("setLocale()-> locale = ");
        ((StringBuilder)object4).append(object2);
        ((StringBuilder)object4).append(" , language = ");
        ((StringBuilder)object4).append(object);
        string2 = ((StringBuilder)object4).toString();
        n9 = 4;
        n8 = 0;
        n10 = 0;
        a$a.f(a$a, string3, string2, false, n9, null);
        synchronized (this) {
            this.c = object;
            this.a = object2;
            Locale.setDefault((Locale)object2);
            object4 = Unit.a;
            this.r(context, (Locale)object2);
            d$b.c((d$b)object3, (String)object);
            object = new b(this, (Locale)object2);
            ThreadUtils.k((Runnable)object);
            return;
            finally {
            }
        }
    }

    private static final void p(d d9, Locale locale) {
        a$a.f(lg.a.a, "LocaleManager", "notify changed()-> ", false, 4, null);
        d9.e.e(locale);
    }

    private final void r(Context object, Locale object2) {
        a$a a$a;
        Object object3;
        object = ((Context)object).getResources();
        Configuration configuration = ((Resources)object).getConfiguration();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            object3 = androidx.appcompat.app.h.a(configuration);
            n9 = 0;
            a$a = null;
            object3 = n0.d.a((LocaleList)object3, 0);
            Intrinsics.e(object3);
        } else {
            object3 = configuration.locale;
            Intrinsics.e(object3);
        }
        a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("updateConfig()-> old app locale = ");
        stringBuilder.append(object3);
        stringBuilder.append(" , new app locale = ");
        stringBuilder.append(object2);
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "LocaleManager", string2, false, 4, null);
        object3 = new Configuration(configuration);
        ((Configuration)object3).setLocale((Locale)object2);
        object2 = ((Resources)object).getDisplayMetrics();
        ((Resources)object).updateConfiguration((Configuration)object3, (DisplayMetrics)object2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Locale j() {
        synchronized (this) {
            return this.a;
        }
    }

    public final Locale k() {
        return this.a;
    }

    public final Locale l() {
        return this.b;
    }

    public final void n(String string2) {
        String string3;
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 23;
        if (n8 == n9 && (n8 = (int)(Intrinsics.c(string3 = "ur", string2) ? 1 : 0)) != 0) {
            string3 = "PK";
            this.o(string2, string3, false);
        } else {
            string3 = this.b.getCountry();
            String string4 = "getCountry(...)";
            Intrinsics.g(string3, string4);
            this.o(string2, string3, false);
        }
    }

    public final boolean q(Locale locale) {
        boolean bl;
        Intrinsics.h(locale, "locale");
        Locale locale2 = this.b;
        if (locale2 == locale) {
            bl = true;
        } else {
            bl = false;
            locale = null;
        }
        return bl;
    }
}

