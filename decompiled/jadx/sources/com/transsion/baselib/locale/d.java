package com.transsion.baselib.locale;

import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.Utils;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

/* compiled from: source */
public final class d {

    /* renamed from: f  reason: collision with root package name */
    public static final b f1643f = new b((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f1644g = {null, "English", "Bahasa Indonesia", "Français", "Português", "العربية", "বাংলা", "Русский", "ਪੰਜਾਬੀ", "اردو", "Filipino", "Bahasa Melayu", "Español"};
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f1645h = {null, Locale.ENGLISH.getLanguage(), "in", "fr", "pt", "ar", "bn", "ru", "pa", "ur", "fil", "ms", "es"};
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Lazy f1646i = LazyKt.b(new a());

    /* renamed from: a  reason: collision with root package name */
    private Locale f1647a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Locale f1648b;

    /* renamed from: c  reason: collision with root package name */
    private String f1649c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f1650d;

    /* renamed from: e  reason: collision with root package name */
    private final f f1651e;

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Locale h(String str, String str2) {
            if (str == null || str.length() == 0) {
                return null;
            }
            return new Locale(str, str2);
        }

        /* access modifiers changed from: private */
        public final String i() {
            return com.transsion.baselib.report.launch.b.f1681a.b().getString("k_language_short_name", (String) null);
        }

        /* access modifiers changed from: private */
        public final void j(String str) {
            int i11;
            boolean z10;
            if (str != null) {
                int length = str.length() - 1;
                int i12 = 0;
                boolean z11 = false;
                while (i12 <= length) {
                    if (!z11) {
                        i11 = i12;
                    } else {
                        i11 = length;
                    }
                    if (Intrinsics.j(str.charAt(i11), 32) <= 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z11) {
                        if (!z10) {
                            z11 = true;
                        } else {
                            i12++;
                        }
                    } else if (!z10) {
                        break;
                    } else {
                        length--;
                    }
                }
                if (str.subSequence(i12, length + 1).toString().length() != 0) {
                    com.transsion.baselib.report.launch.b.f1681a.b().putString("k_language_short_name", str);
                    return;
                }
            }
            com.transsion.baselib.report.launch.b.f1681a.b().remove("k_language_short_name");
        }

        public final Locale d(Context context) {
            Intrinsics.h(context, "context");
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "LocaleManager", "getContextLocale()-> context = " + context, false, 4, (Object) null);
            Configuration configuration = context.getResources().getConfiguration();
            if (Build.VERSION.SDK_INT >= 24) {
                Locale a11 = configuration.getLocales().get(0);
                Intrinsics.e(a11);
                return a11;
            }
            Locale locale = configuration.locale;
            Intrinsics.e(locale);
            return locale;
        }

        public final d e() {
            return (d) d.f1646i.getValue();
        }

        public final String[] f() {
            return d.f1645h;
        }

        public final String[] g() {
            return d.f1644g;
        }

        public final Context k(Context context, Locale locale) {
            Intrinsics.h(context, "context");
            Configuration configuration = new Configuration(context.getResources().getConfiguration());
            if (Build.VERSION.SDK_INT >= 24) {
                e.a();
                LocaleList a11 = androidx.compose.ui.text.platform.extensions.a.a(new Locale[]{locale});
                configuration.setLocales(a11);
                LocaleList.setDefault(a11);
            } else {
                configuration.setLocale(locale);
            }
            Context createConfigurationContext = context.createConfigurationContext(configuration);
            Intrinsics.g(createConfigurationContext, "createConfigurationContext(...)");
            return createConfigurationContext;
        }

        private b() {
        }
    }

