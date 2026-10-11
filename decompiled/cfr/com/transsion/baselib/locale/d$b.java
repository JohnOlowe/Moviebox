/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.locale;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.appcompat.app.h;
import androidx.appcompat.app.j;
import androidx.appcompat.app.l;
import androidx.compose.ui.text.platform.extensions.a;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.locale.d;
import com.transsion.baselib.locale.e;
import com.transsion.baselib.report.launch.b;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class d$b {
    private d$b() {
    }

    public /* synthetic */ d$b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final /* synthetic */ Locale a(d$b d$b, String string2, String string3) {
        return d$b.h(string2, string3);
    }

    public static final /* synthetic */ String b(d$b d$b) {
        return d$b.i();
    }

    public static final /* synthetic */ void c(d$b d$b, String string2) {
        d$b.j(string2);
    }

    private final Locale h(String string2, String string3) {
        int n8;
        if (string2 != null && (n8 = string2.length()) != 0) {
            Locale locale = new Locale(string2, string3);
            return locale;
        }
        return null;
    }

    private final String i() {
        return b.a.b().getString("k_language_short_name", null);
    }

    /*
     * Enabled aggressive block sorting
     */
    private final void j(String object) {
        String string2 = "k_language_short_name";
        if (object != null) {
            int n8 = object.length();
            int n9 = 1;
            n8 -= n9;
            int n10 = 0;
            int n11 = 0;
            while (n10 <= n8) {
                int n12 = n11 == 0 ? n10 : n8;
                n12 = object.charAt(n12);
                int n13 = 32;
                n12 = Intrinsics.j(n12, n13);
                n12 = n12 <= 0 ? n9 : 0;
                if (n11 == 0) {
                    if (n12 == 0) {
                        n11 = n9;
                        continue;
                    }
                    ++n10;
                    continue;
                }
                if (n12 == 0) break;
                n8 += -1;
            }
            n8 += n9;
            Object object2 = ((Object)object.subSequence(n10, n8)).toString();
            if ((n8 = object2.length()) != 0) {
                object2 = b.a.b();
                ((MMKV)object2).putString(string2, (String)object);
                return;
            }
        }
        object = b.a.b();
        ((MMKV)object).remove(string2);
    }

    public final Locale d(Context object) {
        Intrinsics.h(object, "context");
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("getContextLocale()-> context = ");
        stringBuilder.append(object);
        String string2 = stringBuilder.toString();
        int n8 = 4;
        String string3 = "LocaleManager";
        a$a.f(a$a, string3, string2, false, n8, null);
        object = ((Context)object).getResources().getConfiguration();
        int n9 = Build.VERSION.SDK_INT;
        int n10 = 24;
        if (n9 >= n10) {
            object = h.a((Configuration)object);
            n9 = 0;
            stringBuilder = null;
            object = n0.d.a((LocaleList)object, 0);
            Intrinsics.e(object);
        } else {
            object = ((Configuration)object).locale;
            Intrinsics.e(object);
        }
        return object;
    }

    public final d e() {
        return (d)d.c().getValue();
    }

    public final String[] f() {
        return d.d();
    }

    public final String[] g() {
        return d.e();
    }

    public final Context k(Context context, Locale object) {
        Intrinsics.h(context, "context");
        Locale[] localeArray = context.getResources().getConfiguration();
        Configuration configuration = new Configuration((Configuration)localeArray);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 24;
        if (n8 >= n9) {
            e.a();
            n8 = 1;
            localeArray = new Locale[n8];
            n9 = 0;
            localeArray[0] = object;
            object = a.a(localeArray);
            j.a(configuration, (LocaleList)object);
            l.a((LocaleList)object);
        } else {
            configuration.setLocale((Locale)object);
        }
        context = context.createConfigurationContext(configuration);
        Intrinsics.g(context, "createConfigurationContext(...)");
        return context;
    }
}

