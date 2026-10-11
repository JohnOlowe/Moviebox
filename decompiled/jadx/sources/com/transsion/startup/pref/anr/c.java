package com.transsion.startup.pref.anr;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static final c f66715a = new c();

    private c() {
    }

    public final void a(String str) {
        Intrinsics.h(str, NotificationCompat.CATEGORY_MESSAGE);
        Log.w("zxb_log_consume", str);
    }
}