    private d(Context context) {
        f fVar = new f();
        this.f1651e = fVar;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.f(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        Context baseContext = application.getBaseContext();
        Intrinsics.e(baseContext);
        this.f1650d = baseContext;
        b bVar = f1643f;
        Locale d11 = bVar.d(baseContext);
        this.f1648b = d11;
        String country = d11.getCountry();
        a.C0299a aVar = lg.a.f27369a;
        Locale locale = this.f1648b;
        a.C0299a.f(aVar, "LocaleManager", "LocaleManager()->  system locale =" + locale + ", countryCode = " + country, false, 4, (Object) null);
        application.registerActivityLifecycleCallbacks(fVar);
        application.registerComponentCallbacks(new a(this, baseContext));
        String b11 = bVar.i();
        Intrinsics.e(country);
        o(b11, country, true);
    }

    /* access modifiers changed from: private */
    public static final d m() {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return new d(a11);
    }

    /* access modifiers changed from: private */
    public final void o(String str, String str2, boolean z10) {
        int i11;
        boolean z11;
        yg.b.f27678a.l(str);
        Context context = this.f1650d;
        if (str != null) {
            int length = str.length() - 1;
            int i12 = 0;
            boolean z12 = false;
            while (i12 <= length) {
                if (!z12) {
                    i11 = i12;
                } else {
                    i11 = length;
                }
                if (Intrinsics.j(str.charAt(i11), 32) <= 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z12) {
                    if (!z11) {
                        z12 = true;
                    } else {
                        i12++;
                    }
                } else if (!z11) {
                    break;
                } else {
                    length--;
                }
            }
            if (str.subSequence(i12, length + 1).toString().length() == 0) {
                str = null;
            }
        }
        if (z10 || !TextUtils.equals(str, this.f1649c)) {
            b bVar = f1643f;
            Locale a11 = bVar.h(str, str2);
            if (a11 == null) {
                a11 = this.f1648b;
            }
            a.C0299a.f(lg.a.f27369a, "LocaleManager", "setLocale()-> locale = " + a11 + " , language = " + str, false, 4, (Object) null);
            synchronized (this) {
                this.f1649c = str;
                this.f1647a = a11;
                Locale.setDefault(a11);
                Unit unit = Unit.f74408a;
            }
            r(context, a11);
            bVar.j(str);
            ThreadUtils.k(new b(this, a11));
        }
    }

    /* access modifiers changed from: private */
    public static final void p(d dVar, Locale locale) {
        a.C0299a.f(lg.a.f27369a, "LocaleManager", "notify changed()-> ", false, 4, (Object) null);
        dVar.f1651e.e(locale);
    }

    /* access modifiers changed from: private */
    public final void r(Context context, Locale locale) {
        Locale locale2;
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (Build.VERSION.SDK_INT >= 24) {
            locale2 = configuration.getLocales().get(0);
            Intrinsics.e(locale2);
        } else {
            locale2 = configuration.locale;
            Intrinsics.e(locale2);
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "LocaleManager", "updateConfig()-> old app locale = " + locale2 + " , new app locale = " + locale, false, 4, (Object) null);
        Configuration configuration2 = new Configuration(configuration);
        configuration2.setLocale(locale);
        resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
    }

    public final synchronized Locale j() {
        return this.f1647a;
    }

    public final Locale k() {
        return this.f1647a;
    }

    public final Locale l() {
        return this.f1648b;
    }

    public final void n(String str) {
        if (Build.VERSION.SDK_INT != 23 || !Intrinsics.c("ur", str)) {
            String country = this.f1648b.getCountry();
            Intrinsics.g(country, "getCountry(...)");
            o(str, country, false);
            return;
        }
        o(str, "PK", false);
    }

    public final boolean q(Locale locale) {
        Intrinsics.h(locale, "locale");
        if (this.f1648b == locale) {
            return true;
        }
        return false;
    }

    /* compiled from: source */
    public static final class a implements ComponentCallbacks2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f52548a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f52549b;

        a(d dVar, Context context) {
            this.f52548a = dVar;
            this.f52549b = context;
        }

        /* access modifiers changed from: private */
        public static final void b(d dVar, Locale locale, Locale locale2, Context context) {
            if (dVar.j() == locale) {
                String country = locale2.getCountry();
                Intrinsics.g(country, "getCountry(...)");
                dVar.o((String) null, country, true);
            } else {
                Intrinsics.e(context);
                dVar.r(context, dVar.j());
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "LocaleManager", "onConfigurationChanged()-> locale = " + locale2, false, 4, (Object) null);
        }

        public void onConfigurationChanged(Configuration configuration) {
            Locale locale;
            Intrinsics.h(configuration, "newConfig");
            if (Build.VERSION.SDK_INT >= 24) {
                locale = configuration.getLocales().get(0);
            } else {
                locale = configuration.locale;
            }
            Locale f11 = this.f52548a.f1648b;
            if (!Intrinsics.c(locale, f11)) {
                d dVar = this.f52548a;
                Intrinsics.e(locale);
                dVar.f1648b = locale;
                ThreadUtils.k(new c(this.f52548a, f11, locale, this.f52549b));
            }
        }

        public void onLowMemory() {
        }

        public void onTrimMemory(int i11) {
        }
    }
}
