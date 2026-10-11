package com.transsion.shorttv.base.locale;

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
import com.transsion.baselib.locale.e;
import com.transsion.shorttv.utils.h;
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
    public static final b f65006f = new b((DefaultConstructorMarker) null);

    /* renamed from: g  reason: collision with root package name */
    private static final String[] f65007g = {null, "English", "Bahasa Indonesia", "Français", "Português", "العربية", "বাংলা", "Русский", "ਪੰਜਾਬੀ", "اردو", "Filipino"};

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f65008h = {null, Locale.ENGLISH.getLanguage(), "in", "fr", "pt", "ar", "bn", "ru", "pa", "ur", "fil"};
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final Lazy f65009i = LazyKt.b(new a());

    /* renamed from: a  reason: collision with root package name */
    private Locale f65010a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Locale f65011b;

    /* renamed from: c  reason: collision with root package name */
    private String f65012c;

    /* renamed from: d  reason: collision with root package name */
    private final Context f65013d;

    /* renamed from: e  reason: collision with root package name */
    private final e f65014e;

    /* compiled from: source */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final Locale f(String str, String str2) {
            if (str == null || str.length() == 0) {
                return null;
            }
            return new Locale(str, str2);
        }

        /* access modifiers changed from: private */
        public final String g() {
            return h.f65860a.e().getString("k_language_short_name", (String) null);
        }

        /* access modifiers changed from: private */
        public final void h(String str) {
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
                    h.f65860a.e().putString("k_language_short_name", str);
                    return;
                }
            }
            h.f65860a.e().remove("k_language_short_name");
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
            return (d) d.f65009i.getValue();
        }

        public final Context i(Context context, Locale locale) {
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
        e eVar = new e();
        this.f65014e = eVar;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.f(applicationContext, "null cannot be cast to non-null type android.app.Application");
        Application application = (Application) applicationContext;
        Context baseContext = application.getBaseContext();
        Intrinsics.e(baseContext);
        this.f65013d = baseContext;
        b bVar = f65006f;
        Locale d11 = bVar.d(baseContext);
        this.f65011b = d11;
        String country = d11.getCountry();
        a.C0299a aVar = lg.a.f27369a;
        Locale locale = this.f65011b;
        a.C0299a.f(aVar, "LocaleManager", "LocaleManager()->  system locale =" + locale + ", countryCode = " + country, false, 4, (Object) null);
        application.registerActivityLifecycleCallbacks(eVar);
        application.registerComponentCallbacks(new a(this, baseContext));
        String b11 = bVar.g();
        Intrinsics.e(country);
        k(b11, country, true);
    }

    /* access modifiers changed from: private */
    public static final d i() {
        Application a11 = Utils.a();
        Intrinsics.g(a11, "getApp(...)");
        return new d(a11);
    }

    /* access modifiers changed from: private */
    public final void k(String str, String str2, boolean z10) {
        int i11;
        boolean z11;
        yg.b.f27678a.l(str);
        Context context = this.f65013d;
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
        if (z10 || !TextUtils.equals(str, this.f65012c)) {
            b bVar = f65006f;
            Locale a11 = bVar.f(str, str2);
            if (a11 == null) {
                a11 = this.f65011b;
            }
            a.C0299a.f(lg.a.f27369a, "LocaleManager", "setLocale()-> locale = " + a11 + " , language = " + str, false, 4, (Object) null);
            synchronized (this) {
                this.f65012c = str;
                this.f65010a = a11;
                Locale.setDefault(a11);
                Unit unit = Unit.f74408a;
            }
            m(context, a11);
            bVar.h(str);
            ThreadUtils.k(new b(this, a11));
        }
    }

    /* access modifiers changed from: private */
    public static final void l(d dVar, Locale locale) {
        a.C0299a.f(lg.a.f27369a, "LocaleManager", "notify changed()-> ", false, 4, (Object) null);
        dVar.f65014e.e(locale);
    }

    /* access modifiers changed from: private */
    public final void m(Context context, Locale locale) {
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

    public final synchronized Locale h() {
        return this.f65010a;
    }

    public final void j(String str) {
        if (Build.VERSION.SDK_INT != 23 || !Intrinsics.c("ur", str)) {
            String country = this.f65011b.getCountry();
            Intrinsics.g(country, "getCountry(...)");
            k(str, country, false);
            return;
        }
        k(str, "PK", false);
    }

    /* compiled from: source */
    public static final class a implements ComponentCallbacks2 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d f65015a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f65016b;

        a(d dVar, Context context) {
            this.f65015a = dVar;
            this.f65016b = context;
        }

        /* access modifiers changed from: private */
        public static final void b(d dVar, Locale locale, Locale locale2, Context context) {
            if (dVar.h() == locale) {
                String country = locale2.getCountry();
                Intrinsics.g(country, "getCountry(...)");
                dVar.k((String) null, country, true);
            } else {
                Intrinsics.e(context);
                dVar.m(context, dVar.h());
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
            Locale d11 = this.f65015a.f65011b;
            if (!Intrinsics.c(locale, d11)) {
                d dVar = this.f65015a;
                Intrinsics.e(locale);
                dVar.f65011b = locale;
                ThreadUtils.k(new c(this.f65015a, d11, locale, this.f65016b));
            }
        }

        public void onLowMemory() {
        }

        public void onTrimMemory(int i11) {
        }
    }
}
