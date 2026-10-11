package com.transsion.baselib.locale;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class LocaleChangedHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final LocaleChangedHelper f1642a = new LocaleChangedHelper();

    private LocaleChangedHelper() {
    }

    public final void a(Context context, String str) {
        Intrinsics.h(context, "context");
        String packageName = context.getPackageName();
        Intent intent = new Intent(packageName + "_LOCALE_CHANGED_ACTION");
        intent.putExtra("key.string.language", str);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public final void b(Context context) {
        Intrinsics.h(context, "context");
        String packageName = context.getPackageName();
        IntentFilter intentFilter = new IntentFilter(packageName + "_LOCALE_CHANGED_ACTION");
        if (Build.VERSION.SDK_INT >= 33) {
            Intent unused = context.getApplicationContext().registerReceiver(new LocaleChangedHelper$registerLocalChangeReceiver$1(), intentFilter, 2);
        } else {
            context.getApplicationContext().registerReceiver(new LocaleChangedHelper$registerLocalChangeReceiver$2(), intentFilter);
        }
    }
}
