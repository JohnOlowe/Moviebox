/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.locale;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.bytedance.sdk.openadsdk.core.settings.a;
import com.transsion.baselib.locale.LocaleChangedHelper$registerLocalChangeReceiver$1;
import com.transsion.baselib.locale.LocaleChangedHelper$registerLocalChangeReceiver$2;
import kotlin.jvm.internal.Intrinsics;

public final class LocaleChangedHelper {
    public static final LocaleChangedHelper a;

    static {
        LocaleChangedHelper localeChangedHelper;
        a = localeChangedHelper = new LocaleChangedHelper();
    }

    private LocaleChangedHelper() {
    }

    public final void a(Context context, String string2) {
        Intrinsics.h(context, "context");
        String string3 = context.getPackageName();
        Object object = new StringBuilder();
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append("_LOCALE_CHANGED_ACTION");
        string3 = ((StringBuilder)object).toString();
        object = new Intent(string3);
        ((Intent)object).putExtra("key.string.language", string2);
        string2 = context.getPackageName();
        ((Intent)object).setPackage(string2);
        context.sendBroadcast((Intent)object);
    }

    public final void b(Context context) {
        Intrinsics.h(context, "context");
        Object object = context.getPackageName();
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append("_LOCALE_CHANGED_ACTION");
        object = ((StringBuilder)object2).toString();
        object2 = new IntentFilter((String)object);
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 33;
        if (n8 >= n9) {
            context = context.getApplicationContext();
            object = new LocaleChangedHelper$registerLocalChangeReceiver$1();
            n9 = 2;
            com.bytedance.sdk.openadsdk.core.settings.a.a(context, (BroadcastReceiver)object, (IntentFilter)object2, n9);
        } else {
            context = context.getApplicationContext();
            object = new LocaleChangedHelper$registerLocalChangeReceiver$2();
            context.registerReceiver((BroadcastReceiver)object, (IntentFilter)object2);
        }
    }
}

